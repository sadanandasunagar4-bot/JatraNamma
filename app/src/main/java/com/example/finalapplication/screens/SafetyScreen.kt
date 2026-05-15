package com.example.finalapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SafetyScreen(onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            JatreTopBar(
                title = "🚑 Safety Info",
                onBackClick = onBackClick,
                backgroundColor = Color(0xFFD32F2F)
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
            item { SafetyCard("🏥 First Aid Post",
                "Located near the main entrance gate.\nOpen 24 hours during Jatre.\nContact: 108",
                Color(0xFFE8F5E9)) }
            item { SafetyCard("🚒 Fire Safety",
                "Fire extinguishers placed every 100 meters.\nEmergency: 101",
                Color(0xFFFFF3E0)) }
            item { SafetyCard("👮 Police Help Desk",
                "Located at North and South entrances.\nEmergency: 100\nLocal: 08012-345678",
                Color(0xFFE3F2FD)) }
            item { SafetyCard("🅿️ Parking Zone",
                "Main parking: School ground (East side)\nTwo-wheeler parking: Temple road\nNo parking on main road",
                Color(0xFFF3E5F5)) }
            item { SafetyCard("⚠️ Safety Guidelines",
                "• Keep children close at all times\n• Do not litter\n• Avoid pushing in crowds\n• Stay hydrated\n• Report suspicious activity to police",
                Color(0xFFFFF8E1)) }
            item { SafetyCard("👶 Lost Child Desk",
                "Located near the main stage.\nAnnouncements made every 30 minutes.\nContact volunteer in yellow jacket.",
                Color(0xFFFFEBEE)) }
            item { SafetyCard("🌡️ Heat & Health",
                "• Drink water every 30 minutes\n• Avoid standing in direct sun\n• Medical tent available near East gate\n• Watch for signs of heat stroke",
                Color(0xFFE8F5E9)) }
            item { SafetyCard("📢 Emergency Announcement",
                "Lost persons will be announced every 30 minutes at the main stage.\nMeet point for lost family members: Near main temple entrance.",
                Color(0xFFFFF3E0)) }
        }
    }
}

@Composable
fun SafetyCard(title: String, content: String, bgColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3E2723)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = content,
                fontSize = 14.sp,
                color = Color(0xFF5D4037),
                lineHeight = 22.sp
            )
        }
    }
}