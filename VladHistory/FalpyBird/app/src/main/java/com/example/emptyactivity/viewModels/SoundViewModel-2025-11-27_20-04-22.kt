package com.example.emptyactivity.viewModels

import android.content.Context
import android.media.AudioManager
import android.media.MediaPlayer
import android.media.SoundPool
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.emptyactivity.R
import com.example.emptyactivity.interfaces.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SoundViewModel(private  val authRepository: AuthRepository, context: Context) : ViewModel() {
    // Actual sound and music volumes from database/user state
    private val _soundsVolume = mutableFloatStateOf(0f)
    val SoundsVolume: Float
        get() = _soundsVolume.floatValue

    private val _musicVolume = mutableFloatStateOf(0f)
    val MusicVolume: Float
        get() = _musicVolume.floatValue

    // the actual sound players
    val JumpSoundPlayer = MediaPlayer.create(context, R.raw.flap)
    val MusicSoundPlayer = MediaPlayer.create(context, R.raw.background_music)

    private var _jumpSoundId = mutableIntStateOf(0)
    private var _musicSoundId = mutableIntStateOf(0)

    val SoundPool = SoundPool(10, AudioManager.STREAM_MUSIC, 1)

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

        MusicSoundPlayer.isLooping = true
        MusicSoundPlayer.start()

        _jumpSoundId = SoundPool.load(context, R.raw.flap, 1)
        _musicSoundId = SoundPool.load(context, R.raw.background_music, 1)
    }

    fun setSoundVolume(volume: Float){
        var temp = volume
        
        if (volume > 1f) {
            temp = 1f
        } else if (volume < 0f) {
            temp = 0f
        }
        
        _soundsVolume.value = temp

        JumpSoundPlayer.setVolume(temp, temp)

        // Update in database if user is logged in
        if(isLoggedIn.value) authRepository.updateSoundVolume(temp)
    }

    fun setMusicVolume(volume: Float){
        var temp = volume

        if (volume > 1f) {
            temp = 1f
        } else if (volume < 0f) {
            temp = 0f
        }

        _musicVolume.value = temp

        MusicSoundPlayer.setVolume(temp, temp)

        // Update in database if user is logged in
        if(isLoggedIn.value) authRepository.updateMusicVolume(temp)
    }

    override fun onCleared() {
        MusicSoundPlayer.stop()
        MusicSoundPlayer.release()
        JumpSoundPlayer.stop()
        JumpSoundPlayer.release()
    }
}