# RL Browser — Project Plan

Current release: **0.4.0** (versionCode **8**)

## Phase 0 — Android foundation
Complete: native Kotlin app, four destinations, launcher, system-bar insets, JDK 17, AGP 9.5.3 and Gradle 9.6.0.

## Phase 1 — Offline browser
Implemented; physical-device acceptance pending: catalogue parsing, search, categories, details, SVG/VectorDrawable/raster previews, Light/Dark/Black themes and bundled fallback.

## Phase 2 — Public GitHub synchronization
Pending implementation: public revision/catalogue fetch, HTTPS resource downloads, validation, staging, atomic activation and rollback. Public read requires no token.

## Phase 3 — SVG editor
Pending implementation: source editing, preview, save-copy and export. Original library assets must remain read-only.

## Phase 4 — Release hardening
Pending implementation and device verification: download limits, malformed-resource handling, performance, accessibility and release checks.

## Physical device acceptance
- [ ] Verify visible version and offline browsing.
- [ ] Test all themes and representative resource formats.
- [ ] Test public update and no-change check.
- [ ] Verify offline fallback and failed-update rollback.
- [ ] Test SVG editing, save-copy and export.
- [ ] Verify original resources are unchanged.

Use JDK 17, AGP 9.5.3, Gradle 9.6.0. Release APK only: `RL-Browser-v<versionName>.apk`.
