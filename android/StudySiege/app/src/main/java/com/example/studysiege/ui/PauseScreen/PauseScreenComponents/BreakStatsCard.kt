package com.example.studysiege.ui.PauseScreen.PauseScreenComponents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun BreakStatsCard() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xFF0B0F1A))
            .padding(16.dp)
    ) {

        // 🔥 TITLE (PURPLE)
        Text(
            "Your Break Stats",
            color = Color(0xFF8A5CFF),
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(12.dp))

        // 🔥 STATS ROW
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            StatItem(
                "02:15",
                "Total Break Time Today",
                Icons.Default.AccessTime,
                Color(0xFFFFA726)
            )

            StatItem(
                "2",
                "Breaks Today",
                Icons.Default.CalendarToday,
                Color(0xFF4CAF50)
            )

            StatItem(
                "12%",
                "Break Time vs Focus",
                Icons.Default.ShowChart,
                Color(0xFF42A5F5)
            )
        }
    }
}