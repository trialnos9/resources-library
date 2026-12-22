(() => {
"use strict";
const CATALOG_URL="https://raw.githubusercontent.com/trialnos9/resources-library/main/CATALOG.md", CATALOG_FALLBACK="", REPO_RAW="https://raw.githubusercontent.com/trialnos9/resources-library/main/", ANDROID_NS="http://schemas.android.com/apk/res/android";
const state={items:[],selectedId:null,category:"All",query:"",previewToken:0,previewCache:new Map(),catalogSource:"live"};
const $=id=>document.getElementById(id);
const esc=v=>String(v??"").replace(/[&<>"']/g,c=>({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c]));
const fieldMap={"Status":"status","Description":"description","Tags":"tags","Repository path":"path","Internal location":"location","Format":"format","Technical details":"technical","Source / creation":"source","Licence / attribution":"licence","Usage notes":"usage","Related assets":"related","Project associations":"projects"};
function parseCatalog(md){
 const lines=md.split(/\r?\n/),items=[];let category="Resources",current=null,insideEntries=false;
 const finish=()=>{if(current)items.push(current);current=null;};
 for(const line of lines){
  const sec=line.match(/^##\s+(.+?)\s*$/);
  if(sec){
   const heading=sec[1].trim();
   if(heading.toLowerCase()==="entry templates")break;
   if(heading.toLowerCase()==="catalogue entries"){insideEntries=true;continue;}
   if(insideEntries)category=heading.replace(/\s+assets$/i,"").replace(/\b\w/g,c=>c.toUpperCase());
  }
  if(!insideEntries)continue;
  const h=line.match(/^###\s+([A-Z]{2}-\d{4})\s+[—–-]\s+(.+?)\s*$/);
  if(h){finish();current={id:h[1],name:h[2],category,fields:{paths:[]}};continue;}
  if(!current)continue;
  const f=line.match(/^\s*-\s+\*\*(.+?):\*\*\s*(.*)$/);
  if(f){
   const label=f[1].trim(),value=f[2].trim(),k=fieldMap[label];
   if(k)current.fields[k]=value;
   if(label==="Repository paths")current.fields.paths=[];
   continue;
  }
  const pathLine=line.match(/^\s+-\s+(?:(.+?):\s*)?`([^`]+)`\s*$/);
  if(pathLine&&current.fields.paths)current.fields.paths.push({label:(pathLine[1]||"").trim(),path:pathLine[2].trim()});
 }
 finish();return items;
}
function pathFor(item){
 const paths=item.fields.paths||[];
 const current=paths.find(x=>/current revision/i.test(x.label))||paths[0];
 const raw=current?.path||item.fields.path||"",m=raw.match(/[\x60]([^\x60]+)[\x60]/);
 return m?m[1]:raw.trim();
}
function clean(v){return String(v||"").replace(/^[\x60]|[\x60]$/g,"").trim();}
function tagsFor(i){return(i.fields.tags||"").split(",").map(clean).filter(Boolean);}
function assetUrl(i){const p=pathFor(i);return p?REPO_RAW+p.split("/").map(encodeURIComponent).join("/"):"";}
function matches(i){return(i.category===""+state.category||state.category==="All")&&[i.id,i.name,i.category,...Object.values(i.fields)].join(" ").toLowerCase().includes(state.query.toLowerCase());}
function renderFilters(){const cats=["All",...new Set(state.items.map(x=>x.category))];$("category-filters").innerHTML=cats.map(c=>'<button class="filter '+(state.category===c?"active":"")+'" data-category="'+esc(c)+'">'+esc(c)+"</button>").join("");}
function svgData(s){return"data:image/svg+xml;charset=utf-8,"+encodeURIComponent(s);}
function attr(n,k,d=""){return n.getAttributeNS(ANDROID_NS,k)||n.getAttribute("android:"+k)||n.getAttribute(k)||d;}
function androidColor(value){
 if(!value||value.startsWith("@"))return{color:"none",alpha:1};
 const m=value.match(/^#([0-9a-f]{8})$/i);
 if(m)return{color:"#"+m[1].slice(2),alpha:parseInt(m[1].slice(0,2),16)/255};
 return{color:value,alpha:1};
}
function androidNode(n){
 if(n.localName==="path"){
  const d=attr(n,"pathData");if(!d)return"";
  const fill=androidColor(attr(n,"fillColor","none")),stroke=androidColor(attr(n,"strokeColor","none")),alpha=+attr(n,"alpha","1");
  const rule=attr(n,"fillType","nonZero")==="evenOdd"?"evenodd":"nonzero";
  return'<path d="'+esc(d)+'" fill="'+esc(fill.color)+'" fill-opacity="'+(fill.alpha*alpha*+attr(n,"fillAlpha","1"))+'" fill-rule="'+rule+'" stroke="'+esc(stroke.color)+'" stroke-opacity="'+(stroke.alpha*alpha*+attr(n,"strokeAlpha","1"))+'" stroke-width="'+esc(attr(n,"strokeWidth","1"))+'" stroke-linecap="'+esc(attr(n,"strokeLineCap","butt"))+'" stroke-linejoin="'+esc(attr(n,"strokeLineJoin","miter"))+'"/>';
 }
 if(n.localName==="clip-path")return'<clipPath id="android-clip"><path d="'+esc(attr(n,"pathData"))+'"/></clipPath>';
 if(n.localName==="group"){
  const r=+attr(n,"rotation","0"),x=+attr(n,"pivotX","0"),y=+attr(n,"pivotY","0"),sx=+attr(n,"scaleX","1"),sy=+attr(n,"scaleY","1"),tx=+attr(n,"translateX","0"),ty=+attr(n,"translateY","0"),alpha=attr(n,"alpha","1");
  return'<g opacity="'+esc(alpha)+'" transform="translate('+tx+" "+ty+") translate("+x+" "+y+") rotate("+r+") scale("+sx+" "+sy+") translate("+(-x)+" "+(-y)+')">'+Array.from(n.children).map(androidNode).join("")+"</g>";
 }
 return Array.from(n.children||[]).map(androidNode).join("");
}
function vectorXml(s){
 const doc=new DOMParser().parseFromString(s,"application/xml");if(doc.querySelector("parsererror"))throw Error("Invalid XML source.");
 const root=doc.documentElement;if(root.localName!=="vector")throw Error("Not an Android Vector Drawable.");
 const w=attr(root,"viewportWidth","24"),h=attr(root,"viewportHeight","24"),body=Array.from(root.children).map(androidNode).join("");
 return'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 '+esc(w)+" "+esc(h)+'">'+body+"</svg>";
}
function collectionSvg(doc,item){
 const nodes=Array.from(doc.querySelectorAll("[id]")),id=item.id.toLowerCase();
 const el=nodes.find(n=>(n.id||"").toLowerCase()===id)||nodes.find(n=>(n.id||"").toLowerCase().startsWith(id+"-"))||nodes.find(n=>(n.id||"").toLowerCase().includes(id));
 if(!el)throw Error("Collection element for "+item.id+" was not found.");
 const vb=el.getAttribute("viewBox")||"0 0 24 24";
 const inherited=[],presentation=["fill","fill-rule","fill-opacity","stroke","stroke-width","stroke-linecap","stroke-linejoin","stroke-dasharray","stroke-dashoffset","stroke-opacity","color","opacity","style"];
 let ancestor=el.parentElement;
 while(ancestor&&ancestor!==doc.documentElement){
  for(const a of presentation){const value=ancestor.getAttribute(a);if(value&&!inherited.some(x=>x.startsWith(a+"=")))inherited.push(a+'="'+esc(value)+'"');}
  ancestor=ancestor.parentElement;
 }
 const source=doc.documentElement;
 for(const a of presentation){const value=source.getAttribute(a);if(value&&!inherited.some(x=>x.startsWith(a+"=")))inherited.push(a+'="'+esc(value)+'"');}
 if(el.localName==="symbol")Array.from(el.attributes).forEach(a=>{if(a.name!=="id"&&a.name!=="viewBox")inherited.push(a.name+'="'+esc(a.value)+'"');});
 const body=el.localName==="symbol"?Array.from(el.childNodes).map(n=>new XMLSerializer().serializeToString(n)).join(""):new XMLSerializer().serializeToString(el);
 return'<svg xmlns="http://www.w3.org/2000/svg" viewBox="'+esc(vb)+'" '+inherited.join(" ")+" color=\"#27e6a1\">"+body+"</svg>";
}
function bundle(s,item){
 const parts=s.split(/(?=^RESOURCE:\s*)/m),part=parts.find(p=>new RegExp("^RESOURCE:\\s*"+item.id+"\\s*$","m").test(p));
 if(!part)throw Error("Bundle does not contain "+item.id+".");
 const fmt=(part.match(/^FORMAT:\s*(.+)$/m)||[,""])[1].trim().toUpperCase(),m=part.match(/BEGIN-CONTENT\s*\r?\n([\s\S]*?)\r?\nEND-CONTENT/);
 if(!m)throw Error("Bundle content markers are missing.");
 if(fmt==="SVG")return m[1];if(fmt==="ANDROID-VECTOR-DRAWABLE")return vectorXml(m[1]);throw Error("Unsupported bundle format: "+fmt);
}
async function makePreview(item){
 if(state.previewCache.has(item.id))return state.previewCache.get(item.id);
 const promise=buildPreview(item);state.previewCache.set(item.id,promise);try{return await promise;}catch(e){state.previewCache.delete(item.id);throw e;}
}
async function buildPreview(item){
 const p=pathFor(item),url=assetUrl(item),ext=(p.split(".").pop()||"").toLowerCase();if(!url)throw Error("No repository path recorded.");
 if(["png","jpg","jpeg","webp","gif","avif"].includes(ext))return{type:"image",src:url};
 if(["mp3","wav","ogg"].includes(ext))return{type:"audio",src:url};if(["mp4","webm"].includes(ext))return{type:"video",src:url};
 if(!["svg","xml","txt"].includes(ext))return{type:"fallback"};
 const r=await fetch(url);if(!r.ok)throw Error("Resource request returned "+r.status+".");const source=await r.text();let svg=source;
 if(ext==="xml")svg=vectorXml(source);else if(ext==="txt")svg=bundle(source,item);else{
  const doc=new DOMParser().parseFromString(source,"image/svg+xml");if(doc.querySelector("parsererror"))throw Error("Invalid SVG source.");
  const ids=doc.querySelectorAll("symbol, [id^='IC-']");if(ids.length)svg=collectionSvg(doc,item);
 }
 return{type:"image",src:svgData(svg),source};
}
function renderList(){
 const visible=state.items.filter(matches);$("visible-count").textContent=visible.length;$("asset-count").textContent=state.items.length+" resources";
 $("resource-list").innerHTML=visible.length?visible.map(i=>'<button class="resource-item '+(state.selectedId===i.id?"active":"")+'" data-id="'+esc(i.id)+'"><span class="thumb" data-thumb="'+esc(i.id)+'"><span class="fallback">◇</span></span><span class="item-copy"><span class="item-title">'+esc(i.name)+'</span><span class="item-meta">'+esc(i.id)+" · "+esc(clean(i.fields.format||"RESOURCE"))+'</span></span><span class="item-status">'+esc(clean(i.fields.status||"Unspecified"))+"</span></button>").join(""):'<div class="empty">No resources match this search.</div>';
 $("resource-list").querySelectorAll("[data-id]").forEach(b=>b.addEventListener("click",()=>select(b.dataset.id)));
 visible.forEach(async i=>{try{const p=await makePreview(i);if(p.type!=="image")return;const el=$("resource-list").querySelector('[data-thumb="'+i.id+'"]');if(el)el.innerHTML='<img src="'+esc(p.src)+'" alt="">';}catch(_){}});
}
function infoCard(label,value,wide=false,html=false){if(!value)return"";return'<div class="info-card '+(wide?"wide":"")+'"><div class="info-label">'+esc(label)+'</div><div class="info-value">'+(html?value:esc(clean(value)))+"</div></div>";}
async function renderDetails(item){
 const token=++state.previewToken,f=item.fields,p=pathFor(item),url=assetUrl(item),ext=(p.split(".").pop()||"").toLowerCase(),tags=tagsFor(item);
 $("detail-view").innerHTML='<div class="detail-head"><div><div class="eyebrow">'+esc(item.category.toUpperCase())+" · "+esc(item.id)+'</div><h2>'+esc(item.name)+'</h2><div class="detail-sub">'+esc(clean(f.format||"Resource"))+'</div></div><span class="status">'+esc(clean(f.status||"Unspecified"))+'</span></div><div class="preview-panel"><div class="preview-fallback" id="preview-message">Loading resource preview…</div><span class="preview-label">RESOURCE PREVIEW</span></div><div class="details-grid">'+infoCard("Description",f.description,true)+(tags.length?infoCard("Tags",'<div class="tags">'+tags.map(t=>'<span class="tag">'+esc(t)+"</span>").join("")+"</div>",true,true):"")+infoCard("Repository location",'<span class="path">'+esc(p||"Not specified")+"</span>",true,true)+infoCard("Internal location",f.location,true)+infoCard("Technical details",f.technical,true)+infoCard("Source / creation",f.source,true)+infoCard("Licence / attribution",f.licence,true)+infoCard("Usage notes",f.usage,true)+infoCard("Related assets",f.related)+infoCard("Project associations",f.projects)+'</div><div class="actions">'+(url?'<a class="action-link primary" href="'+esc(url)+'" target="_blank" rel="noopener">Open resource file ↗</a>':"")+'<a class="action-link" href="../CATALOG.md" target="_blank" rel="noopener">Read catalogue ↗</a></div>'+(url&&["svg","xml","txt","html","css","js"].includes(ext)?'<details class="source-box"><summary>View source code (optional)</summary><pre id="source-content">Loading source…</pre></details>':"");
 try{
  const preview=await makePreview(item);if(token!==state.previewToken)return;const panel=$("detail-view").querySelector(".preview-panel");
  if(preview.type==="image")panel.innerHTML='<img src="'+esc(preview.src)+'" alt="'+esc(item.name)+' preview"><span class="preview-label">RESOURCE PREVIEW</span>';
  else if(preview.type==="audio")panel.innerHTML='<audio controls src="'+esc(preview.src)+'"></audio><span class="preview-label">RESOURCE PREVIEW</span>';
  else if(preview.type==="video")panel.innerHTML='<video controls style="max-width:100%;max-height:430px" src="'+esc(preview.src)+'"></video><span class="preview-label">RESOURCE PREVIEW</span>';
  else panel.innerHTML='<div class="preview-fallback">No visual preview is available for this file type.</div><span class="preview-label">RESOURCE PREVIEW</span>';
  const src=$("source-content");if(src)src.textContent=preview.source||await(await fetch(url)).text();
 }catch(e){if(token!==state.previewToken)return;const panel=$("detail-view").querySelector(".preview-panel");if(panel)panel.innerHTML='<div class="preview-fallback">Preview could not be rendered.<br>'+esc(e.message)+'</div><span class="preview-label">RESOURCE PREVIEW</span>';const src=$("source-content");if(src)src.textContent="Preview error: "+e.message;}
}
function select(id){state.selectedId=id;const item=state.items.find(x=>x.id===id);if(!item)return;renderList();renderDetails(item);}
$("search").addEventListener("input",e=>{state.query=e.target.value;renderList();});
$("category-filters").addEventListener("click",e=>{const b=e.target.closest("[data-category]");if(!b)return;state.category=b.dataset.category;renderFilters();renderList();});
fetch(CATALOG_URL).then(r=>{if(!r.ok)throw Error("Catalogue request returned "+r.status);return r.text();}).then(md=>{state.items=parseCatalog(md);if(!state.items.length)throw Error("No catalogue entries found. Check CATALOG.md heading format.");renderFilters();renderList();select(state.items[0].id);}).catch(e=>{$("asset-count").textContent="Catalogue unavailable";$("resource-list").innerHTML='<div class="empty">The catalogue could not be loaded.</div>';$("detail-view").innerHTML='<div class="load-error"><strong>Could not load the library catalogue.</strong><br>'+esc(e.message)+'<br><br>Open this viewer through a web server such as GitHub Pages. Browsers block catalogue access from a local file:// URL.</div>';});
})();