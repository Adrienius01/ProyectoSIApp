package com.example.peacebalancer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.peacebalancer.ui.theme.PeaceBalancerTheme
import com.example.peacebalancer.ui.elements.BottomNavBarV3
import com.example.peacebalancer.ui.elements.TopNameBar
import com.example.peacebalancer.ui.elements.StatsWidgetStyle01
import com.example.peacebalancer.ui.elements.BluetoothDebugWidget

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PeaceBalancerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(MaterialTheme.colorScheme.background)
                    ){
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(all = 0.dp)
                        ) {
                            TopNameBar(modifier = Modifier)
                            Box(modifier = Modifier
                                .fillMaxSize()){
                                Column(modifier = Modifier
                                    .verticalScroll(rememberScrollState())
                                    .background(MaterialTheme.colorScheme.background)
                                    .padding(innerPadding),
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ){
                                    BluetoothDebugWidget()
                                    StatsWidgetStyle01()
                                    val hasClassicNavbar = hasLargeNavigationBar()
                                    Spacer(modifier = Modifier
                                        .height(if (hasClassicNavbar) 8.dp else 40.dp))
                                }
                                Box(modifier = Modifier
                                    .fillMaxWidth()
                                    .height(40.dp)
                                    .align(Alignment.TopCenter)
                                    .background(Brush.verticalGradient(colorStops = arrayOf(0f to MaterialTheme.colorScheme.background.copy(1f), 0.2f to MaterialTheme.colorScheme.background.copy(alpha = 0.9f), 0.6f to MaterialTheme.colorScheme.background.copy(alpha = 0.5f), 1f to MaterialTheme.colorScheme.background.copy(0f)))))
                            }


                        }
                        val hasClassicNavbar = hasLargeNavigationBar()

                        Box(modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth(1f)
                            .height(23.dp)
                            .background(color = MaterialTheme.colorScheme.background))

                        BottomNavBarV3(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(
                                    start = 16.dp,
                                    top = 0.dp,
                                    end = 16.dp,
                                    bottom = if (hasClassicNavbar) 16.dp else 0.dp)

                                .fillMaxWidth(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun hasLargeNavigationBar(): Boolean {
    val density = LocalDensity.current
    val bottomInset = with(density) {
        WindowInsets.navigationBars.getBottom(this).toDp()
    }

    return bottomInset > 32.dp
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PeaceBalancerTheme {
        Greeting("Android")
    }
}