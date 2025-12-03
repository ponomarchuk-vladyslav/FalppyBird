package com.example.emptyactivity.sealedClasses

sealed class BirdColor<out String> {
    object Red
    object Yellow
    object Blue
}