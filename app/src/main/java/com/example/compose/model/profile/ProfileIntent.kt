package com.example.compose.model.profile

sealed class ProfileIntent {
    data object LoadProfile : ProfileIntent()
    data object GetProfile : ProfileIntent()
    data object ErrorProfile : ProfileIntent()
}