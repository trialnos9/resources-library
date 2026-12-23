# Resource Catalogue

**Purpose:** This is the authoritative index of every individually retrievable resource stored in this repository. Use this file to discover an asset and locate its exact source. The README explains repository operation; the CHANGELOG records when additions and changes happened. This catalogue records what each resource is and where it currently lives.

No resource is considered fully registered until its source file and its catalogue entry both exist.

## How to search

Use GitHub's file search or your editor's Find function to search for:
- Asset ID (for example `IC-0001`)
- Name or synonyms (for example `reset`, `refresh`, `restart`)
- Tags
- Category, format, or project name

For each result, use the **Repository path** to open the physical file. If the file contains several assets, use the **Internal location** to find the exact item. Do not assume the first item in a collection is the requested one.

## Status definitions

- **Approved** — reviewed and accepted for normal reuse.
- **Experimental** — retained for evaluation; not yet approved.
- **Superseded** — an approved or historical resource with a newer recommended replacement. Keep it available and link to the replacement.
- **Deprecated** — retained for reference but should not be selected for new work unless specifically requested.

Status does not determine whether a file is retained. Resources and their history remain in this library.

## ID conventions

IDs are permanent and never reused:
- `IC-####` — icons
- `BG-####` — backgrounds
- `FN-####` — fonts
- `IL-####` — illustrations
- `UI-####` — UI components
- `SD-####` — sounds

Assign the next unused number within the relevant prefix. Add new prefixes only when a new category is introduced and document the prefix here.

## Catalogue entries

Registered resources are listed below. New resources are added to their relevant category sections as they are approved.

---

## Icon assets

### IC-0001 — Reset (Neon)

- **Status:** Approved
- **Description:** Neon-green reset/refresh symbol with a circular return arrow and integrated arrowhead.
- **Tags:** reset, refresh, restart, reload, circular-arrow, neon, green, svg
- **Repository path:** `resources/icons/svg/20261215T191733Z (reset-neon).svg`
- **Internal location:** Standalone SVG; complete asset is lines 1–30.
- **Format:** SVG
- **Technical details:** `viewBox="0 0 100 100"`; nominal dimensions 96 × 96; fill `#39FF14`; SVG Gaussian-blur glow filter with `stdDeviation="3"`. The filter expands beyond the nominal icon bounds.
- **Source / creation:** Original SVG source authored in the ChatGPT conversation on 2026-12-15. The user identified the top design in the two-icon comparison as the one whose code they wanted. Source stored directly; geometry has not been redrawn.
- **Licence / attribution:** Original conversational artwork; no separate external licence or third-party source was specified.
- **Usage notes:** Use the SVG source as the canonical original. Preserve its path geometry and filter when reusing. For platforms that do not support SVG filters, create a separately documented compatible export; do not alter this original.
- **Related assets:** None registered.
- **Project associations:** Reset control exploration for Full-Screen Clock; reusable across projects.


### IC-0002 — Reset (Neon Outline)

- **Status:** Approved
- **Description:** Neon-green reset/refresh symbol with an open circular stroke and an unfilled, line-based arrowhead.
- **Tags:** reset, refresh, restart, reload, circular-arrow, outline, line-arrow, neon, green, svg
- **Repository path:** `resources/icons/svg/20261215T204008Z (reset-outline-neon).svg`
- **Internal location:** Standalone SVG; complete asset is lines 1–29.
- **Format:** SVG
- **Technical details:** `viewBox="0 0 160 160"`; nominal dimensions 220 × 220; no fill; circle stroke `#27E6A1` at 7px; arrow stroke `#27E6A1` at 5px; rounded caps and joins; Gaussian-blur glow with `stdDeviation="5"`.
- **Source / creation:** Based on the second, outline-arrow reset design displayed in the ChatGPT conversation on 2026-12-15. Circular stroke path: `M43 57 A51 51 0 1 1 34 91`; open arrow path: `M43 27 L43 58 L74 58`.
- **Licence / attribution:** Original conversational artwork; no separate external licence or third-party source was specified.
- **Usage notes:** Use this SVG as the canonical source for the outline-arrow variant. Preserve both path geometries, stroke widths, rounded line styling, and glow. Do not convert the arrow into a filled shape.
- **Related assets:** IC-0001 — Reset (Neon), the filled-arrow variant.
- **Project associations:** Reset control exploration for Full-Screen Clock; reusable across projects.


### IC-0003 — BMI Calculator Mark

- **Status:** Approved
- **Description:** Minimal circular BMI identity mark combining a central height scale and balanced measurement ticks.
- **Tags:** bmi, calculator, scale, measurement, app-icon, green, svg
- **Repository path:** `resources/icons/collections/bmi-calculator.svg`
- **Internal location:** Lines 4–9; markers `ASSET: IC-0003 START/END`; group ID `IC-0003`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox per icon; stroke `#16865B`, width 1.8, rounded caps and joins.
- **Source / creation:** Original vector artwork created for the BMI Calculator project on 2026-12-15.
- **Licence / attribution:** Original conversational artwork; no external source or licence specified.
- **Usage notes:** Extract the marked group for standalone use. The Android launcher uses a related, separately catalogued vector (IC-0008).
- **Related assets:** IC-0004 through IC-0007.
- **Project associations:** BMI Calculator.

### IC-0004 — Metric

- **Status:** Approved
- **Description:** Measuring-scale icon representing metric height entry.
- **Tags:** metric, centimetres, ruler, measurement, bmi, svg
- **Repository path:** `resources/icons/collections/bmi-calculator.svg`
- **Internal location:** Lines 10–14; markers `ASSET: IC-0004 START/END`; group ID `IC-0004`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; stroke `#16865B`, width 1.8.
- **Source / creation:** Original vector artwork created for the BMI Calculator project on 2026-12-15.
- **Licence / attribution:** Original conversational artwork; no external source or licence specified.
- **Usage notes:** Extract the marked group for standalone use.
- **Related assets:** IC-0003, IC-0005, IC-0006.
- **Project associations:** BMI Calculator.

