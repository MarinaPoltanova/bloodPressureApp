package com.example.compose.model.calendar

sealed class CalendarIntent {
    data object LoadCalendar : CalendarIntent()
    data object GetCalendar : CalendarIntent()
    data class AddNoteCalendar(val calendarData: String) : CalendarIntent()
    data object ErrorCalendar : CalendarIntent()
}