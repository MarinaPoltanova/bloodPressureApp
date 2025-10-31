package com.example.compose.model

sealed class BloodPressureIntent {
         data object LoadData : BloodPressureIntent()
         data object GetBloodPressure : BloodPressureIntent()
         data object ErrorBloodPressure : BloodPressureIntent()
//        data class UpdateProfile(val profile: Profile) : ProfileIntent
//        data object DeleteProfile : ProfileIntent
//        data object BlockProfile : ProfileIntent
//    }
}