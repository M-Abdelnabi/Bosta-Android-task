package com.example.test_bosta_task.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.test_bosta_task.core.ui.R
import com.example.test_bosta_task.presentation.theme.Body
import com.example.test_bosta_task.presentation.theme.Disabled
import com.example.test_bosta_task.presentation.theme.Primary
import com.example.test_bosta_task.presentation.theme.Title
import com.example.test_bosta_task.presentation.theme.Typography

@Composable
fun NetworkError(
    modifier: Modifier = Modifier,
    onRetry: () -> Unit
) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            modifier = Modifier
                .width(92.dp)
                .height(80.dp)
                .padding(bottom = 16.dp),
            painter = painterResource(R.drawable.img_lost_connection),
            contentDescription = stringResource(R.string.network_error),
        )

        Text(
            text = stringResource(R.string.error_offline_title),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Title,
            modifier = Modifier.padding(bottom = 8.dp),
            style = Typography.bodyLarge
        )
        Text(
            text = stringResource(R.string.error_offline_body),
            fontSize = 16.sp,
            color = Body,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp),
            textAlign = TextAlign.Center,
            style = Typography.labelMedium
        )
        Button(
            onClick = onRetry,
            enabled = true,
            colors = ButtonColors(
                Primary, Body, Disabled, Title
            )
        ) {
            Text(
                text = stringResource(R.string.retry),
                fontSize = 16.sp,
                color = Title,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                style = Typography.labelLarge
            )
        }

    }
}

@Composable
@PreviewLightDark
fun NetworkErrorPreview() {
    NetworkError(
        onRetry = {}
    )
}

@Composable
@PreviewLightDark
fun NetworkErrorPreview2() {
    NetworkError(
        modifier = Modifier
            .fillMaxSize(),
        onRetry = {}
    )
}
