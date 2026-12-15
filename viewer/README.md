# Resource Library Viewer

A lightweight, dependency-free browser interface for the resource library.

## What it does

- Reads the root `CATALOG.md` automatically.
- Builds a searchable, filterable, scrollable list from catalogue entries.
- Shows a large preview for SVG and common raster image formats.
- Displays the catalogue's description, status, tags, repository path, internal location, technical details, source, licence, usage notes, related assets, and project associations.
- Offers a collapsible source-code view for text-based resources.

## Run it

The browser blocks JavaScript from fetching neighbouring files when this page is opened directly using a `file://` URL. Serve the repository over HTTP instead.

From the repository root:

```powershell
python -m http.server 8000
```

Then open:

`http://localhost:8000/viewer/`

Or publish the repository root using GitHub Pages (if Pages is available for this repository/account) and open the published site's `/viewer/` path.

## How it stays current

The viewer reads `../CATALOG.md` at runtime. Add resources using the normal library process: commit the resource file, add its catalogue entry, and append the changelog entry. The viewer automatically lists entries that use the catalogue's documented `### ID — Name` heading and metadata fields.

No separate hard-coded asset list is maintained here.

## Files

- `index.html` — page structure.
- `viewer.css` — layout and styling.
- `viewer.js` — catalogue reader, parser, filtering, and preview logic.

The viewer is plain HTML, CSS, and JavaScript. It has no server framework, package installation, build step, or external runtime dependency.
