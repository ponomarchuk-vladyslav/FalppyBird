package com.example.emptyactivity.helpers

data class Location(var x: Float, var y: Float)
{
    fun update(addX: Float, addY: Float){
        x += addX
        
    }
}