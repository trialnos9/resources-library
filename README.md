# Resources Library

This repository is the permanent, source-controlled library for reusable creative and technical resources. This README is the mandatory operating manual. Read and follow it before every addition, relocation, revision or retrieval.

## 1. Authoritative documents

- **README.md:** repository structure, storage rules, IDs, revisions, metadata, validation and maintenance.
- **CATALOG.md:** the single authoritative index of every individually retrievable resource. It stays one file; do not split it.
- **CHANGELOG.md:** append-only record of additions, moves, revisions and maintenance. Add entries; never rewrite history.
- **index.html:** browser-based visual viewer/editor. It reads the catalogue and source files; it is not the source of truth.
- **tools/validate_library.py:** read-only repository validator.
- **THIRD_PARTY_NOTICES/:** separate location for legally required notices accompanying retained third-party material. These are not library resources and are not catalogue entries.
- **android-app/:** RL Browser, a separate Android app for browsing resources. It is not the repository validator.

## 2. Directory structure and ownership

~~~text
resources-library/
├── README.md
├── CATALOG.md
├── CHANGELOG.md
├── index.html
├── tools/
├── THIRD_PARTY_NOTICES/          # required notices kept outside resources/
├── Bangla font experiment/       # temporary research; retain as-is
├── resources/
│   ├── icons/
│   │   ├── README.md
│   │   ├── svg/
│   │   ├── android-vector/
│   │   ├── png/
│   │   └── collections/
│   ├── fonts/
│   ├── development/
│   └── projects/
│       ├── bmi-calculator/
│       ├── things-to-buy/
│       ├── rl-browser/
│       ├── key-store-generator/
│       ├── iou-droid/
│       ├── fast-notepad/
│       └── gold-n-silver-weight-n-price-converter/
└── android-app/
~~~

Create a directory only when a real resource needs it.

### 2.1 General-purpose categories

- resources/icons/svg/: standalone general-purpose SVG icons.
- resources/icons/android-vector/: standalone general-purpose Android Vector Drawable XML.
- resources/icons/png/: standalone general-purpose raster icons.
- resources/icons/collections/: coherent groups created in a general library discussion, not for a named project.
- resources/fonts/: general-purpose approved font files and specimens.
- resources/development/: reusable snippets, scripts, schemas, templates, configuration examples and technical reference files.

Other categories such as backgrounds, illustrations, UI components, sounds or data may be created when actual resources require them.

### 2.2 Project-specific resources — strict rule

Use resources/projects/<project-name>/ whenever an asset is created during work on a named project or is specifically intended for that project's implementation.

Examples:
- KeyStore Generator assets → resources/projects/key-store-generator/
- IOU Droid assets → resources/projects/iou-droid/
- RL Browser assets → resources/projects/rl-browser/

A project-specific bundle remains in its project folder even when it contains many icons. **A project-specific bundle is not a general collection.** Do not put project assets in resources/icons/collections/ merely because several icons are bundled together.

A project folder may contain README.md and only the needed subfolders: icons/, fonts/, images/, data/, templates/ or development/. Every independently retrievable item still has its own permanent ID and root catalogue entry.

If an asset is genuinely general-purpose and shared by several projects, store one canonical copy in its general category and list its project associations. Do not duplicate it inside every project folder.

### 2.3 Collections — strict rule

A collection is for multiple related resources created together in a general library context, such as a group generated during an ordinary discussion and then submitted together for permanent storage.

Use a collection only when the items form a coherent group, are not owned by a named project, and are easier to maintain together. A collection may be an SVG group/symbol file, a neutral text bundle or a raster sprite/contact sheet. Every independently retrievable item gets its own ID and catalogue entry.

Do not combine unrelated resources, create a collection just because files were pushed together, or move project assets into collections.

### 2.4 Temporary research

The root Bangla font experiment/ folder is an existing temporary research area. Leave it in place. Do not move, delete or automatically catalogue its contents.

When an experiment is approved:
- General-purpose font → resources/fonts/
- Project-specific font → resources/projects/<project-name>/fonts/
- Preserve the original font and useful specimen/test files.
- Assign an FN-#### ID and add a catalogue entry.

