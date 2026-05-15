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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class VillageJatre(
    val villageName: String,
    val taluk: String,
    val district: String,
    val deity: String,
    val date: String,
    val duration: String,
    val mainEvents: List<String>,
    val speciality: String,
    val emoji: String,
    val color: Color
)

@Composable
fun UpcomingJatresScreen(onBackClick: () -> Unit) {
    val jatres = listOf(
        VillageJatre("Dharwad", "Dharwad", "Dharwad", "Yellamma Devi",
            "May 15, 2026", "3 Days",
            listOf("Rathotsava", "Folk Dance", "Cattle Fair", "Wrestling"),
            "Famous for 200-year-old wooden chariot", "🛕", Color(0xFFFF6F00)),
        VillageJatre("Hubli", "Hubli", "Dharwad", "Siddharameshwara",
            "May 22, 2026", "2 Days",
            listOf("Procession", "Yakshagana", "Food Fair", "Music"),
            "Largest Jatre in Dharwad district", "🎪", Color(0xFF6A1B9A)),
        VillageJatre("Gadag", "Gadag", "Gadag", "Trikuteshwara",
            "June 1, 2026", "5 Days",
            listOf("Temple Procession", "Wrestling", "Drama", "Cattle Show"),
            "Known for traditional Khadi handloom exhibition", "🏛️", Color(0xFF2E7D32)),
        VillageJatre("Belagavi", "Belagavi", "Belagavi", "Chowdeshwari Devi",
            "June 8, 2026", "4 Days",
            listOf("Rath Yatra", "Cultural Programs", "Toy Fair", "Fireworks"),
            "Famous for traditional sweets and toys stalls", "🎠", Color(0xFFB71C1C)),
        VillageJatre("Koppal", "Koppal", "Koppal", "Gangavathi Devi",
            "June 15, 2026", "3 Days",
            listOf("Bullock Cart Race", "Wrestling", "Folk Music", "Cattle Fair"),
            "Unique bullock cart race tradition", "🐂", Color(0xFF1565C0)),
        VillageJatre("Haveri", "Haveri", "Haveri", "Banashankari Devi",
            "June 20, 2026", "2 Days",
            listOf("Procession", "Drama", "Food Fair", "Crafts Exhibition"),
            "Known for traditional Karnataka handicrafts", "🎨", Color(0xFF00695C)),
        VillageJatre("Bagalkot", "Bagalkot", "Bagalkot", "Kudalasangama",
            "July 1, 2026", "7 Days",
            listOf("River Procession", "Vachana Singing", "Cattle Fair", "Wrestling"),
            "Longest Jatre — 7 days celebration at river confluence", "🌊", Color(0xFF4527A0)),
        VillageJatre("Raichur", "Raichur", "Raichur", "Raichur Durgamma",
            "July 10, 2026", "3 Days",
            listOf("Fort Procession", "Cultural Dance", "Food Fair", "Fireworks"),
            "Procession through historic Raichur fort", "🏰", Color(0xFFE65100))
    )

    var selectedJatre by remember { mutableStateOf<VillageJatre?>(null) }

    if (selectedJatre != null) {
        JatreDetailScreen(
            jatre = selectedJatre!!,
            onBackClick = { selectedJatre = null }
        )
    } else {
        Scaffold(
            topBar = {
                JatreTopBar(
                    title = "📍 Upcoming Jatres",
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
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFF6F00))
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("🗓️", fontSize = 32.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    "Upcoming Village Jatres",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    "Karnataka • May - July 2026",
                                    fontSize = 12.sp,
                                    color = Color(0xFFFFE0B2)
                                )
                            }
                        }
                    }
                }
                items(jatres) { jatre ->
                    JatreCard(
                        jatre = jatre,
                        onClick = { selectedJatre = jatre }
                    )
                }
            }
        }
    }
}

@Composable
fun JatreCard(jatre: VillageJatre, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(80.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(jatre.color)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(jatre.emoji, fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            "${jatre.villageName} Jatre",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF3E2723)
                        )
                        Text(
                            "${jatre.taluk}, ${jatre.district}",
                            fontSize = 12.sp,
                            color = Color(0xFF795548)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    InfoChip("📅 ${jatre.date}", jatre.color)
                    InfoChip("⏱️ ${jatre.duration}", Color(0xFF2E7D32))
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    "🙏 ${jatre.deity}",
                    fontSize = 12.sp,
                    color = Color(0xFF6A1B9A),
                    fontWeight = FontWeight.Medium
                )
            }
            Text(
                "›",
                fontSize = 24.sp,
                color = Color(0xFFBDBDBD),
                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }
    }
}

@Composable
fun InfoChip(text: String, color: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(color.copy(alpha = 0.1f))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(text = text, fontSize = 11.sp, color = color, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun JatreDetailScreen(jatre: VillageJatre, onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            JatreTopBar(
                title = "${jatre.emoji} ${jatre.villageName} Jatre",
                onBackClick = onBackClick,
                backgroundColor = jatre.color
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
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    jatre.color,
                                    jatre.color.copy(alpha = 0.7f)
                                )
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(jatre.emoji, fontSize = 56.sp)
                        Text(
                            "${jatre.villageName} Jatre",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            "${jatre.taluk} • ${jatre.district} District",
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DetailCard("📅 Date", jatre.date, Modifier.weight(1f), jatre.color)
                    DetailCard("⏱️ Duration", jatre.duration, Modifier.weight(1f), Color(0xFF2E7D32))
                }
            }
            item {
                DetailCard("🙏 Deity", jatre.deity, Modifier.fillMaxWidth(), Color(0xFF6A1B9A))
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "🎪 Main Events",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF3E2723)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        jatre.mainEvents.forEach { event ->
                            Row(
                                modifier = Modifier.padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(jatre.color)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(event, fontSize = 14.sp, color = Color(0xFF5D4037))
                            }
                        }
                    }
                }
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = jatre.color.copy(alpha = 0.1f)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "⭐ What Makes It Special",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = jatre.color
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            jatre.speciality,
                            fontSize = 14.sp,
                            color = Color(0xFF5D4037),
                            lineHeight = 22.sp
                        )
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
fun DetailCard(label: String, value: String, modifier: Modifier, color: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(label, fontSize = 12.sp, color = color, fontWeight = FontWeight.Bold)
            Text(
                value,
                fontSize = 14.sp,
                color = Color(0xFF3E2723),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
