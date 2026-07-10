# Anime Edit AI — Architecture

## 1. Guiding principle

There is no single "AI" that watches a video and understands editing.
What actually works in production is a **pipeline of specialized analyzers**
feeding a **rule-based decision engine**, which outputs a **structured edit
plan** that a **deterministic renderer** executes. Every module below is
independently testable and communicates only through the data contracts in
section 3. This is what makes it possible to build incrementally instead of
needing one giant black box that either works or doesn't.

```
 [Media Import]
       │
       ▼
 [Audio Analysis Engine] ──► BeatMap
 [Video Analysis Engine] ──► SceneMap (per clip)
       │                         │
       └────────────┬────────────┘
                     ▼
         [Style Interpreter] ◄── user text prompt
                     │
                     ▼
         [Edit Decision Engine] ──► EditPlan (the "cut list")
                     │
                     ▼
         [Timeline Engine] ◄── user manual edits
                     │
                     ▼
         [Effects Engine] (per-clip effect stack)
                     │
                     ▼
         [Rendering Engine] (preview, GPU compositing)
                     │
                     ▼
         [Export Engine] (encode to file)
```

## 2. Modules and responsibilities

| Module | Responsibility | Key tech |
|---|---|---|
| `core` | Shared data models, no Android deps | Kotlin only |
| `storage` | Project files, media caching, autosave | Room + file I/O |
| `media-import` | Pick/copy/transcode source media | Media3, SAF |
| `audio-analysis` | BPM, beat/onset times, energy curve, sections | TarsosDSP (onset detection), custom FFT energy windows |
| `video-analysis` | Scene cuts, motion intensity, brightness, face presence | Media3 frame extraction + OpenCV / ML Kit |
| `style-interpreter` | Prompt text → `StyleProfile` (pacing, effect weights, color grade) | On-device rules first; optional LLM call behind an interface |
| `decision-engine` | BeatMap + SceneMap + StyleProfile → `EditPlan` | Pure Kotlin, heuristic scoring |
| `timeline-engine` | Mutable in-memory timeline, undo/redo, manual overrides | Command pattern |
| `effects-engine` | Effect definitions + GPU shader implementations | OpenGL ES / Media3 Transformer effects |
| `rendering-engine` | Compose preview + real-time playback of EditPlan | Media3 ExoPlayer + custom compositor |
| `export-engine` | Final encode at chosen resolution/fps/codec | Media3 Transformer, MediaCodec (HW accel) |
| `ui` | Compose screens, navigation, viewmodels | Jetpack Compose |

## 3. Core data contracts (`core` module)

These are the types every module reads or writes. Getting these right first
is why we scaffold before writing any analysis logic.

