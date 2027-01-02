# Resource Catalogue

**Purpose:** The single authoritative index of every individually retrievable resource in this repository. This file remains one catalogue; it is not split into category files. The root README is the operating manual and the CHANGELOG is the append-only activity history.

A resource is registered only when its source file exists, its permanent ID has one catalogue entry, and the entry points to the exact current source.

## How to search

Search by permanent ID, name, synonyms, tags, category, format or project association. Follow **Repository path** to the source file. For a bundled item, use **Internal location** and its permanent resource ID to select the correct section. Never assume the first item in a bundle is the requested item.

## Status definitions

- **Approved** — accepted for normal reuse.
- **Experimental** — retained for evaluation; not yet approved for normal use.
- **Superseded** — retained for history, but a newer recommended resource or revision exists.
- **Deprecated** — retained but should not be selected for new work unless specifically requested.

Status never authorizes deletion. Old resources and revisions remain in the repository.

## Permanent ID conventions

IDs identify individual resources and are permanent. They are never reused:
- `IC-####` — icons
- `BG-####` — backgrounds
- `FN-####` — fonts
- `IL-####` — illustrations
- `UI-####` — UI components
- `SD-####` — sounds

Assign the next unused number for the relevant prefix. A bundle has no ID of its own; every independently retrievable item inside it has its own ID and entry.

## Catalogue entries

Each actual resource has exactly one heading and one entry. Entries are sorted by permanent ID in ascending order within the category. Templates at the end use placeholders and must never be copied with placeholder IDs or names.

## Icon assets

### IC-0001 — Reset (Neon)

- **Status:** Approved
- **Description:** Neon-green reset/refresh symbol with a circular return arrow and integrated arrowhead.
- **Tags:** reset, refresh, restart, reload, circular-arrow, neon, green, svg
- **Repository path:** `resources/icons/svg/20261215T191733Z (reset-neon).svg`
- **Internal location:** Standalone SVG; complete asset is lines 1–30.
- **Format:** SVG
- **Technical details:** `viewBox="0 0 100 100"`; nominal dimensions 96 × 96; fill `#39FF14`; SVG Gaussian-blur glow filter with `stdDeviation="3"`. The filter expands beyond the nominal icon bounds.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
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
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use this SVG as the canonical source for the outline-arrow variant. Preserve both path geometries, stroke widths, rounded line styling, and glow. Do not convert the arrow into a filled shape.
- **Related assets:** IC-0001 — Reset (Neon), the filled-arrow variant.
- **Project associations:** Reset control exploration for Full-Screen Clock; reusable across projects.

### IC-0003 — BMI Calculator Mark

- **Status:** Approved
- **Description:** Minimal circular BMI identity mark combining a central height scale and balanced measurement ticks.
- **Tags:** bmi, calculator, scale, measurement, app-icon, green, svg
- **Repository path:** `resources/projects/bmi-calculator/icons/bmi-calculator.svg`
- **Internal location:** Lines 4–9; markers `ASSET: IC-0003 START/END`; group ID `IC-0003`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox per icon; stroke `#16865B`, width 1.8, rounded caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the marked group for standalone use. The Android launcher uses a related, separately catalogued vector (IC-0008).
- **Related assets:** IC-0004 through IC-0007.
- **Project associations:** BMI Calculator.

### IC-0004 — Metric

- **Status:** Approved
- **Description:** Measuring-scale icon representing metric height entry.
- **Tags:** metric, centimetres, ruler, measurement, bmi, svg
- **Repository path:** `resources/projects/bmi-calculator/icons/bmi-calculator.svg`
- **Internal location:** Lines 10–14; markers `ASSET: IC-0004 START/END`; group ID `IC-0004`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; stroke `#16865B`, width 1.8.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the marked group for standalone use.
- **Related assets:** IC-0003, IC-0005, IC-0006.
- **Project associations:** BMI Calculator.

### IC-0005 — Imperial

- **Status:** Approved
- **Description:** Inch-marked ruler icon representing feet-and-inches height entry.
- **Tags:** imperial, feet, inches, ruler, measurement, bmi, svg
- **Repository path:** `resources/projects/bmi-calculator/icons/bmi-calculator.svg`
- **Internal location:** Lines 15–20; markers `ASSET: IC-0005 START/END`; group ID `IC-0005`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; stroke `#16865B`, width 1.8.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the marked group for standalone use.
- **Related assets:** IC-0003, IC-0004, IC-0006.
- **Project associations:** BMI Calculator.

### IC-0006 — Hybrid

- **Status:** Approved
- **Description:** Combined measurement arrows representing feet/inches height with metric weight.
- **Tags:** hybrid, mixed-units, measurement, bmi, svg
- **Repository path:** `resources/projects/bmi-calculator/icons/bmi-calculator.svg`
- **Internal location:** Lines 21–26; markers `ASSET: IC-0006 START/END`; group ID `IC-0006`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; stroke `#16865B`, width 1.8.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the marked group for standalone use.
- **Related assets:** IC-0003, IC-0004, IC-0005.
- **Project associations:** BMI Calculator.

### IC-0007 — Information

- **Status:** Approved
- **Description:** Simple outlined information symbol for the compact About action.
- **Tags:** information, about, help, circle-i, bmi, svg
- **Repository path:** `resources/projects/bmi-calculator/icons/bmi-calculator.svg`
- **Internal location:** Lines 27–32; markers `ASSET: IC-0007 START/END`; group ID `IC-0007`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; stroke `#16865B`, width 1.8.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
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
- **Creation method:** Native Android Vector Drawable XML; vector paths and viewport retained.
- **Revision:** v1 (current).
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
- **Creation method:** Native Android Vector Drawable XML; vector paths and viewport retained.
- **Revision:** v1 (current).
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
- **Creation method:** Native Android Vector Drawable XML; vector paths and viewport retained.
- **Revision:** v1 (current).
- **Usage notes:** The source stroke is white and is intended to be tinted by the Android UI as needed. Preserve the path geometry and rounded stroke styling.
- **Related assets:** None registered.
- **Project associations:** Password Generator; reusable refresh/regenerate control.

