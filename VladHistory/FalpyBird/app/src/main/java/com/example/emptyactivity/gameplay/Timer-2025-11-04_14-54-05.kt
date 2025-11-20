package com.example.emptyactivity.gameplay

class Timer {
    val tasks: MutableList<>
    
    constructor() {
    }
}

class Task {
    val action: () -> Unit = {};
    val interval: Int = 0;
    val intervalTimer: Int = 0;
    val totalTime: Int = 0;
    val duration: Int = 0;
    val callback: () -> Unit = {}
    val isDone: Boolean = false;
    
    constructor(
        action: () -> Unit,
        interval: Int,
        duration: Int,
        callback: () -> Unit
    ) {
        action = action;
        
    }
}