### IC-0005 — Imperial

- **Status:** Approved
- **Description:** Inch-marked ruler icon representing feet-and-inches height entry.
- **Tags:** imperial, feet, inches, ruler, measurement, bmi, svg
- **Repository path:** `resources/icons/collections/bmi-calculator.svg`
- **Internal location:** Lines 15–20; markers `ASSET: IC-0005 START/END`; group ID `IC-0005`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; stroke `#16865B`, width 1.8.
- **Source / creation:** Original vector artwork created for the BMI Calculator project on 2026-12-15.
- **Licence / attribution:** Original conversational artwork; no external source or licence specified.
- **Usage notes:** Extract the marked group for standalone use.
- **Related assets:** IC-0003, IC-0004, IC-0006.
- **Project associations:** BMI Calculator.

### IC-0006 — Hybrid

- **Status:** Approved
- **Description:** Combined measurement arrows representing feet/inches height with metric weight.
- **Tags:** hybrid, mixed-units, measurement, bmi, svg
- **Repository path:** `resources/icons/collections/bmi-calculator.svg`
- **Internal location:** Lines 21–26; markers `ASSET: IC-0006 START/END`; group ID `IC-0006`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; stroke `#16865B`, width 1.8.
- **Source / creation:** Original vector artwork created for the BMI Calculator project on 2026-12-15.
- **Licence / attribution:** Original conversational artwork; no external source or licence specified.
- **Usage notes:** Extract the marked group for standalone use.
- **Related assets:** IC-0003, IC-0004, IC-0005.
- **Project associations:** BMI Calculator.

### IC-0007 — Information

- **Status:** Approved
- **Description:** Simple outlined information symbol for the compact About action.
- **Tags:** information, about, help, circle-i, bmi, svg
- **Repository path:** `resources/icons/collections/bmi-calculator.svg`
- **Internal location:** Lines 27–32; markers `ASSET: IC-0007 START/END`; group ID `IC-0007`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; stroke `#16865B`, width 1.8.
- **Source / creation:** Original vector artwork created for the BMI Calculator project on 2026-12-15.
- **Licence / attribution:** Original conversational artwork; no external source or licence specified.
- **Usage notes:** Extract the marked group for standalone use.
- **Related assets:** IC-0003.
- **Project associations:** BMI Calculator.


### IC-0008 — BMI Calculator Launcher Icon

- **Status:** Approved
- **Description:** Android launcher icon with a green circular field and a white height-measurement scale motif.
- **Tags:** bmi, calculator, launcher, android, app-icon, vector-drawable, green
- **Repository path:** `resources/icons/android-vector/20261215T212808Z (bmi-calculator-launcher).xml`
- **Internal location:** Standalone Android Vector Drawable; complete asset is the entire file.
- **Format:** Android Vector Drawable XML
- **Technical details:** 48 × 48 dp; 48 × 48 viewport; green `#16865B` background circle and white scale geometry.
- **Source / creation:** Original vector artwork created for the BMI Calculator Android app on 2026-12-15; exact source copied from the app's launcher drawable.
- **Licence / attribution:** Original conversational artwork; no external source or licence specified.
- **Usage notes:** Native Android Vector Drawable. Preserve the viewport and paths when reusing.
- **Related assets:** IC-0003 — BMI Calculator Mark.
- **Project associations:** BMI Calculator.


### IC-0009 — Password Generator App Mark

- **Status:** Approved
- **Description:** Android vector identity mark for the Password Generator app, combining a dark green square field, a white padlock body and shackle, and a green keyhole.
- **Tags:** password, generator, security, lock, app-mark, android, vector-drawable, green
- **Repository path:** `resources/icons/android-vector/20261216T010512Z-01 (password-generator-app-mark).xml`
- **Internal location:** Standalone Android Vector Drawable; complete asset is the entire file.
- **Format:** Android Vector Drawable XML
- **Technical details:** 108 × 108 dp; 108 × 108 viewport. Background paths use `#071D13` and `#063D24` (the latter at alpha 0.35); lock shackle uses `#F4F7F4` with 8px stroke; lock body uses `#F4F7F4`; keyhole uses `#159B58`.
- **Source / creation:** Exact source copied from `app/src/main/res/drawable/ic_app_logo.xml` in the Password Generator Android project; original vector authored in the ChatGPT project conversation.
- **Licence / attribution:** Original conversational artwork; no separate external licence or third-party source was specified.
- **Usage notes:** Native Android Vector Drawable. Preserve its 108 × 108 viewport and path geometry when reusing. Designed as the app identity mark and suitable for Android UI contexts that support Vector Drawables.
- **Related assets:** None registered.
- **Project associations:** Password Generator; reusable security/password application identity mark.

### IC-0010 — Refresh (Outline)

- **Status:** Approved
- **Description:** Compact outline refresh/reload icon with two curved directional arrows.
- **Tags:** refresh, reload, regenerate, repeat, arrows, outline, android, vector-drawable
- **Repository path:** `resources/icons/android-vector/20261216T010512Z-02 (refresh-cw).xml`
- **Internal location:** Standalone Android Vector Drawable; complete asset is the entire file.
- **Format:** Android Vector Drawable XML
- **Technical details:** 24 × 24 dp; 24 × 24 viewport; transparent fill; white stroke `#FFFFFFFF`, width 2, rounded line caps and joins. Uses a two-part circular refresh path with opposing arrowheads.
- **Source / creation:** Exact source copied from `app/src/main/res/drawable/ic_refresh.xml` in the Password Generator Android project; original vector authored in the ChatGPT project conversation.
- **Licence / attribution:** Original conversational artwork; no separate external licence or third-party source was specified.
- **Usage notes:** The source stroke is white and is intended to be tinted by the Android UI as needed. Preserve the path geometry and rounded stroke styling.
- **Related assets:** None registered.
- **Project associations:** Password Generator; reusable refresh/regenerate control.

