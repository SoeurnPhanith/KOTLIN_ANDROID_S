package com.example.prepare_kotlin_android.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun TextAndModify(){

    Box(
        modifier = Modifier.fillMaxWidth().fillMaxHeight(),
        contentAlignment = Alignment.Center
    ){

    }
    Text(
        textDecoration = TextDecoration.Underline,
        text = "Welcome to kotlin",
        modifier = Modifier
            .background(Color.Cyan)
            .padding(5.dp),
        //modifier is used for implement design and having many method in it
        textAlign = TextAlign.Center, //center on align
        fontSize = 17.sp,
        color = Color.White,
        fontStyle = FontStyle.Italic,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        overflow = TextOverflow.Ellipsis
    )

}