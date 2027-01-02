# Changelog

A concise, append-only record of additions and changes to this repository. Each entry records the date/time, what changed, and the repository location. Detailed asset metadata belongs in [CATALOG.md](CATALOG.md), not here.

All timestamps use UTC.

## Entries

2027-01-02 UTC
Added six original Lucide SVG glyphs as independent standalone resources IC-0128–IC-0133. Each has its own file under `resources/icons/svg/` and its own permanent catalogue ID. These are separate from, and do not revise or replace, the coloured Note App Name Concepts tiles IC-0122–IC-0127.
Locations: `resources/icons/svg/lucide-*.svg`; `CATALOG.md`; `resources/projects/note-app-name-concepts/README.md`.


2027-01-02 UTC
Added screenshot-matched, standalone SVG icon tiles IC-0122–IC-0127 for NoteForge, NoteNest, NoteVault, NoteCraft, NoteSphere and MemoBase. Each includes the coloured rounded-square background and white outline glyph. Updated the project README and catalogue. Earlier generic icon drafts IC-0118–IC-0121 remain historical; use the new six standalone files for the screenshot designs.
Locations: `resources/projects/note-app-name-concepts/icons/`; `resources/projects/note-app-name-concepts/README.md`; `CATALOG.md`.

2027-01-01 UTC
Added the Ultra Legend Logo (UL monogram) as IC-0117.
Location: `resources/icons/android-vector/20270101T202350Z (ul-monogram).xml`; `CATALOG.md`.

2027-01-01 20:39:31 UTC
Test entry: checking that a small changelog edit can be pushed.

2027-01-01
Registered the existing Fast Notepad project Trash, Empty Trash, and 90° clockwise rotated Empty Trash vectors as IC-0114–IC-0116 in the authoritative catalogue. Confirmed IC-0023 (Undo) is already catalogued and is reused for restore actions; no duplicate Undo artwork was added.
Location: `resources/projects/fast-notepad/icons/fast-notepad-icons.txt`; `resources/projects/fast-notepad/README.md`; `CATALOG.md`.

2026-12-29 UTC
Revised Click Counter mechanical icon IC-0111 to v4: selected Pocket Clicker with rounded seven-segment numerals reading 159 and an amber increment button. Preserved all earlier revisions and updated the authoritative catalogue and project notes.
Location: `resources/projects/click-counter/icons/pocket-clicker-159.xml`; `resources/projects/click-counter/README.md`; `CATALOG.md`.


2026-12-29 UTC
Restored the original approved Click Counter icon designs from the reference screenshot as revision v3 for IC-0111–IC-0113. Preserved v1 and v2 source bundles; updated catalogue revision locators and project notes.
Locations: `resources/projects/click-counter/icons/click-counter-icons-v3.txt`; `resources/projects/click-counter/README.md`; `CATALOG.md`.


2026-12-29 UTC
Revised Click Counter launcher icon artwork (IC-0111–IC-0113) to correct missing numerals, improve alignment and use smoother rounded vector geometry. Preserved original v1 bundle and added v2 source bundle; updated catalogue revision locators and RL Browser will load the revised source on library refresh.
Locations: `resources/projects/click-counter/icons/click-counter-icons-v2.txt`; `CATALOG.md`; `resources/projects/click-counter/README.md`.


2026-12-29 UTC
Added three distinct Click Counter launcher icon designs (IC-0111–IC-0113): Mechanical Odometer, Digital Counter, and Tally Marks. Preserved each native Android Vector Drawable source in a project-specific resource bundle; Mechanical Odometer is selected for the Click Counter app launcher.
Locations: `resources/projects/click-counter/icons/click-counter-icons.txt`; `resources/projects/click-counter/README.md`; `CATALOG.md`.


2026-12-28 UTC
Created the Click Counter project resource guide and established its explicit-command-only contribution workflow. No artwork was added or registered in this documentation-only setup.
Location: `resources/projects/click-counter/README.md`.


