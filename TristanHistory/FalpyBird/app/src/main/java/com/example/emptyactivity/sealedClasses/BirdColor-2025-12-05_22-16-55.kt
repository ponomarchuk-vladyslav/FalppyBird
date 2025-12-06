package com.example.emptyactivity.sealedClasses

import com.example.emptyactivity.entities.Bird
import com.example.emptyactivity.helpers.Sprites
import com.example.emptyactivity.sprites.Sprite
// Main Coder: Tristan

/** Comment assisted by AI
 * A sealed class representing the available bird skin colors, each bound to
 * three animation sprites from the shared sprite sheet.
 * 
 * 
 *
 */
sealed class BirdColor(val sprite1: Sprite, val sprite2: Sprite, val sprite3: Sprite) {
    object Red : BirdColor(Sprites.FLAPPYBIRD, Sprites.FLAPPYBIRD2, Sprites.FLAPPYBIRD3)
    object Yellow : BirdColor(Sprites.YELLOWBIRD, Sprites.YELLOWBIRD2, Sprites.YELLOWBIRD3)
    object Blue : BirdColor(Sprites.BLUEBIRDBIRD, Sprites.BLUEBIRDIRD2, Sprites.BLUEBIRD3)
}

fun birdColorNameToBirdColor(birdColorName: String): BirdColor {
    // From the color class name, get the class itself
    val birdColor: BirdColor = when(birdColorName) {
        BirdColor.Red.javaClass.name -> BirdColor.Red
        BirdColor.Yellow.javaClass.name -> BirdColor.Yellow
        BirdColor.Blue.javaClass.name -> BirdColor.Blue
        else -> throw IllegalArgumentException(
            "That bird color has not been mapped " +
                "in birdColorNameToBirdColor yet."
        )
    }

    return birdColor
}

val allBirdColors: List<BirdColor> = listOf(
    BirdColor.Red,
    BirdColor.Blue,
    BirdColor.Yellow
)