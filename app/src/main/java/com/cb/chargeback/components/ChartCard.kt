package com.cb.chargeback.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun ChartCard(points: List<Float>, leftLabel: String = "$4,728") {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 12.dp), colors = CardDefaults.cardColors()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = leftLabel)
                Text(text = "Aug 1 - 31")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    if (points.isEmpty()) return@Canvas
                    val w = size.width
                    val h = size.height
                    val max = points.maxOrNull() ?: 1f
                    val step = w / (points.size - 1).coerceAtLeast(1)

                    val path = Path()
                    points.forEachIndexed { i, value ->
                        val x = i * step
                        val y = h - (value / max) * h
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }

                    drawPath(path = path, brush = SolidColor(Color.Blue), style = Stroke(width = 6f))

                }
            }
        }
    }
}