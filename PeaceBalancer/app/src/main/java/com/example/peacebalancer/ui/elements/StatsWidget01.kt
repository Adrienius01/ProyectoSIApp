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
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.peacebalancer.R
import com.example.peacebalancer.ui.theme.Mooli
import com.example.peacebalancer.ui.theme.extraColors


@Composable
@Preview
fun StatsWidgetStyle01() {
    Button(
        modifier = Modifier
            .height(300.dp)
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp)
            .background(
                MaterialTheme.extraColors.glassEffectFill,
                shape = RoundedCornerShape(24.dp)
            )
            .border(
                width = 2.dp,
                color = MaterialTheme.extraColors.glassEffectStroke,
                shape = RoundedCornerShape(24.dp)
            ),
        onClick = { },
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.extraColors.navButton.copy(alpha = 0f),
            contentColor = MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(24.dp),
        contentPadding = PaddingValues(all = 24.dp),
    ) {
        Column(modifier = Modifier) {
            Box(modifier = Modifier
                .fillMaxHeight(fraction = 0.2F)
                .fillMaxWidth()
            ){
                Text(
                    text = "BPM Stats",
                    color = MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.9f),
                    fontSize = 24.sp,
                    lineHeight = 24.sp,
                    maxLines = 1,
                    fontWeight = FontWeight.Bold
                )
            }
            Box(modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth()
            ){
                Column(modifier = Modifier) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight(0.9F)
                            .fillMaxWidth()
                    ){
                        Box(
                            modifier = Modifier
                                .fillMaxHeight(0.9F)
                                .fillMaxWidth()
                        ){
                            Row(modifier = Modifier) {
                                Box(modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(0.9F))
                                Box(modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth()){
                                    Text(
                                        text = "Max",
                                        color = MaterialTheme.extraColors.textRelevancy2.copy(alpha = 0.9f),
                                        fontSize = 12.sp,
                                        lineHeight = 12.sp,
                                        maxLines = 1,
                                        fontWeight = FontWeight.Light,

                                    )
                                    Text(
                                        text = "Max",
                                        color = MaterialTheme.extraColors.textRelevancy2.copy(alpha = 0.9f),
                                        fontSize = 12.sp,
                                        lineHeight = 12.sp,
                                        maxLines = 1,
                                        fontWeight = FontWeight.Light,

                                    )
                                }
                            }

                        }



                    }
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth()
                    )
                }
            }
        }
    }
}


@Composable
fun TheLineH(){
    Spacer(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.1f))
    )
}

@Composable
fun TheLineV(){
    Spacer(
        modifier = Modifier
            .fillMaxHeight()
            .width(1.dp)
            .background(MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.1f))
    )

}


@Composable

fun BluetoothDebugWidget() {
    Button(
        modifier = Modifier
            .height(150.dp)
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp)
            .background(
                MaterialTheme.extraColors.glassEffectFill,
                shape = RoundedCornerShape(24.dp)
            )
            .border(
                width = 2.dp,
                color = MaterialTheme.extraColors.glassEffectStroke,
                shape = RoundedCornerShape(24.dp)
            ),
        onClick = { },
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.extraColors.navButton.copy(alpha = 0f),
            contentColor = MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(24.dp),
        contentPadding = PaddingValues(0.dp),
    ) {
        Column(modifier = Modifier) {
            Row(modifier = Modifier) {
                Text(
                    text = "Puppenfahrten: ",
                    color = MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.9f),
                    fontSize = 16.sp,
                    lineHeight = 16.sp,
                    maxLines = 1,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "El Contenido",
                    color = MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.9f),
                    fontSize = 16.sp,
                    lineHeight = 16.sp,
                    maxLines = 1,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(
                modifier = Modifier
                    .height(8.dp)
            )

            Row(modifier = Modifier) {
                Text(
                    text = "Next Ping: ",
                    color = MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.9f),
                    fontSize = 16.sp,
                    lineHeight = 16.sp,
                    maxLines = 1,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "El Ping ",
                    color = MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.9f),
                    fontSize = 16.sp,
                    lineHeight = 16.sp,
                    maxLines = 1,
                    fontWeight = FontWeight.Bold
                )
                Spacer(
                    modifier = Modifier
                        .height(8.dp)
                )

                Row(modifier = Modifier) {
                    Text(
                        text = "Connected?: ",
                        color = MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.9f),
                        fontSize = 16.sp,
                        lineHeight = 16.sp,
                        maxLines = 1,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Yes/No",
                        color = MaterialTheme.extraColors.textRelevancy1.copy(alpha = 0.9f),
                        fontSize = 16.sp,
                        lineHeight = 16.sp,
                        maxLines = 1,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

/*i love youuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuu*/