package com.totalteam.totalapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "TotalApp",
    ) {
        App()
    }
}