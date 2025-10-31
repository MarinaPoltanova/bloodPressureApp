package com.example.compose.model

data class BloodPressureState(
    val isLoading: Boolean? = false,
    val profile: List<String> = emptyList(),
    val isError: Boolean? = false
)