### IC-0011 — Shopping Cart

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** shopping cart, trolley, basket, purchase, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 4–10; markers `ASSET: IC-0011 START/END`; symbol ID `ic-0011-shopping-cart`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/shopping-cart.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0011-shopping-cart` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0012 — Archive

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** archive, archived lists, history, storage, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 11–17; markers `ASSET: IC-0012 START/END`; symbol ID `ic-0012-archive`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/archive.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0012-archive` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0013 — Library

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** library, item library, collection, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 18–25; markers `ASSET: IC-0013 START/END`; symbol ID `ic-0013-library`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/library.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0013-library` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0014 — Check Circle

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** check-circle-2, completed, done, checked, purchased, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 26–31; markers `ASSET: IC-0014 START/END`; symbol ID `ic-0014-circle-check`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. Rendered in this conversation using the `check-circle-2` alias.
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/circle-check.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0014-circle-check` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0015 — Circle

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** unchecked, incomplete, item status, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 32–36; markers `ASSET: IC-0015 START/END`; symbol ID `ic-0015-circle`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/circle.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0015-circle` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0016 — More Vertical

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** more-vertical, overflow, options, menu, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 37–43; markers `ASSET: IC-0016 START/END`; symbol ID `ic-0016-ellipsis-vertical`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. Rendered in this conversation using the `more-vertical` alias.
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/ellipsis-vertical.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0016-ellipsis-vertical` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0017 — Plus Circle

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** plus-circle, add, create, new item, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 44–50; markers `ASSET: IC-0017 START/END`; symbol ID `ic-0017-circle-plus`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. Rendered in this conversation using the `plus-circle` alias.
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/circle-plus.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0017-circle-plus` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0018 — Search

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** search, find, filter, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 51–56; markers `ASSET: IC-0018 START/END`; symbol ID `ic-0018-search`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/search.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0018-search` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0019 — Chevron Right

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** chevron-right, navigation, forward, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 57–61; markers `ASSET: IC-0019 START/END`; symbol ID `ic-0019-chevron-right`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/chevron-right.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0019-chevron-right` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0020 — Copy

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** copy, duplicate, clone, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 62–67; markers `ASSET: IC-0020 START/END`; symbol ID `ic-0020-copy`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/copy.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0020-copy` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0021 — Calendar Days

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** calendar-days, date, schedule, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 68–73; markers `ASSET: IC-0021 START/END`; symbol ID `ic-0021-calendar-days`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/calendar-days.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0021-calendar-days` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0022 — Pin

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** pin, pinned, favourite, keep at top, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 74–78; markers `ASSET: IC-0022 START/END`; symbol ID `ic-0022-pin`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/pin.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0022-pin` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0023 — Undo

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** undo-2, undo, restore, reverse, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 79–83; markers `ASSET: IC-0023 START/END`; symbol ID `ic-0023-undo-2`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/undo-2.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0023-undo-2` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0024 — Shopping Basket

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** shopping-basket, shopping, basket, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 84–88; markers `ASSET: IC-0024 START/END`; symbol ID `ic-0024-shopping-basket`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/shopping-basket.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0024-shopping-basket` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0025 — Close

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** x, close, cancel, dismiss, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 89–93; markers `ASSET: IC-0025 START/END`; symbol ID `ic-0025-x`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/x.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0025-x` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0026 — Plus

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** plus, add, create, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 94–98; markers `ASSET: IC-0026 START/END`; symbol ID `ic-0026-plus`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/plus.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0026-plus` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0027 — Arrow Up Circle

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** arrow-up-circle, submit, send, add item, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 99–103; markers `ASSET: IC-0027 START/END`; symbol ID `ic-0027-circle-arrow-up`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. Rendered in this conversation using the `arrow-up-circle` alias.
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/circle-arrow-up.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0027-circle-arrow-up` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0028 — Trash

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** trash-2, delete, remove, bin, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 104–108; markers `ASSET: IC-0028 START/END`; symbol ID `ic-0028-trash-2`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/trash-2.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0028-trash-2` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0029 — Minus

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** minus, decrease, decrement, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 109–113; markers `ASSET: IC-0029 START/END`; symbol ID `ic-0029-minus`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/minus.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0029-minus` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0030 — List

- **Status:** Approved
- **Description:** Lucide outline icon selected for the Things to Buy interface concepts.
- **Tags:** list, lists, shopping lists, lucide, things-to-buy, svg, outline
- **Repository path:** `resources/icons/collections/things-to-buy-icons.svg`
- **Internal location:** Lines 114–118; markers `ASSET: IC-0030 START/END`; symbol ID `ic-0030-list`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. 
- **Source / creation:** Original Lucide SVG source from version 0.456.0, retrieved from `lucide-icons/lucide` (`icons/list.svg`) and retained without geometry changes. Selected for the Things to Buy UI concepts in this ChatGPT conversation.
- **Licence / attribution:** Lucide contributors; ISC License. Full notice: `resources/icons/LUCIDE-LICENSE.txt`. Upstream source: https://github.com/lucide-icons/lucide/tree/0.456.0/icons
- **Usage notes:** Extract the `<symbol>` with ID `ic-0030-list` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and Lucide geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0031 — Things to Buy Launcher Cart

- **Status:** Approved
- **Description:** The custom shopping-cart launcher mark created for the Things to Buy Android app.
- **Tags:** shopping cart, launcher icon, app icon, android, vector drawable, xml, things-to-buy, cart
- **Repository path:** `resources/icons/android-vector/20261216T121023Z (things-to-buy-launcher-cart).xml`
- **Internal location:** Standalone Android Vector Drawable; complete asset is the entire file.
- **Format:** Android Vector Drawable XML.
- **Technical details:** 24 × 24 viewport; 108dp nominal drawable; white filled cart path, scaled to 0.76 around viewport centre. Intended for use over the app's green launcher background.
- **Source / creation:** Custom vector path created for the Things to Buy Android launcher icon in this ChatGPT project. The original drawable source has been extracted from the former mixed-content SVG archive into its own native XML file; its path geometry and attributes are preserved.
- **Licence / attribution:** Original project artwork; no third-party icon source used.
- **Usage notes:** Use the standalone Android Vector Drawable XML directly as a native Android drawable resource. This entry is separate from IC-0011, the Lucide outline shopping-cart interface icon.
- **Related assets:** IC-0011 — Lucide Shopping Cart.
- **Project associations:** Things to Buy.


### IC-0032 — KeyStore Generator A-Lock (Initial, Left-Facing Key)

- **Status:** Superseded
- **Description:** Initial custom KeyStore Generator launcher mark. The capital A forms the padlock body, with the first key orientation extending from the keyhole area toward the left.
- **Tags:** key-store-generator, keystore, launcher-icon, app-icon, padlock, letter-a, key, android, vector-drawable, initial-design
- **Repository path:** `resources/projects/key-store-generator/icons/keystore-generator-icons.txt`
- **Internal location:** Lines 3–24; bundle resource ID `IC-0032`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a neutral mixed-format text bundle.
- **Technical details:** 108dp × 108dp; 108 × 108 viewport. Deep-green background (`#071D13`, with `#0B2A1C` overlay), off-white A/lock body (`#EAF5EE`), green lock-base/key details (`#176B48`, `#48D995`). The A's triangular counter and the dark integrated keyhole overlap form the distinctive lock identity.
- **Source / creation:** Exact drawable source from KeyStore Generator commit `db0c1a1b1f662a2f88ff5a304000a5be90af7c9f` (2026-12-16). Original vector geometry authored in this ChatGPT project; preserved without redrawing.
- **Licence / attribution:** Original conversational artwork; no external source or separate licence specified.
- **Usage notes:** Historical first A-shaped padlock version. Retain for comparison; use IC-0033 for the current app icon.
- **Related assets:** IC-0033 — KeyStore Generator A-Lock (Final, Right-Facing Key).
- **Project associations:** KeyStore Generator Android app.

