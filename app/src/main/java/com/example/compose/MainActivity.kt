package com.example.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.compose.presenter.calendar.CalendarFragment
import com.example.compose.presenter.profile.ProfileFragment


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "calendar"
                ) {
                    composable("calendar") { CalendarFragment(navController) }
//                    composable("profile") { ProfileFragment(navController ) }
                    composable("profile") { ProfileFragment() }
                }
        }
    }
}
