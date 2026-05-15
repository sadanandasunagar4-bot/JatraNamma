package com.example.finalapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Calendar

data class JatreEvent(
    val time: String = "",
    val title: String = "",
    val description: String = "",
    val startHour: Int = 0,
    val startMinute: Int = 0
)

@Composable
fun ScheduleScreen(onBackClick: () -> Unit) {
    val events = listOf(
        JatreEvent("8:00 AM", "Pooja & Prayers", "Opening prayers at the main temple", 8, 0),
        JatreEvent("10:00 AM", "Procession (Shobha Yatra)", "Decorated chariot procession through village", 10, 0),
        JatreEvent("12:00 PM", "Cattle Fair", "Traditional cattle display and judging", 12, 0),
        JatreEvent("2:00 PM", "Cultural Programs", "Folk dance and music performances", 14, 0),
        JatreEvent("4:00 PM", "Rathotsava", "Main chariot festival - Ratha starts!", 16, 0),
        JatreEvent("6:00 PM", "Wrestling (Kushti)", "Traditional wrestling competition", 18, 0),
        JatreEvent("8:00 PM", "Drama (Yakshagana)", "Night drama performance begins", 20, 0),
        JatreEvent("11:00 PM", "Closing Ceremony", "Final prayers and closing rituals", 23, 0)
    )

    // Get current time
    val currentOngoingIndex = remember {
        val cal = Calendar.getInstance()
        val currentHour = cal.get(Calendar.HOUR_OF_DAY)
        val currentMinute = cal.get(Calendar.MINUTE)
        val currentTotalMinutes = currentHour * 60 + currentMinute

        // Find the current ongoing event
        var ongoingIndex = -1
        for (i in events.indices) {
            val eventStart = events[i].startHour * 60 + events[i].startMinute
            val eventEnd = if (i + 1 < events.size)
                events[i + 1].startHour * 60 + events[i + 1].startMinute
            else
                24 * 60
            if (currentTotalMinutes in eventStart until eventEnd) {
                ongoingIndex = i
                break
            }
        }
        ongoingIndex
    }

    Scaffold(
        topBar = {
            JatreTopBar(
                title = "📅 Live Schedule",
                onBackClick = onBackClick,
                backgroundColor = Color(0xFFFF6F00)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFFFF8E1))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(events.indices.toList()) { index ->
                EventCard(
                    event = events[index],
                    isOngoing = index == currentOngoingIndex,
                    isPast = index < currentOngoingIndex
                )
            }
        }
    }
}

@Composable
fun EventCard(event: JatreEvent, isOngoing: Boolean, isPast: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = when {
                isOngoing -> Color(0xFFFF6F00)
                isPast -> Color(0xFFEEEEEE)
                else -> Color.White
            }
        ),
        elevation = CardDefaults.cardElevation(if (isOngoing) 8.dp else 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.width(80.dp)) {
                Text(
                    text = event.time,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = when {
                        isOngoing -> Color.White
                        isPast -> Color(0xFF9E9E9E)
                        else -> Color(0xFFFF6F00)
                    }
                )
                if (isOngoing) {
                    Text("● LIVE", fontSize = 11.sp, color = Color(0xFFFFE0B2))
                }
                if (isPast) {
                    Text("✓ Done", fontSize = 11.sp, color = Color(0xFF9E9E9E))
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = event.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = when {
                        isOngoing -> Color.White
                        isPast -> Color(0xFF9E9E9E)
                        else -> Color(0xFF3E2723)
                    }
                )
                Text(
                    text = event.description,
                    fontSize = 12.sp,
                    color = when {
                        isOngoing -> Color(0xFFFFE0B2)
                        isPast -> Color(0xFF9E9E9E)
                        else -> Color(0xFF795548)
                    }
                )
            }
        }
    }
}