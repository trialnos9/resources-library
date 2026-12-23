# Icon Resources

This folder contains general-purpose icon assets only. Project-owned icon assets belong under resources/projects/<project-name>/icons/, even when stored as a multi-icon bundle.

The root README.md is the complete operating manual. The root CATALOG.md is the single authoritative index.

- svg/: standalone general-purpose SVG icon source.
- android-vector/: standalone general-purpose Android Vector Drawable XML.
- png/: standalone general-purpose raster icon files.
- collections/: coherent icon groups created in a general library context, not for a named project.

Use one file per independently reusable icon by default. Use a collection only for a coherent non-project group. Every item has its own permanent ID and catalogue entry. Preserve native source and geometry. Do not duplicate artwork for colour, size, viewport or format changes. Use a new revision for a correction to the same design; use a new ID for a genuinely different drawing. Preview scaling is handled on a centred 512 × 512 canvas and never changes the source. Update the root catalogue and append the changelog entry with every approved change. Run python tools/validate_library.py before committing.