### IC-0011 — Shopping Cart

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** shopping cart, trolley, basket, purchase, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 4–10; markers `ASSET: IC-0011 START/END`; symbol ID `ic-0011-shopping-cart`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0011-shopping-cart` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0012 — Archive

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** archive, archived lists, history, storage, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 11–17; markers `ASSET: IC-0012 START/END`; symbol ID `ic-0012-archive`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0012-archive` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0013 — Library

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** library, item library, collection, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 18–25; markers `ASSET: IC-0013 START/END`; symbol ID `ic-0013-library`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0013-library` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0014 — Check Circle

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** check-circle-2, completed, done, checked, purchased, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 26–31; markers `ASSET: IC-0014 START/END`; symbol ID `ic-0014-circle-check`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. Rendered in this conversation using the `check-circle-2` alias.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0014-circle-check` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0015 — Circle

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** unchecked, incomplete, item status, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 32–36; markers `ASSET: IC-0015 START/END`; symbol ID `ic-0015-circle`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0015-circle` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0016 — More Vertical

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** more-vertical, overflow, options, menu, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 37–43; markers `ASSET: IC-0016 START/END`; symbol ID `ic-0016-ellipsis-vertical`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. Rendered in this conversation using the `more-vertical` alias.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0016-ellipsis-vertical` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0017 — Plus Circle

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** plus-circle, add, create, new item, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 44–50; markers `ASSET: IC-0017 START/END`; symbol ID `ic-0017-circle-plus`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. Rendered in this conversation using the `plus-circle` alias.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0017-circle-plus` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0018 — Search

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** search, find, filter, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 51–56; markers `ASSET: IC-0018 START/END`; symbol ID `ic-0018-search`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0018-search` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0019 — Chevron Right

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** chevron-right, navigation, forward, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 57–61; markers `ASSET: IC-0019 START/END`; symbol ID `ic-0019-chevron-right`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0019-chevron-right` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0020 — Copy

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** copy, duplicate, clone, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 62–67; markers `ASSET: IC-0020 START/END`; symbol ID `ic-0020-copy`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0020-copy` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0021 — Calendar Days

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** calendar-days, date, schedule, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 68–73; markers `ASSET: IC-0021 START/END`; symbol ID `ic-0021-calendar-days`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0021-calendar-days` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0022 — Pin

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** pin, pinned, favourite, keep at top, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 74–78; markers `ASSET: IC-0022 START/END`; symbol ID `ic-0022-pin`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0022-pin` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0023 — Undo

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** undo-2, undo, restore, reverse, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 79–83; markers `ASSET: IC-0023 START/END`; symbol ID `ic-0023-undo-2`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0023-undo-2` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy; Fast Notepad.

### IC-0024 — Shopping Basket

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** shopping-basket, shopping, basket, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 84–88; markers `ASSET: IC-0024 START/END`; symbol ID `ic-0024-shopping-basket`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0024-shopping-basket` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0025 — Close

- **Status:** Approved- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** x, close, cancel, dismiss, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 89–93; markers `ASSET: IC-0025 START/END`; symbol ID `ic-0025-x`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0025-x` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0026 — Plus

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** plus, add, create, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 94–98; markers `ASSET: IC-0026 START/END`; symbol ID `ic-0026-plus`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0026-plus` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0027 — Arrow Up Circle

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** arrow-up-circle, submit, send, add item, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 99–103; markers `ASSET: IC-0027 START/END`; symbol ID `ic-0027-circle-arrow-up`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins. Rendered in this conversation using the `arrow-up-circle` alias.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0027-circle-arrow-up` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0028 — Trash

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** trash-2, delete, remove, bin, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 104–108; markers `ASSET: IC-0028 START/END`; symbol ID `ic-0028-trash-2`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0028-trash-2` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0029 — Minus

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** minus, decrease, decrement, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 109–113; markers `ASSET: IC-0029 START/END`; symbol ID `ic-0029-minus`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0029-minus` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
- **Related assets:** None registered.
- **Project associations:** Things to Buy.

### IC-0030 — List

- **Status:** Approved
- **Description:** outline icon selected for the Things to Buy interface concepts.
- **Tags:** list, lists, shopping lists, things-to-buy, svg, outline
- **Repository path:** `resources/projects/things-to-buy/icons/things-to-buy-icons.svg`
- **Internal location:** Lines 114–118; markers `ASSET: IC-0030 START/END`; symbol ID `ic-0030-list`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; 24 × 24 nominal dimensions; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the `<symbol>` with ID `ic-0030-list` for standalone SVG or Android Vector Drawable use. Preserve its 24 × 24 viewBox and native SVG geometry.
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
- **Creation method:** Native Android Vector Drawable XML; vector paths and viewport retained.
- **Revision:** v1 (current).
- **Usage notes:** Use the standalone Android Vector Drawable XML directly as a native Android drawable resource. This entry is separate from IC-0011, the native SVG outline shopping-cart interface icon.
- **Related assets:** IC-0011 — Shopping Cart.
- **Project associations:** Things to Buy.

### IC-0032 — KeyStore Generator A-Lock (Initial, Left-Facing Key)

- **Status:** Superseded
- **Description:** Initial custom KeyStore Generator launcher mark. The capital A forms the padlock body, with the first key orientation extending from the keyhole area toward the left.
- **Tags:** key-store-generator, keystore, launcher-icon, app-icon, padlock, letter-a, key, android, vector-drawable, initial-design
- **Repository path:** `resources/projects/key-store-generator/icons/keystore-generator-icons.txt`
- **Internal location:** Lines 3–24; bundle resource ID `IC-0032`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a neutral mixed-format text bundle.
- **Technical details:** 108dp × 108dp; 108 × 108 viewport. Deep-green background (`#071D13`, with `#0B2A1C` overlay), off-white A/lock body (`#EAF5EE`), green lock-base/key details (`#176B48`, `#48D995`). The A's triangular counter and the dark integrated keyhole overlap form the distinctive lock identity.
- **Creation method:** Native Android Vector Drawable XML; vector paths and viewport retained.
- **Revision:** v1 (current retained source for this historical design; IC-0033 is a distinct approved successor design).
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
- **Creation method:** Native Android Vector Drawable XML; vector paths and viewport retained.
- **Revision:** v1 (current).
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
- **Creation method:** Native Android Vector Drawable XML; vector paths and viewport retained.
- **Revision:** v1 (current).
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
- **Creation method:** Native Android Vector Drawable XML; vector paths and viewport retained.
- **Revision:** v1 (current).
- **Usage notes:** Use for the App name prefix control. The arrow points into the beginning of the document/text mark.
- **Related assets:** IC-0036 and IC-0037.
- **Project associations:** KeyStore Generator Android app.

### IC-0036 — KeyStore Generator Automatic Naming

- **Status:** Approved
- **Description:** Document/text mark paired with an automation spark, representing automatically generated names without a refresh/reload metaphor.
- **Tags:** key-store-generator, automatic, auto-name, filename, alias, automation, document, android, vector-drawable
- **Repository path:** `resources/icons/android-vector/20261221T010500Z (automatic-naming-v2).xml`
- **Internal location:** Current v2 is a standalone Android Vector Drawable XML file (entire file); previous v1 is bundle item IC-0036 at lines 80–110 in the project icon bundle.
- **Format:** Android Vector Drawable XML (current v2 is standalone; previous v1 is retained in a neutral text bundle).
- **Technical details:** 24dp nominal size; 64 × 64 viewport; transparent fill; green (`#48D995`) strokes. In v2, the small plus mark is shifted 3 viewport units left (horizontal centre 45.5 instead of 48.5) to align more naturally beneath the automation spark.
- **Creation method:** Native Android Vector Drawable XML; vector paths and viewport retained.
- **Revision:** v2 (current); v1 is retained unchanged at the previous revision path.
- **Usage notes:** Use v2 for both Auto file name and Auto alias name controls. v1 is retained for historical comparison; identical meaning warrants one reusable asset ID.
- **Related assets:** IC-0035 and IC-0037.
- **Project associations:** KeyStore Generator Android app.
- **Previous revision path:** `resources/projects/key-store-generator/icons/keystore-generator-icons.txt` (bundle item IC-0036; revision v1)

