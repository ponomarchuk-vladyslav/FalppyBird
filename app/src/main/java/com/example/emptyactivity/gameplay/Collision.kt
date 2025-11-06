package com.example.emptyactivity.gameplay

class Collision {
    companion object {
        fun IsAABBCollision(
            x1: Int, y1: Int, width1: Int, height1: Int,
            x2: Int, y2: Int, width2: Int, height2: Int
        ): Boolean {
            return x1 + width1 >= x2 && x1 <= x2 + width2 && y1 + height1 >= y2 && y1 <= y2 + height2;
        }
    }
}