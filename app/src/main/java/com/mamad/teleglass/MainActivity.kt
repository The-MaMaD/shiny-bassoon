package com.mamad.teleglass

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = TgColors.Accent,
                    background = TgColors.Background,
                    surface = TgColors.Surface
                ),
                typography = TgTypography
            ) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    TelegramAndroidApp()
                }
            }
        }
    }
}

@Composable
fun TelegramAndroidApp() {
    val chats = remember { mutableStateListOf<ChatThread>().apply { addAll(initialChats()) } }
    var screen by remember { mutableStateOf<TgScreen>(TgScreen.ChatList) }

    AnimatedContent(
        targetState = screen,
        transitionSpec = {
            val forward = initialState is TgScreen.ChatList && targetState !is TgScreen.ChatList ||
                (initialState is TgScreen.ChatDetail && targetState is TgScreen.Profile)
            if (forward) {
                (slideInHorizontally(tween(240)) { -it / 3 } + fadeIn(tween(220)))
                    .togetherWith(slideOutHorizontally(tween(220)) { it / 4 } + fadeOut(tween(180)))
            } else {
                (slideInHorizontally(tween(240)) { it / 4 } + fadeIn(tween(220)))
                    .togetherWith(slideOutHorizontally(tween(220)) { -it / 3 } + fadeOut(tween(180)))
            }
        },
        label = "tg_nav"
    ) { current ->
        when (current) {
            is TgScreen.ChatList -> {
                TgChatListScreen(
                    chats = chats,
                    onOpenChat = { id ->
                        val idx = chats.indexOfFirst { it.id == id }
                        if (idx != -1 && chats[idx].unreadCount > 0) {
                            chats[idx] = chats[idx].copy(unreadCount = 0)
                        }
                        screen = TgScreen.ChatDetail(id)
                    },
                    onOpenSettings = { screen = TgScreen.Settings },
                    onOpenSavedMessages = { screen = TgScreen.ChatDetail("5") }
                )
            }

            is TgScreen.ChatDetail -> {
                val idx = chats.indexOfFirst { it.id == current.chatId }
                if (idx != -1) {
                    val chat = chats[idx]
                    TgChatScreen(
                        chat = chat,
                        onBack = { screen = TgScreen.ChatList },
                        onOpenProfile = { screen = TgScreen.Profile(chat.id) },
                        onSendMessage = { msgText, replyTo ->
                            val now = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
                            val newMsg = ChatMessage(
                                text = msgText,
                                time = now,
                                isMe = true,
                                replyTo = replyTo
                            )
                            chats[idx] = chat.copy(
                                messages = chat.messages + newMsg,
                                lastTime = now
                            )
                        },
                        onReactMessage = { msgId, emoji ->
                            val updated = chat.messages.map { m ->
                                if (m.id == msgId) m.copy(reaction = if (m.reaction == emoji) null else emoji) else m
                            }
                            chats[idx] = chat.copy(messages = updated)
                        }
                    )
                }
            }

            is TgScreen.Profile -> {
                val chat = chats.firstOrNull { it.id == current.chatId }
                if (chat != null) {
                    TgProfileScreen(
                        chat = chat,
                        onBack = { screen = TgScreen.ChatDetail(chat.id) }
                    )
                }
            }

            is TgScreen.Settings -> {
                TgSettingsScreen(onBack = { screen = TgScreen.ChatList })
            }
        }
    }
}
