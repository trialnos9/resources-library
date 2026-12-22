# Resources Library

A reusable, source-controlled collection of creative and technical resources for use across projects. This repository is the permanent library itself: it is **not** a temporary staging area and it does not have an archive folder. Resources are retained in the repository so previously approved work can always be found and retrieved.

The repository is designed to be understandable and maintainable by someone who has never worked on it before. Read this file first, then use [CATALOG.md](CATALOG.md) as the authoritative index of the actual assets.

## 1. The three main documents

These documents have different jobs and must not be used as substitutes for one another.

- **[README.md](README.md) — operating manual.** Explains the repository structure, naming rules, asset storage choices, catalogue format, and the complete procedure for adding, updating, retrieving, and maintaining resources.
- **[CATALOG.md](CATALOG.md) — asset index.** Lists every individual resource and tells you exactly where its source file is located. It includes file paths and, when applicable, the icon's identifier and line range inside a collection file. This is the place to search when looking for an asset.
- **[CHANGELOG.md](CHANGELOG.md) — chronological activity record.** A concise date-and-time log of what was added or changed and where it was placed. It is not a second catalogue and should not contain long asset descriptions.

## 2. Repository layout

The repository root contains documentation. All reusable resource files live under `resources/`. The native Android application is maintained separately in `android-app/`; this directory is a complete Android Studio Gradle project and has its own README and CHANGELOG. When cloning this repository, Git downloads the entire repository. Open `android-app/` as the Gradle project root in Android Studio; do not move it out of the repository.

Current and intended layout:

```text
resources-library/
├── README.md
├── CATALOG.md
├── CHANGELOG.md
├── index.html               # Browser-based Resource Library and SVG editor
│   ├── viewer.css
│   └── viewer.js
└── resources/
    └── icons/
        ├── README.md
        ├── svg/
        ├── android-vector/
        ├── png/
        └── collections/
```

The folders above are created for the initial icon library. Additional resource categories can be introduced when there is actual content to store. Do not create large numbers of empty folders merely to anticipate hypothetical future needs.

Possible future categories include:

```text
resources/
├── icons/
├── fonts/
├── illustrations/
├── backgrounds/
├── ui-components/
├── sounds/
└── projects/
    └── <project-name>/
```

These are extension examples, not a requirement to create every directory now.

### Folder meanings

- `resources/icons/svg/`: individual, scalable SVG icon source files.
- `resources/icons/android-vector/`: individual Android Vector Drawable XML files.
- `resources/icons/png/`: individual raster icon assets and raster exports.
- `resources/icons/collections/`: coherent collections, including vector collections, neutral text bundles, and raster sprite sheets/contact sheets. Every independently retrievable item in a collection still receives its own catalogue entry.
- `resources/projects/<project-name>/`: optional project-specific bundles when a resource belongs to a particular project or was delivered as a coordinated project asset set. Shared, generally reusable assets should remain in their normal category folders.

## 3. Visual browser

The root `index.html` is the browser-based Resource Library. Open it directly in a browser, or publish the repository root with GitHub Pages. It requests the latest `CATALOG.md` from GitHub and includes an embedded catalogue fallback for offline, local-file, or blocked-network use. Resource previews load from their recorded repository paths. The page includes Palette, SVG Visual Editor, Code Editor, and a Light/Dark theme switch.

For GitHub Pages, publish the `main` branch from the repository root in **Settings → Pages**, then open the published site at the site root (`/`). For local testing, open the root `index.html` directly or start a static server from the repository root, for example `python -m http.server 8000`, then open `http://localhost:8000/`.

The viewer is plain HTML, CSS, and JavaScript. It needs no NestJS/Node backend or build step. It reads the catalogue dynamically; when adding a resource, maintain the normal source + catalogue + changelog process and the viewer will pick up the new catalogue entry automatically, provided the entry follows the documented heading and field format. It renders standalone SVG and raster images, extracts individual icons from legacy SVG symbol/group collections using their catalogue IDs, converts Android Vector Drawable XML into browser previews, and reads the per-item format/content markers in neutral `.txt` resource bundles. Preview results are cached while browsing. Original resource files are never modified.

