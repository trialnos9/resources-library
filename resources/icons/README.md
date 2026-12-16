# Icon Resources

This directory stores reusable icon assets. The repository-level [README.md](../../README.md) contains the full maintenance procedure. The root [CATALOG.md](../../CATALOG.md) is the authoritative index: every individual icon must have its own entry, even when it is stored inside a multi-icon collection.

## Format folders

- `svg/` — standalone SVG source files; preferred for platform-independent vector artwork.
- `android-vector/` — standalone Android Vector Drawable XML files.
- `png/` — raster icon files or useful exports/previews.
- `collections/` — intentionally grouped source files containing multiple related icons.

## Storage rule

Use one file per independently reusable icon by default. Use a collection only when the icons form a coherent set or are maintained together. Each item in a collection must have a permanent asset ID and its own catalogue entry with exact internal location markers and line references where supported. Standalone files must follow the UTC timestamp-first filename convention in the root README; collections retain descriptive project or set names. Keep each file's genuine native format.

Do not save an icon here without also:
1. Assigning its permanent ID.
2. Adding its complete source file.
3. Registering it in the root catalogue.
4. Appending a concise timestamped entry to the root changelog.

Keep approved originals. Do not silently redraw, replace, or delete an approved icon. See the root README for revision, retention, naming, and retrieval rules.
