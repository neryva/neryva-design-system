package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.neryva.core.designsystem.theme.ActionBlue
import com.example.neryva.core.designsystem.theme.ElevatedSurface
import com.example.neryva.core.designsystem.theme.NeryvaShape
import com.example.neryva.core.designsystem.theme.SecondaryText

data class NeryvaNavigationItem(
    val label: String,
    val icon: @Composable (selected: Boolean) -> Unit
)

@Composable
fun NeryvaBottomNavigation(
    items: List<NeryvaNavigationItem>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(NeryvaShape.pill)
            .background(ElevatedSurface.copy(alpha = 0.72f))
            .padding(horizontal = 8.dp, vertical = 7.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEachIndexed { index, item ->
            val selected = index == selectedIndex
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(CircleShape)
                    .selectable(
                        selected = selected,
                        role = Role.Tab,
                        onClick = { onItemSelected(index) }
                    )
                    .semantics { this.selected = selected }
                    .padding(vertical = 7.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(
                            if (selected) ActionBlue.copy(alpha = 0.18f)
                            else ElevatedSurface.copy(alpha = 0f)
                        )
                        .padding(horizontal = 14.dp, vertical = 5.dp),
                    contentAlignment = Alignment.Center
                ) {
                    item.icon(selected)
                }
                Text(
                    text = item.label,
                    color = if (selected) ActionBlue else SecondaryText,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}