## 4. Choosing how to store a resource

Use the simplest storage method that makes the asset easy to retrieve and reuse. Do not put everything into one enormous file, and do not split related content unnecessarily.

### A. One file per resource — the default

Prefer an individual file when an asset is independently useful, likely to be requested by name, or intended for reuse in different projects.

Examples:

- `resources/icons/svg/20261216T143025Z (reset).svg`
- `resources/icons/svg/20261216T143130Z (save).svg`
- `resources/icons/android-vector/20261216T143245Z (timer).xml`

Advantages:
- The catalogue points directly to the exact file.
- The asset can be retrieved without extracting it from a larger document.
- Updating one asset does not disturb unrelated assets.
- The original source is easy to preserve and compare.

For standalone icons, this is the normal choice.

### B. A collection file — for genuinely related sets

A collection file is appropriate when several resources are designed and maintained together, such as a coordinated toolbar icon set, a family of status symbols, or a sprite sheet with a common layout. Use a collection when the submission is genuinely a set; do not combine unrelated standalone resources merely to reduce file count.

**Mixed-format text drawable collections use the neutral `.txt` bundle format.** The file is a container, not a claim about the format of its contents. Every item declares its own native format. SVG remains SVG, Android Vector Drawable remains Android Vector Drawable XML, and other supported text-based drawable formats identify themselves explicitly.

Required bundle structure:

```text
RESOURCE-BUNDLE: 1

RESOURCE: IC-0001
NAME: Mouse
FORMAT: SVG
BEGIN-CONTENT
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24">
  ...
</svg>
END-CONTENT

RESOURCE: IC-0002
NAME: Reset
FORMAT: ANDROID-VECTOR-DRAWABLE
BEGIN-CONTENT
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp" android:height="24dp"
    android:viewportWidth="24" android:viewportHeight="24">
  ...
</vector>
END-CONTENT
```

Bundle rules:
1. Use a descriptive collection/project filename, such as `things-to-buy.txt`; never name a collection after only one contained icon.
2. Start with `RESOURCE-BUNDLE: 1` so the viewer can identify the bundle format.
3. Give every contained item its permanent asset ID, display name, and explicit `FORMAT` value.
4. Enclose each complete native source between `BEGIN-CONTENT` and `END-CONTENT`. Do not rewrite or translate the source merely to fit the bundle.
5. Use stable, unique resource IDs and one separate catalogue entry per contained item.
6. Catalogue each item's bundle path, exact line range, and bundle resource ID.
7. Do not put binary data such as PNG/JPG bytes into this text bundle. Store binary assets as normal files with their genuine extensions.
8. Preserve the format declaration and content boundaries exactly; do not nest or invent delimiters inside the payload.
9. When a bundle changes, refresh the line ranges for every affected catalogue entry.

This neutral bundle convention allows different drawable formats to coexist without mislabelling the entire collection. The viewer must read each item's `FORMAT` and render/convert only the selected item's content. It must never modify the original bundle.

Legacy collections already stored as SVG or XML remain unchanged during unrelated submissions. A deliberate standardisation pass may migrate them when needed, provided the artwork is preserved, catalogue paths and internal locators are updated, and the old-to-new path mapping is recorded in the append-only changelog.

### C. Project-specific resource bundles

Use `resources/projects/<project-name>/` when assets are specifically associated with one project, are delivered as a coordinated group, or depend on project-specific conventions.

Example:

```text
resources/projects/full-screen-clock/
├── README.md
├── icons/
│   ├── reset.svg
│   └── timer.svg
└── previews/
    └── controls-preview.png
```

A project folder must have its own short README explaining what the bundle is for, its contents, relevant dimensions/colours, and any project-specific usage notes. Each individual reusable asset still gets a normal entry in the root catalogue. Project folders do not replace the catalogue.

If an asset is both project-specific and broadly reusable, store the canonical source in its general category folder and document the project association in the catalogue. Avoid maintaining duplicate copies that can drift apart.

## 5. Naming and permanent asset IDs

### File and folder names

