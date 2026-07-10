package com.animeeditai.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.animeeditai.app.ui.nav.Routes

/**
 * Timeline + preview screen. Real implementation renders the EditPlan
 * produced by the decision-engine as a scrollable, draggable clip track
 * (timeline-engine backs this with undo/redo command history) alongside
 * a Media3 ExoPlayer preview composited with the effects-engine's live
 * GPU preview pipeline.
 */
@Composable
fun TimelineScreen(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Timeline (preview + clip track go here)")
        Button(onClick = { navController.navigate(Routes.EXPORT) }) {
            Text("Export")
        }
    }
}
