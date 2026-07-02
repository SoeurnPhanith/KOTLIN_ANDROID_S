package com.example.prepare_kotlin_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.prepare_kotlin_android.ui.theme.TextAndModify


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //calling class splash screen
//        installSplashScreen()

        setContent {
            //calling method to use
            //TextAndModify()
        }
    }
}