package com.example.emptyactivity.gameplay

class Timer {
    val tasks: MutableList<>
    
    constructor() {
    }
}

class Task {
    var Action: () -> Unit = {};
    var Interval: Int = 0;
    var intervalTimer: Int = 0;
    var totalTime: Int = 0;
    var duration: Int = 0;
    var callback: () -> Unit = {}
    var isDone: Boolean = false;
    
    constructor(
        action: () -> Unit,
        interval: Int,
        duration: Int,
        callback: () -> Unit
    ) {
        action = action;
        
    }
}