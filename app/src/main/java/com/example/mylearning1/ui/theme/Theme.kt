package com.example.mylearning1.ui.theme

import android.app.Activity
import android.graphics.Color.BLUE
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = LIGHT_RED,
    secondary = RED,
    tertiary = DARK_RED,
    background = DARK_BLUE,
    surface = DARK_RED,
    onPrimary = LIGHT_GREY,
    onSecondary = LIGHT_GREY,
    onBackground = LIGHT_GREY,
    onSurface = LIGHT_GREY
)

private val LightColorScheme = lightColorScheme(
    primary = LIGHT_BLUE,
    secondary = DARK_BLUE,
    tertiary = LIGHT_BLUE,
    background = LIGHT_GREY,
    surface = DARK_RED,
    onPrimary = LIGHT_GREY,
    onSecondary = LIGHT_GREY,
    onBackground = DARK_BLUE,
    onSurface = DARK_BLUE
)


@Composable
fun MyLearning1Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}