package com.example.compose.model.profile

data class ProfileState (
    val isLoading: Boolean? = false,
    val profile: List<String> = emptyList(),
    val isError: Boolean? = false
)