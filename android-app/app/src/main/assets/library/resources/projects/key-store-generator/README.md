# KeyStore Generator — Project Resources

This folder contains the project-specific icon artwork created for the KeyStore Generator Android application.

## Icon collection

- **Collection:** `icons/keystore-generator-icons.txt`
- **Format:** Neutral `RESOURCE-BUNDLE: 1` text bundle. Each item declares its native format as `ANDROID-VECTOR-DRAWABLE`; the XML payloads remain complete Android Vector Drawable source.
- **Viewport:** 108 × 108; nominal drawable size 108dp × 108dp.
- **Canonical app resource:** `app/src/main/res/drawable/ic_keystore_generator.xml` in the [KeyStore Generator repository](https://github.com/trialnos9/KeyStore-Generator).
- **Creation:** Original vector artwork authored and refined in the ChatGPT conversation for this project. No external icon source or third-party licence was specified.

## Revisions

- **IC-0032 — Initial A-shaped padlock:** The A itself forms the lock body. The separate green key is oriented with its bow on the left and its teeth toward the right. Retained as a superseded design record.
- **IC-0033 — Final A-shaped padlock:** Preserves the integrated A/lock silhouette and distinctive keyhole overlap. The key is mirrored horizontally, centred at keyhole height, with its teeth meeting the keyhole and its bow extending to the right icon edge. This is the current approved design.

Both revisions are retained. Do not overwrite the earlier artwork when making future refinements; add a new revision or asset ID according to the root library README.

## Retrieval

Search the root [CATALOG.md](../../../CATALOG.md) for either permanent asset ID. The catalogue records the exact bundle line range for each XML payload. Extract only the selected item's content between `BEGIN-CONTENT` and `END-CONTENT`, preserving the native XML.

## Naming control icons

- **IC-0035 — Prefix Insertion:** A document/text mark with an arrow entering from the left, indicating text inserted before the existing name.
- **IC-0036 — Automatic Naming:** A document paired with an automation/spark symbol. Shared by the Auto file name and Auto alias controls; it is not a refresh icon. Current revision v2 shifts the small plus mark 3 viewport units left for better visual alignment; the original v1 remains preserved in the collection bundle.
- **IC-0037 — Add to Name:** A document with a plus sign. Shared by the File suffix and Alias suffix controls. The plus is conveyed by the icon only; control labels should not repeat it.

All three are Android Vector Drawable XML assets stored in the existing neutral text bundle `icons/keystore-generator-icons.txt`. Each item uses a 64 × 64 viewport and a 24dp nominal drawable size. The bright-green stroke is `#48D995`, with transparent fill. These are original code-drawn concepts authored in this ChatGPT conversation on 2026-12-21.

## Control mapping

| Generate control | Asset |
|---|---|
| App name prefix | IC-0035 — Prefix Insertion |
| Auto file name | IC-0036 — Automatic Naming |
| Auto alias name | IC-0036 — Automatic Naming |
| File suffix | IC-0037 — Add to Name |
| Alias suffix | IC-0037 — Add to Name |

The same icon ID is intentionally reused where the meaning is identical. Retrieve each XML payload by its resource ID and extract the content between its `BEGIN-CONTENT` and `END-CONTENT` markers.


### IC-0036 revision history

- **v1:** Original automatic naming icon, retained unchanged inside `icons/keystore-generator-icons.txt`.
- **v2:** Minor alignment correction. The small plus mark is moved 3 units left in the 64 × 64 viewport (horizontal centre 45.5 instead of 48.5). This is the current recommended standalone source at `resources/icons/android-vector/20261221T010500Z (automatic-naming-v2).xml`.
- Both revisions represent the same icon design and retain asset ID IC-0036. Use v2 in the app.


## Navigation and utility icons

- **Collection:** `icons/navigation-icons.txt`
- **Format:** Neutral `RESOURCE-BUNDLE: 1` text bundle. Each of the 13 items declares `FORMAT: SVG` and contains the complete SVG source.
- **Technical details:** All icons use a 24 × 24 viewBox, 2-unit stroke, rounded caps and joins, and `currentColor` stroke so the consuming UI can apply its theme colour.
- **Source:** Unmodified Lucide icon sources from the official `lucide-icons/lucide` repository, tag **v0.456.0**. They were used in the recent navigation and project concept mockups; they are third-party source icons, not original artwork authored in this conversation.
- **Licence / attribution:** ISC License. The library's existing `resources/icons/LUCIDE-LICENSE.txt` contains the full copyright and licence notice.
- **Assets:** IC-0038 Key Round; IC-0039 Folder Key; IC-0040 Archive; IC-0041 File Input; IC-0042 Sliders Horizontal; IC-0043 Settings; IC-0044 Palette; IC-0045 Folder; IC-0046 Info; IC-0047 History; IC-0048 Notebook Pen; IC-0049 Shield Check; IC-0050 Chevron Right.
- **Retrieval:** Search the root catalogue for the ID, then extract the SVG between its matching `BEGIN-CONTENT` and `END-CONTENT` markers. The exact line ranges are recorded in `CATALOG.md`.
