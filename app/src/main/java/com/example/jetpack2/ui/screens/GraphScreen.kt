package com.example.jetpack2.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpack2.ui.theme.Crimson
import com.example.jetpack2.ui.theme.DarkCard
import com.example.jetpack2.ui.theme.TextGray
import com.example.jetpack2.ui.theme.TextWhite

private val months = listOf("Jan", "Feb", "Mar", "Apr")
private val scaleMarks = listOf("0", "500K", "1 000K", "1 500K", "2 000K")

// Условные "реальные" данные для двух режимов (линейный/логарифмический)
private val linerData = listOf(0.02f, 0.05f, 0.10f, 0.22f, 0.45f, 0.95f)
private val logData = listOf(0.02f, 0.04f, 0.06f, 0.10f, 0.20f, 0.95f)

@Composable
fun GraphScreen(onNext: () -> Unit) {
    var isLiner by remember { mutableStateOf(true) }
    var isGlobal by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        // Переключатель LINER / LOGARITHMIC
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            SegmentedPill(
                text = "LINER",
                selected = isLiner,
                onClick = { isLiner = true }
            )
            Spacer(modifier = Modifier.width(12.dp))
            SegmentedPill(
                text = "LOGARITHMIC",
                selected = !isLiner,
                onClick = { isLiner = false }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Вкладки GLOBAL / RUSSIA + обновление
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "GLOBAL",
                color = Crimson,
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp,
                modifier = Modifier.padding(start = 24.dp)
            )
            Spacer(modifier = Modifier.width(20.dp))
            Text(
                text = "RUSSIA",
                color = TextGray,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.weight(1f))
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = "Обновить",
                        tint = Crimson,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        InfectionChart(data = if (isLiner) linerData else logData)

        Spacer(modifier = Modifier.height(24.dp))

        // SYMPTOMS
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = DarkCard
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SYMPTOMS",
                        color = TextWhite,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 3.sp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(shape = CircleShape, color = Crimson) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = TextWhite,
                            modifier = Modifier
                                .size(20.dp)
                                .padding(3.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = onNext,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Crimson),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Crimson)
                ) {
                    Text(
                        text = "See more graphs",
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun SegmentedPill(text: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (selected) MaterialTheme.colorScheme.onBackground else Color.Transparent,
        modifier = Modifier.width(if (selected) 110.dp else 130.dp),
        onClick = onClick
    ) {
        Text(
            text = text,
            color = if (selected) TextWhite else TextGray,
            fontSize = 13.sp,
            fontWeight = if (selected) FontWeight.Black else FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun InfectionChart(data: List<Float>) {
    Box(modifier = Modifier.fillMaxWidth().height(280.dp)) {
        Row(modifier = Modifier.fillMaxSize()) {
            // Ось Y: подписи
            Column(
                modifier = Modifier.width(52.dp).fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                scaleMarks.asReversed().forEach {
                    Text(text = it, color = TextGray, fontSize = 11.sp)
                }
            }
            // Область графика
            BoxWithConstraints(modifier = Modifier.weight(1f).fillMaxSize()) {
                val points = data.size
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val stepX = size.width / (points - 1)
                    val offsets = data.mapIndexed { i, v ->
                        Offset(i * stepX, size.height * (1f - v))
                    }
                    // Пунктирные линии сетки
                    val gridEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 10f))
                    scaleMarks.indices.forEach { i ->
                        val y = size.height * i / (scaleMarks.size - 1)
                        drawLine(
                            color = Color(0x33FFFFFF),
                            start = Offset(0f, y),
                            end = Offset(size.width, y),
                            strokeWidth = 1.5f,
                            pathEffect = gridEffect
                        )
                    }
                    // Заливка под кривой
                    val fillPath = Path().apply {
                        moveTo(0f, size.height)
                        offsets.forEach { lineTo(it.x, it.y) }
                        lineTo(size.width, size.height)
                        close()
                    }
                    drawPath(
                        fillPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(Crimson.copy(alpha = 0.55f), Color.Transparent)
                        )
                    )
                    // Кривая
                    val linePath = Path().apply {
                        moveTo(offsets.first().x, offsets.first().y)
                        offsets.forEach { lineTo(it.x, it.y) }
                    }
                    drawPath(
                        linePath,
                        color = Crimson,
                        style = Stroke(width = 5f)
                    )
                    // Точка на последнем значении
                    val last = offsets.last()
                    drawCircle(color = TextWhite, radius = 14f, center = last)
                    drawCircle(color = Crimson, radius = 9f, center = last)
                }
                // Подписи месяцев по оси X
                Row(
                    modifier = Modifier.align(Alignment.BottomStart).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    months.forEach {
                        Text(text = it, color = TextGray, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
