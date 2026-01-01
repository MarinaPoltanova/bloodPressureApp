package com.example.compose.presenter.calendar

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavHostController
import com.example.compose.model.calendar.CalendarIntent
import com.example.compose.model.calendar.CalendarState
import com.example.compose.presenter.core.LoadingScreen

@Composable
fun CalendarFragment(
    navController: NavHostController,
    calendarViewModel: CalendarViewModel = CalendarViewModel()
) {
    val state by calendarViewModel.state.observeAsState(CalendarState())

    Column {
        if (state.isLoading == true) {
            Log.i("MariKoko", "CalendarFragment state.isLoading == true")

            LoadingScreen()
        } else if (state.isError == true) {
            BloodPressureError()
        } else {
            CalendarScreen(navController = navController)
        }
    }


    LaunchedEffect(Unit) {
        calendarViewModel.processIntent(CalendarIntent.LoadCalendar)
    }
}
