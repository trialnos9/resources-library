#!/usr/bin/env python3
"""Read-only validator for the Resources Library repository."""
from __future__ import annotations
import hashlib, re, struct, sys
import xml.etree.ElementTree as ET
from collections import defaultdict
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
CATALOG=ROOT/"CATALOG.md"
RESOURCE_ROOT=ROOT/"resources"
ID_RE=re.compile(r"^### ([A-Z]{2}-\d{4}) — (.+)$")
FIELD_RE=re.compile(r"^- \*\*([^*]+):\*\*\s*(.*)$")
BUNDLE_RE=re.compile(r"^RESOURCE:\s*([A-Z]{2}-\d{4})\s*\nNAME:\s*(.*?)\s*\nFORMAT:\s*(.*?)\s*\nBEGIN-CONTENT\s*\n(.*?)\nEND-CONTENT\s*$",re.M|re.S)
REQUIRED=("Status","Description","Tags","Repository path","Internal location","Format","Technical details","Creation method","Revision","Usage notes","Related assets","Project associations")
ERRORS=[]; WARNINGS=[]; PASSES=[]
GEOMETRY=defaultdict(list); BUNDLE_GEOMETRY=[]

def err(s): ERRORS.append(s)
def warn(s): WARNINGS.append(s)
def ok(s): PASSES.append(s)
def strip_fences(text): return re.sub(r"(?ms)^~~~.*?^~~~\s*$","",text)

def fields_for(block):
    out={}
    for line in block.splitlines():
        m=FIELD_RE.match(line)
        if m: out.setdefault(m.group(1).strip(),m.group(2).strip())
    return out

def paths_for(block):
    out=[]; active=False
    for line in block.splitlines():
        if line.startswith("- **"):
            active=bool(re.match(r"- \*\*(?:Repository path|Previous revision path|Additional representation paths):\*\*",line))
        elif line.strip() and not line.startswith("  - "): active=False
        if active: out.extend(re.findall(r"\x60(resources/[^\x60]+)\x60",line))
    return list(dict.fromkeys(out))

def signature(root):
    parts=[]
    for el in root.iter():
        tag=el.tag.rsplit("}",1)[-1].lower()
        if tag in {"path","circle","ellipse","rect","line","polyline","polygon"}:
            values=[]
            for key,val in sorted(el.attrib.items()):
                local=key.rsplit("}",1)[-1]
                if local in {"d","pathData","cx","cy","r","rx","ry","x","y","width","height","x1","y1","x2","y2","points"}:
                    values.append(local+"="+re.sub(r"[\s,]+"," ",val).strip())
            if values: parts.append(tag+":"+"|".join(values))
    return "\n".join(sorted(parts))

def validate_internal(rid,entry):
    loc=entry["fields"].get("Internal location","")
    for rel in entry["paths"]:
        path=ROOT/rel
        if not path.is_file(): continue
        text=path.read_text(encoding="utf-8",errors="replace") if path.suffix.lower() in {".txt",".svg",".xml"} else ""
        has_resource_marker=f"RESOURCE: {rid}" in text
        has_asset_marker=f"ASSET: {rid} START" in text
        # A revision entry may point to both a current standalone file and a historical bundle.
        # Apply the bundle's line range only to the file that actually contains this ID marker.
        if re.search(r"\bLines?\s+\d+", loc, re.I) and (has_resource_marker or has_asset_marker or ("Standalone" in loc and "previous" not in loc.lower())):
            m=re.search(r"Lines?\s+(\d+)\s*[–-]\s*(\d+)",loc,re.I)
            if m:
                start,end=map(int,m.groups())
                count=len(text.splitlines())
                if not (1<=start<=end<=count): err(f"{rid}: line range {start}-{end} exceeds {rel} ({count} lines).")
        if has_resource_marker and "BEGIN-CONTENT" not in text:
            err(f"{rid}: bundle content boundary missing in {rel}.")
        if "ASSET:" in loc and path.suffix.lower() == ".svg" and not has_asset_marker:
            err(f"{rid}: expected ASSET start marker missing in {rel}.")
        if has_asset_marker and f"ASSET: {rid} END" not in text:
            err(f"{rid}: ASSET end marker missing in {rel}.")
        if ("bundle resource ID" in loc or "bundle marker" in loc or "bundle item" in loc) and path.suffix.lower() == ".txt":
            if not has_resource_marker:
                err(f"{rid}: expected RESOURCE marker missing in {rel}.")

