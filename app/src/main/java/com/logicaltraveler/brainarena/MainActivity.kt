package com.logicaltraveler.brainarena

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.tooling.preview.Preview
import com.logicaltraveler.brainarena.Navigation.gameNavigation
import com.logicaltraveler.brainarena.ui.theme.BrainArenaTheme
import com.logicaltraveler.brainarena.ui.theme.navbarColor
import com.logicaltraveler.brainarena.ui.theme.statusbarcolor
import com.logicaltraveler.brainarena.userInterface.Login
import com.logicaltraveler.brainarena.userInterface.Selection

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                scrim = statusbarcolor.toArgb(),
                darkScrim = statusbarcolor.toArgb()
            ),
            navigationBarStyle = SystemBarStyle.light(
                scrim = navbarColor.toArgb(),
                darkScrim = navbarColor.toArgb()
            )
        )
        setContent {
            BrainArenaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { inner ->
                    Box(Modifier.padding(inner))
                    {
                        gameNavigation()
                    }
                }
            }
        }
    }
}