### IC-0033 — KeyStore Generator A-Lock (Final, Right-Facing Key)

- **Status:** Approved
- **Description:** Final custom KeyStore Generator launcher mark. The capital A itself forms the padlock; the horizontal key is mirrored, centred on the keyhole, and extends toward the right edge.
- **Tags:** key-store-generator, keystore, launcher-icon, app-icon, padlock, letter-a, key, mirrored-key, green, android, vector-drawable, approved
- **Repository path:** `resources/projects/key-store-generator/icons/keystore-generator-icons.txt`
- **Internal location:** Lines 26–51; bundle resource ID `IC-0033`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a neutral mixed-format text bundle.
- **Technical details:** 108dp × 108dp; 108 × 108 viewport. Deep-green background (`#071D13`, with `#0B2A1C` overlay), off-white A/lock body (`#EAF5EE`), darker green base (`#176B48`), bright green details/key (`#48D995`). The key teeth meet the keyhole from the right; its bow is centred near x=97 and reaches x=107, nearly to the viewport's right edge. The distinctive overlapping keyhole silhouette is intentionally preserved.
- **Source / creation:** Exact drawable source from KeyStore Generator commit `6f845d287c4f30b515ab00c914c6aea7cadbf25a`, retained unchanged in the current app icon at commit `5d08cdda23f3df3d2f5236e3df909b82590a59d4`. Original vector artwork authored and refined in this ChatGPT project.
- **Licence / attribution:** Original conversational artwork; no external source or separate licence specified.
- **Usage notes:** Current approved launcher icon. The identical final drawable is used at `app/src/main/res/drawable/ic_keystore_generator.xml` in the KeyStore Generator repository. Preserve the A-shaped lock, unusual keyhole silhouette, key alignment, and right-edge extension.
- **Related assets:** IC-0032 — KeyStore Generator A-Lock (Initial, Left-Facing Key).
- **Project associations:** KeyStore Generator Android app.

### IC-0034 — Gold & Silver Converter Launcher Icon

- **Status:** Approved
- **Description:** Simple gold and silver ingot mark on a deep green square field for the Gold & Silver Weight & Price Converter Android application.
- **Tags:** gold-silver-converter, precious-metal, gold, silver, launcher-icon, app-icon, android, vector-drawable
- **Repository path:** `resources/projects/gold-n-silver-weight-n-price-converter/icons/gold-silver-converter.xml`
- **Internal location:** Entire file (standalone asset)
- **Format:** Android Vector Drawable XML
- **Technical details:** 108dp × 108dp; 108 × 108 viewport. Green background (`#16865B`), gold ingot (`#F4C542`, highlight `#FFF1A8`), and silver ingot (`#D8DDE0`, highlight `#FFFFFF`).
- **Source / creation:** Original vector artwork created in this ChatGPT project on 2026-12-20 and committed unchanged.
- **Licence / attribution:** Original conversational artwork; no external source or separate licence specified.
- **Usage notes:** Used as the application launcher icon. Matching copy is stored at `app/src/main/res/drawable/ic_launcher.xml` in the application repository.
- **Related assets:** None.
- **Project associations:** Gold & Silver Weight & Price Converter Android app.


