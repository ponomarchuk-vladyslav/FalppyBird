package com.example.emptyactivity.helpers
// Main Code: Greg
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

data class Hitbox(val location: Location, var width: Float, var height: Float, val offsetX: Float = 0f, val offsetY: Float = 0f) {
    val x: Float get() = location.x + offsetX
    val y: Float get() = location.y + offsetY

    fun intersects(other:  Hitbox): Boolean {
        return x < other.x + other.width && x + width > other.x && y < other.y + other.height && y + height > other.y
    }

    fun DrawScope.renderDebug(){
        drawRect(color = Color.Red, topLeft = Offset(x,y), size = Size(width, height),  style = Stroke(width = 2f))
    }
}