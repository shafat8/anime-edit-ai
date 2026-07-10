package com.animeeditai.video

import com.animeeditai.core.MediaClip
import com.animeeditai.core.SceneMap

/**
 * Contract for turning a [MediaClip] into a [SceneMap].
 *
 * Real implementation will sample frames at a fixed rate (e.g. 3-5 fps,
 * not full framerate — full-frame analysis is too expensive on-device),
 * compute frame-to-frame histogram/SSIM difference for scene-cut detection,
 * optical-flow-lite magnitude for motion intensity, average luma for
 * brightness, and a lightweight face detector (ML Kit Face Detection) for
 * hasFace. Category classification (ACTION/EMOTIONAL/etc.) starts as a
 * heuristic combining motion intensity + brightness + face presence, and
 * can later be replaced by a small on-device classifier.
 */
interface VideoAnalysisEngine {
    suspend fun analyze(
        clip: MediaClip,
        onProgress: (Float) -> Unit = {}
    ): SceneMap
}