2026-12-23 10:45 UTC
Standardised repository guidance and metadata; kept CATALOG.md as one sorted, authoritative file. Relocated project-owned icon bundles without changing their artwork or permanent IDs:
- resources/icons/collections/bmi-calculator.svg → resources/projects/bmi-calculator/icons/bmi-calculator.svg
- resources/icons/collections/things-to-buy-icons.svg → resources/projects/things-to-buy/icons/things-to-buy-icons.svg
- resources/icons/collections/resource-library-browser-app-icons.txt → resources/projects/rl-browser/icons/resource-library-browser-app-icons.txt
Added project READMEs, font/development resource guidance, permanent revision rules, and a read-only Python validator with a PowerShell launcher. Standardised 512 × 512 centred, aspect-ratio-preserving preview canvases in the browser viewer and RL Browser. Moved the existing required notice file out of resources/ into root THIRD_PARTY_NOTICES/ rather than deleting it. Preserved original artwork, all permanent IDs, the temporary Bangla font experiment folder and historical changelog entries.
Locations: README.md, CATALOG.md, tools/, resources/, index.html, android-app/.


2026-12-22 UTC
Added eight reusable Lucide v0.456.0 SVG icons selected for the Resource Library Browser App proposal (IC-0079–IC-0086). Reused existing library assets for Folder, Settings, Search, Copy, and Pencil rather than duplicating them. Preserved native SVG source and recorded per-icon bundle locations and attribution.
Location: `resources/icons/collections/resource-library-browser-app-icons.txt`; catalogue: `CATALOG.md`.


