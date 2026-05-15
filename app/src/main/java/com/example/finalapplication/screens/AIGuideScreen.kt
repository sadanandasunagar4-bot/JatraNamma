package com.example.finalapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

data class ChatMessage(val text: String, val isUser: Boolean)

@Composable
fun AIGuideScreen(onBackClick: () -> Unit) {
    val messages = remember {
        mutableStateListOf(
            ChatMessage("🙏 Namaskara! I am your Jatre AI Guide. Ask me anything about the fair — schedule, history, safety, food stalls, or anything else!", false)
        )
    }
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    fun getAIResponse(question: String): String {
        val q = question.lowercase()
        return when {
            q.contains("schedule") || q.contains("time") || q.contains("event") ->
                "📅 Today's key events:\n• 8AM - Pooja & Prayers\n• 10AM - Procession\n• 2PM - Cultural Programs (LIVE NOW)\n• 4PM - Rathotsava\n• 6PM - Wrestling\n• 8PM - Yakshagana Drama"
            q.contains("ratha") || q.contains("chariot") || q.contains("rathotsava") ->
                "🎪 The Rathotsava starts at 4:00 PM today! The decorated chariot will start from the main temple and go through the village. Thousands of devotees will pull it together. Don't miss it!"
            q.contains("food") || q.contains("eat") || q.contains("stall") ->
                "🍬 Food stalls are on the East lane. You'll find:\n• Jalebis & Sweets\n• Corn & Snacks\n• Traditional Karnataka food\n• Sugarcane juice\nOver 50 stalls open till midnight!"
            q.contains("lost") || q.contains("missing") || q.contains("found") ->
                "🔍 For lost items or missing persons:\n1. Go to Lost & Found section in this app\n2. Post details with your contact\n3. Visit Lost Child Desk near main stage\n4. Contact Police Help Desk at entrance"
            q.contains("parking") ->
                "🅿️ Parking zones:\n• Cars: School ground (East entrance)\n• Two-wheelers: Temple road\n• Please do NOT park on main road"
            q.contains("first aid") || q.contains("medical") || q.contains("emergency") ->
                "🏥 First Aid Post is near the main entrance gate, open 24 hours.\n• Ambulance: 108\n• Police: 100\n• Fire: 101"
            q.contains("history") || q.contains("legend") || q.contains("why") || q.contains("origin") ->
                "📖 The Jatre has been celebrated for over 300 years! Go to Cultural Stories in the app to read the full legend!"
            q.contains("wrestling") || q.contains("kushti") ->
                "🤼 Wrestling competition starts at 6:00 PM at the South arena. Young men from 12 neighboring villages will compete!"
            q.contains("drama") || q.contains("yakshagana") ->
                "🎭 Yakshagana drama starts at 8:00 PM near the main stage. Expected to go till 2 AM!"
            q.contains("hello") || q.contains("hi") || q.contains("namaste") ->
                "🙏 Namaskara! Welcome to Namma Jatre! How can I help you today?"
            q.contains("upcoming") || q.contains("other") || q.contains("village") ->
                "📍 There are 8 upcoming Jatres in Karnataka! Check the Upcoming Jatres section on the Home Screen to see Dharwad, Hubli, Gadag, Belagavi and more!"
            else ->
                "🤔 I'm not sure about that. You can ask me about:\n• Event schedule & timings\n• Food stalls location\n• Parking & safety\n• Lost & Found\n• History of the Jatre\n• Upcoming Jatres in Karnataka"
        }
    }

    Scaffold(
        topBar = {
            JatreTopBar(
                title = "🤖 AI Guide",
                onBackClick = onBackClick,
                backgroundColor = Color(0xFF1565C0)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFFFF8E1))
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(messages) { message -> ChatBubble(message) }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Ask about the Jatre...") },
                    shape = RoundedCornerShape(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = {
                        if (input.isNotBlank()) {
                            val userMsg = input
                            messages.add(ChatMessage(userMsg, true))
                            input = ""
                            val response = getAIResponse(userMsg)
                            messages.add(ChatMessage(response, false))
                            scope.launch {
                                listState.animateScrollToItem(messages.size - 1)
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0)),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text("Send")
                }
            }
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        Card(
            shape = RoundedCornerShape(
                topStart = 16.dp, topEnd = 16.dp,
                bottomStart = if (message.isUser) 16.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 16.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = if (message.isUser) Color(0xFF1565C0) else Color.White
            ),
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text = message.text,
                modifier = Modifier.padding(12.dp),
                fontSize = 14.sp,
                color = if (message.isUser) Color.White else Color(0xFF3E2723),
                lineHeight = 20.sp
            )
        }
    }
}