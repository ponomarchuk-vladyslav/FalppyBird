package com.example.emptyactivity.gameplay

class Collision {
    fun GetCollisionDirection (x1: Int, y1: Int, width1: Int, height1: Int, 
                               x2: Int, y2: Int, width2: Int, height2: Int): Int {
        val entityBottom = y2 + height2;
        val thisBottom = y1 + height1;
        val entityRight = x2 + width2;
        val thisRight = x1 + width1;

        val bottomCollisionDistance = thisBottom - y2;
        val topCollisionDistance = entityBottom - y1;
        val leftCollisionDistance = entityRight - x1;
        val rightCollisionDistance = thisRight - x2;

        if (topCollisionDistance < bottomCollisionDistance &&
            topCollisionDistance < leftCollisionDistance &&
            topCollisionDistance < rightCollisionDistance
        ) {
            return 0;
        }
        if (bottomCollisionDistance < topCollisionDistance &&
            bottomCollisionDistance < leftCollisionDistance &&
            bottomCollisionDistance < rightCollisionDistance
        ) {
            return 1;
        }
        if (leftCollisionDistance < rightCollisionDistance &&
            leftCollisionDistance < topCollisionDistance &&
            leftCollisionDistance < bottomCollisionDistance
        ) {
            return 2;
        }
        if (rightCollisionDistance < leftCollisionDistance &&
            rightCollisionDistance < topCollisionDistance &&
            rightCollisionDistance < bottomCollisionDistance
        ) {
            return 3;
        }

        return -1;
    }
}