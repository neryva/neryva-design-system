package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.neryva.core.designsystem.theme.ElevatedSurface
import com.example.neryva.core.designsystem.theme.PrimaryText
import com.example.neryva.core.designsystem.theme.SecondaryText
import com.example.neryva.core.designsystem.theme.SubtleBorder

@Composable
fun NeryvaProfileIndicator(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(19.dp)
    Column(
        modifier = modifier
            .clip(shape)
            .background(ElevatedSurface.copy(alpha = 0.4f))
            .border(1.dp, SubtleBorder.copy(alpha = 0.55f), shape)
            .padding(horizontal = 14.dp, vertical = 10.dp)
    ) {
        Text(value, color = PrimaryText, style = MaterialTheme.typography.headlineMedium)
        Text(label, color = SecondaryText, style = MaterialTheme.typography.bodyMedium)
    }
}
