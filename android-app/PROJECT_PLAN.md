# RL Browser — Project Plan

Current app release: **0.4.5** (versionCode **13**)

## Project structure
```
android-app/
├── app/src/main/
│   ├── AndroidManifest.xml
│   ├── assets/library/             # bundled offline bootstrap snapshot
│   ├── java/com/ultralegend/resourcelibrarybrowser/MainActivity.kt
│   └── res/                        # launcher and Android resources
├── app/build.gradle.kts
├── gradle/wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── README.md
├── CHANGELOG.md
└── PROJECT_PLAN.md
```

The repository-root `CATALOG.md` is authoritative. The APK assets are a read-only bootstrap. A successful update is stored in app-private storage; the app never writes to the GitHub repository.

## Phase 0 — Android foundation
**Status: Complete**
- Native Kotlin application, launcher, four destinations, system-bar inset handling.
- JDK 17, AGP 9.5.3, Gradle 9.6.0, version identity and APK naming convention.

## Phase 1 — Offline browser and rendering
**Status: Implemented; physical-device acceptance pending**
- Catalogue parsing, search, categories, details and visible version.
- Per-ID standalone SVG, RESOURCE, symbol, ASSET, VectorDrawable and raster previews.
- Light, Dark and Black themes with persisted selection.
- Bundled offline snapshot remains available before the first successful update.

## Phase 2 — Public GitHub synchronization
**Status: Implemented; physical-device/network acceptance pending**
- Reads public repository revision and authoritative catalogue over HTTPS; no authentication or token.
- Downloads unique referenced resource paths with per-file and total size limits.
- Rejects paths outside resources/ and traversal attempts.
- Stages and validates files before activation; preserves the previous snapshot if activation fails.
- Reloads app-private snapshot on startup and shows revision/update time in Settings.
- Offline browsing remains available between updates.

## Phase 3 — SVG editor
**Status: Implemented; physical-device acceptance pending**
- Opens SVG catalogue resources from their detail view or creates a new SVG.
- Source editing and on-demand live preview.
- Saves separate app-private copies, lists/reopens saved copies, and confirms replacement of an existing edited copy.
- Exports through Android's document picker.
- Never overwrites bundled or downloaded library originals.

## Maintenance fix 0.4.5
- All previews use a 512 × 512 transparent square render canvas.
- Raster images, SVG pictures and Android VectorDrawable assets are centred and uniformly scaled to fit a consistent safe margin.
- Small artwork is enlarged for legibility; large artwork is fully contained. Native source files and geometry are never changed by preview rendering.
- Physical-device rebuild and preview acceptance pending.

## Maintenance fix 0.4.4
- Vector bundle extraction is keyed to the selected IC ID; the loader no longer returns the first bundle item for every entry.
- Vector XML is parsed namespace-aware through `Drawable.createFromXml()` and failures are logged with the resource ID.
- Catalogue parser recognizes the current v2 path in `Repository paths` entries, including IC-0036.
- Sync download paths are normalized to remove Markdown code delimiters before path validation and download.
- Physical-device rebuild and preview retest pending.

## Maintenance fix 0.4.3
- Uses `VectorDrawable.createFromXml()` for Android VectorDrawable previews in Browse and details.
- Filters the `BG-0001 — Resource name` catalogue template because its placeholder PNG path is not a committed asset.
- Physical-device rebuild and preview retest pending.

## Maintenance fix 0.4.2
- Corrected Kotlin character escaping in `safePath()`.
- Physical-device rebuild remains pending.

## Maintenance fix 0.4.1
- Restored the missing catalogue-loading and safe-path helpers.
- Removed the duplicate toast method declaration.
- Physical-device rebuild and feature retest remain pending.

## Phase 4 — Release hardening
**Status: Implementation pass complete; physical-device verification pending**
- Download bounds, safe paths, staged activation and rollback.
- Offline fallback and preview error isolation.
- Scrollable UI, themes, navigation and system-bar insets retained.
- Physical device is the final acceptance gate.

## Physical-device acceptance checklist
- [ ] Build/install 0.4.5 and verify the version label.
- [ ] Test offline browse/search and representative SVG, VectorDrawable and raster resources.
- [ ] Test individual IDs in RESOURCE, ASSET and symbol collections.
- [ ] Check Light, Dark and Black themes.
- [ ] Run Update Library over a network; verify revision and update time.
- [ ] Repeat update without repository changes; verify up-to-date response.
- [ ] Disable network and verify offline browsing.
- [ ] Edit an SVG, preview, save a copy, reopen it and export it.
- [ ] Verify original resources remain unchanged.
- [ ] Test failed/interrupted update and verify previous snapshot remains available.

## Maintenance
- Keep versionName/versionCode synchronized and visible.
- Append new release notes at the top; retain older entries.
- Maintain README and this plan with every implementation change.
- Use JDK 17, AGP 9.5.3 and Gradle 9.6.0.
- Release APK only: `RL-Browser-v<versionName>.apk`; no AAB.
