package com.example.emptyactivity.gameplay

import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.runtime.MutableState

class Timer {
    private var _tasks: MutableList<Task> = mutableListOf<Task>();
    
    constructor() {
    }

    fun update(dt: Float) {
        removeFinishedTasks();
        updateTasks(dt);
    }

    fun addTask(
        action: (Float) -> Unit,
        interval: Float,
        duration: Float = 0f,
        callback: () -> Unit
    ) {
        _tasks.add(Task(action, interval, duration, callback))
    }

    fun updateTasks(dt: Float) {
        _tasks.forEach { task -> 
            task.update(dt)
        }
    }

    fun removeFinishedTasks() {
        _tasks = _tasks.filter { task -> !task.IsDone }.toMutableList();
    }

    fun clear() {
        _tasks = mutableListOf<Task>();
    }

    fun tween(
        vararg tweenableParams: Pair<MutableState<Float>, Float>,
        duration: Float,
        callback: () -> Unit
    ) {
        val startingValues = tweenableParams.map { it.first.value }

        this.addTask(
            { time: Float ->
                tweenableParams.mapIndexed { i, (state, end) ->
                    val duration = if (end - state.value > 0) 1 else -1;
                    val startValue = startingValues[i];
                    val endValue = end;
                    val currentValue = startValue + ( (endValue - startValue) * (time / duration) )
                }
            },
            0f,
            duration,
            callback
        );
    }
}

class Task {
    var Action: (Float) -> Unit = {};
    var Interval: Float = 0f;
    var IntervalTimer: Float = 0f;
    var TotalTime: Float = 0f;
    var Duration: Float = 0f;
    var Callback: () -> Unit = {}
    var IsDone: Boolean = false;
    
    constructor(
        action: (Float) -> Unit,
        interval: Float,
        duration: Float,
        callback: () -> Unit
    ) {
        Action = action;
        Interval = interval;
        Duration = duration
        Callback = callback;
        
    }

    fun update(dt: Float) {
        IntervalTimer += dt;
        TotalTime += dt;

        if (Interval == 0f) {
            Action(TotalTime);
        } else if (IntervalTimer >= Interval) {
            Action();
            IntervalTimer = 0f;
        }

        if (Duration != 0f && TotalTime >= Duration) {
            Callback();
            IsDone = true;
        }
    }
}