def parse_catalogue():
    if not CATALOG.is_file(): err("CATALOG.md missing."); return {}
    lines=strip_fences(CATALOG.read_text(encoding="utf-8")).splitlines()
    heads=[]
    for i,line in enumerate(lines):
        m=ID_RE.match(line)
        if m: heads.append((i,m.group(1),m.group(2).strip()))
    entries={}; order=[]
    for pos,(start,rid,name) in enumerate(heads):
        end=heads[pos+1][0] if pos+1<len(heads) else len(lines)
        end=next((i for i in range(start+1,end) if lines[i].startswith("## ")),end)
        block="\n".join(lines[start:end]); fields=fields_for(block)
        if rid in entries: err("Duplicate catalogue ID: "+rid); continue
        paths=paths_for(block)
        entries[rid]={"name":name,"fields":fields,"paths":paths}
        order.append(rid)
        missing=[f for f in REQUIRED if not fields.get(f)]
        if missing: err(rid+" missing fields: "+", ".join(missing))
        if not fields.get("Repository path","").startswith(chr(96)+"resources/"): err(rid+" has no current repository path.")
        if "current" not in fields.get("Revision","").lower(): err(rid+" does not identify its current revision.")
    if order!=sorted(order): err("Catalogue entries are not sorted by ID.")
    else: ok(f"{len(entries)} catalogue entries are unique and sorted.")
    return entries

def parse_bundle(path,catalogue):
    text=path.read_text(encoding="utf-8"); rel=path.relative_to(ROOT).as_posix()
    if not text.startswith("RESOURCE-BUNDLE: 1"): err(rel+": missing RESOURCE-BUNDLE header.")
    matches=list(BUNDLE_RE.finditer(text))
    declared=re.findall(r"^RESOURCE:\s*([A-Z]{2}-\d{4})\s*$",text,re.M)
    if len(matches)!=len(declared): err(rel+": malformed RESOURCE item or content boundary.")
    seen=set()
    for m in matches:
        rid,name,fmt,content=(x.strip() for x in m.groups())
        if rid in seen: err(rel+": duplicate bundle ID "+rid)
        seen.add(rid); entry=catalogue.get(rid)
        if not entry: err(rel+": unregistered bundle item "+rid)
        elif rel not in entry["paths"]: err(rid+": catalogue path does not reference "+rel)
        try:
            root=ET.fromstring(content)
            if fmt.upper()=="SVG" and not root.tag.lower().endswith("svg"): err(rel+"/"+rid+": FORMAT/root mismatch.")
            if fmt.upper()=="ANDROID-VECTOR-DRAWABLE" and not root.tag.endswith("vector"): err(rel+"/"+rid+": FORMAT/root mismatch.")
            sig=signature(root)
            if sig: BUNDLE_GEOMETRY.append((rid,name,sig))
        except ET.ParseError as exc: err(rel+"/"+rid+": malformed XML: "+str(exc))
    if len(matches)==len(declared): ok(rel+": "+str(len(matches))+" bundle item(s) and boundaries valid.")

def png_dimensions(data):
    if len(data)>=24 and data[:8]==b"\x89PNG\r\n\x1a\n": return struct.unpack(">II",data[16:24])
    return None