### IC-0035 — KeyStore Generator Prefix Insertion

- **Status:** Approved
- **Description:** Text/document outline with an arrow entering from the left, representing a prefix inserted before an existing app name.
- **Tags:** key-store-generator, prefix, insert-before, naming, text, document, arrow, android, vector-drawable
- **Repository path:** `resources/projects/key-store-generator/icons/keystore-generator-icons.txt`
- **Internal location:** Lines 53–78; bundle resource ID `IC-0035`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a neutral text bundle.
- **Technical details:** 24dp nominal size; 64 × 64 viewport; transparent fill; rounded green (`#48D995`) 3-unit strokes.
- **Source / creation:** Original code-drawn vector authored in this ChatGPT conversation on 2026-12-21.
- **Licence / attribution:** Original conversational artwork; no external source or third-party licence specified.
- **Usage notes:** Use for the App name prefix control. The arrow points into the beginning of the document/text mark.
- **Related assets:** IC-0036 and IC-0037.
- **Project associations:** KeyStore Generator Android app.

### IC-0036 — KeyStore Generator Automatic Naming

- **Status:** Approved (current revision: v2; v1 retained)
- **Description:** Document/text mark paired with an automation spark, representing automatically generated names without a refresh/reload metaphor.
- **Tags:** key-store-generator, automatic, auto-name, filename, alias, automation, document, android, vector-drawable
- **Repository paths:**
  - Current revision v2: `resources/icons/android-vector/20261221T010500Z (automatic-naming-v2).xml`
  - Previous revision v1: `resources/projects/key-store-generator/icons/keystore-generator-icons.txt`
- **Internal location:** v2 is a standalone XML file (entire file); v1 is retained at lines 80–110 in the project icon bundle under resource ID `IC-0036`.
- **Format:** Android Vector Drawable XML (current v2 is standalone; previous v1 is retained in a neutral text bundle).
- **Technical details:** 24dp nominal size; 64 × 64 viewport; transparent fill; green (`#48D995`) strokes. In v2, the small plus mark is shifted 3 viewport units left (horizontal centre 45.5 instead of 48.5) to align more naturally beneath the automation spark.
- **Source / creation:** Original code-drawn vector authored in this ChatGPT conversation on 2026-12-21. Revision v2 is a minor alignment correction; v1 remains preserved unchanged.
- **Licence / attribution:** Original conversational artwork; no external source or third-party licence specified.
- **Usage notes:** Use v2 for both Auto file name and Auto alias name controls. v1 is retained for historical comparison; identical meaning warrants one reusable asset ID.
- **Related assets:** IC-0035 and IC-0037.
- **Project associations:** KeyStore Generator Android app.

### IC-0037 — KeyStore Generator Add to Name

- **Status:** Approved
- **Description:** Document outline with a plus sign, representing additional text appended to a generated name.
- **Tags:** key-store-generator, add, suffix, append, filename, alias, document, plus, android, vector-drawable
- **Repository path:** `resources/projects/key-store-generator/icons/keystore-generator-icons.txt`
- **Internal location:** Lines 112–130; bundle resource ID `IC-0037`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a neutral text bundle.
- **Technical details:** 24dp nominal size; 64 × 64 viewport; transparent fill; green (`#48D995`) 3-unit strokes.
- **Source / creation:** Original code-drawn vector authored in this ChatGPT conversation on 2026-12-21, based on the Add icon concept approved by the user.
- **Licence / attribution:** Original conversational artwork; no external source or third-party licence specified.
- **Usage notes:** Shared by File suffix and Alias suffix controls. Keep the plus sign in the icon only; labels should read File suffix and Alias suffix.
- **Related assets:** IC-0035 and IC-0036.
- **Project associations:** KeyStore Generator Android app.

### IC-0038 — Key Round

- **Status:** Approved
- **Description:** A key symbol in a circular bow, used for key and credential actions.
- **Tags:** key, key-round, keystore, credential, security, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 3–10; bundle marker `RESOURCE: IC-0038`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0039 — Folder Key

- **Status:** Approved
- **Description:** A folder combined with a key, used for managed keystore collections.
- **Tags:** folder, key, folder-key, keystore, storage, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 12–19; bundle marker `RESOURCE: IC-0039`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0040 — Archive

- **Status:** Approved
- **Description:** An archive box symbol, used for backup and restore operations.
- **Tags:** archive, backup, restore, storage, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 21–28; bundle marker `RESOURCE: IC-0040`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0041 — File Input

- **Status:** Approved
- **Description:** A document with an inward arrow, used for importing an existing file.
- **Tags:** file, import, file-input, upload, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 30–37; bundle marker `RESOURCE: IC-0041`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0042 — Sliders Horizontal

- **Status:** Approved
- **Description:** Horizontal adjustment sliders, used for generation defaults and preferences.
- **Tags:** sliders, preferences, defaults, adjustments, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 39–46; bundle marker `RESOURCE: IC-0042`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0043 — Settings

- **Status:** Approved
- **Description:** A gear symbol, used to open application settings.
- **Tags:** settings, gear, configuration, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 48–55; bundle marker `RESOURCE: IC-0043`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0044 — Palette

- **Status:** Approved
- **Description:** A painter's palette, used for appearance and theme settings.
- **Tags:** palette, appearance, theme, colour, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 57–64; bundle marker `RESOURCE: IC-0044`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0045 — Folder

- **Status:** Approved
- **Description:** A folder symbol, used for storage location and directory actions.
- **Tags:** folder, directory, location, storage, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 66–73; bundle marker `RESOURCE: IC-0045`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0046 — Info

- **Status:** Approved
- **Description:** An information symbol, used for app information and About.
- **Tags:** info, information, about, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 75–82; bundle marker `RESOURCE: IC-0046`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0047 — History

