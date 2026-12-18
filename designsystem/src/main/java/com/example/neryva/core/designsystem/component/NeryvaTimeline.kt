package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.neryva.core.designsystem.theme.ActionBlue
import com.example.neryva.core.designsystem.theme.BrandCyan
import com.example.neryva.core.designsystem.theme.ElevatedSurface
import com.example.neryva.core.designsystem.theme.PrimaryText
import com.example.neryva.core.designsystem.theme.SecondaryText
import com.example.neryva.core.designsystem.theme.SubtleBorder

data class NeryvaTimelineEntry(
    val date: String,
    val title: String
)

@Composable
fun NeryvaTimeline(
    entries: List<NeryvaTimelineEntry>,
    currentIndex: Int,
    modifier: Modifier = Modifier
) {
    val activeIndex = if (entries.isEmpty()) -1 else currentIndex.coerceIn(0, entries.lastIndex)
    val progress = if (activeIndex < 0) 0f else (activeIndex + 1).toFloat() / entries.size

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(ElevatedSurface.copy(alpha = 0.48f))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "REGISTRO ${activeIndex + 1} DE ${entries.size}",
            color = BrandCyan,
            style = MaterialTheme.typography.labelSmall
        )
        entries.getOrNull(activeIndex)?.let { entry ->
            Text(entry.title, color = PrimaryText, style = MaterialTheme.typography.titleLarge)
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(CircleShape)
                .background(SubtleBorder)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(ActionBlue)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            entries.forEachIndexed { index, entry ->
                val selected = index == activeIndex
                Text(
                    text = entry.date,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(
                            if (selected) ActionBlue.copy(alpha = 0.14f)
                            else ElevatedSurface.copy(alpha = 0f)
                        )
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    color = if (selected) ActionBlue else SecondaryText,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}
