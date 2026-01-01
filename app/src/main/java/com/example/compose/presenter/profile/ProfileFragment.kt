package com.example.compose.presenter.profile

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavHostController
import com.example.compose.model.profile.ProfileIntent
import com.example.compose.model.profile.ProfileState
import com.example.compose.presenter.core.LoadingScreen

@Composable
fun ProfileFragment(
//    navController: NavHostController,
    profileViewModel: ProfileViewModel = ProfileViewModel()
) {

    val state by profileViewModel.state.observeAsState(ProfileState())

    Column {
        if (state.isLoading == true) {
            Log.i("MariKoko", "ProfileFragment state.isLoading == true")

            LoadingScreen()
        } else if (state.isError == true) {
            ProfileError()
        } else {
            ProfileScreen()
        }
    }


    LaunchedEffect(Unit) {
        profileViewModel.processIntent(ProfileIntent.LoadProfile)
    }
}