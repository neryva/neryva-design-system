package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.neryva.core.designsystem.theme.ActionBlue
import com.example.neryva.core.designsystem.theme.Abyss
import com.example.neryva.core.designsystem.theme.NeryvaShape
import com.example.neryva.core.designsystem.theme.PrimaryText
import com.example.neryva.core.designsystem.theme.SubtleBorder

@Composable
fun NeryvaButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    secondary: Boolean = false,
    trailingContent: (@Composable RowScope.() -> Unit)? = null
) {
    val shape = NeryvaShape.pill
    val buttonModifier = if (secondary) {
        Modifier
            .clip(shape)
            .background(Color(0xFF102131))
            .border(1.dp, SubtleBorder, shape)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
    } else {
        Modifier
            .clip(shape)
            .background(Brush.horizontalGradient(listOf(Color(0xFFA1E7FF), ActionBlue)))
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
    }

    Row(
        modifier = modifier
            .then(buttonModifier)
            .padding(horizontal = 20.dp, vertical = 13.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            color = if (secondary) PrimaryText else Abyss,
            style = MaterialTheme.typography.labelLarge
        )
        if (trailingContent != null) {
            Spacer(Modifier.width(8.dp))
            trailingContent()
        }
    }
}
