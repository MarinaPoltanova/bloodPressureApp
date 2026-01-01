package com.example.compose.presenter.profile

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose.model.profile.ProfileIntent
import com.example.compose.model.profile.ProfileState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {
    private val _state = MutableLiveData<ProfileState>()
    val state: LiveData<ProfileState>
        get() = _state

    private val data = emptyList<String>()

    init{
        _state.value = ProfileState()
    }

    fun processIntent(intent: ProfileIntent){
        when (intent){
            is ProfileIntent.LoadProfile -> loadData()
            is ProfileIntent.GetProfile -> getProfile()
            is ProfileIntent.ErrorProfile -> errorProfile()
        }
    }

    private fun loadData(){
        Log.i("MariKoko", "ProfileViewModel intent == loadData")
        _state.value = _state.value?.copy(isLoading = true)

        viewModelScope.launch {
            delay(2000)
//            val data = emptyList<String>()
            _state.value = ProfileState(profile = data)
        }
    }

    private fun getProfile() {
        Log.i("MariKoko", "ProfileViewModel intent == getProfile")
//        val data = emptyList<String>()
        _state.value = _state.value?.copy(
            isLoading = false,
            profile = data
        )
    }

    private fun errorProfile() {
        Log.i("MariKoko", "ProfileViewModel intent == errorProfile")

        _state.value = _state.value?.copy(
            isLoading = false,
            isError = true
        )
    }
}