Temporary experiments are not automatically approved resources.

## 3. Fonts and development materials

For fonts, preserve original TTF, OTF, WOFF or WOFF2 files. Record exact path, format, internal family/style when needed, weight, width, italic state, variable axes, script coverage and useful technical details such as units-per-em or glyph count. Do not subset or convert the original merely to make a preview.

Use resources/development/ for reusable non-project development material. Create subfolders only when needed:
- snippets/ — reusable code examples.
- scripts/ — helper/maintenance scripts.
- schemas/ — JSON, XML, database or API schemas.
- templates/ — reusable starter files.
- configurations/ — configuration examples.
- reference/ — technical reference material.

Project-specific code, data, configuration and templates belong in that project's folder. Record language/format, runtime/tool requirements, purpose, inputs/outputs and usage constraints.

## 4. File naming and source preservation

Standalone general resources use UTC timestamp-first names:

~~~text
YYYYMMDDTHHmmssZ (short-description).ext
~~~

Keep the real native extension. If two files are created in the same second, add -01, -02 before the description only to resolve that collision.

Project bundles use descriptive stable names, for example keystore-generator-icons.txt. Standalone project files may use the timestamp-first convention or a clear revision-aware name.

Mixed-format text bundles use .txt; the extension describes the container, not the format of its contents. Binary resources keep their genuine extensions.

Preserve complete native sources. Do not replace editable vector source with screenshots or flattened previews. Do not silently rewrite paths, shapes, contours, glyph outlines or other geometry. Preview generation must never alter the source.

## 5. Permanent resource IDs

- IC-#### — icon
- BG-#### — background
- FN-#### — font
- IL-#### — illustration
- UI-#### — UI component
- SD-#### — sound

Search the complete CATALOG.md before assigning an ID. Use the next unused number for that prefix. IDs are permanent and never reused. Every independently retrievable item in a bundle has its own ID. Equivalent exports of the same artwork and same revision may share one ID; list their paths in that entry.

## 6. Duplicate detection and reuse — mandatory

A request to push a batch does not mean every candidate must be added. Before creating any file or catalogue entry:

1. Search CATALOG.md by name, synonyms, tags, project and related concepts.
2. Follow every plausible match to its actual source.
3. For bundled resources, inspect the exact item using its ID and internal locator.
4. Compare the artwork itself. Names, descriptions, thumbnails, dimensions and file extensions alone do not prove identity.
5. Compare against all plausible existing resources, not just the latest batch.

Treat these as the same underlying artwork when the drawing itself is unchanged: different colour/fill/stroke/theme; different output size, dp size, scale or resolution; different viewBox/viewport/canvas when only coordinate mapping or empty margin changes; translation/centring; whitespace, formatting or XML attribute-order changes; equivalent SVG and Android VectorDrawable representations.

Do not assign a new ID for those changes. Reuse the existing ID and record a new representation or revision when the source needs to be retained.

Use a new ID when the artwork has a materially different silhouette, contour, component arrangement or construction that makes it a separately selectable design. Two different gear/settings icons are separate resources even though they have the same meaning. Filled and outline versions are separate when their actual designs differ. Semantic similarity is not geometric identity.

Decision:
- Exact duplicate: skip it; do not write another file or entry. Report that it already exists.
- Same design with a minor correction: create a revision under the existing ID.
- Materially different design: assign a new ID.
- Uncertain match: do not guess; report uncertainty and leave it unregistered until inspected.

Never delete an existing resource because a duplicate or similar drawing is found.

## 7. Revision system

A revision is a historical version of the same design under one permanent ID. Use a new revision when the design identity remains the same and the new source corrects, refines or replaces the prior recommended source: alignment correction, path cleanup, small geometry correction or compatible source-format correction.

Do not use a revision for a genuinely different drawing that a designer could choose independently. That gets a new ID.

