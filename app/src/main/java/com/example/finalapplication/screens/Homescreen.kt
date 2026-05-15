package com.example.finalapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.util.Calendar

@Composable
fun HomeScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    // Check today's village Jatre
    val todayJatre = remember {
        val cal = Calendar.getInstance()
        val month = cal.get(Calendar.MONTH) + 1
        val day = cal.get(Calendar.DAY_OF_MONTH)

        val jatreSchedule = listOf(
            Triple("🛕 Dharwad Jatre", "May 15-17", Pair(Pair(5, 15), Pair(5, 17))),
            Triple("🎪 Hubli Jatre", "May 22-23", Pair(Pair(5, 22), Pair(5, 23))),
            Triple("🏛️ Gadag Jatre", "June 1-5", Pair(Pair(6, 1), Pair(6, 5))),
            Triple("🎠 Belagavi Jatre", "June 8-11", Pair(Pair(6, 8), Pair(6, 11))),
            Triple("🐂 Koppal Jatre", "June 15-17", Pair(Pair(6, 15), Pair(6, 17))),
            Triple("🎨 Haveri Jatre", "June 20-21", Pair(Pair(6, 20), Pair(6, 21))),
            Triple("🌊 Bagalkot Jatre", "July 1-7", Pair(Pair(7, 1), Pair(7, 7))),
            Triple("🏰 Raichur Jatre", "July 10-12", Pair(Pair(7, 10), Pair(7, 12)))
        )

        var ongoing: Triple<String, String, Pair<Pair<Int, Int>, Pair<Int, Int>>>? = null
        for (jatre in jatreSchedule) {
            val start = jatre.third.first
            val end = jatre.third.second
            val startTotal = start.first * 100 + start.second
            val endTotal = end.first * 100 + end.second
            val todayTotal = month * 100 + day
            if (todayTotal in startTotal..endTotal) {
                ongoing = jatre
                break
            }
        }
        ongoing
    }

    // Dynamic live event based on current time
    val currentLiveEvent = remember {
        val cal = Calendar.getInstance()
        val currentHour = cal.get(Calendar.HOUR_OF_DAY)
        val currentMinute = cal.get(Calendar.MINUTE)
        val currentTotalMinutes = currentHour * 60 + currentMinute

        val scheduleEvents = listOf(
            Triple("Pooja & Prayers", "8:00 AM", 8 * 60),
            Triple("Procession (Shobha Yatra)", "10:00 AM", 10 * 60),
            Triple("Cattle Fair", "12:00 PM", 12 * 60),
            Triple("Cultural Programs", "2:00 PM", 14 * 60),
            Triple("Rathotsava", "4:00 PM", 16 * 60),
            Triple("Wrestling (Kushti)", "6:00 PM", 18 * 60),
            Triple("Drama (Yakshagana)", "8:00 PM", 20 * 60),
            Triple("Closing Ceremony", "11:00 PM", 23 * 60)
        )

        var liveEvent = Triple("Jatre not started yet", "Starts at 8:00 AM", 0)
        for (i in scheduleEvents.indices) {
            val eventStart = scheduleEvents[i].third
            val eventEnd = if (i + 1 < scheduleEvents.size)
                scheduleEvents[i + 1].third else 24 * 60
            if (currentTotalMinutes in eventStart until eventEnd) {
                liveEvent = scheduleEvents[i]
                break
            }
        }
        liveEvent
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFF6F00),
                        Color(0xFFFF8F00),
                        Color(0xFFFFF8E1)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // Header
            Text(text = "🪔", fontSize = 64.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "ಜಾತ್ರೆ - Namma Jatre",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Your Digital Village Fair Guide",
                fontSize = 14.sp,
                color = Color(0xFFFFE0B2),
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Show TODAY'S JATRE card if fair is today
            // Otherwise show NEXT JATRE card
            if (todayJatre != null) {
                // Today's Jatre Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFB71C1C)
                    ),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "🎉 TODAY'S JATRE",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFFCDD2)
                            )
                            Text(
                                todayJatre.first,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                            Text(
                                todayJatre.second,
                                fontSize = 12.sp,
                                color = Color(0xFFFFCDD2)
                            )
                        }
                        Text("🎊", fontSize = 32.sp)
                    }
                }

                // LIVE NOW card — only on fair day
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.95f)
                    ),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("🔴", fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                "LIVE NOW",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFD32F2F)
                            )
                            Text(
                                "${currentLiveEvent.first} — ${currentLiveEvent.second}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF3E2723)
                            )
                            Text(
                                "At ${todayJatre.first}",
                                fontSize = 11.sp,
                                color = Color(0xFF795548)
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        Text("🎭", fontSize = 24.sp)
                    }
                }

            } else {
                // No fair today — show Next Jatre card only
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.3f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "📍 NEXT JATRE",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF3E2723)
                            )
                            Text(
                                "🛕 Dharwad Jatre",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF3E2723)
                            )
                            Text(
                                "May 15 • 3 Days",
                                fontSize = 12.sp,
                                color = Color(0xFF795548)
                            )
                        }
                        Text("📅", fontSize = 32.sp)
                    }
                }
            }

            // Menu grid
            val menuItems = listOf(
                MenuItemData("📅", "Live Schedule", "Today's events",
                    Color(0xFFFF6F00), Color(0xFFFF8F00), "schedule"),
                MenuItemData("🔍", "Lost & Found", "Post & find items",
                    Color(0xFF6A1B9A), Color(0xFF9C27B0), "lost_found"),
                MenuItemData("🗺️", "Fair Map", "Navigate the Jatre",
                    Color(0xFF2E7D32), Color(0xFF43A047), "map"),
                MenuItemData("📖", "Cultural Stories", "Legends & history",
                    Color(0xFFB71C1C), Color(0xFFE53935), "stories"),
                MenuItemData("🚑", "Safety Info", "Emergency contacts",
                    Color(0xFFD32F2F), Color(0xFFEF5350), "safety"),
                MenuItemData("🤖", "AI Guide", "Ask anything",
                    Color(0xFF1565C0), Color(0xFF1E88E5), "ai_guide")
            )

            menuItems.chunked(2).forEach { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    row.forEach { item ->
                        FestiveMenuCard(
                            item = item,
                            modifier = Modifier.weight(1f),
                            onClick = { navController.navigate(item.route) }
                        )
                    }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Upcoming Jatres Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "📍 Upcoming Jatres",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3E2723)
                )
                Text(
                    "See all →",
                    fontSize = 13.sp,
                    color = Color(0xFFFF6F00),
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.clickable {
                        navController.navigate("upcoming_jatres")
                    }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            val upcomingPreviews = listOf(
                Triple("🛕", "Dharwad Jatre", "May 15 • 3 Days"),
                Triple("🎪", "Hubli Jatre", "May 22 • 2 Days"),
                Triple("🏛️", "Gadag Jatre", "June 1 • 5 Days")
            )

            upcomingPreviews.forEach { (emoji, name, date) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .clickable { navController.navigate("upcoming_jatres") },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.95f)
                    ),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(emoji, fontSize = 24.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                name,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF3E2723)
                            )
                            Text(
                                date,
                                fontSize = 12.sp,
                                color = Color(0xFF795548)
                            )
                        }
                        Text("→", fontSize = 16.sp, color = Color(0xFFFF6F00))
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Footer
            Text(
                text = "🎪 🐄 🤼 🎭 🪔",
                fontSize = 24.sp,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Celebrating 300+ Years of Tradition",
                fontSize = 12.sp,
                color = Color(0xFF795548),
                modifier = Modifier.padding(top = 4.dp, bottom = 32.dp)
            )
        }
    }
}

data class MenuItemData(
    val emoji: String,
    val label: String,
    val subtitle: String,
    val startColor: Color,
    val endColor: Color,
    val route: String
)

@Composable
fun FestiveMenuCard(
    item: MenuItemData,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .height(120.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(item.startColor, item.endColor)
                )
            )
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = item.emoji, fontSize = 34.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.label,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Text(
                text = item.subtitle,
                fontSize = 10.sp,
                color = Color.White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
        }
    }
}