```kotlin
// Time is always in microseconds (Long) to match Media3 conventions.

data class MediaClip(
    val id: String,
    val uri: String,
    val durationUs: Long,
    val width: Int,
    val height: Int,
    val fps: Float
)

data class Beat(
    val timeUs: Long,
    val strength: Float,        // 0..1, onset strength
    val isDownbeat: Boolean
)

data class AudioSection(
    val startUs: Long,
    val endUs: Long,
    val type: SectionType,      // INTRO, VERSE, BUILDUP, DROP, CHORUS, BREAKDOWN, OUTRO
    val energy: Float           // 0..1 average energy in this section
)

data class BeatMap(
    val bpm: Float,
    val beats: List<Beat>,
    val sections: List<AudioSection>,
    val energyCurve: List<Float> // sampled at fixed interval, e.g. every 100ms
)

data class SceneSegment(
    val clipId: String,
    val startUs: Long,
    val endUs: Long,
    val motionIntensity: Float,  // 0..1
    val brightness: Float,       // 0..1
    val hasFace: Boolean,
    val category: SceneCategory  // ACTION, EMOTIONAL, DIALOGUE, ESTABLISHING, UNKNOWN
)

data class SceneMap(
    val clipId: String,
    val segments: List<SceneSegment>
)

data class StyleProfile(
    val name: String,                     // e.g. "velocity", "cinematic", or custom
    val cutDensity: Float,                 // cuts per beat, 0..1
    val preferredSceneCategories: List<SceneCategory>,
    val effectWeights: Map<EffectType, Float>, // 0..1 likelihood/intensity
    val colorGrade: ColorGradeParams,
    val speedRampBias: Float,              // -1 (favors slow-mo) .. 1 (favors speed ramp)
    val transitionPalette: List<TransitionType>
)

data class EditPlanClipInstance(
    val clipId: String,
    val sourceInUs: Long,
    val sourceOutUs: Long,
    val timelineStartUs: Long,
    val playbackSpeed: Float,             // 1.0 = normal, <1 slow-mo, >1 fast
    val effects: List<AppliedEffect>,
    val transitionIn: TransitionType?,
    val transitionOut: TransitionType?
)

data class EditPlan(
    val musicUri: String,
    val totalDurationUs: Long,
    val clipInstances: List<EditPlanClipInstance>,
    val styleProfile: StyleProfile
)

data class AppliedEffect(
    val type: EffectType,
    val startUs: Long,
    val endUs: Long,
    val intensity: Float,       // 0..1
    val params: Map<String, Float> = emptyMap()
)

enum class EffectType {
    ZOOM, SHAKE, MOTION_BLUR, DIRECTIONAL_BLUR, FLASH_WHITE, FLASH_BLACK,
    RGB_SPLIT, GLOW, VIGNETTE, FILM_GRAIN, CHROMATIC_ABERRATION,
    LIGHT_LEAK, LENS_FLARE, EDGE_GLOW, SHARPEN, SCALE_PUNCH, ROTATION
}

enum class TransitionType {
    HARD_CUT, WHIP_PAN, BLUR_DISSOLVE, GLITCH, ZOOM_BLUR, BLACK_FLASH, WHITE_FLASH
}

enum class SceneCategory { ACTION, EMOTIONAL, DIALOGUE, ESTABLISHING, UNKNOWN }
enum class SectionType { INTRO, VERSE, BUILDUP, DROP, CHORUS, BREAKDOWN, OUTRO }

data class ColorGradeParams(
    val contrast: Float, val saturation: Float, val temperature: Float,
    val shadowsTint: String, val highlightsTint: String
)
```

Why this matters: the decision engine's whole job is `(BeatMap, List<SceneMap>,
StyleProfile) -> EditPlan`. That's a pure function signature. It means we can
unit-test the "AI" logic with fixture data long before real beat/scene
detection exists, and swap in better analyzers later without touching
anything downstream.

## 4. Build order (recommended)

1. ✅ Architecture + data contracts (this doc)
2. ✅ Project scaffold, empty modules, app boots to Home screen
3. Beat detection engine, tested against known-BPM sample tracks
4. Decision engine v1 (works off BeatMap + a default StyleProfile, ignores
   video analysis, just cuts a single clip on beats) — this alone produces a
   crude but real auto-edit and is a good milestone
5. Video/scene analysis engine
6. Decision engine v2 (incorporates SceneMap + prompt-derived StyleProfile)
7. Effects engine (start with 5-6 effects, GPU shaders)
8. Timeline UI + manual editing
9. Export engine (resolution/fps/codec options)
10. Style presets, prompt-to-style interpreter refinement, polish

## 5. Honest constraints to design around

- **On-device performance**: frame-by-frame scene/motion analysis on-device
  is expensive. Plan to sample frames (e.g. 2–5 fps analysis pass) rather
  than analyzing every frame.
- **The "AI" in "AI Generate"** is a heuristic scoring system, not a model
  that has learned from millions of real edits (unless we later train one —
  out of scope for v1). Set expectations with users accordingly; the value
  is in a fast, decent first cut they then refine, not perfection.
- **Prompt understanding**: v1 should map keywords/phrases to `StyleProfile`
  adjustments with a rule-based interpreter. An LLM-based interpreter (calling
  out to an API) can be added later behind the same interface without
  changing anything downstream.
- **4K/60fps export** depends on device hardware encoder support; the export
  engine must query `MediaCodecList` and gracefully cap options per-device
  rather than assuming they're always available.
