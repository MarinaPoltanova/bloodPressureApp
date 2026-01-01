package com.example.compose.presenter.calendar

import android.util.Log
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.DatePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.getSelectedDate
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.compose.model.PastOrPresentSelectableDates
import com.example.compose.model.calendar.CalendarIntent

@Composable
fun CalendarScreen(
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        CustomDatePicker(navController = navController)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomDatePicker(
    modifier: Modifier = Modifier,
    calendarViewModel: CalendarViewModel = CalendarViewModel(),
    navController: NavController
) {
    //реализовать историю, если дата не выбрана
    val state = rememberDatePickerState(
        selectableDates = PastOrPresentSelectableDates
    )

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center

    ) {
        DatePicker(
            state = state,
            modifier = Modifier
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    end = 20.dp
                ),
            contentAlignment = Alignment.CenterEnd,
        ) {

            val selectedDate = state.getSelectedDate().toString()
            Log.i("MariKoko", "CalendarScreen selectedDate ${selectedDate}")
            AddEventButton(
                onClick = {
                    { calendarViewModel.processIntent(CalendarIntent.AddNoteCalendar(selectedDate)) }
                    Log.i("MariKoko", "CalendarScreen onClick")
                },
                navController = { navController.navigate("profile") }
            )
        }
    }
}


@Composable
fun AddEventButton(
    onClick: () -> Unit,
    navController: () -> Unit
) {
    IconButton(
        onClick = { onClick }.let {
            navController
        },
        modifier = Modifier
            .border(
                width = 3.dp,
                brush = Brush.linearGradient(
                    colors = listOf(Color.Red, Color.Red)
                ),
                shape = CircleShape
            ),
        colors = IconButtonColors(
            containerColor = Color.Red,
            contentColor = Color.Red,
            disabledContainerColor = Color.Red,
            disabledContentColor = Color.Red
        )
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Добавить событие",
            tint = Color.White
        )
    }
}