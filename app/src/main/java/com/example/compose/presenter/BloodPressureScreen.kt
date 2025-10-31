package com.example.compose.presenter

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.compose.R
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun BloodPressureScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        LastDateMenses()
        SortDates()
        CalendarScreen()
        AddBloodPressure()
        ListBloodPressure()
    }
}

@Composable
private fun ListBloodPressure(
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(
                horizontal = 3.dp
            )
            .background(
                color = Color.LightGray,
                shape = RoundedCornerShape(4.dp)
            )
    ) {

    }

}

@Composable
private fun AddBloodPressure(
    modifier: Modifier = Modifier
) {

}

@Composable
private fun SortDates(
    modifier: Modifier = Modifier
) {
Button(
    onClick = {},
    modifier = modifier
        .wrapContentSize()
        .padding(
            horizontal = 3.dp
        ),
    shape = RoundedCornerShape(4.dp),
    colors = ButtonColors(
        containerColor = Color.Gray,
        contentColor = Color.Gray,
        disabledContainerColor = Color.Red,
        disabledContentColor = Color.Red

    )
) {
    Text(
        text = stringResource(R.string.blood_pressure_sort_button),
        color = Color.White
    )

}
}

@Composable
private fun LastDateMenses(
    modifier: Modifier = Modifier
) {
    Text(
        text = stringResource(R.string.blood_pressure_last_menses),
        modifier = modifier
            .fillMaxWidth()
            .padding(
                start = 10.dp
            ),
        color = Color(Color.DarkGray.value)
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarScreen() {
    val currentDate = remember { LocalDate.now() }
    val daysInMonth = remember(currentDate) { getDaysInMonth(currentDate) }

    Column {
        Text(
            text = currentDate.month.name,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.fillMaxWidth()
        )
        LazyColumn {
            items(daysInMonth.size) { day ->
                Text(

                    text = (DateTimeFormatter.ofPattern("dd")).toString(),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

fun getDaysInMonth(date: LocalDate): List<LocalDate> {
    val startOfMonth = date.withDayOfMonth(1)
    val endOfMonth = date.withDayOfMonth(date.lengthOfMonth())
    return (startOfMonth.dayOfMonth..endOfMonth.dayOfMonth).map {
        startOfMonth.withDayOfMonth(it)
    }
}
