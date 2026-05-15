package com.example.finalapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.finalapplication.screens.AIGuideScreen
import com.example.finalapplication.screens.HomeScreen
import com.example.finalapplication.screens.LostFoundScreen
import com.example.finalapplication.screens.MapScreen
import com.example.finalapplication.screens.SafetyScreen
import com.example.finalapplication.screens.ScheduleScreen
import com.example.finalapplication.screens.SplashScreen
import com.example.finalapplication.screens.StoriesScreen
import com.example.finalapplication.screens.UpcomingJatresScreen
import com.example.finalapplication.ui.theme.JatraNammaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JatraNammaTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding()
                        .navigationBarsPadding(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = "splash"
                    ) {
                        composable("splash") {
                            SplashScreen(onSplashComplete = {
                                navController.navigate("home") {
                                    popUpTo("splash") { inclusive = true }
                                }
                            })
                        }
                        composable("home") { HomeScreen(navController) }
                        composable("schedule") { ScheduleScreen(onBackClick = { navController.popBackStack() }) }
                        composable("stories") { StoriesScreen(onBackClick = { navController.popBackStack() }) }
                        composable("safety") { SafetyScreen(onBackClick = { navController.popBackStack() }) }
                        composable("map") { MapScreen(onBackClick = { navController.popBackStack() }) }
                        composable("lost_found") { LostFoundScreen(onBackClick = { navController.popBackStack() }) }
                        composable("ai_guide") { AIGuideScreen(onBackClick = { navController.popBackStack() }) }
                        composable("upcoming_jatres") { UpcomingJatresScreen(onBackClick = { navController.popBackStack() }) }
                    }
                }
            }
        }
    }
}