- **Status:** Approved
- **Description:** A clock with a return arrow, used for version history and changelog.
- **Tags:** history, changelog, recent, timeline, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 84–91; bundle marker `RESOURCE: IC-0047`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0048 — Notebook Pen

- **Status:** Approved
- **Description:** A notebook with a pen, used for the future personal text editor concept.
- **Tags:** notebook, pen, editor, notes, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 93–100; bundle marker `RESOURCE: IC-0048`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0049 — Shield Check

- **Status:** Approved
- **Description:** A shield with a check mark, used for security and protection concepts.
- **Tags:** shield, check, security, protection, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 102–109; bundle marker `RESOURCE: IC-0049`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0050 — Chevron Right

- **Status:** Approved
- **Description:** A right-facing chevron, used as a compact navigation/disclosure indicator.
- **Tags:** chevron, right, navigation, disclosure, lucide, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 111–118; bundle marker `RESOURCE: IC-0050`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.


### IC-0051 — Personal IOU Manager Launcher Icon

- **Repository path:** `resources/projects/iou-droid/icons/20261222T120000Z (personal-iou-manager-launcher).png`
- **Format:** PNG
- **Technical details:** 1254 × 1254 px; original square launcher image.
- **Project association:** IOU Droid.

### IC-0052 — Arrow Left

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 3–8; bundle resource ID `IC-0052`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0053 — Magnify

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 10–15; bundle resource ID `IC-0053`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0054 — Close Circle

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 17–22; bundle resource ID `IC-0054`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0055 — Account Search Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 24–29; bundle resource ID `IC-0055`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0056 — Pencil Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 31–36; bundle resource ID `IC-0056`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0057 — Trash Can Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 38–43; bundle resource ID `IC-0057`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0058 — Alert Circle

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 45–50; bundle resource ID `IC-0058`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0059 — Check Circle

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 52–57; bundle resource ID `IC-0059`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0060 — Calendar Month Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 59–64; bundle resource ID `IC-0060`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0061 — Calendar Clock Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 66–71; bundle resource ID `IC-0061`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0062 — Calendar Alert Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 73–78; bundle resource ID `IC-0062`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0063 — Account Multiple Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 80–85; bundle resource ID `IC-0063`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0064 — History

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 87–92; bundle resource ID `IC-0064`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0065 — Close

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 94–99; bundle resource ID `IC-0065`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0066 — Chevron Left

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 101–106; bundle resource ID `IC-0066`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0067 — Chevron Right

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 108–113; bundle resource ID `IC-0067`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0068 — Pencil

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 115–120; bundle resource ID `IC-0068`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0069 — Arrow Left Right

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 122–127; bundle resource ID `IC-0069`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0070 — Package Check

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 129–134; bundle resource ID `IC-0070`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0071 — Contacts Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 136–141; bundle resource ID `IC-0071`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0072 — Account Plus Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 143–148; bundle resource ID `IC-0072`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0073 — Backup Restore

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 150–155; bundle resource ID `IC-0073`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0074 — File Import Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 157–162; bundle resource ID `IC-0074`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0075 — File Export Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 164–169; bundle resource ID `IC-0075`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0076 — Folder Cog Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 171–176; bundle resource ID `IC-0076`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0077 — Delete Outline

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 178–183; bundle resource ID `IC-0077`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0078 — Lock

- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 185–190; bundle resource ID `IC-0078`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Project association:** IOU Droid.

### IC-0088 — Account Clock Outline

- **Status:** Approved
- **Description:** Filled "account-clock-outline" symbol used in the IOU Droid interface.
- **Tags:** account, clock, outline, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 192–197; bundle resource ID `IC-0088`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `account-clock-outline` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0089 — Account Group Outline

- **Status:** Approved
- **Description:** Filled "account-group-outline" symbol used in the IOU Droid interface.
- **Tags:** account, group, outline, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 199–204; bundle resource ID `IC-0089`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `account-group-outline` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0090 — Account Outline

- **Status:** Approved
- **Description:** Filled "account-outline" symbol used in the IOU Droid interface.
- **Tags:** account, outline, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 206–211; bundle resource ID `IC-0090`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `account-outline` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0091 — Arrow Bottom Left

- **Status:** Approved
- **Description:** Filled "arrow-bottom-left" symbol used in the IOU Droid interface.
- **Tags:** arrow, bottom, left, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 213–218; bundle resource ID `IC-0091`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `arrow-bottom-left` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0092 — Arrow Top Right

- **Status:** Approved
- **Description:** Filled "arrow-top-right" symbol used in the IOU Droid interface.
- **Tags:** arrow, top, right, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 220–225; bundle resource ID `IC-0092`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `arrow-top-right` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0093 — Arrow U Left Top

- **Status:** Approved
- **Description:** Filled "arrow-u-left-top" symbol used in the IOU Droid interface.
- **Tags:** arrow, u, left, top, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 227–232; bundle resource ID `IC-0093`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `arrow-u-left-top` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0094 — Cash

- **Status:** Approved
- **Description:** Filled "cash" symbol used in the IOU Droid interface.
- **Tags:** cash, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 234–239; bundle resource ID `IC-0094`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `cash` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0095 — Cash Multiple

- **Status:** Approved
- **Description:** Filled "cash-multiple" symbol used in the IOU Droid interface.
- **Tags:** cash, multiple, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 241–246; bundle resource ID `IC-0095`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `cash-multiple` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0096 — Checkbox Blank Outline

- **Status:** Approved
- **Description:** Filled "checkbox-blank-outline" symbol used in the IOU Droid interface.
- **Tags:** checkbox, blank, outline, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 248–253; bundle resource ID `IC-0096`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `checkbox-blank-outline` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0097 — Checkbox Marked

