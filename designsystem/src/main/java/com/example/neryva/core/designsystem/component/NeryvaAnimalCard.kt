package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.neryva.core.designsystem.theme.ElevatedSurface
import com.example.neryva.core.designsystem.theme.NeryvaShape
import com.example.neryva.core.designsystem.theme.PrimaryText
import com.example.neryva.core.designsystem.theme.SecondaryText
import com.example.neryva.core.designsystem.theme.SubtleBorder

@Composable
fun NeryvaAnimalCard(
    image: Painter,
    imageDescription: String,
    name: String,
    details: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = NeryvaShape.large
    Column(
        modifier = modifier
            .clip(shape)
            .background(ElevatedSurface.copy(alpha = 0.4f))
            .border(1.dp, SubtleBorder.copy(alpha = 0.55f), shape)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(9.dp)
    ) {
        Image(
            painter = image,
            contentDescription = imageDescription,
            modifier = Modifier
                .fillMaxWidth()
                .height(122.dp)
                .clip(RoundedCornerShape(18.dp)),
            contentScale = ContentScale.Crop
        )
        Text(
            text = name,
            modifier = Modifier.padding(start = 2.dp, top = 8.dp),
            color = PrimaryText,
            style = MaterialTheme.typography.titleLarge
        )
        Text(
            text = details,
            modifier = Modifier.padding(start = 2.dp, top = 3.dp, bottom = 2.dp),
            color = SecondaryText,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
