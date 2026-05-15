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
fun StoriesScreen(onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            JatreTopBar(
                title = "📖 Cultural Stories",
                onBackClick = onBackClick,
                backgroundColor = Color(0xFFB71C1C)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFFFF8E1))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                StoryCard("🙏 Origin of the Jatre",
                    "Long ago, the village deity appeared in a dream to the village elder and requested an annual celebration. Since then, every year the entire village gathers to honor the deity with music, dance, and prayers. This tradition has been passed down for over 300 years.")
            }
            item {
                StoryCard("🎪 The Rathotsava Tradition",
                    "The chariot festival (Rathotsava) symbolizes the deity's journey through the village to bless every household. Thousands of devotees pull the decorated wooden chariot through the streets, singing devotional songs.")
            }
            item {
                StoryCard("🤼 Wrestling — A Test of Valor",
                    "The Kushti (wrestling) competition has been part of the Jatre for generations. Young men from nearby villages compete to win the honor of being the village champion. The winner receives blessings from the deity.")
            }
            item {
                StoryCard("🐄 The Cattle Fair",
                    "Farmers bring their best cattle to the fair for display and trade. This centuries-old tradition strengthens the agricultural bonds between neighboring villages and celebrates the importance of cattle in rural life.")
            }
            item {
                StoryCard("🎭 Yakshagana Drama",
                    "The all-night Yakshagana performance is a traditional dance-drama from coastal Karnataka. Artists in elaborate costumes enact stories from Hindu mythology. The Jatre would be incomplete without this magical performance.")
            }
            item {
                StoryCard("🌸 The Village Deity",
                    "Every village Jatre is centered around the local deity — usually a form of Devi or a local hero who was deified. The deity is believed to protect the village from evil and bless the community with prosperity and good harvests.")
            }
        }
    }
}

@Composable
fun StoryCard(title: String, story: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFB71C1C)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = story,
                fontSize = 14.sp,
                color = Color(0xFF5D4037),
                lineHeight = 22.sp
            )
        }
    }
}