- **Status:** Approved
- **Description:** Filled "checkbox-marked" symbol used in the IOU Droid interface.
- **Tags:** checkbox, marked, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 255–260; bundle resource ID `IC-0097`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `checkbox-marked` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0098 — Cog Outline

- **Status:** Approved
- **Description:** Filled "cog-outline" symbol used in the IOU Droid interface.
- **Tags:** cog, outline, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 262–267; bundle resource ID `IC-0098`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `cog-outline` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0099 — Comment Text Outline

- **Status:** Approved
- **Description:** Filled "comment-text-outline" symbol used in the IOU Droid interface.
- **Tags:** comment, text, outline, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 269–274; bundle resource ID `IC-0099`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `comment-text-outline` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0100 — Credit Card Outline

- **Status:** Approved
- **Description:** Filled "credit-card-outline" symbol used in the IOU Droid interface.
- **Tags:** credit, card, outline, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 276–281; bundle resource ID `IC-0100`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `credit-card-outline` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0101 — Currency Usd

- **Status:** Approved
- **Description:** Filled "currency-usd" symbol used in the IOU Droid interface.
- **Tags:** currency, usd, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 283–288; bundle resource ID `IC-0101`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `currency-usd` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0102 — Information Outline

- **Status:** Approved
- **Description:** Filled "information-outline" symbol used in the IOU Droid interface.
- **Tags:** information, outline, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 290–295; bundle resource ID `IC-0102`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `information-outline` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0103 — Loading

- **Status:** Approved
- **Description:** Filled "loading" symbol used in the IOU Droid interface.
- **Tags:** loading, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 297–302; bundle resource ID `IC-0103`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `loading` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0104 — Package Variant

- **Status:** Approved
- **Description:** Filled "package-variant" symbol used in the IOU Droid interface.
- **Tags:** package, variant, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 304–309; bundle resource ID `IC-0104`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `package-variant` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0105 — Radiobox Blank

- **Status:** Approved
- **Description:** Filled "radiobox-blank" symbol used in the IOU Droid interface.
- **Tags:** radiobox, blank, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 311–316; bundle resource ID `IC-0105`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `radiobox-blank` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0106 — Radiobox Marked

- **Status:** Approved
- **Description:** Filled "radiobox-marked" symbol used in the IOU Droid interface.
- **Tags:** radiobox, marked, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 318–323; bundle resource ID `IC-0106`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `radiobox-marked` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0107 — Shape Outline

- **Status:** Approved
- **Description:** Filled "shape-outline" symbol used in the IOU Droid interface.
- **Tags:** shape, outline, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 325–330; bundle resource ID `IC-0107`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `shape-outline` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0108 — Swap Horizontal

- **Status:** Approved
- **Description:** Filled "swap-horizontal" symbol used in the IOU Droid interface.
- **Tags:** swap, horizontal, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 332–337; bundle resource ID `IC-0108`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `swap-horizontal` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0109 — Theme Light Dark

- **Status:** Approved
- **Description:** Filled "theme-light-dark" symbol used in the IOU Droid interface.
- **Tags:** theme, light, dark, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 339–344; bundle resource ID `IC-0109`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `theme-light-dark` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

### IC-0110 — View Dashboard Outline

- **Status:** Approved
- **Description:** Filled "view-dashboard-outline" symbol used in the IOU Droid interface.
- **Tags:** view, dashboard, outline, material-design-icons, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 346–351; bundle resource ID `IC-0110`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Source / creation:** Unmodified `view-dashboard-outline` icon from Material Design Icons (`@mdi/svg` 7.4.47).
- **Licence / attribution:** Pictogrammers Free License; icons under Apache License 2.0.
- **Project association:** IOU Droid.

## Background assets

_No registered background assets yet._

## Font assets

_No registered font assets yet._

## Illustration assets

_No registered illustration assets yet._

## UI component assets

_No registered UI component assets yet._

## Sound assets

_No registered sound assets yet._

## Project-specific bundles

### IOU Droid icon collection
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Contents:** 50 individually indexed SVG drawings, IC-0052–IC-0078 and IC-0088–IC-0110.
- **Project README:** `resources/projects/iou-droid/README.md`.
- **Launcher image:** IC-0051.


---

## Entry templates

Copy the appropriate template into its category section. Replace every placeholder with verified information; remove fields that genuinely do not apply rather than inventing values.

### Standalone resource template

```markdown
### IC-0001 — Resource name

- **Status:** Approved
- **Description:** What it is and what it does.
- **Tags:** tag-one, tag-two, synonym
- **Repository path:** `resources/icons/svg/resource-name.svg`
- **Internal location:** Entire file (standalone asset)
- **Format:** SVG
- **Technical details:** viewBox, dimensions, colour, platform notes, etc.
- **Source / creation:** Original source or how it was created.
- **Licence / attribution:** Known licence or "Not established; verify before external distribution."
- **Usage notes:** Integration notes and constraints.
- **Related assets:** None, or linked asset IDs.
- **Project associations:** None, or project names.
```

### Multi-asset collection item template

```markdown
### IC-0002 — Resource name

- **Status:** Approved
- **Description:** What this individual item represents.
- **Tags:** tag-one, tag-two, synonym
- **Repository path:** `resources/icons/collections/collection-name.txt`
- **Internal location:** Lines 25–48; bundle marker `RESOURCE: IC-0002`.
- **Image region:** Not applicable to text/vector bundles; use only for raster image collections.
- **Format:** SVG (item format; stored inside a mixed-format text bundle)
- **Technical details:** Per-item dimensions/viewBox/colour as applicable.
- **Source / creation:** Original source or how it was created.
- **Licence / attribution:** Known licence or verification note.
- **Usage notes:** Extract the content between this resource's `BEGIN-CONTENT` and `END-CONTENT` markers; interpret it using the declared item format.
- **Related assets:** Other IDs in the same collection.
- **Project associations:** None, or project names.
```

