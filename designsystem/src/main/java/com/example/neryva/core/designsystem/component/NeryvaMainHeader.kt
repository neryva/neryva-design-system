package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun NeryvaMainHeader(
    brandContent: @Composable RowScope.() -> Unit,
    notificationDescription: String,
    onNotificationsClick: () -> Unit,
    notificationIcon: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        brandContent()
        Spacer(Modifier.weight(1f))
        NeryvaIconButton(
            contentDescription = notificationDescription,
            onClick = onNotificationsClick,
            content = notificationIcon
        )
    }
}
