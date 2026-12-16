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
