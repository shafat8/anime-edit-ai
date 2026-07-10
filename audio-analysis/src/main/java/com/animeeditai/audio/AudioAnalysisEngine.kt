package com.animeeditai.audio

import com.animeeditai.core.BeatMap

/**
 * Contract for turning a music file into a [BeatMap].
 *
 * Real implementation (next build step) will decode audio via MediaExtractor,
 * run onset detection (e.g. spectral flux via TarsosDSP or a custom FFT-based
 * approach), estimate BPM via autocorrelation/comb filtering on the onset
 * envelope, and segment sections by tracking energy trend changes.
 *
 * Keeping this as an interface means the decision-engine and UI can be built
 * and tested against a [FixtureAudioAnalysisEngine] before real DSP exists.
 */
interface AudioAnalysisEngine {
    /**
     * Analyzes the audio at [audioUri] and returns a [BeatMap].
     * Suspends; expected to run on a background dispatcher, potentially
     * reporting progress via [onProgress] (0f..1f).
     */
    suspend fun analyze(
        audioUri: String,
        onProgress: (Float) -> Unit = {}
    ): BeatMap
}
