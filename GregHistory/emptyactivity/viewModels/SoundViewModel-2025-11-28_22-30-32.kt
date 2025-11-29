package com.example.emptyactivity.viewModels

import android.content.Context
import android.media.AudioAttributes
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
import kotlinx.coroutines.Dispatchers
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

    // Sound ids used by the sound player
    private var _jumpSoundId = mutableIntStateOf(0)

    //  Track if sound is loaded and ready to play
    private var _soundLoaded = mutableStateOf(false)

    // Actual sound player
    val attrs = AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_GAME)
        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
        .setFlags(AudioAttributes.FLAG_LOW_LATENCY)
        .build()

    val soundPool = SoundPool.Builder()
        .setMaxStreams(10)
        .setAudioAttributes(attrs)
        .build()
    //val SoundPool = SoundPool(10, AudioManager., 1)
    val MusicPlayer = MediaPlayer.create(context, R.raw.background_music)

    // Track if user is logged in
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    init{
        // Set up load complete listener to know when sound is ready
        soundPool.setOnLoadCompleteListener { _, sampleId, status ->
            if (status == 0 && sampleId == _jumpSoundId.intValue){
                _soundLoaded.value = true
            }
        }

        _jumpSoundId.intValue = soundPool.load(context, R.raw.flap, 1)

        // Observe current user and update volume
        viewModelScope.launch {
            authRepository.currentUser().collectLatest { user ->
                if (user != null && user.email.isNotEmpty()){
                    // User is logged in and update their stuff according to database
                    _isLoggedIn.value = true
                    _soundsVolume.floatValue = user.soundVolume
                    _musicVolume.floatValue = user.musicVolume
                } else{
                    // user is not logged in, progress not saved
                    _isLoggedIn.value = false
                    _soundsVolume.floatValue = 1f
                    _musicVolume.floatValue = 1f
                }
            }
        }

//        _jumpSoundId.intValue = soundPool.load(context, R.raw.flap, 1)

        soundPool.setOnLoadCompleteListener { _, sampleId, status ->
            if(status == 0 && sampleId == _jumpSoundId.intValue){
                _soundLoaded.value = true
                soundPool.play(_jumpSoundId.intValue, 0f, 0f, 0, 0, 1.0f)
            }
        }

        MusicPlayer.isLooping = true
        MusicPlayer.start()
    }

    fun setSoundVolume(volume: Float){
        var temp = volume
        
        if (volume > 1f) {
            temp = 1f
        } else if (volume < 0f) {
            temp = 0f
        }
        
        _soundsVolume.floatValue = temp
        //SoundPool.setVolume(_jumpSoundId.intValue, temp, temp)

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

        _musicVolume.floatValue = temp
        MusicPlayer.setVolume(temp, temp)

        // Update in database if user is logged in
        if(isLoggedIn.value) authRepository.updateMusicVolume(temp)
    }

    fun playJumpSound() {
        viewModelScope.launch(Dispatchers.Default) {
            soundPool.play(_jumpSoundId.intValue, SoundsVolume, SoundsVolume, 0, 0, 1.0f)

        }
    }

    override fun onCleared() {
        MusicPlayer.stop()
        MusicPlayer.release()
        soundPool.release()
    }
}