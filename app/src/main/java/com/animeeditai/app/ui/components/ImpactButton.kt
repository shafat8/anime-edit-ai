package com.animeeditai.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.animeeditai.app.ui.theme.ImpactGradient
import com.animeeditai.app.ui.theme.InkSurfaceAlt
import com.animeeditai.app.ui.theme.TextMuted

/**
 * Primary call-to-action button styled with the app's signature
 * violet-to-magenta "impact flash" gradient. Used for the one clear
 * next-action on each screen (Continue, Generate Edit, Export).
 */
@Composable
fun ImpactButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
            .background(
                brush = if (enabled) ImpactGradient else null,
                color = if (!enabled) InkSurfaceAlt else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable(
                enabled = enabled,
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            color = if (enabled) Color.White else TextMuted
        )
    }
}

private fun Modifier.background(brush: androidx.compose.ui.graphics.Brush?, color: Color, shape: RoundedCornerShape): Modifier =
    if (brush != null) this.background(brush = brush, shape = shape) else this.background(color = color, shape = shape)