Rules:
1. First accepted source is v1; each accepted correction increments v2, v3, etc.
2. Never overwrite or delete a previous revision.
3. One ID has one catalogue entry and one explicitly current revision.
4. The current source is Repository path.
5. Retained old source files are listed under Previous revision path.
6. Revision states which version is current and which earlier versions remain.
7. Update the existing catalogue entry in place and append a changelog entry.
8. Recalculate collection line ranges whenever a bundle changes.

Example: IC-0036 has v1 retained and v2 current in one catalogue entry, not two IDs.

## 8. Mixed-format text bundles

A neutral .txt bundle may contain related text-based source formats. It does not change the native format of each item.

~~~text
RESOURCE-BUNDLE: 1

RESOURCE: IC-0001
NAME: Example SVG
FORMAT: SVG
BEGIN-CONTENT
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24">...</svg>
END-CONTENT

RESOURCE: IC-0002
NAME: Example Android Vector
FORMAT: ANDROID-VECTOR-DRAWABLE
BEGIN-CONTENT
<vector xmlns:android="http://schemas.android.com/apk/res/android" android:width="24dp" android:height="24dp" android:viewportWidth="24" android:viewportHeight="24">...</vector>
END-CONTENT
~~~

The first line is exactly RESOURCE-BUNDLE: 1. Each item has one permanent ID, name and explicit native FORMAT. Complete source is enclosed by BEGIN-CONTENT and END-CONTENT. Do not nest delimiters, put binary bytes in a text bundle, or rewrite native source to fit the bundle. Catalogue each item separately with exact path, ID and line range. Recalculate all affected line ranges after an edit. Project bundles stay in project folders.

Legacy SVG/XML collections may remain in their current native format. Do not migrate without a concrete benefit and exact source preservation.

## 9. Raster collections

Keep the original PNG/JPG/WebP/GIF sheet intact. Catalogue each independently retrievable item with source image dimensions and exact crop rectangle x, y, width and height. Origin is top-left; width/height are pixel extents. Record transparent margins or other extraction details. Do not crop or rewrite the original merely for catalogue convenience.

## 10. Standard preview canvas — display only

All icon previews use a **512 × 512 square preview canvas** (or equivalent square logical canvas on a device).

The renderer creates a square transparent canvas, preserves aspect ratio, centres the complete artwork horizontally and vertically, and uniformly scales it to use the available preview area without clipping. Small artwork is enlarged; large artwork is fully contained. Leave a consistent safe margin (target about 6% per side). Never stretch, squash, crop or distort the source. Keep light/dark artwork visible on a neutral checkerboard/background.

512 × 512 is a rendering target, not a requirement to rewrite or compress source files.

## 11. Catalogue entry standard

Every actual resource entry must contain these fields in this order:
1. Status.
2. Description.
3. Tags.
4. Repository path (current canonical source).
5. Internal location (standalone file, bundle item or raster crop).
6. Format (native item format, not container extension).
7. Technical details.
8. Creation method (technical method and source format, not creator biography).
9. Revision (current revision and history).
10. Usage notes.
11. Related assets.
12. Project associations.

Optional: Previous revision path, additional representation paths, image region/source dimensions, or other useful technical fields. Use None recorded. or Not applicable. when genuinely appropriate. Do not invent facts.

Do not add creator biographies, personal names, ownership claims or attribution prose to normal resource entries. Any legally required third-party compliance notice belongs in the root THIRD_PARTY_NOTICES/ directory, never in resources/ or normal catalogue metadata. Do not silently remove a required notice while the affected material is retained.

Record useful technical information: SVG viewBox/dimensions/fills/strokes/filters; VectorDrawable dp size/viewport/paths/fills/strokes/groups; raster pixel dimensions/format/transparency; font format/family/style/weight/axes/script coverage; sound codec/sample rate/channels/duration; development language/runtime/purpose/inputs/outputs/constraints.

Tags describe what the resource depicts, its function, style, format and useful search synonyms. Do not use third-party creator names as tags.

## 12. Adding a resource — complete procedure

