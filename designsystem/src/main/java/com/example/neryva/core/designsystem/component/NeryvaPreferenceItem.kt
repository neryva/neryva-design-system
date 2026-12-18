package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.neryva.core.designsystem.theme.ElevatedSurface
import com.example.neryva.core.designsystem.theme.PrimaryText
import com.example.neryva.core.designsystem.theme.SecondaryText
import com.example.neryva.core.designsystem.theme.SubtleBorder

@Composable
fun NeryvaPreferenceItem(
    title: String,
    description: String,
    active: Boolean,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    val shape = RoundedCornerShape(19.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(ElevatedSurface.copy(alpha = 0.4f))
            .border(1.dp, SubtleBorder.copy(alpha = 0.7f), shape)
            .then(
                if (onClick != null) {
                    Modifier.clickable(role = Role.Button, onClick = onClick)
                } else {
                    Modifier
                }
            )
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, color = PrimaryText, style = MaterialTheme.typography.labelLarge)
            Text(description, color = SecondaryText, style = MaterialTheme.typography.bodyMedium)
        }
        Spacer(Modifier.width(10.dp))
        Text(
            text = if (active) "Ativado" else "Desativado",
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(
                    if (active) androidx.compose.ui.graphics.Color(0xFF103C3A)
                    else androidx.compose.ui.graphics.Color(0xFF172A36)
                )
                .padding(horizontal = 10.dp, vertical = 6.dp),
            color = if (active) androidx.compose.ui.graphics.Color(0xFF68E3C5) else SecondaryText,
            style = MaterialTheme.typography.labelSmall
        )
    }
}
