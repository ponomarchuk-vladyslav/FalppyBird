package com.example.emptyactivity.gameplay

class Hitbox {
    var x: Int = 0
    var y: Int = 0
    var width: Int = 0
    var height: Int = 0

    constructor(newX: Int, newY: Int, newWidth: Int, newHeight: Int) {
        x = newX
        y = newY
        width = newWidth
        height = newHeight
    }

    fun DidCollide(target: Hitbox) {
        return isAABBCollision(
            this.position.x,
            this.position.y,
            this.dimensions.x,
            this.dimensions.y,
            target.position.x,
            target.position.y,
            target.dimensions.x,
            target.dimensions.y,
        );
    }
}