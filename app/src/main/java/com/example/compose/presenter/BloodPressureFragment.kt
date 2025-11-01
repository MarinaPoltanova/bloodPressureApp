package com.example.compose.presenter

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import com.example.compose.model.BloodPressureIntent
import com.example.compose.model.BloodPressureState

@Composable
fun  BloodPressureFragment (viewModel: BloodPressureViewModel) {

    val state by viewModel.state.observeAsState(BloodPressureState())

    Column{
        if (state.isLoading == true) {
            Log.i("MariKoko", "BloodPressureFragment state.isLoading == true")

            BloodPressureLoadingScreen()
        } else if (state.isError == true) {
            BloodPressureError()
        } else {
            BloodPressureScreen()
        }
    }


    LaunchedEffect(Unit) {
        viewModel.processIntent(BloodPressureIntent.LoadData)
    }
}
