package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun NeryvaBrandMark(
    modifier: Modifier = Modifier,
    contentDescription: String = "NERYVA",
    width: Dp = 64.dp,
    height: Dp = 40.dp
) {
    Canvas(
        modifier = modifier
            .width(width)
            .height(height)
            .semantics { this.contentDescription = contentDescription }
    ) {
        val mark = Path().apply {
            moveTo(2f, 47f)
            cubicTo(18f, 22f, 32f, 12f, 48f, 22f)
            cubicTo(59f, 29f, 67f, 40f, 80f, 31f)
            cubicTo(93f, 22f, 98f, 4f, 126f, 7f)
            cubicTo(111f, 13f, 107f, 22f, 100f, 34f)
            cubicTo(84f, 58f, 65f, 57f, 46f, 43f)
            cubicTo(31f, 32f, 18f, 34f, 2f, 47f)
            close()
        }
        val innerWave = Path().apply {
            moveTo(7f, 47f)
            cubicTo(22f, 34f, 35f, 31f, 49f, 39f)
            cubicTo(61f, 46f, 72f, 52f, 84f, 43f)
            cubicTo(72f, 56f, 58f, 54f, 43f, 44f)
            cubicTo(30f, 36f, 18f, 39f, 7f, 47f)
            close()
        }
        scale(size.width / 128f, size.height / 64f, pivot = Offset.Zero) {
            drawPath(
                path = mark,
                brush = Brush.linearGradient(
                    colors = listOf(
                        androidx.compose.ui.graphics.Color(0xFF8BF5FF),
                        androidx.compose.ui.graphics.Color(0xFF41CFF4),
                        androidx.compose.ui.graphics.Color(0xFF00AFC5)
                    )
                )
            )
            drawPath(
                path = innerWave,
                color = androidx.compose.ui.graphics.Color(0xFF07111E)
            )
        }
    }
}
