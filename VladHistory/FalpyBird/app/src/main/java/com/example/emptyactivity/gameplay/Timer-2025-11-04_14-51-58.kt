package com.example.emptyactivity.gameplay

class Timer {
    val tasks: MutableList<>
    
    constructor() {
    }
}

class Task {
    
    constructor(
        action: () -> Unit,
        interval: Int,
        duration: Int,
        callback: () -> Unit
    ) {
        
    }
}