- Use lowercase kebab-case for directory names and descriptive collection names.
- **Standalone resources:** use a timestamp-first filename so repeated names never collide. Use UTC in the fixed format `YYYYMMDDTHHmmssZ (description).ext`, for example `20261216T143025Z (mouse).svg` or `20261216T143025Z (save).xml`. Keep the resource's real native extension. Use a short identifying description in parentheses. If two files are created in the same second, append `-01`, `-02`, etc. before the description only to resolve that actual collision.
- **Collections:** name the file after the project or coherent collection, not after an individual icon. Use the neutral `.txt` extension for mixed-format text-based drawable bundles, for example `things-to-buy.txt`. A collection name identifies the group; each contained resource has its own ID and name.
- Never assign `.svg` or `.xml` to a mixed-format collection. A container extension must not falsely imply that every item inside uses the same format.
- Binary resources such as PNG, JPG, WebP, and GIF keep their genuine format extensions. They may be standalone resources or collections. A single image file can contain multiple independently retrievable icons, illustrations, tiles, or other assets; in that case preserve the original image as one collection source and register each item separately in the catalogue. Do not force raster collections into the text-bundle format.

### Asset IDs

Every independently retrievable resource receives a permanent, unique ID. IDs are never reused, even if an asset is later superseded or marked deprecated.

Use category prefixes with sequential numbers:

- `IC-0001`: icon
- `BG-0001`: background
- `FN-0001`: font record
- `IL-0001`: illustration
- `UI-0001`: UI component
- `SD-0001`: sound

Introduce a new prefix only when a genuinely new category is added. Before assigning an ID, check the root catalogue and choose the next unused number for that prefix. Do not infer the next number from filenames alone.

An asset may have multiple equivalent source/export files (for example SVG source plus a PNG preview). Keep these under one asset ID when they represent the same design and version. List every file in that asset's catalogue entry. Give materially different designs or independently selectable variants separate IDs.

## 6. Formats and source preservation

- Prefer editable/vector source formats when they are suitable: SVG for general vector artwork and Android Vector Drawable XML for native Android vector assets.
- Keep raster formats such as PNG when raster output is the actual resource or is needed as a useful export/preview.
- Keep original editable source alongside generated exports whenever available.
- Do not replace an approved source with a flattened preview.
- Record dimensions, viewBox, viewport, intended display size, colour assumptions, transparency, and platform constraints when they matter.
- Record the original source or creation method. If the asset was drawn during a ChatGPT conversation, say so; do not invent an external source or licence.
- Record known licensing and attribution details. Never imply that an asset is free for unrestricted use when its licence is unknown.
- Do not silently change the geometry of an approved asset. A correction or redesign must be documented as a new revision or a distinct asset, with the previous source retained.

## 7. The catalogue: how to read and update it

[CATALOG.md](CATALOG.md) is the authoritative lookup index. Search it by asset name, ID, category, format, project, or tags.

Every entry must provide enough information to retrieve the exact resource without guessing:
- Permanent asset ID and display name.
- Category and short description.
- Status (for example Approved, Experimental, or Deprecated).
- Tags and useful search terms.
- Exact repository-relative file path for every stored representation.
- For a multi-item file: the exact line range and stable start/end markers, element ID, layer, frame, sprite index, or other internal locator. For raster collections, record pixel crop coordinates and source image dimensions.
- Format and relevant dimensions/technical details.
- Source/creation information, licence/attribution status, and usage notes when known.
- Related assets or project associations where useful.

### Line numbers and internal references

Line numbers are useful retrieval coordinates, but they can change when a file is edited. Whenever a text-based source file is changed:
1. Reopen the current committed file.
2. Recalculate the line range for every affected asset.
3. Confirm the stable asset markers or element identifiers still exist.
4. Update every affected catalogue entry in the same change.
5. Do not leave stale line numbers in the catalogue.

For a standalone one-icon file, the path alone is normally sufficient; include line ranges when they make extraction easier. For a collection, internal location information is mandatory.

