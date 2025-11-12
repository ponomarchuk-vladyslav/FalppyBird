package com.example.assignment2

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

// The dictionary of rarities
// For now it is numbers, but it could be sprites
val rarities = mapOf(
    "Common (59%)" to "1 to 20",
    "Uncommon (25%)" to "21 to 40",
    "Rare (10%)" to "41 to 60",
    "Epic (5%)" to "61 to 80",
    "Legendary (1%)" to "81 to 100"
)

// Constants for rarity milestones
const val LEGENDARY = 1
const val EPIC = 6
const val RARE = 16
const val UNCOMMON = 41

// Constants for rarity number amounts
const val LEG_MIN = 81
const val LEG_MAX = 101

const val EPIC_MIN = 61
const val EPIC_MAX = 81

const val RARE_MIN = 41
const val RARE_MAX = 61

const val UNC_MIN = 21
const val UNC_MAX = 41

const val COM_MIN = 1
const val COM_MAX = 21

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@Composable
fun GambleScreen(modifier: Modifier = Modifier, orientation: String) {
    // The list of previous rolls
    val previousRollList = rememberMutableStateListOf<Int>()

    // State for the current rolled number
    val rolledNumber = rememberSaveable { mutableIntStateOf(0) }

    // State for the highest rolled number
    val highestNumber = rememberSaveable { mutableIntStateOf(0) }

    // Column to hold the whole screen. Probably turn into a row when rotating
    // I wanted to make a function that returns a column or a row depending on how the screen is
    // oriented, but I couldn't figure out how to, even AI couldn't help, so I decided to just have
    // a column and row with the same values inside
    if (orientation == "Portrait") {
        Column(modifier.padding(start = 5.dp, end = 5.dp)) {
            // Column that holds the chances for each of the possible things to roll
            Column(
                Modifier
                    .background(color = Color(150, 150, 150))
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Text("Rarity (Chance): Values")

                Column {
                    for (rarity in rarities) {
                        Text(rarity.key + ": " + rarity.value)
                    }
                }
            }

            // Card that holds what you got from your roll.
            // Maybe add animation when time permits in the project.
            Card(Modifier.fillMaxWidth()) {
                Text(
                    text = "" + if (rolledNumber.intValue > 0) rolledNumber.intValue else "",
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    fontSize = 100.sp
                )
            }

            // Button to roll a new item
            Button(
                onClick = {
                    // Get a new value
                    rolledNumber.intValue = rollForNumber()

                    // If it is bigger than the last highest value, set it as the highest value
                    if (rolledNumber.intValue > highestNumber.intValue) {
                        highestNumber.intValue = rolledNumber.intValue
                    }

                    // Set it at the top of the Previous Roll list
                    previousRollList.addFirst(rolledNumber.intValue)
                },
                Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Roll New Number") // Rolls for numbers right now, but could be rolling for
                // sprites in the context of a game for final project
            }

            Column(
                Modifier
                    .background(color = Color(150, 150, 150))
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Text("Highest Roll: " + if (highestNumber.intValue > 0) highestNumber.intValue else "")

                Text("Previous Rolls:")

                // LazyColumn that shows your previous rolls
                // Probably should change to LazyRow when rotating
                // Technically the "Display a list of information inputted by user" part of the assignment
                DisplayGivenList(previousRollList)
            }
        }
    // I realize this may be redundant, but I don't really want anything to display if the
    // orientation is not portrait or landscape, since I don't know what those orientations may be.
    } else if (orientation == "Landscape") {
        Row(modifier.padding(start = 5.dp, end = 5.dp)) {
            // Column that holds the chances for each of the possible things to roll
            Column(
                Modifier
                    .background(color = Color(150, 150, 150))
                    .fillMaxHeight()
                    .padding(5.dp)
            ) {
                Text("Rarity (Chance): Values")

                Column {
                    for (rarity in rarities) {
                        Text(rarity.key + ": " + rarity.value)
                    }
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                // Card that holds what you got from your roll.
                // Maybe add animation when time permits in the project.
                Box(Modifier.weight(1f)) {
                    Card(Modifier.fillMaxSize()) {
                        Text(
                            text = "" + if (rolledNumber.intValue > 0) rolledNumber.intValue else "",
                            modifier = Modifier.align(Alignment.CenterHorizontally),
                            fontSize = 100.sp
                        )
                    }
                }

                // Button to roll a new item
                Button(
                    onClick = {
                        // Get a new value
                        rolledNumber.intValue = rollForNumber()

                        // If it is bigger than the last highest value, set it as the highest value
                        if (rolledNumber.intValue > highestNumber.intValue) {
                            highestNumber.intValue = rolledNumber.intValue
                        }

                        // Set it at the top of the Previous Roll list
                        previousRollList.addFirst(rolledNumber.intValue)
                    },
                    Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text("Roll New Number") // Rolls for numbers right now, but could be rolling for
                    // sprites in the context of a game for final project
                }
            }

            Column(
                Modifier
                    .background(color = Color(150, 150, 150))
                    .fillMaxHeight()
                    .padding(5.dp)
            ) {
                Text("Highest Roll: " + if (highestNumber.intValue > 0) highestNumber.intValue else "")

                Text("Previous Rolls:")

                // LazyColumn that shows your previous rolls
                // Probably should change to LazyRow when rotating
                // Technically the "Display a list of information inputted by user" part of the assignment
                DisplayGivenList(previousRollList)
            }
        }
    }
}

// Function to roll for the rarities and get a number of that rarity
fun rollForNumber(): Int {
    // Instance of Random
    val randomGenerator = Random.Default

    // Get a random rarity number from 1 to 100
    val rarityNumber = randomGenerator.nextInt(1,101)

    // If the rarity you got is 1/100, you got Legendary
    if (rarityNumber == LEGENDARY) {
        return randomGenerator.nextInt(LEG_MIN, LEG_MAX)
    }

    // If the rarity you got is 5/100, you got Epic
    if (rarityNumber < EPIC) {
        return randomGenerator.nextInt(EPIC_MIN, EPIC_MAX)
    }

    // If the rarity you got is 10/100, you got Rare
    if (rarityNumber < RARE) {
        return randomGenerator.nextInt(RARE_MIN, RARE_MAX)
    }

    // If the rarity you got is 25/100, you got Uncommon
    if (rarityNumber < UNCOMMON) {
        return randomGenerator.nextInt(UNC_MIN, UNC_MAX)
    }

    // If you got one of the other 59/100, you got Common
    return randomGenerator.nextInt(COM_MIN, COM_MAX)
}