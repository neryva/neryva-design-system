package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.neryva.core.designsystem.theme.ActionBlue

@Composable
fun NeryvaBrandWaves(
    modifier: Modifier = Modifier,
    contentDescription: String = "Correntes da marca"
) {
    Canvas(modifier.semantics { this.contentDescription = contentDescription }) {
        val lineCount = 8
        val segmentCount = 56
        val lineWidth = 1.dp.toPx()

        repeat(lineCount) { line ->
            val path = Path()
            repeat(segmentCount + 1) { segment ->
                val progress = segment.toFloat() / segmentCount
                val x = progress * size.width
                val baseline = size.height * (0.12f + line * 0.12f)
                val crest = kotlin.math.sin(progress * Math.PI * 2.0 + line * 0.28).toFloat()
                val y = baseline + crest * size.height * 0.13f
                if (segment == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            drawPath(
                path = path,
                color = ActionBlue.copy(alpha = 0.25f + line * 0.025f),
                style = Stroke(width = lineWidth)
            )
        }
    }
}
