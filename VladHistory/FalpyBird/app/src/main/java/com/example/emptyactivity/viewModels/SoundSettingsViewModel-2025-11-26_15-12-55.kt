package com.example.emptyactivity.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.emptyactivity.interfaces.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SoundSettingsViewModel(private  val authRepository: AuthRepository) : ViewModel() {
    // Actual sound and music volumes from database/user state
    private val _soundsVolume = MutableStateFlow(0f)
    val SoundsVolume: StateFlow<Float> = _soundsVolume

    private val _musicVolume = MutableStateFlow(0f)
    val MusicVolume: StateFlow<Float> = _musicVolume

    // Track if user is logged in
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    init{
        // Observe current user and update volume
        viewModelScope.launch {
            authRepository.currentUser().collectLatest { user ->
                if (user != null && user.email.isNotEmpty()){
                    // User is logged in and update their stuff according to database
                    _isLoggedIn.value = true
                    _soundsVolume.value = user.soundVolume
                    _musicVolume.value = user.musicVolume
                } else{
                    // user is not logged in, progress not saved
                    _isLoggedIn.value = false
                    _soundsVolume.value = 1f
                    _musicVolume.value = 1f
                }
            }
        }
    }

    fun setSoundVolume(volume: Float){
        var temp = volume
        
        if (volume > 1f) {
            temp = 1f
        } else if (volume < 0f) {
            temp = 0f
        }
        
        _soundsVolume.value = temp

        // Update in database if user is logged in
        if(isLoggedIn.value) authRepository.updateSoundVolume(temp)
    }

    fun setSoundVolume(volume: Float){
        var temp = volume

        if (volume > 1f) {
            temp = 1f
        } else if (volume < 0f) {
            temp = 0f
        }

        _soundsVolume.value = temp

        // Update in database if user is logged in
        if(isLoggedIn.value) authRepository.updateSoundVolume(temp)
    }

    fun getCurrentBalance(): Int = _targetCoins.value
}