### IC-0037 — KeyStore Generator Add to Name

- **Status:** Approved
- **Description:** Document outline with a plus sign, representing additional text appended to a generated name.
- **Tags:** key-store-generator, add, suffix, append, filename, alias, document, plus, android, vector-drawable
- **Repository path:** `resources/projects/key-store-generator/icons/keystore-generator-icons.txt`
- **Internal location:** Lines 112–130; bundle resource ID `IC-0037`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a neutral text bundle.
- **Technical details:** 24dp nominal size; 64 × 64 viewport; transparent fill; green (`#48D995`) 3-unit strokes.
- **Creation method:** Native Android Vector Drawable XML; vector paths and viewport retained.
- **Revision:** v1 (current).
- **Usage notes:** Shared by File suffix and Alias suffix controls. Keep the plus sign in the icon only; labels should read File suffix and Alias suffix.
- **Related assets:** IC-0035 and IC-0036.
- **Project associations:** KeyStore Generator Android app.

### IC-0038 — Key Round

- **Status:** Approved
- **Description:** A key symbol in a circular bow, used for key and credential actions.
- **Tags:** key, key-round, keystore, credential, security, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 3–10; bundle marker `RESOURCE: IC-0038`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0039 — Folder Key

- **Status:** Approved
- **Description:** A folder combined with a key, used for managed keystore collections.
- **Tags:** folder, key, folder-key, keystore, storage, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 12–19; bundle marker `RESOURCE: IC-0039`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0040 — Archive

- **Status:** Approved
- **Description:** An archive box symbol, used for backup and restore operations.
- **Tags:** archive, backup, restore, storage, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 21–28; bundle marker `RESOURCE: IC-0040`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0041 — File Input

- **Status:** Approved
- **Description:** A document with an inward arrow, used for importing an existing file.
- **Tags:** file, import, file-input, upload, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 30–37; bundle marker `RESOURCE: IC-0041`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0042 — Sliders Horizontal

- **Status:** Approved
- **Description:** Horizontal adjustment sliders, used for generation defaults and preferences.
- **Tags:** sliders, preferences, defaults, adjustments, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 39–46; bundle marker `RESOURCE: IC-0042`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0043 — Settings

- **Status:** Approved
- **Description:** A gear symbol, used to open application settings.
- **Tags:** settings, gear, configuration, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 48–55; bundle marker `RESOURCE: IC-0043`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0044 — Palette

- **Status:** Approved
- **Description:** A painter's palette, used for appearance and theme settings.
- **Tags:** palette, appearance, theme, colour, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 57–64; bundle marker `RESOURCE: IC-0044`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0045 — Folder

- **Status:** Approved
- **Description:** A folder symbol, used for storage location and directory actions.
- **Tags:** folder, directory, location, storage, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 66–73; bundle marker `RESOURCE: IC-0045`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0046 — Info

- **Status:** Approved
- **Description:** An information symbol, used for app information and About.
- **Tags:** info, information, about, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 75–82; bundle marker `RESOURCE: IC-0046`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0047 — History

- **Status:** Approved
- **Description:** A clock with a return arrow, used for version history and changelog.
- **Tags:** history, changelog, recent, timeline, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 84–91; bundle marker `RESOURCE: IC-0047`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0048 — Notebook Pen

- **Status:** Approved
- **Description:** A notebook with a pen, used for the future personal text editor concept.
- **Tags:** notebook, pen, editor, notes, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 93–100; bundle marker `RESOURCE: IC-0048`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0049 — Shield Check

- **Status:** Approved
- **Description:** A shield with a check mark, used for security and protection concepts.
- **Tags:** shield, check, security, protection, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 102–109; bundle marker `RESOURCE: IC-0049`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0050 — Chevron Right

- **Status:** Approved
- **Description:** A right-facing chevron, used as a compact navigation/disclosure indicator.
- **Tags:** chevron, right, navigation, disclosure, svg, navigation, key-store-generator
- **Repository path:** `resources/projects/key-store-generator/icons/navigation-icons.txt`
- **Internal location:** Lines 111–118; bundle marker `RESOURCE: IC-0050`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. These icons were selected for KeyStore Generator navigation/settings concepts and may be reused elsewhere.
- **Related assets:** IC-0038–IC-0050 (same coordinated icon collection).
- **Project associations:** KeyStore Generator; future Personal Text Editor and Password Manager concepts where appropriate.

### IC-0051 — Personal IOU Manager Launcher Icon