def validate_sources(catalogue):
    referenced=set()
    parsed_bundles=set()
    for rid,entry in catalogue.items():
        for rel in entry["paths"]:
            p=(ROOT/rel).resolve()
            try: p.relative_to(ROOT.resolve())
            except ValueError: err(rid+": path escapes repository: "+rel); continue
            if not p.is_file(): err(rid+": missing file "+rel); continue
            referenced.add(rel); validate_internal(rid,entry); suffix=p.suffix.lower()
            if suffix in {".svg",".xml"}:
                try:
                    root=ET.parse(p).getroot()
                    if suffix==".svg" and not root.tag.lower().endswith("svg"): err(rel+": wrong SVG root.")
                    if suffix==".xml" and "vector" in entry["fields"].get("Format","").lower() and not root.tag.endswith("vector"): err(rel+": wrong VectorDrawable root.")
                    # A marked SVG collection contains multiple distinct resources. Do not
                    # compare its whole-file geometry once for every catalogue item.
                    source_text=p.read_text(encoding="utf-8",errors="replace") if suffix==".svg" else ""
                    sig="" if "ASSET:" in source_text else signature(root)
                    if sig: GEOMETRY[hashlib.sha256(sig.encode()).hexdigest()].append(rid+" "+entry["name"]+" ["+rel+"]")
                    ok(rel+": XML is well-formed.")
                except ET.ParseError as exc: err(rel+": malformed XML: "+str(exc))
            elif suffix==".png":
                dims=png_dimensions(p.read_bytes())
                if not dims: err(rel+": invalid PNG signature/header.")
                else: ok(rel+": PNG header valid ("+str(dims[0])+" x "+str(dims[1])+" px).")
            elif suffix==".txt":
                try:
                    if p.read_text(encoding="utf-8").startswith("RESOURCE-BUNDLE:") and rel not in parsed_bundles:
                        parse_bundle(p,catalogue)
                        parsed_bundles.add(rel)
                except UnicodeDecodeError: err(rel+": bundle is not UTF-8.")
            elif suffix in {".jpg",".jpeg",".gif",".webp"}:
                data=p.read_bytes()
                valid=(suffix in {".jpg",".jpeg"} and data.startswith(b"\xff\xd8")) or (suffix==".gif" and data.startswith((b"GIF87a",b"GIF89a"))) or (suffix==".webp" and data.startswith(b"RIFF") and data[8:12]==b"WEBP")
                if not valid: err(rel+": invalid raster signature.")
                else: ok(rel+": raster signature valid.")
    for p in RESOURCE_ROOT.rglob("*"):
        if not p.is_file() or p.name in {"README.md","LUCIDE-LICENSE.txt",".gitkeep"} or p.suffix.lower()==".md": continue
        rel=p.relative_to(ROOT).as_posix()
        if rel not in referenced and not any(rel in " ".join(e["paths"]) for e in catalogue.values()): warn("Uncatalogued resource file: "+rel)
    for group in GEOMETRY.values():
        if len(group)>1: warn("Possible identical vector geometry; inspect visually, never auto-merge: "+"; ".join(group))
    groups=defaultdict(list)
    for rid,name,sig in BUNDLE_GEOMETRY: groups[hashlib.sha256(sig.encode()).hexdigest()].append(rid+" "+name)
    for group in groups.values():
        if len(group)>1: warn("Possible identical bundle geometry; inspect visually, never auto-merge: "+"; ".join(group))

def validate_duplicates():
    hashes=defaultdict(list)
    for p in RESOURCE_ROOT.rglob("*"):
        if p.is_file() and p.name not in {"README.md","LUCIDE-LICENSE.txt",".gitkeep"} and p.suffix.lower()!=".md":
            hashes[hashlib.sha256(p.read_bytes()).hexdigest()].append(p.relative_to(ROOT).as_posix())
    dups=[v for v in hashes.values() if len(v)>1]
    if dups:
        for group in dups: warn("Exact duplicate file bytes: "+" ; ".join(group))
    else: ok("No exact duplicate resource files found.")

def validate_project_readmes():
    projects=RESOURCE_ROOT/"projects"
    if projects.is_dir():
        for folder in (p for p in projects.iterdir() if p.is_dir()):
            if not (folder/"README.md").is_file(): warn("Project folder has no README.md: "+folder.relative_to(ROOT).as_posix())

def main():
    catalogue=parse_catalogue()
    if catalogue:
        validate_sources(catalogue); validate_duplicates(); validate_project_readmes()
    print("RESOURCE LIBRARY VALIDATION\n===========================")
    for s in PASSES: print("[PASS] "+s)
    for s in WARNINGS: print("[WARNING] "+s)
    for s in ERRORS: print("[ERROR] "+s)
    print(f"\nSummary: {len(PASSES)} pass(es), {len(WARNINGS)} warning(s), {len(ERRORS)} error(s).")
    if ERRORS: print("Result: FAILED — correct all errors before completing this change."); return 1
    print("Result: PASSED — review warnings manually before completing this change."); return 0

if __name__=="__main__": sys.exit(main())
