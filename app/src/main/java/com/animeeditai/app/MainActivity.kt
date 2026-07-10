package com.animeeditai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.animeeditai.app.ui.nav.Routes
import com.animeeditai.app.ui.screens.ExportScreen
import com.animeeditai.app.ui.screens.HomeScreen
import com.animeeditai.app.ui.screens.ImportMediaScreen
import com.animeeditai.app.ui.screens.PromptGenerateScreen
import com.animeeditai.app.ui.screens.TimelineScreen
import com.animeeditai.app.ui.theme.AnimeEditDarkColorScheme
import com.animeeditai.app.ui.theme.AnimeEditShapes
import com.animeeditai.app.ui.theme.AnimeEditTypography
import com.animeeditai.app.ui.theme.Ink

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = AnimeEditDarkColorScheme,
                typography = AnimeEditTypography,
                shapes = AnimeEditShapes
            ) {
                Surface(color = Ink) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = Routes.HOME) {
                        composable(Routes.HOME) { HomeScreen(navController) }
                        composable(Routes.IMPORT) { ImportMediaScreen(navController) }
                        composable(Routes.PROMPT_GENERATE) { PromptGenerateScreen(navController) }
                        composable(Routes.TIMELINE) { TimelineScreen(navController) }
                        composable(Routes.EXPORT) { ExportScreen(navController) }
                    }
                }
            }
        }
    }
}
