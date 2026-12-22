# RL Browser — Project Plan

Current app release: **0.3.0** (versionCode **7**)

This file is the working phase plan. Update its status whenever a phase changes; do not silently skip or redefine planned work.

## Project structure

```text
android-app/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/library/
│       │   ├── CATALOG.md
│       │   └── resources/          # read-only bundled resource snapshot
│       ├── java/com/ultralegend/resourcelibrarybrowser/
│       │   └── MainActivity.kt
│       └── res/                    # launcher icon and Android resources
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── README.md
├── CHANGELOG.md
└── PROJECT_PLAN.md
```

The repository-root `CATALOG.md` is authoritative. The app's `assets/library/CATALOG.md` and `assets/library/resources/` are a read-only offline snapshot copied from the repository. The app must never modify the original library files.

## Phase 0 — Android project foundation

**Status: Complete**

- Native Kotlin Android application and launcher identity.
- Four main destinations: Browse, Categories, Editor, Settings.
- Edge-to-edge system-bar inset handling.
- Catalogue parser, search, category grouping, and resource details.
- Gradle JDK 17 compatibility and release APK naming convention.

## Phase 1 — Reliable offline resource browser

**Status: Implemented in 0.3.0; awaiting local device verification**

- Display the installed app version in the app bar and About section.
- Render per-ID SVG thumbnails from standalone files, SVG symbol collections, RESOURCE bundles, and ASSET-marked collections.
- Render Android VectorDrawable XML and bundled raster images.
- Use the same per-ID preview extraction for Browse and resource details.
- Provide Light, Dark, and Black themes with persisted selection.
- Keep preview tiles visually neutral so light and dark artwork remains visible.
- Preserve the source catalogue and resource files as read-only data.

**Acceptance checks**
- IC-0051 displays its actual PNG artwork.
- IC-0052–IC-0078 each display their own SVG drawing, not the first icon repeated.
- IC-0003–IC-0007 and other marked collections select the requested asset ID.
- IC-0011 onward in symbol collections show the correct individual symbol.
- Android VectorDrawable resources show their artwork.
- Light, Dark, and Black themes remain readable, including the preview tiles.
- Search, category navigation, details, and system-bar insets continue to work.

## Phase 2 — Safe public GitHub library synchronization

**Status: Not started**

- Read the public repository's current catalogue/revision metadata over HTTPS.
- Compare the remote library revision with the installed snapshot.
- Download only the files required for the new snapshot.
- Validate catalogue paths, file sizes, and content before activation.
- Stage downloads in app-private storage and switch snapshots only after all validation succeeds.
- Keep the previous working snapshot if download or validation fails.
- Show the installed library revision and last successful update time.
- Keep browsing fully offline between updates.

A public repository can be read without GitHub sign-in. Do not introduce authentication or request a personal access token for public read-only downloads. Authentication would only be considered if a later feature genuinely needs private-repository access or write permission.

## Phase 3 — SVG editor

**Status: Planned**

- Open a selected SVG resource in an editor workspace.
- Provide source editing and a live preview.
- Save edited work as a new resource by default; never overwrite a library original silently.
- Support explicit export and a clear save destination.
- Keep editing usable offline.

## Phase 4 — Release hardening

**Status: Planned**

- Verify large catalogue scrolling and preview performance.
- Handle missing, malformed, unsupported, and oversized resources without crashing.
- Add focused tests for catalogue parsing and per-ID resource extraction.
- Verify appearance, navigation, accessibility labels, and small-screen layout.
- Prepare signed release APKs with the agreed filename: `RL-Browser-v<versionName>.apk`.

## Versioning and maintenance rules

- Keep `versionName` and `versionCode` synchronized with every app release.
- Show `versionName` visibly in the app and record both values here and in the README.
- Append every release to the top of `CHANGELOG.md`; retain older entries.
- Update the README and this plan whenever implementation status or project structure changes.
- Patch version: fixes and small corrections; minor version: user-visible feature additions; major version: substantial compatibility or product changes.
- Do not mark a phase complete until its acceptance checks have been addressed.
