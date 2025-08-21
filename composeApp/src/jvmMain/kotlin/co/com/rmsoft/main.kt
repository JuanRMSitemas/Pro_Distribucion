package co.com.rmsoft

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Pro-Distribucion",
    ) {
        App()
    }
}