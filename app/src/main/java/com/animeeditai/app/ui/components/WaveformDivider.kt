package com.animeeditai.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import com.animeeditai.app.ui.theme.InkLine
import kotlin.random.Random

/**
 * A thin waveform-style rule used in place of a plain Divider(). This is the
 * app's signature visual motif: every section break echoes the beat/audio
 * core of the product instead of a generic hairline.
 *
 * [seed] lets call sites get a stable-but-different waveform shape per
 * section so repeated dividers on one screen don't look identical.
 */
@Composable
fun WaveformDivider(
    modifier: Modifier = Modifier,
    seed: Int = 0,
    barCount: Int = 48
) {
    val heights = remember(seed, barCount) {
        val rnd = Random(seed)
        List(barCount) { i ->
            // Bias toward a gentle rise-and-fall so it reads as a phrase,
            // not pure noise.
            val envelope = kotlin.math.sin((i / barCount.toFloat()) * Math.PI).toFloat()
            (0.15f + 0.65f * envelope * rnd.nextFloat().coerceIn(0.3f, 1f))
        }
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(20.dp)
    ) {
        val barWidth = size.width / barCount
        val midY = size.height / 2f
        heights.forEachIndexed { i, h ->
            val x = i * barWidth + barWidth / 2f
            val halfBar = (size.height / 2f) * h
            drawLine(
                color = InkLine,
                start = Offset(x, midY - halfBar),
                end = Offset(x, midY + halfBar),
                strokeWidth = (barWidth * 0.5f).coerceAtMost(3.dp.toPx()),
                cap = StrokeCap.Round
            )
        }
    }
}
