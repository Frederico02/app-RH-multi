package br.com.apprh.presentation.screens.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.apprh.presentation.designsystem.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashComplete: (Boolean) -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val infiniteTransition = rememberInfiniteTransition(label = "splash_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    var logoAlpha by remember { mutableFloatStateOf(0f) }
    var taglineAlpha by remember { mutableFloatStateOf(0f) }

    val logoAlphaAnim by animateFloatAsState(
        targetValue = logoAlpha,
        animationSpec = tween(700),
        label = "logo_alpha"
    )
    val taglineAlphaAnim by animateFloatAsState(
        targetValue = taglineAlpha,
        animationSpec = tween(600, delayMillis = 400),
        label = "tagline_alpha"
    )

    LaunchedEffect(Unit) {
        logoAlpha = 1f
        delay(300)
        taglineAlpha = 1f
        delay(2200)
        onSplashComplete(viewModel.isLoggedIn())
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MultiBlue500),
        contentAlignment = Alignment.Center
    ) {
        // Círculo decorativo topo-esquerda
        Box(
            modifier = Modifier
                .size(340.dp)
                .offset(x = (-100).dp, y = (-140).dp)
                .alpha(0.18f)
                .background(
                    Brush.radialGradient(listOf(RhWhite, Color.Transparent)),
                    shape = androidx.compose.foundation.shape.CircleShape
                )
        )
        // Círculo decorativo baixo-direita
        Box(
            modifier = Modifier
                .size(260.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 80.dp, y = 80.dp)
                .alpha(0.12f)
                .background(
                    Brush.radialGradient(listOf(MultiBlue800, Color.Transparent)),
                    shape = androidx.compose.foundation.shape.CircleShape
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(0.dp),
            modifier = Modifier.alpha(logoAlphaAnim)
        ) {
            // Logo — "M" em branco sobre fundo branco translúcido
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .scale(pulseScale)
                    .clip(RoundedCornerShape(28.dp))
                    .background(RhWhite),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "M",
                    fontSize = 60.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MultiBlue500,
                    letterSpacing = (-2).sp
                )
            }

            Spacer(Modifier.height(24.dp))

            // "MultiRH" — "Multi" normal + "RH" bold
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.Light, color = RhWhite)) {
                        append("Multi")
                    }
                    withStyle(SpanStyle(fontWeight = FontWeight.ExtraBold, color = RhWhite)) {
                        append("RH")
                    }
                },
                fontSize = 36.sp,
                letterSpacing = (-0.5).sp
            )

            Spacer(Modifier.height(8.dp))

            // Tagline
            Text(
                text = "RH de portas abertas",
                style = MaterialTheme.typography.bodyLarge,
                color = MultiBlue100,
                fontWeight = FontWeight.Normal,
                modifier = Modifier.alpha(taglineAlphaAnim)
            )
        }
    }
}