**Important:** The catalogue's `Format` field describes the individual resource, not the container file. The repository path ending in `.txt` identifies the neutral collection bundle. Each item must record its own declared format and exact internal locator.
 
### Binary resource template

For binary files, line numbers do not apply. Record the exact path and useful file metadata instead. For each item inside a raster collection, add an **Image region** field with the crop rectangle in source-image pixels (`x`, `y`, `width`, `height`), measured from the top-left origin. Also record the full source image dimensions in Technical details. Use one catalogue entry and permanent ID per independently retrievable item, even though several entries may point to the same image file.

```markdown
### IC-0079 — Grid Layout

- **Status:** Approved
- **Description:** A four-panel grid symbol for the main resource browsing view.
- **Tags:** grid, layout, browse, library, lucide, resource-library-browser-app
- **Repository path:** `resources/icons/collections/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 3–23; bundle marker `RESOURCE: IC-0079`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0080 — Pencil Ruler

- **Status:** Approved
- **Description:** A pencil and ruler symbol for the SVG editing workspace.
- **Tags:** pencil-ruler, editor, design, svg, lucide, resource-library-browser-app
- **Repository path:** `resources/icons/collections/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 25–47; bundle marker `RESOURCE: IC-0080`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0081 — Image

- **Status:** Approved
- **Description:** A framed landscape symbol for image resources and previews.
- **Tags:** image, picture, preview, raster, lucide, resource-library-browser-app
- **Repository path:** `resources/icons/collections/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 49–68; bundle marker `RESOURCE: IC-0081`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0082 — Arrow Down

- **Status:** Approved
- **Description:** A downward arrow for download and sorting actions.
- **Tags:** arrow-down, download, sort, lucide, resource-library-browser-app
- **Repository path:** `resources/icons/collections/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 70–88; bundle marker `RESOURCE: IC-0082`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0083 — GitHub

- **Status:** Approved
- **Description:** The GitHub Octocat mark for repository connection and source controls.
- **Tags:** github, repository, source-control, account, lucide, resource-library-browser-app
- **Repository path:** `resources/icons/collections/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 90–108; bundle marker `RESOURCE: IC-0083`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0084 — Smartphone

- **Status:** Approved
- **Description:** A phone outline for device and Android-related settings.
- **Tags:** smartphone, phone, android, device, lucide, resource-library-browser-app
- **Repository path:** `resources/icons/collections/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 110–128; bundle marker `RESOURCE: IC-0084`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0085 — Refresh CW

- **Status:** Approved
- **Description:** A pair of circular arrows for library update and refresh.
- **Tags:** refresh-cw, refresh, update, sync, lucide, resource-library-browser-app
- **Repository path:** `resources/icons/collections/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 130–150; bundle marker `RESOURCE: IC-0085`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0086 — Share

- **Status:** Approved
- **Description:** An upward arrow from a tray for sharing and exporting resources.
- **Tags:** share, export, send, lucide, resource-library-browser-app
- **Repository path:** `resources/icons/collections/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 152–171; bundle marker `RESOURCE: IC-0086`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0087 — Pencil (Lucide)

- **Status:** Approved
- **Description:** A diagonal pencil with a defined tip and eraser, used for editing and modification actions in the Resource Library Browser App.
- **Tags:** pencil, edit, modify, editor, lucide, svg, resource-library-browser-app
- **Repository path:** `resources/icons/collections/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 174–192; bundle marker `RESOURCE: IC-0087`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native Lucide geometry.
- **Source / creation:** Unmodified icon source from Lucide v0.456.0, retrieved from the official `lucide-icons/lucide` repository at tag `0.456.0`.
- **Licence / attribution:** Lucide ISC License; see `resources/icons/LUCIDE-LICENSE.txt`. Copyright attribution is retained in that licence file.
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. This is the Lucide outline pencil drawing and is distinct from the filled Material Design pencil (IC-0068).
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection); IC-0068 is a different pencil drawing.
- **Project associations:** Resource Library Browser App.

### BG-0001 — Resource name

- **Status:** Approved
- **Description:** What it contains and intended use.
- **Tags:** tag-one, tag-two
- **Repository path:** `resources/backgrounds/resource-name.png`
- **Internal location:** Binary file; no line range. For a collection image, record the exact source-pixel crop rectangle: `x=0, y=0, width=128, height=128` (origin at top-left; width/height are pixel extents).
- **Image region:** `x=0, y=0, width=128, height=128` (omit for a standalone image; required for each item inside a raster collection).
- **Format:** PNG
- **Technical details:** Pixel dimensions, colour profile if known, transparency, file size.
- **Source / creation:** Original source or how it was created.
- **Licence / attribution:** Known licence or verification note.
- **Usage notes:** Scaling/cropping/platform constraints.
- **Related assets:** Related IDs, if any.
- **Project associations:** None, or project names.
```

## Catalogue maintenance rules

1. Keep entries sorted by asset ID within each category.
2. Never reuse an ID or silently remove an existing entry.
3. Every independent item inside a collection gets its own entry.
4. Every entry must point to a real, committed repository path.
5. For collection files, record exact line ranges and stable markers or element identifiers.
6. Recalculate affected line ranges whenever a text file changes.
7. For multiple equivalent representations of one design, list every file under the same ID. Use separate IDs for materially different designs or independently selectable variants.
8. When a resource is superseded or deprecated, retain its entry, update its status, and link to the recommended replacement.
9. Keep historical revisions findable; clearly identify the current recommended revision.
10. Keep the CHANGELOG concise. Do not duplicate full catalogue entries there.
