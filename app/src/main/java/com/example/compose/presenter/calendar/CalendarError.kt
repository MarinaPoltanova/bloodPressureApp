package com.example.compose.presenter.calendar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.compose.R

//will fix
@Composable
fun BloodPressureError() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
        ) {
            Text(
                text = stringResource(R.string.blood_pressure_error_text),
                color = Color.Gray
            )

            Text(
                modifier = Modifier
                    .padding(
                        top = 10.dp
                    ),
//                    .clickable(
//                        enabled = true,
//                        onClick =
//                    ),
                text = stringResource(R.string.blood_pressure_error_retry_button),
                color = Color.Blue,
            )
        }
    }
}