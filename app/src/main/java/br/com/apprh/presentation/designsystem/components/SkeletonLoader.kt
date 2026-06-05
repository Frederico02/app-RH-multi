package br.com.apprh.presentation.designsystem.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ShimmerBrush(): Brush {
    val colors = MaterialTheme.colorScheme
    val shimmerColors = listOf(
        colors.surfaceVariant.copy(alpha = 0.9f),
        colors.surfaceVariant.copy(alpha = 0.4f),
        colors.surfaceVariant.copy(alpha = 0.9f),
    )
    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateAnim by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer_translate"
    )
    return Brush.linearGradient(
        colors = shimmerColors,
        start = Offset(translateAnim - 500f, 0f),
        end = Offset(translateAnim, 0f)
    )
}

@Composable
fun SkeletonBox(
    modifier: Modifier = Modifier,
    height: Dp = 16.dp,
    cornerRadius: Dp = 8.dp
) {
    Box(
        modifier = modifier
            .height(height)
            .clip(RoundedCornerShape(cornerRadius))
            .background(ShimmerBrush())
    )
}

@Composable
fun SkeletonPostCard(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        // Header
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            SkeletonBox(modifier = Modifier.size(44.dp), cornerRadius = 22.dp)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.weight(1f)) {
                SkeletonBox(modifier = Modifier.fillMaxWidth(0.5f), height = 14.dp)
                SkeletonBox(modifier = Modifier.fillMaxWidth(0.35f), height = 12.dp)
            }
        }
        Spacer(Modifier.height(12.dp))
        // Image placeholder
        SkeletonBox(modifier = Modifier.fillMaxWidth(), height = 200.dp, cornerRadius = 16.dp)
        Spacer(Modifier.height(12.dp))
        // Title
        SkeletonBox(modifier = Modifier.fillMaxWidth(0.85f), height = 18.dp)
        Spacer(Modifier.height(6.dp))
        SkeletonBox(modifier = Modifier.fillMaxWidth(), height = 14.dp)
        Spacer(Modifier.height(4.dp))
        SkeletonBox(modifier = Modifier.fillMaxWidth(0.7f), height = 14.dp)
        Spacer(Modifier.height(12.dp))
        // Actions
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            repeat(3) { SkeletonBox(modifier = Modifier.width(60.dp), height = 20.dp) }
        }
    }
}

@Composable
fun SkeletonJobCard(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            SkeletonBox(modifier = Modifier.size(48.dp), cornerRadius = 12.dp)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.weight(1f)) {
                SkeletonBox(modifier = Modifier.fillMaxWidth(0.7f), height = 16.dp)
                SkeletonBox(modifier = Modifier.fillMaxWidth(0.5f), height = 13.dp)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            repeat(3) { SkeletonBox(modifier = Modifier.width(70.dp), height = 26.dp, cornerRadius = 13.dp) }
        }
        SkeletonBox(modifier = Modifier.fillMaxWidth(0.6f), height = 14.dp)
    }
}
