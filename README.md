# Anime Edit AI — v0.1 scaffold

## What's here
- `ARCHITECTURE.md` — full pipeline design and data contracts. Read this first.
- Multi-module Gradle project: `app`, `core`, `storage`, `audio-analysis`,
  `video-analysis`, `style-interpreter`, `decision-engine`, `timeline-engine`,
  `effects-engine`, `export-engine`.
- `core` module has real, complete data models (`Models.kt`) used everywhere
  else, plus 4 starter style presets.
- Each engine module has one interface file describing exactly what it will
  do and how, but no implementation logic yet — that's next.
- `app` module boots to a working (unstyled-but-functional) Compose nav flow:
  Home → Import → Prompt/Generate → Timeline → Export. Buttons navigate but
  don't yet do real work (no picker logic, no analysis, no rendering).

## What's NOT here yet (by design — see ARCHITECTURE.md build order)
- Actual beat detection (audio-analysis is an empty interface)
- Actual scene/motion detection (video-analysis is an empty interface)
- The decision engine logic itself
- Any effects/rendering/export implementation
- Real UI polish, animations, project manager, settings

## To open this project
1. Open Android Studio (Koala/2024.1+ recommended for AGP 8.5 / Compose).
2. File → Open → select this folder.
3. Let Gradle sync. You'll need network access for the first sync to pull
   dependencies (Compose BOM, Media3, Kotlin 1.9.24 plugin, AGP 8.5.0).
4. Run on a device/emulator with API 26+.

## Next step
Implement `audio-analysis`'s `AudioAnalysisEngine` for real: decode audio
with `MediaExtractor`, run onset detection, estimate BPM, segment sections.
Test it against 2-3 tracks with known BPM before touching anything else.
