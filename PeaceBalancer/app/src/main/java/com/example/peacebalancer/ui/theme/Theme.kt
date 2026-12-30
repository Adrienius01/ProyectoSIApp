package com.example.peacebalancer.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

data class ExtraColors(
    val glassEffectFill: Color,
    val glassEffectStroke: Color,
    val mainButton: Color,
    val highlight1: Color,
    val textRelevancy1: Color,
    val textRelevancy2: Color,
    val textRelevancy3: Color,
    val navButton: Color,
    val onNavButton: Color,
    val success: Color,
    val warning: Color
)

private val DarkExtraColors = ExtraColors(
    glassEffectFill = Color(0x0AFFFFFF),
    glassEffectStroke = Color(0x0AE5E5E5),
    mainButton = Color(0xFF285568),
    highlight1 = Color(0x0AFFFFFF),
    textRelevancy1 = Color(0xFFE9F0FB),
    textRelevancy2 = Color(0xFFA0A0A0),
    textRelevancy3 = Color(0xFF5A5A5A),
    navButton = Color(0xFFB8C4FF),
    onNavButton = Color(0xFF18204A),
    success = Color(0xFF81C784),
    warning = Color(0xFFFFD54F)
)

private val LightExtraColors = ExtraColors(
    glassEffectFill = Color(0x1AF3F5FF),
    glassEffectStroke = Color(0x0DFFFFFF),
    mainButton = Color(0xFFE0D1C2),
    highlight1 = Color(0xFFE0D1C2),
    textRelevancy1 = Color(0xFF363B44),
    textRelevancy2 = Color(0xFF656A74),
    textRelevancy3 = Color(0xFF5A5A5A),
    navButton = Color(0xFF4659C9),
    onNavButton = Color.White,
    success = Color(0xFF2E7D32),
    warning = Color(0xFFF9A825)
)

private val LocalExtraColors = staticCompositionLocalOf {
    LightExtraColors
}

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80,
    background = Color(0xFF111111)
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40,
    background = Color(0xFFD4CFC9)

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun PeaceBalancerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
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
    val extraColors = if (darkTheme) DarkExtraColors else LightExtraColors

    CompositionLocalProvider(LocalExtraColors provides extraColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }

}

val MaterialTheme.extraColors: ExtraColors
    @Composable
    get() = LocalExtraColors.current
