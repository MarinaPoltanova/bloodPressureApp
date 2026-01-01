package com.example.compose.model.calendar

data class CalendarState(
    val isLoading: Boolean? = false,
    val calendar: List<String> = emptyList(),
    val addNoteCalendar: String? = null,
    val isError: Boolean? = false
)