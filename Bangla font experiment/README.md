# Bangla Font Experiment

**Status:** Experimental only. This folder is isolated at the repository root and is not registered as an approved reusable resource.

## Contents

- `glyphs.svg` — vector sprite sheet containing 38 path-based glyph symbols.
- `glyphs.json` — Unicode mapping, item categories, source details and usage notes.
- `preview.svg` — visual contact sheet for reviewing the outlines.

## What is included

- 10 dependent vowel signs (কার): া ি ী ু ূ ৃ ে ৈ ো ৌ.
- Bengali signs: hasanta/virama, anusvara, visarga, chandrabindu, nukta and avagraha.
- Context-shaped conjunct examples covering reph (রেফ), rakar (র-ফলা), yaphala (য-ফলা), baphala (ব-ফলা), a maphala-style example, and common clusters such as ক্ষ, জ্ঞ, শ্র, স্ত, ন্দ, ঙ্গ, ঙ্ক, ঞ্চ, ঞ্জ, হ্ম, স্ম, ধ্ব and গ্ন.

## Important implementation distinction

These SVG paths are **display artwork only**. A key must still insert the Unicode character or sequence listed in `glyphs.json`. Do not replace Unicode input with SVG data.

A dependent vowel sign is a combining mark. The path lets the keyboard display the mark by itself without asking the text shaper to invent a dotted-circle base. For actual text entry, continue to use the Unicode sign.

Conjuncts are not a fixed set of universal miniature consonant glyphs. Their shapes depend on the neighbouring consonants and the font's shaping rules. Therefore the conjunct entries here are **complete, representative shaped clusters**, not reusable fragments to splice into arbitrary words. For a live keyboard, use the relevant Unicode sequence for composition and use these samples as visual key-label references.

## Source and limitations

The outlines were extracted from the locally installed **Noto Sans Bengali Regular** font. Single combining signs use their individual font glyph outlines. Conjunct examples were shaped with HarfBuzz first, then the resulting glyph outlines were extracted. The SVGs contain path geometry, not font-dependent text elements.

This is a first-pass experiment, not a complete Bengali glyph inventory and not yet validated against Android Canvas on the target phone. Review the visual proportions and compare them with the Android system font before adopting any paths in BanglaBoard. The font's exact build/version was not recorded by the local environment, so treat this as a visual prototype.

## SVG usage

Each item is a `<symbol>` in `glyphs.svg`, identified by the stable ID in `glyphs.json`. A consumer can reference a symbol with an SVG `<use>` element or extract the path(s) into a platform-specific vector format.
