package com.example.emptyactivity.gameplay

class Timer {
    val tasks: MutableList<>
    
    constructor() {
    }
}

class Task {
    val action: () -> Unit = {};
    val interval: Int = 
    constructor(
        action: () -> Unit,
        interval: Int,
        duration: Int,
        callback: () -> Unit
    ) {
        
    }
}