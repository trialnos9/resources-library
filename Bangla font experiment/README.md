# Bangla Font Experiment

**Status:** Experimental only. This folder is isolated at the repository root and is not registered as an approved reusable resource.

## Repository contents

- `glyphs.json` — Unicode mapping, item categories and display/input notes.
- `README.md` — experiment scope and technical limitations.

The generated path-based SVG sprite sheet and visual contact sheet are currently supplied as a separate experiment package in the associated ChatGPT conversation. They are not yet committed as repository files.

## What the collection covers

- 10 dependent vowel signs (কার): া ি ী ু ূ ৃ ে ৈ ো ৌ.
- Bengali signs: hasanta/virama, anusvara, visarga, chandrabindu, nukta and avagraha.
- Context-shaped conjunct examples covering reph (রেফ), rakar (র-ফলা), yaphala (য-ফলা), baphala (ব-ফলা), a maphala-style example, and common clusters such as ক্ষ, জ্ঞ, শ্র, স্ত, ন্দ, ঙ্গ, ঙ্ক, ঞ্চ, ঞ্জ, হ্ম, স্ম, ধ্ব and গ্ন.

## Important implementation distinction

Vector paths are **display artwork only**. A key must still insert the Unicode character or sequence listed in `glyphs.json`. Do not replace Unicode input with SVG data.

A dependent vowel sign is a combining mark. Drawing its outline directly allows the key to show the mark without asking the text shaper to invent a dotted-circle base. For actual text entry, continue to use the Unicode sign.

Conjuncts are not a fixed set of universal miniature consonant glyphs. Their shapes depend on neighbouring consonants and the font's shaping rules. The collection therefore uses complete, representative shaped clusters, not reusable fragments to splice into arbitrary words.

## Source and limitations

The outlines in the supplied package were extracted from **Noto Sans Bengali Regular**. Single combining signs use their individual font glyph outlines. Conjunct examples were shaped with HarfBuzz first, then the resulting glyph outlines were extracted.

This is a first-pass experiment, not a complete Bengali glyph inventory and not yet validated against Android Canvas on the target phone. Review the visual proportions and compare them with the Android system font before adopting any paths in BanglaBoard.