package com.ardakazanci.likeb

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.tween
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

internal suspend fun playLikeAnimation(
    fillProgress: Animatable<Float, *>,
    dotProgress: Animatable<Float, *>,
    coralHeartScale: Animatable<Float, *>,
    coralHeartAlpha: Animatable<Float, *>,
    whiteHeartScale: Animatable<Float, *>,
    whiteHeartAlpha: Animatable<Float, *>,
    buttonOffsetY: Animatable<Float, *>,
    pulseScale: Animatable<Float, *>,
    onCountFlip: () -> Unit
) = coroutineScope {
    launch {
        buttonOffsetY.animateTo(
            targetValue = 0f,
            animationSpec = keyframes {
                durationMillis = 760
                0f at 0
                (-6f) at 140
                (-15f) at 320
                (-4f) at 560
                0f at 760
            }
        )
    }

    launch {
        pulseScale.snapTo(0f)
        pulseScale.animateTo(
            1f,
            tween(durationMillis = 500, easing = LinearOutSlowInEasing)
        )
    }

    launch {
        coralHeartScale.animateTo(0.78f, tween(180, easing = LinearOutSlowInEasing))
        coralHeartScale.animateTo(0f, tween(140, easing = FastOutSlowInEasing))
    }

    launch {
        delay(80)
        coralHeartAlpha.animateTo(0f, tween(200, easing = FastOutSlowInEasing))
    }

    launch {
        delay(220)
        dotProgress.animateTo(0.18f, tween(50, easing = LinearEasing))
        launch {
            dotProgress.animateTo(
                1f,
                tween(durationMillis = 180, easing = FastOutSlowInEasing)
            )
            dotProgress.animateTo(
                0f,
                tween(durationMillis = 160, easing = LinearOutSlowInEasing)
            )
        }
        fillProgress.animateTo(
            1f,
            tween(durationMillis = 380, easing = LinearOutSlowInEasing)
        )
    }

    launch {
        delay(400)
        onCountFlip()
    }

    launch {
        delay(360)
        whiteHeartScale.snapTo(0.4f)
        whiteHeartAlpha.snapTo(0f)
        launch {
            whiteHeartAlpha.animateTo(1f, tween(260, easing = LinearOutSlowInEasing))
        }
        whiteHeartScale.animateTo(
            targetValue = 1f,
            animationSpec = keyframes {
                durationMillis = 280
                0.85f at 100 using LinearOutSlowInEasing
                1.06f at 190 using FastOutSlowInEasing
                1f at 280
            }
        )
    }
}

internal suspend fun playUnlikeAnimation(
    fillProgress: Animatable<Float, *>,
    dotProgress: Animatable<Float, *>,
    coralHeartScale: Animatable<Float, *>,
    coralHeartAlpha: Animatable<Float, *>,
    whiteHeartScale: Animatable<Float, *>,
    whiteHeartAlpha: Animatable<Float, *>,
    buttonOffsetY: Animatable<Float, *>,
    pulseScale: Animatable<Float, *>,
    onCountFlip: () -> Unit
) = coroutineScope {
    launch {
        buttonOffsetY.animateTo(
            targetValue = 0f,
            animationSpec = keyframes {
                durationMillis = 760
                0f at 0
                7f at 110
                14f at 220
                (-5f) at 470
                0f at 760
            }
        )
    }

    launch {
        pulseScale.snapTo(0f)
        pulseScale.animateTo(
            1f,
            tween(durationMillis = 500, easing = LinearOutSlowInEasing)
        )
    }

    launch {
        whiteHeartScale.animateTo(0.84f, tween(150, easing = LinearOutSlowInEasing))
        whiteHeartScale.animateTo(0f, tween(180, easing = FastOutSlowInEasing))
    }

    launch {
        delay(60)
        whiteHeartAlpha.animateTo(0f, tween(220, easing = FastOutSlowInEasing))
    }

    launch {
        delay(100)
        launch {
            fillProgress.animateTo(
                0f,
                tween(durationMillis = 420, easing = FastOutSlowInEasing)
            )
        }
        dotProgress.animateTo(
            0.22f,
            tween(durationMillis = 70, easing = LinearEasing)
        )
        dotProgress.animateTo(
            1f,
            tween(durationMillis = 140, easing = FastOutSlowInEasing)
        )
        dotProgress.animateTo(
            0f,
            tween(durationMillis = 180, easing = LinearOutSlowInEasing)
        )
    }

    launch {
        delay(380)
        onCountFlip()
    }

    launch {
        delay(280)
        coralHeartScale.snapTo(0.32f)
        coralHeartAlpha.snapTo(0f)
        launch {
            coralHeartAlpha.animateTo(
                1f,
                tween(durationMillis = 280, easing = LinearOutSlowInEasing)
            )
        }
        coralHeartScale.animateTo(
            targetValue = 1f,
            animationSpec = keyframes {
                durationMillis = 300
                0.65f at 90 using LinearOutSlowInEasing
                0.9f at 180 using LinearOutSlowInEasing
                1.04f at 250 using FastOutSlowInEasing
                1f at 300
            }
        )
    }
}
