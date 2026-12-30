package com.example.peacebalancer.ui.elements

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.peacebalancer.R
import com.example.peacebalancer.ui.theme.extraColors

//The NavBar
@Composable
fun BottomNavBarV3(
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier
        .height(56.dp)
        .background(Color(0xFF1A1A1A), shape = RoundedCornerShape(24.dp))
        .border(width = 2.dp, color = MaterialTheme.extraColors.glassEffectStroke, shape = RoundedCornerShape(24.dp)),
    ){
        Row(
            modifier = Modifier
                .fillMaxSize(1f)
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            NavButtonStyle01(
                name = "Home",
                icon = painterResource(id = R.drawable.home_24),
                modifier = Modifier.weight(1f),
                iconSize = 20.dp
            )
            NavButtonStyle01(
                name = "Stats",
                icon = painterResource(id = R.drawable.stats_24),
                modifier = Modifier.weight(1f),
                iconSize = 20.dp
            )
            NavButtonStyle01(
                name = "Music",
                icon = painterResource(id = R.drawable.music_24),
                modifier = Modifier.weight(1f),
                iconSize = 20.dp
            )
            NavButtonStyle01(
                name = "Settings",
                icon = painterResource(id = R.drawable.settings_24),
                modifier = Modifier.weight(1f),
                iconSize = 20.dp
            )

        }
    }

}


// The default no background buttons
@Composable
fun NavButtonStyle01(
    name: String,
    icon: Painter,
    modifier: Modifier = Modifier,
    iconSize: Dp = 24.dp,
    onClick: () -> Unit = { }
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.extraColors.navButton.copy(alpha = 0f),
            contentColor = MaterialTheme.extraColors.textRelevancy1
        )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxHeight(0.7f)
                .fillMaxWidth(1f)
        ) {
            Icon(
                painter = icon,
                contentDescription = name,
                modifier = Modifier
                    .aspectRatio(1f)
                    .weight(0.65f)
                    .fillMaxSize()
            )
            Spacer(
                modifier = Modifier.weight(0.00001f)
            )
            BoxWithConstraints(
                modifier = Modifier.weight(0.30f),
                contentAlignment = Alignment.Center
            ) {
                val labelSize = with(LocalDensity.current) {
                    (maxHeight * 1f).toSp()
                }

                Text(
                    text = name,
                    fontSize = labelSize,
                    lineHeight = labelSize,
                    maxLines = 1,
                    fontWeight = FontWeight.Bold
                )
            }

        }
    }
}

//The big button in the middle
@Composable
fun NavButtonStyle02(
    name: String,
    icon: Painter,
    modifier: Modifier = Modifier,
    iconSize: Dp = 24.dp,
    onClick: () -> Unit = { }
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxHeight()
            .aspectRatio(1f)
            .padding(4.dp)
            .border(width = 2.dp, color = MaterialTheme.extraColors.glassEffectStroke, shape = RoundedCornerShape(60.dp)),

        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.extraColors.mainButton,
            contentColor = MaterialTheme.extraColors.textRelevancy1
        )
    ) {
        Icon(
            painter = icon,
            contentDescription = name,
            modifier = Modifier
                .aspectRatio(1f)
                .fillMaxSize()
        )
    }
}
