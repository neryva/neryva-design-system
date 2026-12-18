package com.example.neryva.core.designsystem.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.neryva.core.designsystem.theme.ActionBlue
import com.example.neryva.core.designsystem.theme.Abyss
import com.example.neryva.core.designsystem.theme.BrandCyan
import com.example.neryva.core.designsystem.theme.PrimaryText
import com.example.neryva.core.designsystem.theme.SubtleBorder

@Composable
fun NeryvaOceanMap(
    routePoints: List<Offset>,
    modifier: Modifier = Modifier,
    height: Dp = 250.dp,
    selectedMarkerIndex: Int? = routePoints.lastIndex,
    contentDescription: String = "Mapa oceânico com rota de exploração"
) {
    val shape = RoundedCornerShape(22.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(shape)
            .background(Abyss)
            .border(1.dp, SubtleBorder, shape)
            .semantics { this.contentDescription = contentDescription }
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val mapColor = Color(0xFF173B53)
            val gridColor = Color(0xFF18354A).copy(alpha = 0.6f)
            val cellWidth = size.width / 6f
            val cellHeight = size.height / 6f

            for (column in 1..5) {
                val x = cellWidth * column
                drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), 1.dp.toPx())
            }
            for (row in 1..5) {
                val y = cellHeight * row
                drawLine(gridColor, Offset(0f, y), Offset(size.width, y), 1.dp.toPx())
            }

            val landShapes = listOf(
                listOf(0.00f to 0.22f, 0.10f to 0.18f, 0.16f to 0.22f, 0.13f to 0.32f, 0.09f to 0.37f, 0.08f to 0.48f, 0.03f to 0.44f),
                listOf(0.25f to 0.16f, 0.34f to 0.19f, 0.37f to 0.26f, 0.31f to 0.31f, 0.29f to 0.42f, 0.23f to 0.38f),
                listOf(0.48f to 0.17f, 0.59f to 0.18f, 0.62f to 0.26f, 0.56f to 0.35f, 0.53f to 0.48f, 0.48f to 0.42f),
                listOf(0.70f to 0.20f, 0.82f to 0.17f, 0.92f to 0.23f, 1.00f to 0.22f, 1.00f to 0.34f, 0.90f to 0.38f, 0.86f to 0.48f, 0.76f to 0.41f)
            )
            landShapes.forEach { points ->
                val land = Path().apply {
                    moveTo(points.first().first * size.width, points.first().second * size.height)
                    points.drop(1).forEach { (x, y) -> lineTo(x * size.width, y * size.height) }
                    close()
                }
                drawPath(land, mapColor)
            }

            val route = routePoints.map { point ->
                Offset(point.x.coerceIn(0f, 1f) * size.width, point.y.coerceIn(0f, 1f) * size.height)
            }
            if (route.size > 1) {
                val routePath = Path().apply {
                    moveTo(route.first().x, route.first().y)
                    route.drop(1).forEach { lineTo(it.x, it.y) }
                }
                drawPath(
                    routePath,
                    color = ActionBlue,
                    style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
                )
            }
            route.forEachIndexed { index, point ->
                val isSelected = index == selectedMarkerIndex
                if (isSelected) {
                    drawCircle(BrandCyan.copy(alpha = 0.18f), radius = 15.dp.toPx(), center = point)
                }
                drawCircle(
                    color = if (isSelected) BrandCyan else ActionBlue,
                    radius = if (isSelected) 4.dp.toPx() else 3.dp.toPx(),
                    center = point
                )
            }
        }
        Text(
            text = "OCEANO ATLANTICO",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 10.dp),
            color = PrimaryText.copy(alpha = 0.75f),
            style = MaterialTheme.typography.labelSmall
        )
    }
}
