package com.example.prepare_kotlin_android.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun LearningColumnLayout(){

    Column() {
        Text(
            text = "Orange",
            color = Color.White,
            modifier = Modifier
                .background(Color.Yellow)
                .padding(

                     
                )
        )
    }

}