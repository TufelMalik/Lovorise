package com.techquantum.lovoriseapp.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.techquantum.lovoriseapp.theme.ThemeColors.DarkBackground
import com.techquantum.lovoriseapp.theme.ThemeColors.DarkSurface
import com.techquantum.lovoriseapp.theme.ThemeColors.LightBackground
import com.techquantum.lovoriseapp.theme.ThemeColors.LightSurface
import com.techquantum.lovoriseapp.theme.ThemeColors.Primary
import com.techquantum.lovoriseapp.theme.ThemeColors.PrimaryVariant
import com.techquantum.lovoriseapp.theme.ThemeColors.Secondary
import com.techquantum.lovoriseapp.theme.ThemeColors.SecondaryVariant
import com.techquantum.lovoriseapp.theme.ThemeColors.TextPrimary
import com.techquantum.lovoriseapp.theme.ThemeColors.TextPrimaryDark
import com.techquantum.lovoriseapp.theme.ThemeColors.TextSecondary

private val DarkColorScheme = darkColorScheme(
    primary = Primary,
    onPrimary = TextPrimaryDark,
    primaryContainer = PrimaryVariant,
    onPrimaryContainer = TextPrimaryDark,
    secondary = Secondary,
    onSecondary = TextPrimaryDark,
    secondaryContainer = SecondaryVariant,
    onSecondaryContainer = TextPrimaryDark,
    tertiary = Secondary,
    onTertiary = TextPrimaryDark,
    background = DarkBackground,
    onBackground = TextPrimaryDark,
    surface = DarkSurface,
    onSurface = TextSecondary
)

private val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = TextPrimary,
    primaryContainer = PrimaryVariant,
    onPrimaryContainer = TextPrimary,
    secondary = Secondary,
    onSecondary = TextPrimary,
    secondaryContainer = SecondaryVariant,
    onSecondaryContainer = TextPrimary,
    tertiary = Secondary,
    onTertiary = TextPrimary,
    background = LightBackground,
    onBackground = TextPrimary,
    surface = LightSurface,
    onSurface = TextSecondary
)

@Composable
fun LovoriseTheme(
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