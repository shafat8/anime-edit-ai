package com.animeeditai.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

/**
 * Export options screen. Real implementation queries MediaCodecList for
 * supported resolutions/encoders on this device before showing 4K/60fps
 * options, then hands off to export-engine's Media3 Transformer pipeline.
 */
@Composable
fun ExportScreen(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Export options (resolution, fps, codec) go here")
    }
}