For binary files such as PNG/JPG, line numbers do not apply. For a standalone image, record the exact file path and useful metadata. For an image collection, record the source image dimensions and each item's crop rectangle using source-pixel coordinates with origin (0,0) at the top-left: `x`, `y`, `width`, and `height`. Coordinates describe the rectangle to crop from the original image; use half-open bounds (`x` through `x + width`, `y` through `y + height`). Do not crop or rewrite the original collection image merely to catalogue its individual items. If the image contains transparent padding or irregularly shaped artwork, the rectangle may include that padding; describe any relevant trim/transparent margin in Technical details.

### Adding an entry

Add the entry to the correct category section in CATALOG.md. Keep entries sorted by permanent asset ID in ascending order. Do not remove old entries to make the catalogue look tidy. If an asset is superseded, update its status and add a cross-reference to the replacement while retaining its original path and history.

A ready-to-copy entry template is provided in CATALOG.md.

## 8. Procedure for adding a new resource

Follow this sequence every time a resource is approved for the library:

1. **Search for possible duplicates.** Search CATALOG.md by name, ID, tags, and related terms. Treat matching names/tags as leads only: they do not prove that two resources are the same.
   - If the catalogue contains a possible match, follow its exact repository path and internal locator (ID, markers, line range, element/layer/frame reference, or raster crop coordinates) and inspect the existing source itself. Do not decide from the catalogue name, description, thumbnail, dimensions, or file extension alone.
   - **Verify the actual artwork before assigning a new ID or pushing a file.** For SVG, Android Vector Drawable, and other vector sources, compare the drawable geometry: path data, shapes, points, contours, and their relationships. Account for harmless differences such as canvas/viewBox/viewport size, width/height, scale, translation, formatting, whitespace, attribute order, or equivalent source representation. If those differences merely resize or reposition the same drawing and the underlying artwork is the same, it is a duplicate. The same drawing remains the same asset even when one version is larger, smaller, or stored in another vector format.
   - For raster resources, inspect the actual image/artwork (and the relevant crop for an item inside a sprite sheet or contact sheet), not just its filename or dimensions. Compare the visible design itself.
   - **Reject exact duplicates; never copy or register them again.** If the artwork is already present, skip that candidate entirely: do not write another file or collection item, do not assign a new asset ID, and do not add another catalogue entry. Report clearly that the asset already exists and was skipped/not pushed. This applies even when processing a large batch after a general instruction to push all supplied resources.
   - Add and catalogue only artwork that is genuinely different and not already present. A different name, requested ID, size, format, or project association is not by itself a reason to add another copy of the same drawing.
   - If the source cannot be inspected or the match cannot be confidently verified, do not claim it is unique. Pause and report the uncertainty rather than creating a speculative duplicate.
2. **Choose the category.** Use an existing category folder where possible. Create a new category only when there is a real resource to put in it.
3. **Choose the storage method.** If the submission is one independent resource, save it as an individually named file using the UTC timestamp-first convention (preserving its genuine extension). If it is a coordinated collection/project set, save it in one descriptively named collection bundle using `.txt` for mixed-format text drawables, with each item declaring its own format. Use a project folder only when a genuinely project-specific bundle needs its own folder.
4. **Assign a permanent ID.** Check the catalogue and assign the next unused ID in that category.
5. **Save the original source.** Store the complete usable source, not just a screenshot or preview, whenever source is available.
6. **Add useful supporting files.** Add exports/previews only when they help retrieval or use. Keep them associated with the same asset ID when they are representations of the same asset.
7. **Verify the saved file.** Reopen it from the repository and check that it is complete and readable. For visual resources, inspect the actual saved source/render at the intended size when possible.
8. **Update CATALOG.md.** Add a complete entry with exact paths and internal locations.
9. **Update CHANGELOG.md.** Append a concise timestamped record of what was added and where.
10. **Review the changes together.** Check that every new file is catalogued, every catalogue path exists, every collection item has an individual entry, and the changelog points to the correct location.
11. **Commit/push.** Use a clear commit message describing the addition. Do not claim a visual or build verification that was not actually performed.

A resource is not considered properly added until its source file, catalogue entry, and changelog entry are all present.

## 9. Updating or correcting an existing resource

