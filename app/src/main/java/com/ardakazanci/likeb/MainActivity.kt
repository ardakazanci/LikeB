package com.ardakazanci.likeb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ardakazanci.likeb.ui.theme.CounterIdleColor
import com.ardakazanci.likeb.ui.theme.GlowColor
import com.ardakazanci.likeb.ui.theme.HeartColor
import com.ardakazanci.likeb.ui.theme.LikeBTheme
import com.ardakazanci.likeb.ui.theme.SoftPinkBg
import com.ardakazanci.likeb.ui.theme.ButtonSpacing
import com.ardakazanci.likeb.ui.theme.DotMaxSize
import com.ardakazanci.likeb.ui.theme.HeartIconSize
import com.ardakazanci.likeb.ui.theme.LikeButtonSize
import com.ardakazanci.likeb.ui.theme.LikeCountFontSize
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LikeBTheme {
                LikeButtonScreen()
            }
        }
    }
}

@Composable
fun LikeButtonScreen() {
    var isLiked by remember { mutableStateOf(false) }
    var likeCount by remember { mutableIntStateOf(15) }
    var isAnimating by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val interactionSource = remember { MutableInteractionSource() }

    val fillProgress = remember { Animatable(0f) }
    val dotProgress = remember { Animatable(0f) }
    val coralHeartScale = remember { Animatable(1f) }
    val coralHeartAlpha = remember { Animatable(1f) }
    val whiteHeartScale = remember { Animatable(0f) }
    val whiteHeartAlpha = remember { Animatable(0f) }
    val buttonOffsetY = remember { Animatable(0f) }
    val pulseScale = remember { Animatable(1f) }

    val countColor = lerp(CounterIdleColor, HeartColor, fillProgress.value)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftPinkBg),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(ButtonSpacing),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AnimatedLikeButton(
                isLiked = isLiked,
                modifier = Modifier.clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    enabled = !isAnimating
                ) {
                    if (isAnimating) return@clickable

                    scope.launch {
                        isAnimating = true
                        if (isLiked) {
                            playUnlikeAnimation(
                                fillProgress = fillProgress,
                                dotProgress = dotProgress,
                                coralHeartScale = coralHeartScale,
                                coralHeartAlpha = coralHeartAlpha,
                                whiteHeartScale = whiteHeartScale,
                                whiteHeartAlpha = whiteHeartAlpha,
                                buttonOffsetY = buttonOffsetY,
                                pulseScale = pulseScale,
                                onCountFlip = { likeCount -= 1 }
                            )
                        } else {
                            playLikeAnimation(
                                fillProgress = fillProgress,
                                dotProgress = dotProgress,
                                coralHeartScale = coralHeartScale,
                                coralHeartAlpha = coralHeartAlpha,
                                whiteHeartScale = whiteHeartScale,
                                whiteHeartAlpha = whiteHeartAlpha,
                                buttonOffsetY = buttonOffsetY,
                                pulseScale = pulseScale,
                                onCountFlip = { likeCount += 1 }
                            )
                        }
                        isLiked = !isLiked
                        isAnimating = false
                    }
                },
                fillProgress = fillProgress.value,
                dotProgress = dotProgress.value,
                coralHeartScale = coralHeartScale.value,
                coralHeartAlpha = coralHeartAlpha.value,
                whiteHeartScale = whiteHeartScale.value,
                whiteHeartAlpha = whiteHeartAlpha.value,
                buttonOffsetY = buttonOffsetY.value,
                pulseScale = pulseScale.value
            )

            RollingCounter(
                count = likeCount,
                color = countColor,
                modifier = Modifier.offset(y = (-1).dp)
            )
        }
    }
}

