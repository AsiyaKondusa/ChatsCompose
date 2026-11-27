package com.example.chatscompose

import androidx.compose.ui.graphics.Color
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

val WhatsAppDark = Color(0xFF128C7E)
val WhatsAppGreen = Color(0xFF25D366)

// One conversation in the chats list
data class Chat(
    val name: String,
    val message: String,
    val time: String,
    val unread: Int,
    val color: Color
)

// One message inside a conversation
data class ChatMessage(
    val text: String,
    val isSent: Boolean,
    val time: String = currentTime()
)

// Current time as hours:minutes, e.g. 14:05
fun currentTime(): String =
    SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())

// Sample data (no server needed)
val sampleChats = listOf(
    Chat("Mum", "Call me when you are free", "10:42", 2, Color(0xFFE91E63)),
    Chat("CS Group Project", "Who is doing the report?", "10:15", 5, Color(0xFF3F51B5)),
    Chat("Wanjiru", "See you at the library", "09:58", 0, Color(0xFFFF9800)),
    Chat("Brian", "Did you finish the lab?", "09:30", 1, Color(0xFF009688)),
    Chat("Strathmore Updates", "Exams timetable is out", "Yesterday", 3, Color(0xFF795548)),
    Chat("Amani", "Haha that was so funny", "Yesterday", 0, Color(0xFF9C27B0)),
    Chat("Kevin", "Send me the notes please", "Tuesday", 0, Color(0xFF607D8B)),
    Chat("Study Buddies", "Meeting moved to 3pm", "Monday", 12, Color(0xFFF44336)),
    Chat("Dad", "Did the money come through?", "Sunday", 0, Color(0xFF2196F3)),
    Chat("Grace", "Thanks a lot!", "Saturday", 0, Color(0xFF4CAF50))
)