- **Status:** Approved
- **Description:** Square launcher artwork for the IOU Droid application.
- **Tags:** personal-iou-manager-launcher-icon, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/20261222T120000Z (personal-iou-manager-launcher).png`
- **Internal location:** Standalone PNG image; entire file.
- **Format:** PNG
- **Technical details:** PNG raster launcher artwork; original pixel dimensions are preserved and checked from the file header.
- **Creation method:** Native raster image source; original pixel data retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as the IOU Droid launcher artwork. Preserve original image proportions; preview scaling is display-only.- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0052 — Arrow Left

- **Status:** Approved
- **Description:** Icon representing Arrow Left, used in IOU Droid interface.
- **Tags:** arrow-left, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 3–8; bundle resource ID `IC-0052`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0053 — Magnify

- **Status:** Approved
- **Description:** Icon representing Magnify, used in IOU Droid interface.
- **Tags:** magnify, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 10–15; bundle resource ID `IC-0053`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0054 — Close Circle

- **Status:** Approved
- **Description:** Icon representing Close Circle, used in IOU Droid interface.
- **Tags:** close-circle, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 17–22; bundle resource ID `IC-0054`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0055 — Account Search Outline

- **Status:** Approved
- **Description:** Icon representing Account Search Outline, used in IOU Droid interface.
- **Tags:** account-search-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 24–29; bundle resource ID `IC-0055`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0056 — Pencil Outline

- **Status:** Approved
- **Description:** Icon representing Pencil Outline, used in IOU Droid interface.
- **Tags:** pencil-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 31–36; bundle resource ID `IC-0056`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0057 — Trash Can Outline

- **Status:** Approved
- **Description:** Icon representing Trash Can Outline, used in IOU Droid interface.
- **Tags:** trash-can-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 38–43; bundle resource ID `IC-0057`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0058 — Alert Circle

- **Status:** Approved
- **Description:** Icon representing Alert Circle, used in IOU Droid interface.
- **Tags:** alert-circle, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 45–50; bundle resource ID `IC-0058`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0059 — Check Circle

- **Status:** Approved
- **Description:** Icon representing Check Circle, used in IOU Droid interface.
- **Tags:** check-circle, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 52–57; bundle resource ID `IC-0059`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0060 — Calendar Month Outline

- **Status:** Approved
- **Description:** Icon representing Calendar Month Outline, used in IOU Droid interface.
- **Tags:** calendar-month-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 59–64; bundle resource ID `IC-0060`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0061 — Calendar Clock Outline

- **Status:** Approved
- **Description:** Icon representing Calendar Clock Outline, used in IOU Droid interface.
- **Tags:** calendar-clock-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 66–71; bundle resource ID `IC-0061`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0062 — Calendar Alert Outline

- **Status:** Approved
- **Description:** Icon representing Calendar Alert Outline, used in IOU Droid interface.
- **Tags:** calendar-alert-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 73–78; bundle resource ID `IC-0062`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0063 — Account Multiple Outline

- **Status:** Approved
- **Description:** Icon representing Account Multiple Outline, used in IOU Droid interface.
- **Tags:** account-multiple-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 80–85; bundle resource ID `IC-0063`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0064 — History

- **Status:** Approved
- **Description:** Icon representing History, used in IOU Droid interface.
- **Tags:** history, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 87–92; bundle resource ID `IC-0064`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0065 — Close

- **Status:** Approved
- **Description:** Icon representing Close, used in IOU Droid interface.
- **Tags:** close, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 94–99; bundle resource ID `IC-0065`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0066 — Chevron Left

- **Status:** Approved
- **Description:** Icon representing Chevron Left, used in IOU Droid interface.
- **Tags:** chevron-left, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 101–106; bundle resource ID `IC-0066`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0067 — Chevron Right

- **Status:** Approved
- **Description:** Icon representing Chevron Right, used in IOU Droid interface.
- **Tags:** chevron-right, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 108–113; bundle resource ID `IC-0067`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0068 — Pencil

- **Status:** Approved
- **Description:** Icon representing Pencil, used in IOU Droid interface.
- **Tags:** pencil, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 115–120; bundle resource ID `IC-0068`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0069 — Arrow Left Right

- **Status:** Approved
- **Description:** Icon representing Arrow Left Right, used in IOU Droid interface.
- **Tags:** arrow-left-right, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 122–127; bundle resource ID `IC-0069`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0070 — Package Check

- **Status:** Approved
- **Description:** Icon representing Package Check, used in IOU Droid interface.
- **Tags:** package-check, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 129–134; bundle resource ID `IC-0070`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0071 — Contacts Outline

- **Status:** Approved
- **Description:** Icon representing Contacts Outline, used in IOU Droid interface.
- **Tags:** contacts-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 136–141; bundle resource ID `IC-0071`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0072 — Account Plus Outline

- **Status:** Approved
- **Description:** Icon representing Account Plus Outline, used in IOU Droid interface.
- **Tags:** account-plus-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 143–148; bundle resource ID `IC-0072`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0073 — Backup Restore

- **Status:** Approved
- **Description:** Icon representing Backup Restore, used in IOU Droid interface.
- **Tags:** backup-restore, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 150–155; bundle resource ID `IC-0073`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0074 — File Import Outline

- **Status:** Approved
- **Description:** Icon representing File Import Outline, used in IOU Droid interface.
- **Tags:** file-import-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 157–162; bundle resource ID `IC-0074`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0075 — File Export Outline

- **Status:** Approved
- **Description:** Icon representing File Export Outline, used in IOU Droid interface.
- **Tags:** file-export-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 164–169; bundle resource ID `IC-0075`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0076 — Folder Cog Outline

- **Status:** Approved
- **Description:** Icon representing Folder Cog Outline, used in IOU Droid interface.
- **Tags:** folder-cog-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 171–176; bundle resource ID `IC-0076`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0077 — Delete Outline

- **Status:** Approved
- **Description:** Icon representing Delete Outline, used in IOU Droid interface.
- **Tags:** delete-outline, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 178–183; bundle resource ID `IC-0077`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0078 — Lock

- **Status:** Approved
- **Description:** Icon representing Lock, used in IOU Droid interface.
- **Tags:** lock, icon, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 185–190; bundle resource ID `IC-0078`.- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0079 — Grid Layout

- **Status:** Approved
- **Description:** A four-panel grid symbol for the main resource browsing view.
- **Tags:** grid, layout, browse, library, resource-library-browser-app
- **Repository path:** `resources/projects/rl-browser/icons/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 3–23; bundle marker `RESOURCE: IC-0079`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0080 — Pencil Ruler

- **Status:** Approved
- **Description:** A pencil and ruler symbol for the SVG editing workspace.
- **Tags:** pencil-ruler, editor, design, svg, resource-library-browser-app
- **Repository path:** `resources/projects/rl-browser/icons/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 25–47; bundle marker `RESOURCE: IC-0080`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0081 — Image

- **Status:** Approved
- **Description:** A framed landscape symbol for image resources and previews.
- **Tags:** image, picture, preview, raster, resource-library-browser-app
- **Repository path:** `resources/projects/rl-browser/icons/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 49–68; bundle marker `RESOURCE: IC-0081`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0082 — Arrow Down

- **Status:** Approved
- **Description:** A downward arrow for download and sorting actions.
- **Tags:** arrow-down, download, sort, resource-library-browser-app
- **Repository path:** `resources/projects/rl-browser/icons/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 70–88; bundle marker `RESOURCE: IC-0082`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0083 — GitHub

- **Status:** Approved
- **Description:** The GitHub Octocat mark for repository connection and source controls.
- **Tags:** github, repository, source-control, account, resource-library-browser-app
- **Repository path:** `resources/projects/rl-browser/icons/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 90–108; bundle marker `RESOURCE: IC-0083`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0084 — Smartphone

- **Status:** Approved
- **Description:** A phone outline for device and Android-related settings.
- **Tags:** smartphone, phone, android, device, resource-library-browser-app
- **Repository path:** `resources/projects/rl-browser/icons/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 110–128; bundle marker `RESOURCE: IC-0084`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0085 — Refresh CW

- **Status:** Approved
- **Description:** A pair of circular arrows for library update and refresh.
- **Tags:** refresh-cw, refresh, update, sync, resource-library-browser-app
- **Repository path:** `resources/projects/rl-browser/icons/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 130–150; bundle marker `RESOURCE: IC-0085`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0086 — Share

