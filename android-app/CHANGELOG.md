## 0.4.10 — Navigation and launcher icon refinement
- Deactivated the Categories navigation destination but retained its implementation with comments documenting its intended category-grouping/filtering purpose and why it is inactive until catalogue metadata provides meaningful groups.
- Increased Browse and Settings navigation label size and added a thin vertical divider between them.
- Scaled the launcher foreground mark inward to avoid clipping from adaptive launcher masks and the in-app header image.
- Updated version to 0.4.10 (versionCode 18).

# Changelog

## 0.4.9 — One-tap drawable code copying
- Replaced the separate SVG code viewer with a direct COPY CODE action in the preview dialog's left/neutral button position; CLOSE remains on the right.
- Added the same direct copy action to Android VectorDrawable XML preview dialogs.
- Extended extraction to other text-based XML drawable roots, returning only the selected root element from its opening tag through its matching closing tag and excluding collection wrappers and neighbouring resources.
- Copying now places the extracted source directly on the clipboard without opening another screen.
- Updated version to 0.4.9 (versionCode 17).

## 0.4.8 — Simpler resource inspection and responsive search
- Removed the in-app SVG editor and its save/export workflow; RL Browser remains a read-only resource browser.
- Replaced the SVG edit action with a dedicated View Code popup and Copy Code action.
- Added Light, Charcoal, Black and Green background controls directly below resource previews; these affect only the preview canvas.
- Cached Browse thumbnails and precomputed searchable catalogue text; added a short input debounce so typing and backspace do not repeatedly decode every preview.
- Included the on-screen keyboard in the window inset layout and enabled resize behavior so Browse results remain reachable while searching.
- Updated version to 0.4.8 (versionCode 16).

## 0.4.7 — Direct VectorDrawable XML rendering
- Replaced framework/AndroidX drawable inflation of arbitrary text XML, which fails with `XmlPullAttributes` / `XmlBlock.Parser` ClassCastException on this loading path.
- Added direct XML parsing and native Canvas rendering for vector viewport, paths, fills, strokes, groups, group transforms and clip paths.
- Kept multi-resource collection extraction and the dedicated source/error inspector.
- Removed the now-unneeded VectorDrawableCompat dependency.
- Updated version to 0.4.7 (versionCode 15).


## 0.4.6 — Dedicated VectorDrawable XML viewer
- Added a dedicated Android VectorDrawable XML inspector for standalone files and multi-resource collection files.
- Extracts only the selected `RESOURCE: IC-####` block; collection files remain unchanged and do not need to be split.
- Shows extracted XML in a selectable, monospaced, scrollable viewer; if extraction fails, shows the original collection/file source instead.
- Parses the `<vector>` root explicitly and uses AndroidX VectorDrawableCompat with a platform drawable fallback.
- Displays the actual parsing/rendering error in the viewer instead of hiding it behind the generic preview-unavailable message.
- Preserves the existing centred 512 × 512 preview canvas and leaves source artwork untouched.
- Updated version to 0.4.6 (versionCode 14).


## 0.4.5 — Standard square preview canvas
- Renders raster, SVG and Android VectorDrawable previews on a 512 × 512 transparent square canvas.
- Uniformly scales and centres complete artwork within a consistent safe margin; preserves source aspect ratio and prevents clipping or distortion.
- Enlarges small artwork for visibility and fits large artwork completely inside the preview area.
- Uses the same preview-canvas rendering for Browse thumbnails, Details and the SVG editor preview.
- Preview rendering does not rewrite, resize or compress library source files.
- Updated version to 0.4.5 (versionCode 13).

## 0.4.4 — Correct vector resource extraction and sync paths
- Extracts Android VectorDrawable XML from the matching `RESOURCE: IC-####` bundle section instead of always selecting the first vector in a bundle.
- Parses standalone and bundled VectorDrawable XML through the platform Drawable XML loader with namespace processing enabled; logs the exact resource ID and parser failure for diagnosis.
- Reads the current v2 path for catalogue entries that use `Repository paths` (IC-0036).
- Normalizes catalogue paths before building the library download list, fixing paths wrapped in Markdown code ticks and allowing newly registered resources to sync.
- Updated version to 0.4.4 (versionCode 12).