1. Read this README and decide general category, collection or project-specific storage.
2. Search CATALOG.md for possible matches.
3. Inspect the actual source of every plausible match.
4. Decide: skip duplicate, add a revision to an existing ID, or assign a new ID to a genuinely different design.
5. Choose the correct category/project folder and standalone/bundle storage.
6. Preserve the native source.
7. Validate source syntax and file integrity.
8. Assign the next unused permanent ID only when required.
9. Add one complete catalogue entry with exact paths and internal locations.
10. Update project README if applicable.
11. Append a concise timestamped CHANGELOG entry.
12. Run python tools/validate_library.py from the repository root.
13. Correct errors; visually inspect duplicate warnings.
14. Confirm source files, paths, IDs and line ranges agree.
15. Commit the complete change together.

A resource is not complete until source, catalogue entry, changelog record and validation review all exist.

## 13. Updating, relocating and retiring resources

**Relocation:** preserve file bytes and IDs; update catalogue paths, project documentation and viewer/app bundled copies; record old/new paths in CHANGELOG. A pure move does not change line numbers.

**Revision:** retain old source, identify current revision, update the existing catalogue entry and append changelog.

**Superseded/deprecated:** keep original file and entry; update status and link the recommended replacement. Never delete merely because a resource is old, unused, duplicated or superseded.

**Deletion:** only when the repository owner explicitly requests it or a clear legal/security requirement makes retention inappropriate. Record any authorised removal transparently.

## 14. Repository validation

The validator is a standalone Python maintenance tool, not part of RL Browser.

Run from repository root:

~~~powershell
python tools/validate_library.py
~~~

Or use:

~~~powershell
.\tools\validate-library.ps1
~~~

It is read-only. It checks IDs, catalogue fields/order, paths, unregistered resources, bundle headers/IDs/formats/boundaries, internal line ranges/markers, SVG/XML syntax, VectorDrawable roots, raster headers/dimensions, exact duplicate hashes and possible identical vector geometry.

- **PASS** — check succeeded.
- **WARNING** — requires human inspection, such as possible duplicate artwork.
- **ERROR** — repository inconsistency to correct before completion.

It never edits, moves, renames, deletes or automatically merges resources. Geometry warnings are candidates for visual inspection, not permission to merge icons. Two different gear/settings drawings must remain separate when their designs differ.

The validator runs locally using Python's standard library. It requires no network, server, database, RL Browser or GitHub Actions.

## 15. Retrieval and reuse

Search CATALOG.md by ID, name, tag, format or project. Read current Repository path and Revision. Open the source and use its internal locator if bundled. Use the current revision unless an older version is requested. Copy original source into a target project only when necessary. Preserve geometry and proportions; adapt only what the target platform requires. Never redraw an existing approved asset just because searching is inconvenient. If no suitable resource exists, report that and follow duplicate checks before creating one.

## 16. Changelog and preservation

CHANGELOG.md is append-only. Add new entries at the top of Entries, use UTC, record additions/moves/revisions/corrections and exact paths, and never rewrite or delete historical entries. Do not duplicate full catalogue descriptions in the changelog.

The repository itself is the long-term library. There is no routine archive/disposal folder. Preserve resources and their history.

## 17. Browser viewer and RL Browser

Open root index.html directly, or run a static server:

~~~powershell
python -m http.server 8000
~~~

Then open http://localhost:8000/.

The viewer reads CATALOG.md and source files. Browser SVG edits are temporary and never write to repository originals.

RL Browser under android-app/ is a separate native Android app. Its bundled library is an offline bootstrap snapshot; root resources and CATALOG.md remain authoritative. Do not put repository validation logic inside RL Browser.

## 18. Non-negotiable rules

- Read this README before every contribution.
- Search and inspect before creating.
- Reuse existing artwork; do not duplicate it for colour or size variations.
- Keep genuinely different artwork separate, even when it has the same meaning.
- Keep project assets in project folders and general discussion collections in collections.
- Use permanent IDs and consistent revisions.
- Preserve every existing resource and historical revision.
- Keep CATALOG.md as one file and CHANGELOG.md append-only.
- Preserve native source; use the 512 × 512 canvas for preview only.
- Run the validator and resolve errors before completing repository changes.
