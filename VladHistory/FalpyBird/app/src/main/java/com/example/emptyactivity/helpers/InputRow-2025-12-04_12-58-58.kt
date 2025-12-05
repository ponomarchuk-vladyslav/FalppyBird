package com.example.emptyactivity.helpers

import android.R
import android.text.TextUtils.replace
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.painter.BrushPainter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// A composable that is used to get input from the user
// Basically a textfield with a label
@ExperimentalMaterial3Api
@Composable
fun InputRowString(
    title: String,
    textFieldText: String,
    dataField: String,
    updateDataField: (String) -> Unit,
    fillMaxHeight: Boolean = false,
    isPassword: Boolean = false
    ) {
    var mod: Modifier = Modifier

    // If the textfield should fill as much height as possible
    if (fillMaxHeight) {
        mod = mod.fillMaxHeight()
    }

    // TextFieldState used if it's a password field
    val textFieldState = remember { TextFieldState() }

    if (isPassword) {
        // This gets the textfield text from the provided string
        LaunchedEffect(dataField) {
            val current = textFieldState.text.toString()
            if (current != dataField) {
                textFieldState.edit {
                    replace(0, length, dataField)
                }
            }
        }

        // This calls the provided update function each time the text of the field is changed
        LaunchedEffect(textFieldState) {
            snapshotFlow { textFieldState.text.toString() }
                .collect { newText ->
                    if (newText != dataField) {
                        updateDataField(newText)
                    }
                }
        }
    }

    Row (Modifier.padding(5.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        // The label
        Text(
            title,
            color = Color.White,
            fontSize = 16.sp,
            modifier = Modifier.width(125.dp)
        )

        // If it's a password, use a basicsecuretextfield with a textfieldstate, and align it to look like a textfield
        if (isPassword) {
            BasicSecureTextField(
                state = textFieldState,
                modifier = mod.padding(start = 10.dp).fillMaxWidth().weight(0.5f),
                textStyle = TextStyle(textAlign = TextAlign.Justify),
                textObfuscationMode = TextObfuscationMode.RevealLastTyped,
                decorator = { innerTextField ->
                    Card(
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 50.dp)
                    ) {
                        Row(Modifier.fillMaxSize().padding(horizontal = 10.dp, vertical = 15.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            innerTextField()
                        }
                    }
                }
            )
        // If not, use instead a regular textfield and use the parameter function to update the pro
        } else {
            TextField(
                value = dataField,
                onValueChange = { updateDataField(it) },
                label = { Text(textFieldText) },
                textStyle = TextStyle(textAlign = TextAlign.Justify),
                shape = RoundedCornerShape(10.dp),
                colors = TextFieldDefaults.textFieldColors(
                    containerColor = Color.White.copy(alpha = 0.5f)
                ),
                modifier = mod.padding(start = 10.dp).fillMaxWidth().weight(0.5f)
            )
        }
    }
}