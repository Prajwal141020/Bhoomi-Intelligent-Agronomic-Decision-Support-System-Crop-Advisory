package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = BhoomiGreenPrimaryDark,
    onPrimary = Color(0xFF00390B),
    primaryContainer = BhoomiGreenContainerDark,
    onPrimaryContainer = Color(0xFFA5D6A7),
    secondary = Color(0xFFAED581),
    onSecondary = Color(0xFF1B3700),
    secondaryContainer = Color(0xFF2A5000),
    onSecondaryContainer = Color(0xFFC5E1A5),
    tertiary = Color(0xFFFFD54F),
    onTertiary = Color(0xFF3E2723),
    background = BhoomiBackgroundDark,
    surface = BhoomiSurfaceDark,
    surfaceVariant = BhoomiSurfaceVariantDark,
    onBackground = Color(0xFFE2E3DE),
    onSurface = Color(0xFFE2E3DE),
    onSurfaceVariant = Color(0xFFC4C8BA),
    outline = Color(0xFF8E928A)
  )

private val LightColorScheme =
  lightColorScheme(
    primary = BhoomiGreenPrimary,
    onPrimary = BhoomiGreenOnPrimary,
    primaryContainer = BhoomiGreenContainer,
    onPrimaryContainer = BhoomiGreenOnContainer,
    secondary = BhoomiSecondary,
    onSecondary = BhoomiOnSecondary,
    secondaryContainer = BhoomiSecondaryContainer,
    onSecondaryContainer = BhoomiOnSecondaryContainer,
    tertiary = BhoomiHarvestGold,
    onTertiary = BhoomiOnHarvestGold,
    tertiaryContainer = BhoomiGoldContainer,
    onTertiaryContainer = BhoomiOnGoldContainer,
    background = BhoomiBackgroundLight,
    surface = BhoomiSurfaceLight,
    surfaceVariant = BhoomiSurfaceVariantLight,
    onBackground = BhoomiTextPrimary,
    onSurface = BhoomiTextPrimary,
    onSurfaceVariant = BhoomiTextSecondary,
    outline = BhoomiBorderColor,
    outlineVariant = Color(0xFFC4C8BA)
  )

@Composable
fun BhoomiTheme(
  // Default to false so Bhoomi's distinctive agrarian light aesthetic is consistent and has high contrast
  darkTheme: Boolean = false,
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }
      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
