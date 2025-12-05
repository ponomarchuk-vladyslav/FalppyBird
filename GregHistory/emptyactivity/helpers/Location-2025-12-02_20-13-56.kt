package com.example.emptyactivity.helpers

data class Location(var x: Float, var y: Float)
{
    /**
     * Moves the location by adding offsets to the current x and y.
     *
     * @param addX How much to move horizontally.
     * @param addY How much to move vertically.
     */
    fun update(addX: Float, addY: Float){
        x += addX
        y += addY
    }

    fun setPosition(newX: Float, newY: Float){
        x = newX
        y = newY
    }
}