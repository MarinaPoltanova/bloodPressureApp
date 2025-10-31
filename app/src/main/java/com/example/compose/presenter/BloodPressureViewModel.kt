package com.example.compose.presenter

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose.model.BloodPressureIntent
import com.example.compose.model.BloodPressureState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class BloodPressureViewModel : ViewModel() {
    private val _state = MutableLiveData<BloodPressureState>()
    val state: LiveData<BloodPressureState>
        get() = _state

    private val data = emptyList<String>()

    init{
        _state.value = BloodPressureState()
    }

    fun processIntent(intent: BloodPressureIntent){
        when (intent){
            is BloodPressureIntent.LoadData -> loadData()
            is BloodPressureIntent.GetBloodPressure -> getBloodPressure()
            is BloodPressureIntent.ErrorBloodPressure -> errorBloodPressure()
        }
    }

    private fun loadData(){
        Log.i("MariKoko", "BloodPressureViewModel intent == loadData")
        _state.value = _state.value?.copy(isLoading = true)

        viewModelScope.launch {
            delay(2000)
//            val data = emptyList<String>()
            _state.value = BloodPressureState(profile = data)
        }
    }

    private fun getBloodPressure() {
        Log.i("MariKoko", "BloodPressureViewModel intent == getBloodPressure")
//        val data = emptyList<String>()
        _state.value = _state.value?.copy(
            isLoading = false,
            profile = data
        )
    }

    private fun errorBloodPressure() {
        Log.i("MariKoko", "BloodPressureViewModel intent == errorBloodPressure")

        _state.value = _state.value?.copy(
            isLoading = false,
           isError = true
        )
    }
}