package com.example.chatscompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.chatscompose.ui.theme.ChatsComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChatsComposeTheme {
                // null means "show the chats list"; a Chat means "show its conversation"
                var selectedChat by remember { mutableStateOf<Chat?>(null) }
                val chat = selectedChat

                // The phone's back button returns to the list
                BackHandler(enabled = chat != null) { selectedChat = null }

                if (chat == null) {
                    ChatsListScreen(sampleChats) { selectedChat = it }
                } else {
                    ConversationScreen(chat) { selectedChat = null }
                }
            }
        }
    }
}