package com.animeeditai.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.animeeditai.app.ui.nav.Routes
import com.animeeditai.core.StylePresets

/**
 * Prompt box + built-in style presets + the "AI Generate" action.
 * On tap, real implementation will:
 *  1. Run AudioAnalysisEngine on the selected song -> BeatMap
 *  2. Run VideoAnalysisEngine on each clip -> SceneMap
 *  3. Run StyleInterpreter on (prompt text, selected preset) -> StyleProfile
 *  4. Run EditDecisionEngine on (clips, BeatMap, SceneMaps, StyleProfile) -> EditPlan
 *  5. Load the EditPlan into the timeline-engine and navigate to Timeline
 * Steps 1-4 should run on a background dispatcher with a progress
 * indicator, since audio/video analysis can take real time on-device.
 */
@Composable
fun PromptGenerateScreen(navController: NavHostController) {
    var prompt by remember { mutableStateOf("") }
    val presets = remember { StylePresets.all() }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Describe the edit you want (optional)")
        OutlinedTextField(
            value = prompt,
            onValueChange = { prompt = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("e.g. \"Fast-paced AMV with heavy beat sync\"") }
        )

        Text("Or pick a preset: ${presets.joinToString { it.name }}")

        Button(onClick = { navController.navigate(Routes.TIMELINE) }) {
            Text("Generate Edit")
        }
    }
}
