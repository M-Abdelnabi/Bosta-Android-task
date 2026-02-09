package com.example.test_bosta_task.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.test_bosta_task.core.ui.R
import com.example.test_bosta_task.presentation.theme.Background
import com.example.test_bosta_task.presentation.theme.Title
import com.example.test_bosta_task.presentation.theme.Typography

@Composable
fun PageLoadingPlaceHolder(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .background(Background),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LoadingIcon(
            modifier = Modifier
                .size(48.dp)
                .padding(bottom = 8.dp),
        )
        Text(
            text = stringResource(R.string.loading),
            fontSize = 16.sp,
            color = Title,
            textAlign = TextAlign.Center,
            style = Typography.labelMedium
        )
    }
}

@Preview
@Composable
fun PageLoadingPlaceHolderPreview() {
    PageLoadingPlaceHolder()
}
