package com.animeeditai.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
 * Landing screen. Real version will list recent projects (via storage
 * module) above the primary "New Project" action; kept minimal here since
 * the Project Manager is a later build step.
 */
@Composable
fun HomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(PaddingValues(24.dp)),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Anime Edit AI")
        Button(onClick = { navController.navigate(Routes.IMPORT) }) {
            Text("New Project")
        }
    }
}
