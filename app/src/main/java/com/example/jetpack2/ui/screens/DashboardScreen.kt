package com.example.jetpack2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpack2.ui.theme.Crimson
import com.example.jetpack2.ui.theme.DarkCard
import com.example.jetpack2.ui.theme.DarkSurface
import com.example.jetpack2.ui.theme.TextGray
import com.example.jetpack2.ui.theme.TextWhite

data class Stat(val title: String, val value: String, val accent: Boolean)

private val stats = listOf(
    Stat("DEATHS", "113 329", accent = true),
    Stat("RECOVERED", "421 767", accent = false),
    Stat("ACTIVE", "1 303 362", accent = false)
)

@Composable
fun DashboardScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
    ) {
        // Верхняя панель
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Menu,
                contentDescription = "Меню",
                tint = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Corona Dash",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 20.sp,
                fontWeight = FontWeight.Black
            )
            // Аватар
            Surface(shape = CircleShape, modifier = Modifier.size(40.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Crimson),
                    contentAlignment = Alignment.Center
                ) {
                    Text("U", color = TextWhite, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Вкладки GLOBAL / RUSSIA
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "GLOBAL",
                color = Crimson,
                fontSize = 17.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.width(20.dp))
            Text(
                text = "RUSSIA",
                color = TextGray,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.weight(1f))
            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.onBackground) {
                Icon(
                    imageVector = Icons.Filled.Refresh,
                    contentDescription = "Обновить",
                    tint = Crimson,
                    modifier = Modifier.padding(10.dp).size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Главная карточка: случаи
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = DarkCard
        ) {
            Box(modifier = Modifier.padding(24.dp)) {
                Column {
                    Text(
                        text = "CORONAVIRUS\nCASES:",
                        color = TextGray,
                        fontSize = 13.sp,
                        letterSpacing = 2.sp,
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "1 838 458",
                        color = TextWhite,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black
                    )
                }
                // Боковая подпись GRAPHS справа
                Text(
                    text = "GRAPHS",
                    color = TextGray,
                    fontSize = 11.sp,
                    letterSpacing = 3.sp,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .width(20.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Карточки статистики (горизонтальный скролл)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            stats.forEach { stat ->
                StatCard(stat = stat, modifier = Modifier.width(150.dp))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Строки asymptomatic / symptomatic
        InfoRow(label = "ASYMPTOMATIC", value = "1 778")
        Spacer(modifier = Modifier.height(12.dp))
        InfoRow(label = "SYMPTOMATIC", value = "370")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun StatCard(stat: Stat, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.height(170.dp),
        shape = RoundedCornerShape(20.dp),
        color = if (stat.accent) Crimson else MaterialTheme.colorScheme.onBackground
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(
                imageVector = when (stat.title) {
                    "DEATHS" -> Icons.Outlined.FavoriteBorder
                    "RECOVERED" -> Icons.Outlined.Star
                    else -> Icons.Outlined.Share
                },
                contentDescription = null,
                tint = if (stat.accent) TextWhite else Crimson,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = stat.title,
                color = if (stat.accent) TextWhite.copy(alpha = 0.85f) else TextGray,
                fontSize = 12.sp,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = stat.value,
                color = if (stat.accent) TextWhite else MaterialTheme.colorScheme.background,
                fontSize = 20.sp,
                fontWeight = FontWeight.Black
            )
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = DarkSurface
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(shape = CircleShape, color = TextGray.copy(alpha = 0.3f)) {
                Icon(
                    imageVector = Icons.Filled.Info,
                    contentDescription = null,
                    tint = TextGray,
                    modifier = Modifier.padding(4.dp).size(12.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = label,
                color = TextWhite,
                fontSize = 14.sp,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = value,
                color = Crimson,
                fontSize = 15.sp,
                fontWeight = FontWeight.Black
            )
        }
    }
}
