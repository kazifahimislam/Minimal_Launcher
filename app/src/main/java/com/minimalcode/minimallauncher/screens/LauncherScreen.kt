package com.minimalcode.minimallauncher.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.minimalcode.minimallauncher.utils.rememberCurrentTime

@Composable
fun LauncherScreen() {

    val currentTime = rememberCurrentTime()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        Column(
            modifier = Modifier
                .align(Alignment.Center)
        ) {
            Text(
                text = currentTime,
                color = Color.White,
                style = MaterialTheme.typography.displayLarge
            )
        }

        BottomDock(
            modifier = Modifier.align(Alignment.BottomCenter)

        )
    }
}

