package com.example.todo_firebease.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import com.example.todo_firebease.R

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    var startAnimation by remember { mutableStateOf(false) }

    val alphaAnim by animateFloatAsState(
        targetValue = if (startAnimation) 100f else 0f,
        animationSpec = tween(durationMillis = 1500),
        label = "AlphaAnimation"
    )


    val topImageOffsetX by animateFloatAsState(
        targetValue = if (startAnimation) -93f else -295f,
        animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
        label = "TopImageOffsetX"
    )

    val bottomImageOffsetX by animateFloatAsState(
        targetValue = if (startAnimation) 93f else 295f,
        animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
        label = "BottomImageOffsetX"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(2000)
        onSplashFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Black)
    ) {

        Image(
            painter = painterResource(R.drawable.logo_vanzart1),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .fillMaxWidth(0.8f)
                .scale(1.8f)
                .offset(x = topImageOffsetX.dp, y = (50).dp)
                .alpha(alphaAnim)
        )

        Image(
            painter = painterResource(R.drawable.logo_vanzart1),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .fillMaxWidth(0.8f)
                .scale(1.8f)
                .offset(x = bottomImageOffsetX.dp, y = (-50).dp)
                .alpha(alphaAnim)
        )

        Text(
            text = "VANZART.STUDIO",
            color = Color.White,
            style = MaterialTheme.typography.displaySmall.copy(
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.sp
            ),
            modifier = Modifier
                .align(Alignment.Center)
                .alpha(alphaAnim)
        )
    }
}