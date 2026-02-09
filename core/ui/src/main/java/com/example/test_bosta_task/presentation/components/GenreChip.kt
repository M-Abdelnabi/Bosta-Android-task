package com.example.test_bosta_task.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.test_bosta_task.presentation.theme.Disabled
import com.example.test_bosta_task.presentation.theme.Primary
import com.example.test_bosta_task.presentation.theme.Test_bosta_taskTheme
import com.example.test_bosta_task.presentation.theme.Title
import com.example.test_bosta_task.presentation.theme.disabledText

@Composable
fun GenreChip(
    name: String,
    isSelected: Boolean = false,
    onClick: () -> Unit = {}
) {
    AssistChip(
        onClick = onClick,
        label = {
            Text(
                text = name,
                style = MaterialTheme.typography.labelLarge
            )
        },
        modifier = Modifier.padding(horizontal = 2.dp),
        shape = RoundedCornerShape(24.dp),
        colors = AssistChipDefaults.assistChipColors(
            containerColor = if (isSelected) {
                Primary
            } else {
                Disabled
            },
            labelColor = if (isSelected) {
                Title
            } else {
                disabledText
            },
        ),
        border = null
    )
}

@Preview
@Composable
fun GenreChipPreview() {
    Test_bosta_taskTheme {
        GenreChip(
            name = "Action",
            isSelected = false
        )
    }
}

@Preview
@Composable
fun GenreChipSelectedPreview() {
    Test_bosta_taskTheme {
        GenreChip(
            name = "RPG",
            isSelected = true
        )
    }
}
