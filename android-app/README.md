## 0.4.10 navigation and icon spacing
- Deactivated the Categories navigation destination while retaining its implementation and comments for future use; the current catalogue has only one broad category.
- Enlarged the Browse and Settings navigation labels and added a thin vertical separator.
- Scaled the launcher mark inward to keep it clear of adaptive-icon masks and prevent right-edge clipping in the app header.
- Version: 0.4.10 (versionCode 18).

## 0.4.9 direct drawable code copying
- Preview dialogs provide a left-side COPY CODE action and a right-side CLOSE action.
- Supports SVG source, Android VectorDrawable XML and other text-based XML drawable root elements.
- Copies only the selected drawable element, excluding collection wrappers and adjacent resources.

## 0.4.8 resource inspection and search
- Removed the SVG editor; the app is a read-only resource browser.
- SVG and XML drawable source can be copied directly from the resource preview popup.
- Preview popups provide Light, Charcoal, Black and Green canvas backgrounds.
- Search uses cached previews and precomputed catalogue text to keep typing responsive.
- Browse layout accounts for the on-screen keyboard.

## 0.4.7 direct VectorDrawable XML renderer
- VectorDrawable XML is now parsed from text and drawn directly with Android Canvas; no compiled-resource drawable inflater is used.
- Supports vector viewports, path data, fill/stroke styling, groups/transforms and clip paths.
- Supports standalone XML files and selected resources inside multi-entry collection files.
- The XML inspector continues to show source and the actual error when a feature is unsupported.

## 0.4.6 VectorDrawable XML inspector
- Added a dedicated XML source viewer and rendered preview for Android VectorDrawable resources.
- Supports multiple `RESOURCE` blocks in one collection file; separate XML files are not required.
- Shows selectable source XML and a specific parser/rendering error; if extraction fails, shows the original collection/file source.
- Uses AndroidX VectorDrawableCompat first, with the Android platform drawable parser as fallback.

# RL Browser

## 0.4.7 direct XML renderer and standard preview canvas
- Renders all icon previews into a square 512 × 512 transparent canvas.
- Centres the complete artwork and scales it uniformly to fit a consistent safe area; small artwork is enlarged and large artwork is contained without distortion.
- Applies the same fit-to-canvas rendering to raster images, SVG and Android VectorDrawable resources in Browse and Details.
- Preview scaling is display-only; original source files and native dimensions remain unchanged.


## 0.4.4 vector preview fixes
- Extracts the requested Android VectorDrawable by its exact resource ID from mixed-resource text bundles.
- Uses namespace-aware platform drawable XML parsing for standalone and bundled vectors.
- Supports current-revision paths declared under `Repository paths` and normalizes catalogue paths before library synchronization.

## 0.4.3 preview fixes
- Uses the platform VectorDrawable parser for Android vector XML previews in Browse and resource details.
- Excludes the non-resource `BG-0001` catalogue template so it is not shown as a broken PNG entry.

Native Kotlin Android application stored in this repository.

## App identity
- Application ID: `com.ultralegend.resourcelibrarybrowser`
- Version: **0.4.9** (versionCode **17**)
- Minimum Android API 26; compile/target SDK 36
- Android Gradle Plugin 9.5.3; Gradle 9.6.0; Gradle JDK 17

## 0.4.2 maintenance
- Corrected Kotlin character escaping in the resource-path normalizer.

## 0.4.1 maintenance
- Restored the missing startup catalogue loader and safe resource-path helper.
- Removed the duplicate `toast(String)` declaration that prevented Kotlin compilation.

## Implemented
- Offline-first catalogue browser with search, details and visible app version; category grouping code is retained but its navigation is currently inactive.
- SVG, Android VectorDrawable and raster preview rendering.
- Light, Dark and Black themes with persisted selection.
- Public GitHub revision check and HTTPS download of the authoritative catalogue and referenced resource files; public read needs no sign-in or token.
- Download limits, safe resource-path filtering, staging, validation and preservation of the prior snapshot if activation fails.
- Read-only SVG and Android VectorDrawable source inspection with copy-to-clipboard support.
- Original bundled/downloaded resources remain read-only.
- Settings shows installed revision and last successful update time.
- Internet permission is present; cleartext traffic is disabled.

## Project layout
- `app/src/main/assets/library/`: bundled offline bootstrap snapshot.
- `app/src/main/java/com/ultralegend/resourcelibrarybrowser/`: application source.
- `app/src/main/res/`: launcher and Android resources.
- `PROJECT_PLAN.md`: phases and physical-device acceptance checklist.
- `CHANGELOG.md`: release history.

## Build
Use Gradle JDK 17. Open `android-app/` in Android Studio and build a release APK locally.
APK naming: `RL-Browser-v<versionName>.apk`. Release APK only; no AAB.
