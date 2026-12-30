package com.example.peacebalancer.ui.elements

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.snapping.SnapPosition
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.peacebalancer.R
import com.example.peacebalancer.ui.theme.Mooli
import com.example.peacebalancer.ui.theme.extraColors
@Composable
fun TopNameBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .height(40.dp)
            .fillMaxWidth(1f)
            .padding(start = 16.dp, end = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        /*Box(modifier = modifier
            .fillMaxSize()
            .weight(0.15f)){
            Button(
                modifier = modifier
                    .aspectRatio(1f)
                    .padding(0.dp)
                    .align(Alignment.Center),
                onClick = {},
                contentPadding = PaddingValues(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.extraColors.navButton.copy(alpha = 0f),
                    contentColor = MaterialTheme.extraColors.textRelevancy1
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.user_24),
                    contentDescription = "Account",
                    modifier = Modifier
                        .padding(0.dp)
                        .aspectRatio(1f)
                        .fillMaxHeight()
                )
            }
        }
        Spacer(
            modifier = modifier
                .weight(0.05f)
        )*/
        Button(
            modifier = modifier
                .weight(0.6f),
            onClick = { },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.extraColors.navButton.copy(alpha = 0f),
                contentColor = MaterialTheme.extraColors.textRelevancy1
            )
        ){
            BoxWithConstraints(
                modifier = Modifier.fillMaxSize(1f),
                contentAlignment = Alignment.Center
            ) {
                val labelSize = with(LocalDensity.current) {
                    (maxHeight * 1f).toSp()
                }

                Text(
                    text = "Peace Balancer",
                    fontFamily = Mooli,
                    fontSize = labelSize,
                    textAlign = TextAlign.Center,
                    lineHeight = labelSize,
                    maxLines = 1,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier
                        .fillMaxSize(1f)

                )
            }
        }
        /*Spacer(
            modifier = modifier
                .weight(0.05f)
        )
        Box(modifier = modifier
            .fillMaxSize()
            .weight(0.15f)){
            Button(
                modifier = modifier
                    .aspectRatio(1f)
                    .padding(0.dp)
                    .align(Alignment.Center),
                onClick = {},
                contentPadding = PaddingValues(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.extraColors.navButton.copy(alpha = 0f),
                    contentColor = MaterialTheme.extraColors.textRelevancy1
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.settings_24),
                    contentDescription = "Account",
                    modifier = Modifier
                        .padding(0.dp)
                        .aspectRatio(1f)
                        .fillMaxHeight()
                )
            }
        }*/

    }
}
