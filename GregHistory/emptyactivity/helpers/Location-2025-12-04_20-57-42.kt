package com.example.emptyactivity.helpers
// Main Code: Greg
data class Location(var x: Float, var y: Float)
{
    fun update(addX: Float, addY: Float){
        x += addX
        y += addY
    }

    fun setPosition(newX: Float, newY: Float){
        x = newX
        y = newY
    }
}