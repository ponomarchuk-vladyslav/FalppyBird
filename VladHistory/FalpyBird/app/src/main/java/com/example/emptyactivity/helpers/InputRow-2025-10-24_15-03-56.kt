package com.example.emptyactivity.helpers

import android.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InputRowString(title: String, textFieldText: String, dataField: String) {
    Row {
        Text(
            "Confirm Password",
            color = Color.White,
            fontSize = 16.sp
        )

        TextField(
            value = repeatPassword,
            onValueChange = { username = it },
            label = { Text("Write note here") },
            textStyle = TextStyle(textAlign = TextAlign.Justify),
            shape = RectangleShape,
            modifier = Modifier.padding(start = 10.dp).height(20.dp).weight(0.5f)
        )
    }
}