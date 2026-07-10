package com.animeeditai.style

import com.animeeditai.core.StyleProfile

/**
 * Contract for turning a free-text user prompt (optionally combined with a
 * selected base preset) into a concrete [StyleProfile].
 *
 * v1 implementation: rule-based keyword/phrase matching against a curated
 * table (e.g. "dark" -> lower saturation + cooler temperature, "fast"/
 * "velocity" -> higher cutDensity + speedRampBias, "cinematic" -> lower
 * cutDensity + vignette/film grain weights up). This requires no network
 * call and is fully deterministic/testable.
 *
 * v2 (optional, behind this same interface): call an LLM to map open-ended
 * prompts to the same StyleProfile fields, for prompts the rule table
 * doesn't cover well (e.g. "make it look like Haz3mn").
 */
interface StyleInterpreter {
    fun interpret(
        prompt: String?,
        basePreset: StyleProfile? = null
    ): StyleProfile
}