- Never overwrite an approved original merely because a new version looks better.
- For a small technical correction that preserves the same design and identity, retain the previous source in the repository under a clearly named revision/version file or use versioned subfolders, then update the catalogue to identify the current approved version and link to the earlier version.
- For a meaningful redesign or a visually different alternative, assign a new asset ID and cross-reference the related asset entries.
- Record the change in CHANGELOG.md.
- Refresh line numbers and internal references after every text-file edit.
- Do not delete the previous file or erase its catalogue record.

Use clear revision naming such as `reset-v1.svg` and `reset-v2.svg` only when multiple actual revisions need to coexist. The catalogue must explicitly identify which revision is currently recommended.

## 10. Retention and status policy

This repository is the archive/library itself. **There is no archive or disposal folder, and resources are not routinely archived out of their category folders.**

- Retain original resources and historical revisions in the repository.
- Do not delete a resource because it is old, unused, or superseded.
- Use status labels such as Approved, Experimental, Superseded, or Deprecated to explain its current standing.
- A deprecated or superseded resource remains in its normal repository location and remains in the catalogue.
- If a resource must no longer be used, mark it clearly and point to its replacement where one exists.
- Remove a file only if the repository owner explicitly requests removal or there is a clear legal/security reason requiring it; update the catalogue and changelog transparently if that happens.

## 11. Changelog rules

CHANGELOG.md is a short chronological record, not an asset index.

Each entry should contain:
- Date and time, preferably in UTC using ISO 8601 (for example `2026-12-15 19:30 UTC`).
- A short action statement.
- The resource name or asset ID.
- The repository path.

Example:

```text
2026-12-15 19:30 UTC
Added Reset icon (IC-0001).
Location: resources/icons/svg/reset.svg
```

Append new entries; do not rewrite or remove earlier entries. Do not copy the full catalogue metadata into the changelog.

## 12. Retrieving a resource for another project

When someone requests an asset:
1. Search CATALOG.md for the requested name or concept and related tags.
2. Confirm the asset ID and status. Prefer Approved assets unless the requester asks for another status.
3. Open the exact path listed in the catalogue.
4. If the asset is inside a collection, use its recorded markers and line range/element locator to extract only that item.
5. Retrieve any required companion files, such as a preview, licence note, or platform-specific variant.
6. Preserve the source geometry and content. Do not redraw or approximate an existing approved asset.
7. Tell the requester the asset ID, exact source path, format, and any relevant usage constraints.
8. If asked to copy it into another project, copy the original source and adapt only what the target platform requires. Keep the library original unchanged.

If a requested item cannot be found, say so. Do not substitute a visually similar resource without making that distinction clear.

## 13. Quality-control checklist

Before considering a resource addition complete, verify:

- [ ] The resource is saved in the correct category/project folder.
- [ ] The original editable source is retained where available.
- [ ] The filename is descriptive and follows the naming rules.
- [ ] The catalogue, tags, and referenced existing source files were checked for possible duplicates.
- [ ] Any possible match was verified by comparing the actual artwork/geometry (not merely names, tags, dimensions, or file formats); exact duplicates were skipped and reported, not copied or registered again.
- [ ] The resource has a unique permanent ID.
- [ ] Every independently retrievable item has its own catalogue entry.
- [ ] The catalogue contains exact paths and valid internal references.
- [ ] Collection markers and line ranges have been checked against the saved file.
- [ ] Relevant technical, source, licence, and usage details are recorded.
- [ ] CHANGELOG.md has a concise timestamped entry.
- [ ] Earlier resources and changelog entries have not been removed.
- [ ] The saved result has been checked to the extent claimed.

## 14. Maintenance principle

Prefer clarity, traceability, and preservation over clever automation or excessive folder complexity. The catalogue should always tell a person exactly what exists and where to find it. The README should always explain how to maintain that system. The changelog should always provide a concise history of additions and changes.


## Opening the Resource Library
Open the repository's root `index.html` (or the GitHub Pages site root). The page includes the catalogue browser, Palette, SVG Visual Editor, Code Editor, and Light/Dark theme switch. It reads `CATALOG.md` and loads resource files directly from this repository. There is no separate viewer folder.