@Composable
private fun AnimatedLikeButton(
    isLiked: Boolean,
    modifier: Modifier = Modifier,
    fillProgress: Float,
    dotProgress: Float,
    coralHeartScale: Float,
    coralHeartAlpha: Float,
    whiteHeartScale: Float,
    whiteHeartAlpha: Float,
    buttonOffsetY: Float,
    pulseScale: Float
) {
    val likeStateLabel = if (isLiked) "Liked" else "Like"

    Box(
        modifier = modifier
            .size(LikeButtonSize)
            .semantics {
                contentDescription = likeStateLabel
                role = Role.Button
            }
            .graphicsLayer {
                translationY = buttonOffsetY * density
                clip = false
            }
            .drawBehind {
                val glowRadius = size.width * 1.1f
                val glowCenterY = size.height / 2f + size.height * 0.30f
                val glowCenter = Offset(size.width / 2f, glowCenterY)

                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            HeartColor.copy(alpha = 0.38f),
                            GlowColor.copy(alpha = 0.22f),
                            Color.Transparent
                        ),
                        center = glowCenter,
                        radius = glowRadius
                    ),
                    radius = glowRadius,
                    center = glowCenter
                )

                if (pulseScale > 0.01f) {
                    val pulseRadius = size.width * 0.5f * pulseScale
                    val pulseAlpha = (1f - pulseScale).coerceIn(0f, 1f) * 0.18f
                    val pulseOffsetY = if (buttonOffsetY < 0f) {
                        -size.height * 0.15f
                    } else {
                        size.height * 0.15f
                    }
                    val pulseCenter = Offset(size.width / 2f, size.height / 2f + pulseOffsetY)

                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                HeartColor.copy(alpha = pulseAlpha),
                                GlowColor.copy(alpha = pulseAlpha * 0.5f),
                                Color.Transparent
                            ),
                            center = pulseCenter,
                            radius = pulseRadius
                        ),
                        radius = pulseRadius,
                        center = pulseCenter
                    )
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(LikeButtonSize)
                .background(Color.White, CircleShape)
        )

        Box(
            modifier = Modifier
                .size(LikeButtonSize)
                .graphicsLayer {
                    scaleX = fillProgress
                    scaleY = fillProgress
                }
                .background(HeartColor, CircleShape)
        )

        Box(
            modifier = Modifier
                .size(DotMaxSize)
                .graphicsLayer {
                    scaleX = dotProgress
                    scaleY = dotProgress
                }
                .background(HeartColor, CircleShape)
        )

        Icon(
            imageVector = Icons.Filled.Favorite,
            contentDescription = null,
            tint = HeartColor,
            modifier = Modifier
                .size(HeartIconSize)
                .graphicsLayer {
                    alpha = coralHeartAlpha
                    scaleX = coralHeartScale
                    scaleY = coralHeartScale
                }
        )

        Icon(
            imageVector = Icons.Filled.Favorite,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier
                .size(HeartIconSize)
                .graphicsLayer {
                    alpha = whiteHeartAlpha
                    scaleX = whiteHeartScale
                    scaleY = whiteHeartScale
                }
        )
    }
}

@Composable
private fun RollingCounter(
    count: Int,
    color: Color,
    modifier: Modifier = Modifier
) {
    var previousCount by remember { mutableIntStateOf(count) }
    var goingUp by remember { mutableStateOf(true) }

    val text = count.toString()

    if (count != previousCount) {
        goingUp = count > previousCount
        previousCount = count
    }

    Row(modifier = modifier) {
        text.forEachIndexed { index, char ->
            AnimatedContent(
                targetState = char,
                transitionSpec = {
                    if (targetState != initialState) {
                        val direction = if (goingUp) 1 else -1
                        slideInVertically(tween(300)) { direction * it } togetherWith
                                slideOutVertically(tween(300)) { -direction * it } using
                                SizeTransform(clip = true)
                    } else {
                        slideInVertically { 0 } togetherWith
                                slideOutVertically { 0 } using
                                SizeTransform(clip = false)
                    }
                },
                label = "char_$index"
            ) { c ->
                Text(
                    text = c.toString(),
                    color = color,
                    fontSize = LikeCountFontSize,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LikeButtonPreview() {
    LikeBTheme {
        LikeButtonScreen()
    }
}
