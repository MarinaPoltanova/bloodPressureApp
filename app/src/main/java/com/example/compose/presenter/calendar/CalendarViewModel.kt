package com.example.compose.presenter.calendar

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose.model.calendar.CalendarIntent
import com.example.compose.model.calendar.CalendarState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CalendarViewModel : ViewModel() {
    private val _state = MutableLiveData<CalendarState>()
    val state: LiveData<CalendarState>
        get() = _state

    private val data = emptyList<String>()

    init{
        _state.value = CalendarState()
    }

    fun processIntent(intent: CalendarIntent){
        when (intent){
            is CalendarIntent.LoadCalendar -> loadData()
            is CalendarIntent.GetCalendar -> getCalendar()
            is CalendarIntent.AddNoteCalendar -> addCalendarNote(intent.calendarData)
            is CalendarIntent.ErrorCalendar -> errorCalendar()
        }
    }

    private fun loadData(){
        Log.i("MariKoko", "CalendarViewModel intent == loadData")
        _state.value = _state.value?.copy(isLoading = true)

        viewModelScope.launch {
            delay(2000)
            _state.value = CalendarState(calendar = data)
        }
    }

    private fun getCalendar() {
        Log.i("MariKoko", "CalendarViewModel intent == getCalendar")
        _state.value = _state.value?.copy(
            isLoading = false,
            calendar = data
        )
    }

    private fun errorCalendar() {
        Log.i("MariKoko", "CalendarViewModel intent == errorCalendar")

        _state.value = _state.value?.copy(
            isLoading = false,
           isError = true
        )
    }

   fun addCalendarNote(calendarData: String) {
        Log.i("MariKoko", "CalendarViewModel intent == addNoteCalendar")

        _state.value = _state.value?.copy(
            isLoading = false,
            isError = false,
            addNoteCalendar = calendarData
        )
    }
}