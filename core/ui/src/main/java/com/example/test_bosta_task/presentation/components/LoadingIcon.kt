package com.example.test_bosta_task.presentation.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.test_bosta_task.core.ui.R
import com.example.test_bosta_task.presentation.theme.Title

@Composable
fun LoadingIcon(
    modifier: Modifier = Modifier,
    icon: Int = R.drawable.ic_loading,
    color: Color = Title
) {
    val infiniteTransition = rememberInfiniteTransition()
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Icon(
        imageVector = ImageVector.vectorResource(icon),
        contentDescription = stringResource(R.string.loading),
        modifier = modifier.rotate(rotation),
        tint = color
    )
}

@Preview
@Composable
private fun AnimatedLoadingIconPreview() {
    Column {
        LoadingIcon(color = Title)
    }
}
