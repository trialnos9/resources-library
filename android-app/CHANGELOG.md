# Changelog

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
