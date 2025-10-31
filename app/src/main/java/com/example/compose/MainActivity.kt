package com.example.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.compose.presenter.BloodPressureFragment
import com.example.compose.presenter.BloodPressureViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel= BloodPressureViewModel()
            BloodPressureFragment(viewModel)
        }
    }
}