2026-12-22 UTC
Added the original Personal IOU Manager launcher artwork and 27 interface vector icons for the IOU Droid port. Stored the launcher image as PNG and the vector drawings in one mixed-format collection, with individual catalogue entries.
Locations:
- `resources/projects/iou-droid/icons/20261222T120000Z (personal-iou-manager-launcher).png`
- `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- `resources/projects/iou-droid/README.md`
- `CATALOG.md`

2026-12-22 10:57 UTC
Added 13 reusable Lucide v0.456.0 navigation and utility icons (IC-0038–IC-0050) to the KeyStore Generator project icon bundle. Preserved the native SVG sources and recorded their individual catalogue entries and licence attribution.
Locations:
- `resources/projects/key-store-generator/icons/navigation-icons.txt`
- `resources/projects/key-store-generator/README.md`
- `CATALOG.md`

2026-12-21 01:05 UTC
Refined Automatic Naming (IC-0036), shifting its small plus mark 3 viewport units left for better alignment. Preserved v1 unchanged and added v2 as the current standalone Android Vector Drawable.
Locations:
- `resources/icons/android-vector/20261221T010500Z (automatic-naming-v2).xml`
- `resources/projects/key-store-generator/README.md`
- `CATALOG.md`


2026-12-21
Added three KeyStore Generator naming-control icons (IC-0035–IC-0037): Prefix Insertion, Automatic Naming, and Add to Name. Automatic Naming is shared by the Auto file name and Auto alias controls; Add to Name is shared by File suffix and Alias suffix. Updated the existing KeyStore Generator project resource notes and root catalogue.
Locations:
- `resources/projects/key-store-generator/icons/keystore-generator-icons.txt`
- `resources/projects/key-store-generator/README.md`
- `CATALOG.md`

2026-12-15 19:16 UTC
Initialised the resource library documentation and icon directory structure.
Locations:
- `README.md`
- `CATALOG.md`
- `CHANGELOG.md`
- `resources/icons/README.md`
- `resources/icons/svg/`
- `resources/icons/android-vector/`
- `resources/icons/png/`
- `resources/icons/collections/`

2026-12-15 19:16 UTC
Corrected repository-root documentation links in the icon guide.
Location: `resources/icons/README.md`

2026-12-15 19:17 UTC
Added Reset (Neon) icon (IC-0001).
Location: `resources/icons/svg/reset-neon.svg`

2026-12-15 19:21 UTC
Added Reset (Neon Outline) icon (IC-0002), retaining the open line-based arrow design.
Locations:
- `resources/icons/svg/reset-outline-neon.svg`
- `CATALOG.md`

2026-12-15 19:25 UTC
Added a browser-based visual catalogue viewer that reads CATALOG.md and previews resources from their recorded paths.
Locations:
- `index.html`
- `viewer/index.html`
- `viewer/viewer.css`
- `viewer/viewer.js`
- `viewer/README.md`
- Updated root `README.md` with viewer instructions.

2026-12-15 19:35 UTC
Added a standalone, self-contained HTML viewer that loads the catalogue and resource files directly from the public repository.
Location: resource-library.html


2026-12-15 19:45 UTC
Improved the standalone personal HTML viewer: increased text and control sizes, added light/dark theme switching, added an SVG recolour palette, simplified visible metadata, and updated repository links after the repository rename.
Location: `resource-library.html`


2026-12-15 19:46 UTC
Fixed catalogue parsing so example entries inside fenced documentation templates are ignored; the viewer now lists only registered resources and no longer creates duplicate selections from template examples.
Location: `resource-library.html`

2026-12-15 20:28 UTC
Added a local live SVG code editor beside the resource preview, with Palette / Code Editor switching, reset-to-original, copy, and experimental SVG download. Moved the resource count into a rounded status capsule beside the library identity. Editor changes remain in the browser and do not modify library assets.
Location: `resource-library.html`

2026-12-15 20:39 UTC
Adjusted the first path in Reset (Neon Outline) (IC-0002), changing its initial x-coordinate from 43 to 44 as requested.
Location: `resources/icons/svg/reset-outline-neon.svg`

2026-12-15 20:42 UTC
Expanded the standalone viewer with a general visual SVG editor: selectable vector elements, geometry and transform controls, fill/stroke/opacity adjustments, direct code editing, undo/redo, reset, copy, and experimental download. All edits remain local to the browser and do not alter original library assets.
Location: `resource-library.html`

2026-12-15 20:44 UTC
Extended the visual SVG editor with individual path-command controls for coordinates, Bézier control points, arc radii, angles, arc flags, and endpoints. Retained the full path-data field for unsupported or advanced cases.
Location: `resource-library.html`

2026-12-15 20:48 UTC
Fixed a visual-editor startup error caused by event handlers being attached before dynamically created editor controls existed. Moved those handlers to the persistent detail container so catalogue loading can proceed. Corrected numeric token parsing for SVG path geometry controls.
Location: `resource-library.html`


2026-12-15 20:56 UTC
Improved standalone viewer catalogue startup reliability: added a 12-second request timeout, a secondary jsDelivr catalogue source, cache bypass for the primary GitHub Raw request, and clearer connection diagnostics if both sources fail.
Location: `resource-library.html`


2026-12-15 21:14 UTC
Reworked the standalone SVG visual editor into a more compact workbench: widened the content area, arranged transform and appearance controls in columns, compacted geometry and path-command fields, made element selectors horizontal and more descriptive, and tucked raw path data into a collapsed advanced section. Added responsive layouts for narrower screens.
Location: `resource-library.html`


2026-12-15 21:28 UTC
Made the complete updated SVG source-copy action prominent beside the visual editor's Undo/Redo/Reset controls. Clarified that the copied XML includes both edited path geometry and separate transform attributes for position, size, and rotation, so the user can share the complete edited SVG for follow-up changes.
Location: `resource-library.html`


2026-12-15 21:36 UTC
Corrected the visual-editor layout after review: in Visual Editor mode the preview/editor split now gives substantially more width to the editor instead of leaving it squeezed into the narrower default preview column. Capped the editor panel height at 540px with internal scrolling and kept the header responsive. Restored a single-column layout on narrower screens.
Location: `resource-library.html`


2026-12-15 21:16 UTC
Added the BMI Calculator icon collection (IC-0003–IC-0007), including the app identity, Metric, Imperial, Hybrid, and Information symbols.
Location: `resources/icons/collections/bmi-calculator.svg`

2026-12-15 21:16 UTC
Added the BMI Calculator Android launcher Vector Drawable (IC-0008).
Location: `resources/icons/android-vector/bmi-calculator-launcher.xml`

2026-12-16 01:04 UTC
Added Password Generator App Mark (IC-0009) and Refresh (Outline) (IC-0010), copied unchanged from the Password Generator Android project.
Locations:
- `resources/icons/android-vector/password-generator-app-mark.xml`
- `resources/icons/android-vector/refresh-cw.xml`
- `CATALOG.md`

2026-12-16 09:35 UTC
Added 20 Lucide v0.456.0 SVG icons selected for the Things to Buy interface concepts (IC-0011–IC-0030), with source attribution and ISC licence notice.
Locations:
- `resources/icons/svg/` (20 standalone SVG files)
- `resources/icons/LUCIDE-LICENSE.txt`
- `CATALOG.md`

2026-12-16 10:15 UTC
Timestamp clarification for the Things to Buy icon submission above: the GitHub commit records completion at 10:15 UTC. The earlier 09:35 UTC entry records the session start time, not the final push time.

2026-12-16 10:22 UTC
Consolidated the Things to Buy icon set (IC-0011–IC-0030) into one marked SVG collection; updated catalogue paths, symbol identifiers, and line references; removed the former standalone copies.
Location: `resources/icons/collections/things-to-buy-icons.svg`


2026-12-16 11:42 UTC
Fixed the SVG visual editor's path geometry layout: path command cards now occupy the full geometry area in a two-column grid instead of being constrained inside one cell of a nested three-column grid. Simplified artwork element selectors to Path 1, Path 2, etc., and corrected an invalid responsive CSS selector.
Location: `resource-library.html`


2026-12-16 11:44 UTC
Follow-up correction: removed a second, nested path-command grid wrapper that was still constraining the command cards to one narrow grid cell. The path command grid now has a single layout container.
Location: `resource-library.html`

2026-12-16 12:18 UTC
Added Things to Buy Launcher Cart (IC-0031), preserving its Android Vector Drawable XML source as a clearly tagged text section inside the existing Things to Buy icon collection file.
Location: `resources/icons/collections/things-to-buy-icons.svg`; catalogue entry in `CATALOG.md`.

2026-12-16 12:20 UTC
Verified the archived IC-0031 Android Vector Drawable source against the committed Things to Buy app drawable and corrected the archived text to match the app source exactly.
Location: `resources/icons/collections/things-to-buy-icons.svg`.

2026-12-16 12:45 UTC
Standardized resource naming and mixed-format collection storage: standalone resources use UTC timestamp-first filenames with a parenthesized descriptor and their genuine extension; mixed-format text drawable collections use descriptively named .txt bundles with per-item ID, name, FORMAT declaration, and content boundaries. Updated operating instructions and catalogue collection template. Existing collection files and all resource assets were left unchanged.
Locations:
- `README.md`
- `CATALOG.md`
- `CHANGELOG.md`

2026-12-16 12:52 UTC
Updated the standalone viewer to recognize the neutral RESOURCE-BUNDLE text format, retrieve an individual item by permanent ID, read its declared FORMAT, and preview SVG or Android Vector Drawable content without modifying the source bundle. Existing legacy collections remain supported.
Location: `resource-library.html`


2026-12-16 13:10 UTC
Expanded the resource storage and catalogue rules to support raster image collections. Individual items can now point to a shared PNG/JPG/WebP/GIF source image with exact source-pixel crop coordinates; the standalone viewer crops the selected region locally for preview without changing the original image.
Locations:
- `README.md`
- `CATALOG.md`
- `resource-library.html`


2026-12-16 13:14 UTC
Corrected viewer parsing for raster crop coordinates and ensured neutral .txt drawable bundles are fetched and previewed through the bundle parser.
Location: `resource-library.html`


2026-12-16 12:31 UTC
Standardised the existing standalone icon filenames using their recorded original creation/push timestamps. Extracted IC-0031 from the Things to Buy SVG archive into its own native Android Vector Drawable XML file, leaving the collection as an SVG-only collection. Updated catalogue paths and descriptions; artwork geometry and existing asset IDs were preserved.
Old-to-new paths:
- `resources/icons/svg/reset-neon.svg` → `resources/icons/svg/20261215T191700Z (reset-neon).svg`
- `resources/icons/svg/reset-outline-neon.svg` → `resources/icons/svg/20261215T192100Z (reset-outline-neon).svg`
- `resources/icons/android-vector/bmi-calculator-launcher.xml` → `resources/icons/android-vector/20261215T211600Z (bmi-calculator-launcher).xml`
- `resources/icons/android-vector/password-generator-app-mark.xml` → `resources/icons/android-vector/20261216T010400Z-01 (password-generator-app-mark).xml`
- `resources/icons/android-vector/refresh-cw.xml` → `resources/icons/android-vector/20261216T010400Z-02 (refresh-cw).xml`
- IC-0031 extracted from `resources/icons/collections/things-to-buy-icons.svg` → `resources/icons/android-vector/20261216T121800Z (things-to-buy-launcher-cart).xml`
Updated locations: `README.md`, `resources/icons/README.md`, `CATALOG.md`, and the listed resource files.


2026-12-16 12:33 UTC
Timestamp precision correction for the icon filename standardisation: filenames now use the exact original Git commit timestamps of the source assets, rather than minute-rounded changelog times. This also resolves the same-second collision for the two Password Generator drawables with -01 and -02 suffixes.
Corrected paths:
- `resources/icons/svg/20261215T191733Z (reset-neon).svg`
- `resources/icons/svg/20261215T204008Z (reset-outline-neon).svg`
- `resources/icons/android-vector/20261215T212808Z (bmi-calculator-launcher).xml`
- `resources/icons/android-vector/20261216T010512Z-01 (password-generator-app-mark).xml`
- `resources/icons/android-vector/20261216T010512Z-02 (refresh-cw).xml`
- `resources/icons/android-vector/20261216T121023Z (things-to-buy-launcher-cart).xml`
Updated: `CATALOG.md` and the corresponding resource paths.


2026-12-16 15:01:36 UTC
Added the KeyStore Generator project icon bundle with the initial A-shaped lock and final mirrored-key revision (IC-0032–IC-0033). The initial concept is retained as superseded; the mirrored-key design is marked approved.
Location: resources/projects/key-store-generator/icons/keystore-generator-icons.txt; project notes: resources/projects/key-store-generator/README.md; catalogue: CATALOG.md.

2026-12-20
Added Gold & Silver Converter Launcher Icon (IC-0034), with a project-specific resource README.
Locations:
- `resources/projects/gold-n-silver-weight-n-price-converter/README.md`
- `resources/projects/gold-n-silver-weight-n-price-converter/icons/gold-silver-converter.xml`
- `CATALOG.md`

2026-12-21
Fixed the resource viewer to render individual icons from legacy SVG collections, Android Vector Drawable XML previews, and per-resource drawable bundles. Added preview caching and documented supported formats.
Locations:
- `viewer/viewer.js`
- `README.md`

2026-12-22
Corrected the visual viewer's catalogue parsing and resource previews. It now excludes template examples, reads the live catalogue from the public repository (with an embedded fallback in the standalone HTML), resolves multi-path entries to their current revision, preserves inherited SVG collection styling, handles Android Vector Drawable alpha, and displays larger, clearer resource IDs and names.
Locations:
- `viewer/index.html`
- `viewer/viewer.js`
- `viewer/viewer.css`
- `README.md`
- `CATALOG.md`


## 2026-12-22 — Restore the root Resource Library page
- Restored the editor-enabled Resource Library as the root `index.html` instead of redirecting into a separate viewer folder.
- Preserved Palette, Visual Editor, Code Editor, catalogue browsing, and Light/Dark theme controls.
- Set Light as the initial theme and gave the artwork preview a neutral checkerboard background so dark icons remain visible in either theme.
- Updated catalogue parsing to exclude entry templates and select the current revision when an entry lists multiple repository paths.
- Removed the redundant `viewer/` directory and the duplicate `resource-library.html` page.


## 2026-12-22 — Make the root catalogue load resilient
- Added a complete embedded `CATALOG.md` fallback to the root `index.html`.
- The page still attempts to load the live catalogue first, then displays the saved catalogue if both live sources fail.
- Added a visible saved-catalogue indicator when fallback mode is active.

2026-12-22 UTC
Corrected the Resource Library Browser App icon duplicate check: IC-0018 Search, IC-0020 Copy, IC-0043 Settings, and IC-0045 Folder have identical Lucide v0.456.0 drawing geometry and are reused. IC-0068 Pencil is a different filled Material Design drawing, not a duplicate; added the distinct Lucide outline pencil as IC-0087. The earlier entry's mention of reusing Pencil refers only to the initial mistaken selection; use IC-0087 for the proposal.
Location: `resources/icons/collections/resource-library-browser-app-icons.txt`; `CATALOG.md`.
2026-12-22 UTC
Added the initial native Resource Library Browser Android Studio project under `android-app/`. The 0.1.0 foundation includes the Gradle project setup, bundled catalogue snapshot, catalogue parser, searchable resource list, category grouping, and resource details. GitHub authentication/library synchronization and the SVG editor remain planned work.
Location: `android-app/`.

2026-12-23 00:12 UTC
Added 23 interface icons for IOU Droid (IC-0088 to IC-0110), completing the 50 icons the app uses. Compared path geometry with the existing vector sources; no duplicates found.
Location: `resources/projects/iou-droid/icons/iou-droid-icons.txt`; `CATALOG.md`; `resources/projects/iou-droid/README.md`.


2027-01-02 UTC
Promoted the NoteForge notebook icon to the dedicated NoteForge project. Revised IC-0122 to v2 by adding a compact N monogram to the notebook cover, moved its canonical SVG to `resources/projects/noteforge/icons/noteforge.svg`, and updated project guidance and catalogue associations. The original v1 remains available in Git history. Added the NoteForge project resource README.
Locations: `resources/projects/noteforge/README.md`, `resources/projects/noteforge/icons/noteforge.svg`, `resources/projects/note-app-name-concepts/README.md`, `CATALOG.md`.
