package com.animeeditai.decision

import com.animeeditai.core.BeatMap
import com.animeeditai.core.EditPlan
import com.animeeditai.core.MediaClip
import com.animeeditai.core.SceneMap
import com.animeeditai.core.StyleProfile

/**
 * The core "AI" of the app: a pure function from analysis + style to a
 * concrete edit plan. No side effects, no I/O — this is what makes it
 * unit-testable with fixture BeatMaps/SceneMaps before real detection
 * exists (see build order step 4 in ARCHITECTURE.md).
 *
 * High-level algorithm (v1):
 *  1. Walk the beat list; place a cut candidate at beats whose strength
 *     clears a threshold derived from styleProfile.cutDensity.
 *  2. For each cut window, score available scene segments across all clips
 *     by: category match to styleProfile.preferredSceneCategories, motion
 *     intensity vs. the audio section's energy (match energetic sections to
 *     high-motion segments), and recency (avoid repeating the same clip
 *     back-to-back).
 *  3. Assign the highest-scoring unused segment to that slot; trim to fit
 *     the beat window.
 *  4. On DROP/CHORUS sections, bias toward shorter cutDensity-scaled
 *     durations and higher-intensity effects; on BUILDUP, ramp speed
 *     (speedRampBias) across consecutive slots.
 *  5. Assign transitions from styleProfile.transitionPalette, avoiding
 *     immediate repeats of the same transition type.
 *  6. Assign effects per slot by sampling styleProfile.effectWeights,
 *     concentrated near cut boundaries and section changes.
 */
interface EditDecisionEngine {
    fun buildEditPlan(
        clips: List<MediaClip>,
        beatMap: BeatMap,
        sceneMaps: List<SceneMap>,
        styleProfile: StyleProfile
    ): EditPlan
}
