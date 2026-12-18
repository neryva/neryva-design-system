package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.neryva.core.designsystem.theme.ActionBlue
import com.example.neryva.core.designsystem.theme.ElevatedSurface
import com.example.neryva.core.designsystem.theme.PrimaryText
import com.example.neryva.core.designsystem.theme.SubtleBorder

@Composable
fun NeryvaFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val background = if (selected) Color(0xFF12384C) else ElevatedSurface
    val foreground = if (selected) ActionBlue else PrimaryText

    Text(
        text = label,
        modifier = modifier
            .clip(CircleShape)
            .background(background)
            .border(1.dp, if (selected) Color.Transparent else SubtleBorder, CircleShape)
            .toggleable(
                value = selected,
                enabled = enabled,
                role = Role.Checkbox,
                onValueChange = { onClick() }
            )
            .padding(horizontal = 12.dp, vertical = 7.dp),
        color = foreground,
        style = MaterialTheme.typography.labelLarge
    )
}
