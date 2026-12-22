# RL Browser

Native Kotlin Android application stored inside this repository.

## Open in Android Studio
Clone the complete repository, then open the `android-app/` directory as the Gradle project root. Git continues to track the repository from its parent folder.

## Foundation
- Application name: RL Browser
- Application ID: `com.ultralegend.resourcelibrarybrowser`
- Current version: `0.2.2`
- Minimum Android: API 26
- Compile/target SDK: 36
- Gradle: 9.6.0
- Android Gradle Plugin: 9.5.3
- Gradle JDK: 17

The launcher icon is a native Android vector/adaptive icon. The bundled catalogue is a read-only bootstrap snapshot. Root `CATALOG.md` remains authoritative. The planned update workflow will replace the app-private local snapshot only after download and validation succeed.

## Current implementation
- Native Kotlin Android project foundation and four-destination navigation shell.
- Edge-to-edge system bar inset handling, keeping content clear of the status and navigation bars.
- RL Browser vector icon displayed in the top app bar beside the application title.
- Bundled offline copies of registered text-based SVG and Android vector source files.
- Resource detail previews for standalone SVG, SVG collection items, Android VectorDrawable XML, and bundled raster images.
- Raster artwork thumbnails in Browse when a matching image is bundled in the local snapshot.
- Catalogue Markdown parser.
- Search across names, IDs, tags, formats, and paths.
- Category grouping and resource details.
- SVG Editor and Settings are placeholders.
- Update Library button is present; GitHub authentication and safe snapshot download are pending.

Build release APKs locally. No GitHub Actions build is configured or required.

APK naming: `RL-Browser-v<versionName>.apk`.