## 0.4.3 — VectorDrawable and catalogue-template preview fixes
- Render standalone Android VectorDrawable XML with the platform VectorDrawable parser so thumbnails and detail previews use the same reliable rendering path.
- Ignore the catalogue's `BG-0001 — Resource name` example template; it is not a real asset and points to a non-existent placeholder PNG.
- Updated version to 0.4.3 (versionCode 11).

## 0.4.2 — Kotlin escape fix
- Replaced the invalid escaped backslash character literal and unnecessary escaped backtick with valid Kotlin literals.
- Updated version to 0.4.2 (versionCode 10).

## 0.4.1 — Kotlin compile fixes
- Added `reloadCatalogue()` to load the installed catalogue after an update or the bundled catalogue on first launch.
- Added a shared safe-path validator for resource reads and raster previews.
- Removed the duplicate `toast(String)` method declaration that caused overload conflicts and cascading type-inference errors.
- Updated version to 0.4.1 (versionCode 9).

## 0.4.0 — Public library sync and SVG editor
- Added public GitHub commit revision checking and HTTPS download of the authoritative root catalogue and registered resource files without requiring sign-in or a personal access token.
- Added bounded per-file and total download sizes, resource-path filtering, staged downloads, catalogue validation, and previous-snapshot preservation on activation failure.
- Loads the installed app-private catalogue after restart and reads updated resources from the installed snapshot while retaining the bundled offline bootstrap.
- Added installed revision and last successful update information to Settings.
- Implemented SVG source editing, preview rendering, separate app-private save copies, reopening saved copies, overwrite confirmation, and document-picker export.
- Added INTERNET permission and disabled cleartext traffic.
- Updated version to 0.4.0 (versionCode 8).

## 0.3.0 — Resource previews, version identity, and themes
- Added a visible version label to the app bar and About section; versionCode is now 7.
- Corrected SVG extraction to select the matching RESOURCE or ASSET ID instead of the first item in a collection.
- Added SVG rendering for standalone files, SVG symbol collections, RESOURCE text bundles, and ASSET-marked grouped collections.
- Added SVG and Android VectorDrawable thumbnails to Browse alongside bundled raster previews.
- Added Light, Dark, and Black appearance settings with persisted selection.
- Added neutral preview-tile backgrounds to preserve visibility of light and dark artwork in every theme.
- Kept the catalogue snapshot local and read-only; live GitHub synchronization remains a later phase.


## 0.1.0 — Foundation
- Created the native Kotlin Android project in `android-app/`.
- Added the catalogue parser, bundled catalogue snapshot, searchable resource list, category grouping, and resource details.
- Added the four-destination navigation shell; SVG Editor and Settings are placeholders.
- Added the Update Library entry point; GitHub authentication and transactional download are pending.
- Named the application RL Browser and added native vector/adaptive launcher icon resources.

## 0.1.1 — System bar insets
- Updated the app window to handle system bar insets with edge-to-edge layout support.
- Kept the content clear of the status bar and bottom navigation area on supported Android versions.
- Set dark system-bar icon styling to match the current dark interface.

## 0.1.2 — App bar identity
- Added the RL Browser vector icon to the left side of the top app bar.
- Updated the visible app title from Resource Library to RL Browser.

## 0.2.0 — Offline source bundle and previews
- Bundled the registered text-based SVG and Android vector source files referenced by the catalogue.
- Added resource detail previews for standalone SVG and Android VectorDrawable XML files.
- Displayed the catalogue's internal location in resource details.
- Kept source resources read-only; collection-item extraction and raster previews remain pending.

## 0.2.1 — SVG collection previews
- Added extraction and preview support for individual SVG symbol and grouped-vector assets stored inside collection files.
- Used catalogue asset IDs to select the matching collection item without modifying the source collection.

## 0.2.2 — Raster previews and Browse thumbnails
- Added offline PNG decoding for registered raster resources.
- Added raster artwork thumbnails to Browse and larger raster previews to resource details.
- Bundled the currently registered IOU Droid PNG resource into the app's local read-only snapshot.
- Other raster resources will appear as thumbnails when their files are registered and included in a future snapshot.
