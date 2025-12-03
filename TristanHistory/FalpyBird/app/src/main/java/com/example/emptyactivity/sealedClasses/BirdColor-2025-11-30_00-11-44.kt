package com.example.emptyactivity.sealedClasses

sealed class BirdColor<out String> {
    data class Red()
}