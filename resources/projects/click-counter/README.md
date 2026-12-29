# Click Counter — Resources Library Notes

This folder is reserved for **Click Counter-specific resources** contributed to the central [Resources Library](https://github.com/trialnos9/resources-library).

## Permission rule

Create and use assets in the Click Counter app as needed, but do not publish/register them in Resources Library until the project owner explicitly commands a push. A request to create or use an icon is not automatic permission to contribute it. One explicit batch-push command covers the assets in that requested batch.

## Storage

- Keep project-owned assets under this folder, normally in `icons/`, `images/`, `fonts/`, or another necessary project-specific subfolder.
- Do not put Click Counter assets in `resources/icons/collections/`; project bundles are not general collections.
- Preserve native editable sources. Use descriptive stable filenames for project bundles and preserve previous revisions.
- If an asset is genuinely general-purpose and shared across projects, store one canonical copy in the appropriate general category and list Click Counter as a project association rather than duplicating it.

## Before every approved contribution

1. Read the Resources Library root `README.md` and relevant category guidance.
2. Search the complete root `CATALOG.md`; inspect actual source artwork for every plausible match.
3. Skip exact duplicates. Reuse the existing permanent ID for the same drawing and record a revision/representation when appropriate. Colour, size, scale, resolution, or equivalent SVG/VectorDrawable format alone does not make a new design. Assign a new ID only to materially different artwork. Leave uncertain matches unregistered pending inspection.
4. Give each independently retrievable item its own permanent ID and complete catalogue entry. Record exact repository path, native format, and internal line/item/crop location. A bundle has no ID of its own.
5. Update this project README with the contributed assets and their IDs/locations.
6. Append a concise UTC entry at the top of root `CHANGELOG.md`; never rewrite changelog history. Keep root `CATALOG.md` as one authoritative file.
7. Run `python tools/validate_library.py` from the repository root. Resolve errors and inspect duplicate warnings; verify every path, ID, and internal locator.
8. Commit the source files, catalogue, this README, and changelog together.

The root README is the full authority for ID allocation, catalogue field order, revisions, source preservation, bundles, validation, and all other repository rules. These notes are only a project-specific quick reference.


## Contributed icon resources

The owner explicitly approved contributing all three launcher concepts to the central Resources Library on 2026-12-29. They are stored together as native Android Vector Drawable XML source in `icons/click-counter-icons.txt`, with individual permanent catalogue entries:

- **IC-0111 — Click Counter Mechanical Odometer:** original mechanical-counter identity; current selected revision is Pocket Clicker v4.
- **IC-0112 — Click Counter Digital Counter:** retained as a reusable alternative for future projects.
- **IC-0113 — Click Counter Tally Marks:** retained as a reusable alternative for future projects.

All three are approved, independently retrievable assets. Extract the relevant XML item using its RESOURCE ID and content boundaries. The bundle itself has no resource ID.


## Icon artwork correction — v2

The owner reported that the first library previews did not match the intended visual quality: the number windows lacked numerals and the geometry appeared poorly aligned. The artwork was corrected as revision v2 while retaining the same resource identities:

- **IC-0111:** Mechanical Odometer, now with readable 128 numerals.
- **IC-0112:** Digital Counter, now with luminous 128 seven-segment numerals.
- **IC-0113:** Tally Marks, now with five rounded tally strokes and an explicit numeral 5.

Current sources: `icons/click-counter-icons-v2.txt`. Previous v1 sources remain unchanged in `icons/click-counter-icons.txt`. The app launcher and project drawables use the v2 Mechanical Odometer artwork.


## Original reference-matched artwork — v3

The owner supplied the original three-concept screenshot at the root of the Click Counter repository. Revision v3 restores that exact visual direction rather than the later reinterpretation:

- **IC-0111 — Mechanical:** dark charcoal rounded housing, three ivory odometer windows, black 888 numerals, and a small red control at lower right.
- **IC-0112 — Digital:** dark enclosure, three blue display windows with white 888 numerals, and a red circular plus control.
- **IC-0113 — Tally:** light outer field, blue rounded panel, four white tally strokes crossed by a red fifth stroke, and a red circular plus control.

Historical v3 source: `icons/click-counter-icons-v3.txt`. It remains preserved unchanged. IC-0111 was subsequently revised to Pocket Clicker v4; IC-0112 and IC-0113 continue to use their v3 artwork.


## Selected launcher icon — Pocket Clicker (IC-0111 v4)

The owner selected the Pocket Clicker design with the display reading **159**. This is the current approved revision and the Click Counter app launcher source:

- Current source: `icons/pocket-clicker-159.xml`.
- Permanent resource ID: IC-0111 (same mechanical-counter identity, revised to v4).
- Native format: Android Vector Drawable XML, 108 × 108 dp viewport.
- Visual details: charcoal handheld body, mint display, consistent rounded dark-green numeral strokes showing 159, and amber plus button.
- Previous v3, v2 and v1 sources remain preserved in their original bundles. IC-0112 and IC-0113 remain available as alternate concepts.
