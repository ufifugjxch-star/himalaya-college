package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.RoyalBlue

@Composable
fun ElectricalDiagramCard(
    diagramType: String,
    modifier: Modifier = Modifier
) {
    val label = when (diagramType) {
        "OHM_CIRCUIT" -> "اوہم کے قانون کا عملی سرکٹ (V - A - R)"
        "SERIES_PARALLEL" -> "سیریز اور پیرالل مزاحمتی سرکٹ"
        "EARTHING_SYSTEM" -> "پلیٹ ارتھنگ سسٹم کا خاکہ"
        "TRANSFORMER_CORE" -> "سنگل فیز ٹرانسفارمر کور و وائنڈنگ"
        "PMMC_METER" -> "شنٹ ایمیٹر اور ملٹی پلائر وولٹ میٹر"
        "BRIDGE_RECTIFIER" -> "فل ویو برج ریکٹیفائر سرکٹ"
        "STAR_DELTA" -> "تھری فیز سٹار ڈیلٹا کنکشن"
        "TRANSMISSION_SAG" -> "اوور ہیڈ ٹرانسمیشن لائن سیگ (Sag)"
        "CIRCUIT_BREAKER" -> "ریلے اور سرکٹ بریکر ٹرپ سرکٹ"
        else -> "تھری فیز موٹر اور پاور سرکٹ"
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
            .border(1.dp, GoldAccent.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
            .padding(14.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(10.dp))
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .background(NavyDeep, RoundedCornerShape(12.dp))
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                val wireColor = Color(0xFF60A5FA)
                val gold = GoldAccent
                val accent = Color(0xFF34D399)
                val white = Color.White

                Canvas(modifier = Modifier.fillMaxWidth().height(145.dp)) {
                    val w = size.width
                    val h = size.height
                    val stroke = Stroke(width = 4.5f, cap = StrokeCap.Round)

                    when (diagramType) {
                        "TRANSFORMER_CORE" -> {
                            // Core outer & window
                            drawRoundRect(
                                color = gold,
                                topLeft = Offset(w * 0.25f, h * 0.14f),
                                size = Size(w * 0.5f, h * 0.72f),
                                cornerRadius = CornerRadius(8f, 8f),
                                style = stroke
                            )
                            drawRoundRect(
                                color = gold.copy(alpha = 0.6f),
                                topLeft = Offset(w * 0.36f, h * 0.26f),
                                size = Size(w * 0.28f, h * 0.48f),
                                cornerRadius = CornerRadius(4f, 4f),
                                style = stroke
                            )
                            // Primary & Secondary Coils
                            for (i in 0..4) {
                                val y = h * 0.28f + i * (h * 0.10f)
                                drawArc(
                                    color = wireColor,
                                    startAngle = 90f,
                                    sweepAngle = 180f,
                                    useCenter = false,
                                    topLeft = Offset(w * 0.17f, y),
                                    size = Size(w * 0.12f, h * 0.09f),
                                    style = stroke
                                )
                                drawArc(
                                    color = accent,
                                    startAngle = -90f,
                                    sweepAngle = 180f,
                                    useCenter = false,
                                    topLeft = Offset(w * 0.71f, y),
                                    size = Size(w * 0.12f, h * 0.09f),
                                    style = stroke
                                )
                            }
                            drawLine(wireColor, Offset(w * 0.08f, h * 0.28f), Offset(w * 0.23f, h * 0.28f), 4f)
                            drawLine(wireColor, Offset(w * 0.08f, h * 0.72f), Offset(w * 0.23f, h * 0.72f), 4f)
                            drawLine(accent, Offset(w * 0.77f, h * 0.28f), Offset(w * 0.92f, h * 0.28f), 4f)
                            drawLine(accent, Offset(w * 0.77f, h * 0.72f), Offset(w * 0.92f, h * 0.72f), 4f)
                        }

                        "BRIDGE_RECTIFIER" -> {
                            val cx = w * 0.5f
                            val cy = h * 0.5f
                            val dx = w * 0.18f
                            val dy = h * 0.34f
                            // Diamond bridge
                            drawLine(wireColor, Offset(cx, cy - dy), Offset(cx + dx, cy), 4f)
                            drawLine(wireColor, Offset(cx + dx, cy), Offset(cx, cy + dy), 4f)
                            drawLine(wireColor, Offset(cx, cy + dy), Offset(cx - dx, cy), 4f)
                            drawLine(wireColor, Offset(cx - dx, cy), Offset(cx, cy - dy), 4f)
                            // Input AC lines
                            drawLine(gold, Offset(w * 0.1f, cy - dy), Offset(cx, cy - dy), 4f)
                            drawLine(gold, Offset(w * 0.1f, cy + dy), Offset(cx, cy + dy), 4f)
                            // Output DC load
                            drawLine(accent, Offset(cx + dx, cy), Offset(w * 0.88f, cy), 4f)
                            drawLine(accent, Offset(cx - dx, cy), Offset(w * 0.22f, cy), 4f)
                            drawCircle(gold, 8f, Offset(cx, cy - dy))
                            drawCircle(gold, 8f, Offset(cx, cy + dy))
                            drawCircle(accent, 8f, Offset(cx + dx, cy))
                            drawCircle(accent, 8f, Offset(cx - dx, cy))
                        }

                        "TRANSMISSION_SAG" -> {
                            // Two towers
                            drawLine(white, Offset(w * 0.15f, h * 0.88f), Offset(w * 0.18f, h * 0.20f), 6f)
                            drawLine(white, Offset(w * 0.21f, h * 0.88f), Offset(w * 0.18f, h * 0.20f), 6f)
                            drawLine(white, Offset(w * 0.79f, h * 0.88f), Offset(w * 0.82f, h * 0.20f), 6f)
                            drawLine(white, Offset(w * 0.85f, h * 0.88f), Offset(w * 0.82f, h * 0.20f), 6f)
                            // Cross arms
                            drawLine(gold, Offset(w * 0.12f, h * 0.24f), Offset(w * 0.24f, h * 0.24f), 5f)
                            drawLine(gold, Offset(w * 0.76f, h * 0.24f), Offset(w * 0.88f, h * 0.24f), 5f)
                            // Catenary sag curve
                            val path = Path().apply {
                                moveTo(w * 0.18f, h * 0.24f)
                                quadraticTo(w * 0.50f, h * 0.78f, w * 0.82f, h * 0.24f)
                            }
                            drawPath(path, color = wireColor, style = stroke)
                            // Sag arrow
                            drawLine(accent, Offset(w * 0.50f, h * 0.24f), Offset(w * 0.50f, h * 0.51f), 3.5f)
                            drawLine(gold.copy(alpha = 0.5f), Offset(w * 0.18f, h * 0.24f), Offset(w * 0.82f, h * 0.24f), 2f)
                        }

                        "STAR_DELTA" -> {
                            // Star on left
                            val sx = w * 0.28f
                            val sy = h * 0.55f
                            drawLine(wireColor, Offset(sx, sy), Offset(sx, h * 0.18f), 5f)
                            drawLine(gold, Offset(sx, sy), Offset(sx - w * 0.14f, h * 0.82f), 5f)
                            drawLine(accent, Offset(sx, sy), Offset(sx + w * 0.14f, h * 0.82f), 5f)
                            drawCircle(white, 7f, Offset(sx, sy))
                            // Delta on right
                            val dx = w * 0.72f
                            drawLine(wireColor, Offset(dx, h * 0.18f), Offset(dx - w * 0.14f, h * 0.82f), 5f)
                            drawLine(gold, Offset(dx - w * 0.14f, h * 0.82f), Offset(dx + w * 0.14f, h * 0.82f), 5f)
                            drawLine(accent, Offset(dx + w * 0.14f, h * 0.82f), Offset(dx, h * 0.18f), 5f)
                        }

                        else -> {
                            // Closed Ohm/Circuit loop with source, Ammeter, Load Resistor, Parallel Voltmeter
                            drawRect(
                                color = wireColor,
                                topLeft = Offset(w * 0.15f, h * 0.20f),
                                size = Size(w * 0.70f, h * 0.60f),
                                style = stroke
                            )
                            // Source circle on left
                            drawCircle(color = NavyDeep, radius = 22f, center = Offset(w * 0.15f, h * 0.50f))
                            drawCircle(color = gold, radius = 22f, center = Offset(w * 0.15f, h * 0.50f), style = stroke)
                            // Ammeter circle on top
                            drawCircle(color = NavyDeep, radius = 20f, center = Offset(w * 0.48f, h * 0.20f))
                            drawCircle(color = accent, radius = 20f, center = Offset(w * 0.48f, h * 0.20f), style = stroke)
                            // Load resistor on right
                            drawRoundRect(
                                color = gold,
                                topLeft = Offset(w * 0.81f, h * 0.35f),
                                size = Size(w * 0.08f, h * 0.30f),
                                cornerRadius = CornerRadius(6f, 6f)
                            )
                            // Voltmeter branch
                            drawLine(accent, Offset(w * 0.66f, h * 0.20f), Offset(w * 0.66f, h * 0.80f), 3f)
                            drawCircle(color = NavyDeep, radius = 18f, center = Offset(w * 0.66f, h * 0.50f))
                            drawCircle(color = wireColor, radius = 18f, center = Offset(w * 0.66f, h * 0.50f), style = stroke)
                        }
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val legend = when (diagramType) {
                    "TRANSFORMER_CORE" -> "Primary (N1)  |  Silicon Steel Core  |  Secondary (N2)"
                    "BRIDGE_RECTIFIER" -> "AC Input (~)  →  4x Diodes  →  DC Output (+ / -)"
                    "TRANSMISSION_SAG" -> "Tower Span (L)  •  Sag (S = wL² / 8T)"
                    "STAR_DELTA" -> "Star (Y): Vph = VL/√3   |   Delta (Δ): Iph = IL/√3"
                    else -> "Source (V)  •  Ammeter (Series)  •  Voltmeter (Parallel)"
                }
                Text(
                    text = legend,
                    style = MaterialTheme.typography.labelSmall,
                    color = RoyalBlue
                )
            }
        }
    }
}