- **Status:** Approved
- **Description:** An upward arrow from a tray for sharing and exporting resources.
- **Tags:** share, export, send, resource-library-browser-app
- **Repository path:** `resources/projects/rl-browser/icons/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 152–171; bundle marker `RESOURCE: IC-0086`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. Selected for the Resource Library Browser App proposal; reusable by other projects.
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection).
- **Project associations:** Resource Library Browser App.

### IC-0087 — Pencil (Outline)

- **Status:** Approved
- **Description:** A diagonal pencil with a defined tip and eraser, used for editing and modification actions in the Resource Library Browser App.
- **Tags:** pencil, edit, modify, editor, svg, resource-library-browser-app
- **Repository path:** `resources/projects/rl-browser/icons/resource-library-browser-app-icons.txt`
- **Internal location:** Lines 174–192; bundle marker `RESOURCE: IC-0087`.
- **Format:** SVG (stored inside a neutral mixed-format text bundle)
- **Technical details:** 24 × 24 viewBox; 2-unit stroke; rounded line caps and joins; `currentColor` stroke; native vector geometry.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Extract the SVG between this item's `BEGIN-CONTENT` and `END-CONTENT` markers. Set stroke colour through the consuming UI. This is the native SVG outline pencil drawing and is distinct from the filled Material Design pencil (IC-0068).
- **Related assets:** IC-0079–IC-0086 (same coordinated icon collection); IC-0068 is a different pencil drawing.
- **Project associations:** Resource Library Browser App.

### IC-0088 — Account Clock Outline

- **Status:** Approved
- **Description:** Filled "account-clock-outline" symbol used in the IOU Droid interface.
- **Tags:** account, clock, outline, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 192–197; bundle resource ID `IC-0088`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0089 — Account Group Outline

- **Status:** Approved
- **Description:** Filled "account-group-outline" symbol used in the IOU Droid interface.
- **Tags:** account, group, outline, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 199–204; bundle resource ID `IC-0089`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0090 — Account Outline

- **Status:** Approved
- **Description:** Filled "account-outline" symbol used in the IOU Droid interface.
- **Tags:** account, outline, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 206–211; bundle resource ID `IC-0090`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0091 — Arrow Bottom Left

- **Status:** Approved
- **Description:** Filled "arrow-bottom-left" symbol used in the IOU Droid interface.
- **Tags:** arrow, bottom, left, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 213–218; bundle resource ID `IC-0091`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0092 — Arrow Top Right

- **Status:** Approved
- **Description:** Filled "arrow-top-right" symbol used in the IOU Droid interface.
- **Tags:** arrow, top, right, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 220–225; bundle resource ID `IC-0092`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0093 — Arrow U Left Top

- **Status:** Approved
- **Description:** Filled "arrow-u-left-top" symbol used in the IOU Droid interface.
- **Tags:** arrow, u, left, top, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 227–232; bundle resource ID `IC-0093`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0094 — Cash

- **Status:** Approved
- **Description:** Filled "cash" symbol used in the IOU Droid interface.
- **Tags:** cash, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 234–239; bundle resource ID `IC-0094`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0095 — Cash Multiple

- **Status:** Approved
- **Description:** Filled "cash-multiple" symbol used in the IOU Droid interface.
- **Tags:** cash, multiple, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 241–246; bundle resource ID `IC-0095`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0096 — Checkbox Blank Outline

- **Status:** Approved
- **Description:** Filled "checkbox-blank-outline" symbol used in the IOU Droid interface.
- **Tags:** checkbox, blank, outline, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 248–253; bundle resource ID `IC-0096`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0097 — Checkbox Marked

- **Status:** Approved
- **Description:** Filled "checkbox-marked" symbol used in the IOU Droid interface.
- **Tags:** checkbox, marked, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 255–260; bundle resource ID `IC-0097`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0098 — Cog Outline

- **Status:** Approved
- **Description:** Filled "cog-outline" symbol used in the IOU Droid interface.
- **Tags:** cog, outline, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 262–267; bundle resource ID `IC-0098`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0099 — Comment Text Outline

- **Status:** Approved
- **Description:** Filled "comment-text-outline" symbol used in the IOU Droid interface.
- **Tags:** comment, text, outline, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 269–274; bundle resource ID `IC-0099`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0100 — Credit Card Outline

- **Status:** Approved
- **Description:** Filled "credit-card-outline" symbol used in the IOU Droid interface.
- **Tags:** credit, card, outline, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 276–281; bundle resource ID `IC-0100`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0101 — Currency Usd

- **Status:** Approved
- **Description:** Filled "currency-usd" symbol used in the IOU Droid interface.
- **Tags:** currency, usd, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 283–288; bundle resource ID `IC-0101`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0102 — Information Outline

- **Status:** Approved
- **Description:** Filled "information-outline" symbol used in the IOU Droid interface.
- **Tags:** information, outline, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 290–295; bundle resource ID `IC-0102`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0103 — Loading

- **Status:** Approved
- **Description:** Filled "loading" symbol used in the IOU Droid interface.
- **Tags:** loading, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 297–302; bundle resource ID `IC-0103`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0104 — Package Variant

- **Status:** Approved
- **Description:** Filled "package-variant" symbol used in the IOU Droid interface.
- **Tags:** package, variant, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 304–309; bundle resource ID `IC-0104`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0105 — Radiobox Blank
- **Status:** Approved
- **Description:** Filled "radiobox-blank" symbol used in the IOU Droid interface.
- **Tags:** radiobox, blank, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 311–316; bundle resource ID `IC-0105`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0106 — Radiobox Marked

- **Status:** Approved
- **Description:** Filled "radiobox-marked" symbol used in the IOU Droid interface.
- **Tags:** radiobox, marked, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 318–323; bundle resource ID `IC-0106`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0107 — Shape Outline

- **Status:** Approved
- **Description:** Filled "shape-outline" symbol used in the IOU Droid interface.
- **Tags:** shape, outline, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 325–330; bundle resource ID `IC-0107`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0108 — Swap Horizontal

- **Status:** Approved
- **Description:** Filled "swap-horizontal" symbol used in the IOU Droid interface.
- **Tags:** swap, horizontal, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 332–337; bundle resource ID `IC-0108`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0109 — Theme Light Dark

- **Status:** Approved
- **Description:** Filled "theme-light-dark" symbol used in the IOU Droid interface.
- **Tags:** theme, light, dark, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 339–344; bundle resource ID `IC-0109`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0110 — View Dashboard Outline

- **Status:** Approved
- **Description:** Filled "view-dashboard-outline" symbol used in the IOU Droid interface.
- **Tags:** view, dashboard, outline, svg, iou-droid
- **Repository path:** `resources/projects/iou-droid/icons/iou-droid-icons.txt`
- **Internal location:** Lines 346–351; bundle resource ID `IC-0110`.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; vector path source.
- **Creation method:** Native SVG vector source stored directly or in a marked text bundle; geometry retained.
- **Revision:** v1 (current).
- **Usage notes:** Use as an IOU Droid interface icon. Preserve source geometry and aspect ratio.
- **Related assets:** None recorded.
- **Project associations:** IOU Droid.

### IC-0111 — Click Counter Pocket Clicker

- **Status:** Approved
- **Description:** Pocket Clicker launcher icon: compact charcoal handheld counter with a mint display reading 159 in consistent rounded seven-segment numerals and an amber increment button.
- **Tags:** click-counter, launcher-icon, app-icon, pocket-clicker, handheld-counter, 159, seven-segment, android-vector-drawable
- **Repository path:** `resources/projects/click-counter/icons/pocket-clicker-159.xml`
- **Internal location:** Standalone file; entire file.
- **Format:** Android Vector Drawable XML.
- **Technical details:** 108 × 108 dp viewport; charcoal rounded housing, mint display, dark green rounded numeral strokes, amber circular plus button.
- **Creation method:** Native Android Vector Drawable XML, hand-authored vector paths and rounded strokes.
- **Revision:** v4 (current); v3 is retained in `click-counter-icons-v3.txt`; v1 and v2 remain preserved in their original bundles.
- **Usage notes:** Selected as the current Click Counter launcher icon. Display numeral is the fixed sample value 159; it is decorative artwork, not a live counter value.
- **Related assets:** IC-0112 and IC-0113 remain alternate Click Counter identity concepts.
- **Project associations:** Click Counter.
- **Previous revision path:** `resources/projects/click-counter/icons/click-counter-icons-v3.txt` (v3); `click-counter-icons-v2.txt` (v2); `click-counter-icons.txt` (v1).
### IC-0112 — Click Counter Digital Counter

- **Status:** Approved
- **Description:** Original approved digital counter icon: dark rounded enclosure, three bright blue display windows with white 888 numerals, and a red circular plus control.
- **Tags:** click-counter, launcher-icon, app-icon, digital-display, digits, 888, increment, android-vector-drawable
- **Repository path:** `resources/projects/click-counter/icons/click-counter-icons-v3.txt`
- **Internal location:** Lines 20-34; bundle resource ID `IC-0112`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a neutral mixed-format text bundle.
- **Technical details:** 108 × 108 dp; charcoal enclosure, black inset display, three blue windows, white 888 numerals, and red circular plus control.
- **Creation method:** Native Android Vector Drawable XML, hand-authored vector paths.
- **Revision:** v3 (current); v1 and v2 are retained unchanged in previous revision bundles.
- **Usage notes:** Extract the complete XML between the item’s `BEGIN-CONTENT` and `END-CONTENT` markers. This revision restores the owner's original approved screenshot design.
- **Related assets:** IC-0111 and IC-0113 are alternate Click Counter identity concepts.
- **Project associations:** Click Counter.
- **Previous revision path:** `resources/projects/click-counter/icons/click-counter-icons-v2.txt` (v2); `click-counter-icons.txt` (v1).
### IC-0113 — Click Counter Tally Marks

- **Status:** Approved
- **Description:** Original approved tally icon: blue rounded panel with four white vertical tally strokes, a red diagonal fifth stroke, and a red circular plus control at lower right.
- **Tags:** click-counter, launcher-icon, app-icon, tally-marks, counting, fifth-mark, increment, android-vector-drawable
- **Repository path:** `resources/projects/click-counter/icons/click-counter-icons-v3.txt`
- **Internal location:** Lines 36-49; bundle resource ID `IC-0113`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a neutral mixed-format text bundle.
- **Technical details:** 108 × 108 dp; light outer field, blue rounded panel, four white tally strokes, red diagonal fifth stroke, and red circular plus control.
- **Creation method:** Native Android Vector Drawable XML, hand-authored vector paths.
- **Revision:** v3 (current); v1 and v2 are retained unchanged in previous revision bundles.
- **Usage notes:** Extract the complete XML between the item’s `BEGIN-CONTENT` and `END-CONTENT` markers. This revision restores the owner's original approved screenshot design.
- **Related assets:** IC-0111 and IC-0112 are alternate Click Counter identity concepts.
- **Project associations:** Click Counter.
- **Previous revision path:** `resources/projects/click-counter/icons/click-counter-icons-v2.txt` (v2); `click-counter-icons.txt` (v1).
### IC-0114 — Fast Notepad Trash

- **Status:** Approved
- **Description:** Solid outline trash-can icon used for moving notes to Trash and identifying the trash action in Fast Notepad.
- **Tags:** fast-notepad, trash, delete, recycle-bin, android-vector-drawable
- **Repository path:** `resources/projects/fast-notepad/icons/fast-notepad-icons.txt`
- **Internal location:** Lines 3-9; bundle resource ID `IC-0114`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a project-specific text bundle.
- **Technical details:** 24 × 24 dp vector; solid trash-can silhouette.
- **Creation method:** Native Android Vector Drawable.
- **Revision:** v1 (current).
- **Usage notes:** Extract the complete XML between the resource markers. The application tint controls the displayed color.
- **Related assets:** IC-0115 and IC-0116 are the Empty Trash design and its rotated variant.
- **Project associations:** Fast Notepad.

### IC-0115 — Fast Notepad Empty Trash

- **Status:** Approved
- **Description:** Detailed empty-trash icon used for the Empty action in Fast Notepad.
- **Tags:** fast-notepad, empty-trash, delete, recycle-bin, android-vector-drawable
- **Repository path:** `resources/projects/fast-notepad/icons/fast-notepad-icons.txt`
- **Internal location:** Lines 11-19; bundle resource ID `IC-0115`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a project-specific text bundle.
- **Technical details:** 24 × 24 dp vector; filled stylized open trash-can artwork.
- **Creation method:** Native Android Vector Drawable.
- **Revision:** v1 (current).
- **Usage notes:** Extract the complete XML between the resource markers. This is the unrotated original.
- **Related assets:** IC-0116 is the same artwork rotated 90° clockwise.
- **Project associations:** Fast Notepad.

### IC-0116 — Fast Notepad Empty Trash (Rotated 90 Degrees)

- **Status:** Approved
- **Description:** The IC-0115 Empty Trash icon rotated 90° clockwise for the permanent-delete action in Fast Notepad's multi-selection bar.
- **Tags:** fast-notepad, empty-trash, delete-selected, rotated, android-vector-drawable
- **Repository path:** `resources/projects/fast-notepad/icons/fast-notepad-icons.txt`
- **Internal location:** Lines 21-31; bundle resource ID `IC-0116`; `RESOURCE` / `BEGIN-CONTENT` / `END-CONTENT` boundaries.
- **Format:** Android Vector Drawable XML, stored in a project-specific text bundle.
- **Technical details:** 24 × 24 dp vector; IC-0115 artwork inside a group rotated 90° clockwise around the 12,12 pivot.
- **Creation method:** Native Android Vector Drawable.
- **Revision:** v1 (current).
- **Usage notes:** Use for permanent deletion of selected Trash items; keep IC-0115 as the unrotated Empty Trash action.
- **Related assets:** IC-0115 is the source artwork; IC-0023 is the Undo/Restore icon used beside it.
- **Project associations:** Fast Notepad.
### IC-0117 — Ultra Legend Logo (UL Monogram)

- **Status:** Approved
- **Description:** White U framing a gold L on a near-black rounded square.
- **Tags:** ultra-legend, ul, monogram, logo, initials, brand, gold, dark, android-vector
- **Repository path:** `resources/icons/android-vector/20270101T202350Z (ul-monogram).xml`
- **Internal location:** Standalone file.
- **Format:** Android Vector Drawable XML
- **Technical details:** 108dp x 108dp; viewport 108 x 108; three filled paths; no strokes or groups.
- **Creation method:** Hand-authored Android Vector Drawable XML.
- **Revision:** v1 (current).
- **Usage notes:** Scale the letters down before adaptive launcher use to avoid mask clipping.
- **Related assets:** None recorded.
- **Project associations:** None.


### IC-0118 — Notebook Tabs

- **Status:** Approved
- **Description:** A compact notebook with a distinct side binding and top tab, representing a versatile note workspace.
- **Tags:** notebook-tabs, notebook, notes, tabs, noteforge, app-name-concept, svg, outline
- **Repository path:** `resources/projects/note-app-name-concepts/icons/note-app-name-icons.svg`
- **Internal location:** Symbol `ic-0118-notebook-tabs`; markers `ASSET: IC-0118 START/END`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source.
- **Revision:** v1 (current).
- **Usage notes:** Concept icon paired with NoteForge. Recolour through the consuming UI.
- **Related assets:** None recorded.
- **Project associations:** Note App Name Concepts.

### IC-0119 — Layers

- **Status:** Approved
- **Description:** Three stacked layers representing a home for different kinds of notes and information.
- **Tags:** layers, stacked, collection, notes, notenest, app-name-concept, svg, outline
- **Repository path:** `resources/projects/note-app-name-concepts/icons/note-app-name-icons.svg`
- **Internal location:** Symbol `ic-0119-layers`; markers `ASSET: IC-0119 START/END`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source.
- **Revision:** v1 (current).
- **Usage notes:** Concept icon paired with NoteNest. Recolour through the consuming UI.
- **Related assets:** None recorded.
- **Project associations:** Note App Name Concepts.

### IC-0120 — Library Big

- **Status:** Approved
- **Description:** A larger library/building mark with multiple book bays, representing an organised information vault.
- **Tags:** library-big, library, books, vault, notes, notevault, app-name-concept, svg, outline
- **Repository path:** `resources/projects/note-app-name-concepts/icons/note-app-name-icons.svg`
- **Internal location:** Symbol `ic-0120-library-big`; markers `ASSET: IC-0120 START/END`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source.
- **Revision:** v1 (current).
- **Usage notes:** Concept icon paired with NoteVault. Recolour through the consuming UI.
- **Related assets:** IC-0013 — Library, a separate existing bookshelf icon.
- **Project associations:** Note App Name Concepts.

### IC-0121 — Book Open

- **Status:** Approved
- **Description:** An open book symbol representing a broad space for notes, knowledge and personal information.
- **Tags:** book-open, open-book, knowledge, notes, notesphere, app-name-concept, svg, outline
- **Repository path:** `resources/projects/note-app-name-concepts/icons/note-app-name-icons.svg`
- **Internal location:** Symbol `ic-0121-book-open`; markers `ASSET: IC-0121 START/END`.
- **Format:** SVG collection
- **Technical details:** 24 × 24 viewBox; no fill; `currentColor` stroke, width 2; rounded line caps and joins.
- **Creation method:** Native SVG vector source.
- **Revision:** v1 (current).
- **Usage notes:** Concept icon paired with NoteSphere. Recolour through the consuming UI.
- **Related assets:** None recorded.
- **Project associations:** Note App Name Concepts.

### IC-0122 — NoteForge Notebook Mark

- **Status:** Approved
- **Description:** NoteForge app identity mark: a white outlined spiral notebook with a compact N monogram on its cover, set on a slate-blue rounded-square tile.
- **Tags:** noteforge, notebook, app-icon, launcher-icon, monogram, svg
- **Repository path:** `resources/projects/noteforge/icons/noteforge.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 96 × 96 viewBox; rounded-square background (#263f56); white notebook outline and binding marks at 4-unit stroke; centred N monogram at 2.8-unit stroke; rounded caps and joins.
- **Creation method:** Native SVG vector source.
- **Revision:** v2 (current); v1 retained in Git history.
- **Usage notes:** Canonical NoteForge identity artwork. Android launcher Vector Drawable adaptation is stored in the NoteForge app repository as `app/src/main/res/drawable/ic_app_logo.xml`.
- **Related assets:** IC-0128 — Lucide Notebook Tabs (independent glyph, not the same artwork).
- **Project associations:** NoteForge; originally explored in Note App Name Concepts.

### IC-0123 — Layers (NoteNest)

- **Status:** Approved
- **Description:** Screenshot-matched concept tile for NoteNest: three stacked horizontal layers.
- **Tags:** layers, notenest, note-app-name-concept, svg, launcher-concept
- **Repository path:** `resources/projects/note-app-name-concepts/icons/notenest.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 96 × 96 viewBox; rounded-square coloured tile background (#315e53); white 4-unit stroke icon; rounded caps and joins.
- **Creation method:** Native SVG vector source, reconstructed from the supplied screenshot.
- **Revision:** v1 (current).
- **Usage notes:** Reproduces the icon tile appearance shown in the 2027-01-02 name shortlist screenshot. This is a concept tile, not a final app launcher icon.
- **Related assets:** None recorded.
- **Project associations:** Note App Name Concepts.

### IC-0124 — Library (NoteVault)

- **Status:** Approved
- **Description:** Screenshot-matched concept tile for NoteVault: three upright books.
- **Tags:** library, notevault, note-app-name-concept, svg, launcher-concept
- **Repository path:** `resources/projects/note-app-name-concepts/icons/notevault.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 96 × 96 viewBox; rounded-square coloured tile background (#594875); white 4-unit stroke icon; rounded caps and joins.
- **Creation method:** Native SVG vector source, reconstructed from the supplied screenshot.
- **Revision:** v1 (current).
- **Usage notes:** Reproduces the icon tile appearance shown in the 2027-01-02 name shortlist screenshot. This is a concept tile, not a final app launcher icon.
- **Related assets:** None recorded.
- **Project associations:** Note App Name Concepts.

### IC-0125 — Notebook Pen (NoteCraft)

- **Status:** Approved
- **Description:** Screenshot-matched concept tile for NoteCraft: spiral-bound notepad with pencil.
- **Tags:** notebook-pen, notecraft, note-app-name-concept, svg, launcher-concept
- **Repository path:** `resources/projects/note-app-name-concepts/icons/notecraft.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 96 × 96 viewBox; rounded-square coloured tile background (#79543d); white 4-unit stroke icon; rounded caps and joins.
- **Creation method:** Native SVG vector source, reconstructed from the supplied screenshot.
- **Revision:** v1 (current).
- **Usage notes:** Reproduces the icon tile appearance shown in the 2027-01-02 name shortlist screenshot. This is a concept tile, not a final app launcher icon.
- **Related assets:** None recorded.
- **Project associations:** Note App Name Concepts.

### IC-0126 — Book Open (NoteSphere)

- **Status:** Approved
- **Description:** Screenshot-matched concept tile for NoteSphere: open book with central spine.
- **Tags:** book-open, notesphere, note-app-name-concept, svg, launcher-concept
- **Repository path:** `resources/projects/note-app-name-concepts/icons/notesphere.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 96 × 96 viewBox; rounded-square coloured tile background (#344f6b); white 4-unit stroke icon; rounded caps and joins.
- **Creation method:** Native SVG vector source, reconstructed from the supplied screenshot.
- **Revision:** v1 (current).
- **Usage notes:** Reproduces the icon tile appearance shown in the 2027-01-02 name shortlist screenshot. This is a concept tile, not a final app launcher icon.
- **Related assets:** None recorded.
- **Project associations:** Note App Name Concepts.

### IC-0127 — Archive (MemoBase)

- **Status:** Approved
- **Description:** Screenshot-matched concept tile for MemoBase: archive storage box with front handle.
- **Tags:** archive, memobase, note-app-name-concept, svg, launcher-concept
- **Repository path:** `resources/projects/note-app-name-concepts/icons/memobase.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 96 × 96 viewBox; rounded-square coloured tile background (#55564a); white 4-unit stroke icon; rounded caps and joins.
- **Creation method:** Native SVG vector source, reconstructed from the supplied screenshot.
- **Revision:** v1 (current).
- **Usage notes:** Reproduces the icon tile appearance shown in the 2027-01-02 name shortlist screenshot. This is a concept tile, not a final app launcher icon.
- **Related assets:** None recorded.
- **Project associations:** Note App Name Concepts.


### IC-0128 — Lucide Notebook Tabs

- **Status:** Approved
- **Description:** Original Lucide outline icon, notebook-tabs, stored independently as a standalone SVG.
- **Tags:** lucide, notebook-tabs, notebook, notes, svg, outline
- **Repository path:** `resources/icons/svg/lucide-notebook-tabs.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; no fill; currentColor stroke, width 2; rounded caps and joins.
- **Creation method:** Original Lucide SVG source.
- **Revision:** v1 (current).
- **Usage notes:** Standalone glyph only; no coloured tile or app-specific background.
- **Related assets:** IC-0122 — NoteForge concept tile; independent artwork.
- **Project associations:** Note App Name Concepts; Lucide icon set.

### IC-0129 — Lucide Layers

- **Status:** Approved
- **Description:** Original Lucide outline icon, layers, stored independently as a standalone SVG.
- **Tags:** lucide, layers, stacked, svg, outline
- **Repository path:** `resources/icons/svg/lucide-layers.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; no fill; currentColor stroke, width 2; rounded caps and joins.
- **Creation method:** Original Lucide SVG source.
- **Revision:** v1 (current).
- **Usage notes:** Standalone glyph only; no coloured tile or app-specific background.
- **Related assets:** IC-0123 — NoteNest concept tile; independent artwork.
- **Project associations:** Note App Name Concepts; Lucide icon set.

### IC-0130 — Lucide Library Big

- **Status:** Approved
- **Description:** Original Lucide outline icon, library-big, stored independently as a standalone SVG.
- **Tags:** lucide, library-big, library, books, svg, outline
- **Repository path:** `resources/icons/svg/lucide-library-big.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; no fill; currentColor stroke, width 2; rounded caps and joins.
- **Creation method:** Original Lucide SVG source.
- **Revision:** v1 (current).
- **Usage notes:** Standalone glyph only; no coloured tile or app-specific background.
- **Related assets:** IC-0124 — NoteVault concept tile; independent artwork.
- **Project associations:** Note App Name Concepts; Lucide icon set.

### IC-0131 — Lucide Notebook Pen

- **Status:** Approved
- **Description:** Original Lucide outline icon, notebook-pen, stored independently as a standalone SVG.
- **Tags:** lucide, notebook-pen, notebook, pencil, svg, outline
- **Repository path:** `resources/icons/svg/lucide-notebook-pen.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; no fill; currentColor stroke, width 2; rounded caps and joins.
- **Creation method:** Original Lucide SVG source.
- **Revision:** v1 (current).
- **Usage notes:** Standalone glyph only; no coloured tile or app-specific background.
- **Related assets:** IC-0125 — NoteCraft concept tile; independent artwork.
- **Project associations:** Note App Name Concepts; Lucide icon set.

### IC-0132 — Lucide Book Open

- **Status:** Approved
- **Description:** Original Lucide outline icon, book-open, stored independently as a standalone SVG.
- **Tags:** lucide, book-open, open-book, knowledge, svg, outline
- **Repository path:** `resources/icons/svg/lucide-book-open.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; no fill; currentColor stroke, width 2; rounded caps and joins.
- **Creation method:** Original Lucide SVG source.
- **Revision:** v1 (current).
- **Usage notes:** Standalone glyph only; no coloured tile or app-specific background.
- **Related assets:** IC-0126 — NoteSphere concept tile; independent artwork.
- **Project associations:** Note App Name Concepts; Lucide icon set.

### IC-0133 — Lucide Archive

- **Status:** Approved
- **Description:** Original Lucide outline icon, archive, stored independently as a standalone SVG.
- **Tags:** lucide, archive, storage, box, svg, outline
- **Repository path:** `resources/icons/svg/lucide-archive.svg`
- **Internal location:** Complete standalone SVG file.
- **Format:** SVG
- **Technical details:** 24 × 24 viewBox; no fill; currentColor stroke, width 2; rounded caps and joins.
- **Creation method:** Original Lucide SVG source.
- **Revision:** v1 (current).
- **Usage notes:** Standalone glyph only; no coloured tile or app-specific background.
- **Related assets:** IC-0127 — MemoBase concept tile; independent artwork.
- **Project associations:** Note App Name Concepts; Lucide icon set.

### Standalone resource template

~~~markdown
### [PERMANENT-ID] — [Resource name]

- **Status:** Approved
- **Description:** Clear description of the actual resource.
- **Tags:** specific, searchable, terms
- **Repository path:** `resources/<category>/<exact-file-name>.<ext>`
- **Internal location:** Standalone file; entire file.
- **Format:** Exact native format.
- **Technical details:** Dimensions, viewBox/viewport, transparency, strokes, colour assumptions and file-specific properties.
- **Creation method:** Native format and technical creation method.
- **Revision:** v1 (current).
- **Usage notes:** Intended use and constraints; preview scaling does not modify the source.
- **Related assets:** None recorded, or exact related IDs with reason.
- **Project associations:** None, or exact project names.
~~~

### Bundled resource template

~~~markdown
### [PERMANENT-ID] — [Resource name]

- **Status:** Approved
- **Description:** Clear description of this individual item.
- **Tags:** specific, searchable, terms
- **Repository path:** `resources/<category-or-project>/<bundle-file>.txt`
- **Internal location:** Lines [start]–[end]; bundle resource ID [PERMANENT-ID].
- **Format:** Native format of this item, not the container extension.
- **Technical details:** Native canvas/viewport and relevant geometry details.
- **Creation method:** SVG, Android Vector Drawable XML, or other exact source method.
- **Revision:** v1 (current).
- **Usage notes:** Extraction instructions and relevant constraints.
- **Related assets:** None recorded, or exact related IDs with reason.
- **Project associations:** None, or exact project names.
~~~

### Revision fields

For a revised resource, keep one permanent ID and one entry. Set **Revision** to the current revision, identify previous revision paths, and state which file is current. Do not create a second catalogue entry for a minor correction to the same design.

## Catalogue maintenance rules

1. Never split this catalogue into multiple files unless the repository owner explicitly changes this rule.
2. Never silently remove a resource entry, reuse an ID or delete an old source.
3. Every independently retrievable item has exactly one permanent ID and one actual entry.
4. Every entry must point to a real committed repository path. The current source is always the value of **Repository path**.
5. For revisions, retain the previous source and record it in **Previous revision path**. The current revision is explicit in **Revision**.
6. For bundles, record the exact resource ID, stable markers and line range. Recalculate affected line ranges whenever a bundle changes.
7. For raster collections, record source image dimensions and exact pixel crop rectangles.
8. Keep entries sorted by ID. Keep templates free of strings that look like actual ID headings.
9. The catalogue contains technical and retrieval metadata, not creator biographies or attribution prose. Any legally required third-party notices remain in the root THIRD_PARTY_NOTICES/ directory, outside resources/ and normal catalogue entries, and must not be silently removed.
10. Update the catalogue and source in the same change. Append a concise record to CHANGELOG.md.
11. The catalogue is append-preserving: historical records remain available. A status change or relocation is recorded in place; it is not a reason to erase an entry.