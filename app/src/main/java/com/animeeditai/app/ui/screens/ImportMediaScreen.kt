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
 * Media import screen. Real implementation wires up
 * ActivityResultContracts.PickMultipleVisualMedia for clips and a document
 * picker (filtered to audio mime types) for the song, then hands the
 * resulting URIs to the storage module for caching/transcode-check before
 * proceeding. Left as a stub with a direct nav call so the rest of the flow
 * (prompt -> generate -> timeline -> export) is wired end-to-end already.
 */
@Composable
fun ImportMediaScreen(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Import clips and a song")
        Button(onClick = { /* TODO: launch clip picker */ }) {
            Text("Select Anime Clips")
        }
        Button(onClick = { /* TODO: launch audio picker */ }) {
            Text("Select Song")
        }
        Button(onClick = { navController.navigate(Routes.PROMPT_GENERATE) }) {
            Text("Continue")
        }
    }
}
