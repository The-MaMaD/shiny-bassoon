package com.mamad.teleglass

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AttachFile
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Contacts
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.InsertDriveFile
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Photo
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Reply
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SentimentSatisfiedAlt
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val time: String,
    val isMe: Boolean,
    val replyTo: String? = null,
    val reaction: String? = null
)

data class ChatThread(
    val id: String,
    val name: String,
    val username: String,
    val phone: String,
    val bio: String,
    val initials: String,
    val avatarColors: List<Color>,
    val status: String,
    val isOnline: Boolean,
    val isVerified: Boolean = false,
    val isPinned: Boolean = false,
    val isChannel: Boolean = false,
    val unreadCount: Int = 0,
    val lastTime: String,
    val messages: List<ChatMessage>
)

private sealed interface ScreenState {
    data object ChatList : ScreenState
    data class ChatDetail(val chatId: String) : ScreenState
    data class Profile(val chatId: String) : ScreenState
}

private val VazirmatnFamily = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_bold, FontWeight.Bold)
)

private val GlassBorderBrush = Brush.linearGradient(
    colors = listOf(
        Color.White.copy(alpha = 0.24f),
        Color.White.copy(alpha = 0.06f),
        Color.White.copy(alpha = 0.14f)
    )
)

private val TelegramBlue = Color(0xFF38A1FF)
private val TelegramBlueDeep = Color(0xFF1D6CE0)
private val GlassSurfaceColor = Color(0xFF151A26).copy(alpha = 0.78f)
private val GlassSurfaceBright = Color(0xFF1E2638).copy(alpha = 0.82f)

private val AppTypography = Typography(
    headlineMedium = TextStyle(
        fontFamily = VazirmatnFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp
    ),
    titleMedium = TextStyle(
        fontFamily = VazirmatnFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = VazirmatnFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.sp
    ),
    labelSmall = TextStyle(
        fontFamily = VazirmatnFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp
    )
)

private val EmojiList = listOf(
    "😂", "❤️", "🔥", "😍", "😎", "✨", "👍", "🙏",
    "😭", "🥺", "🤝", "💯", "🎉", "🚀", "💀", "👀",
    "🫡", "🫶", "😈", "🤩", "😴", "🤔", "👏", "💙",
    "🌙", "☕", "🎧", "📱", "💻", "⚡", "🎯", "👑"
)

private val QuickReactions = listOf("❤️", "🔥", "😂", "👍", "😍", "🫡")

private fun sampleChats(): List<ChatThread> = listOf(
    ChatThread(
        id = "1",
        name = "مبینا",
        username = "@mobina_m",
        phone = "+۹۸ ۹۱۲ ۳۴۵ ۶۷۸۹",
        bio = "در حال لذت بردن از لحظه‌های خوب ✨",
        initials = "م",
        avatarColors = listOf(Color(0xFFFF6B9D), Color(0xFFC04888)),
        status = "آنلاین",
        isOnline = true,
        isPinned = true,
        unreadCount = 2,
        lastTime = "۱۸:۴۲",
        messages = listOf(
            ChatMessage(text = "سلام ممد، چطوری؟", time = "۱۸:۳۵", isMe = false),
            ChatMessage(text = "سلام، عالیم تو چطوری؟ داشتم یه UI خفن شبیه تلگرام iOS می‌ساختم", time = "۱۸:۳۷", isMe = true),
            ChatMessage(text = "ایول! حتماً اسکرین‌شاتش رو برام بفرست ببینم چطور شده 😍", time = "۱۸:۴۰", isMe = false, reaction = "❤️"),
            ChatMessage(text = "لیکویید گلسش خیلی نرم درومده!", time = "۱۸:۴۲", isMe = false)
        )
    ),
    ChatThread(
        id = "2",
        name = "تیم طراحی ریلفای",
        username = "@reelfy_dev",
        phone = "کانال عمومی",
        bio = "اخبار و آپدیت‌های رسمی پلتفرم ریلفای 🚀",
        initials = "ر",
        avatarColors = listOf(Color(0xFF10B981), Color(0xFF059669)),
        status = "۱۲٬۴۰۰ عضو",
        isOnline = false,
        isVerified = true,
        isPinned = true,
        isChannel = true,
        unreadCount = 5,
        lastTime = "۱۷:۱۵",
        messages = listOf(
            ChatMessage(text = "نسخه جدید رابط کاربری با فونت وزیرمتن و حالت شیشه‌ای منتشر شد.", time = "۱۷:۱۰", isMe = false, reaction = "🔥"),
            ChatMessage(text = "سرعت لود ویدیوها روی کلودفلر ۴۰ درصد بهتر شده ⚡", time = "۱۷:۱۵", isMe = false)
        )
    ),
    ChatThread(
        id = "3",
        name = "امیرحسین",
        username = "@amir_dev",
        phone = "+۹۸ ۹۳۵ ۸۸۸ ۱۲۳۴",
        bio = "Kotlin & Backend Developer",
        initials = "ا",
        avatarColors = listOf(Color(0xFF38A1FF), Color(0xFF2563EB)),
        status = "آنلاین",
        isOnline = true,
        unreadCount = 0,
        lastTime = "۱۵:۲۰",
        messages = listOf(
            ChatMessage(text = "گیت‌هاب اکشنز برات APK رو ساخت؟", time = "۱۵:۱۸", isMe = false),
            ChatMessage(text = "آره داش، کمتر از ۳ دقیقه خروجی داد 🔥", time = "۱۵:۲۰", isMe = true, reaction = "👍")
        )
    ),
    ChatThread(
        id = "4",
        name = "پیام‌های ذخیره شده",
        username = "@saved_messages",
        phone = "فضای ابری شخصی",
        bio = "یادداشت‌ها، لینک‌ها و فایل‌های مهم تو",
        initials = "ذ",
        avatarColors = listOf(Color(0xFF6366F1), Color(0xFF4F46E5)),
        status = "همیشه در دسترس",
        isOnline = false,
        unreadCount = 0,
        lastTime = "دیروز",
        messages = listOf(
            ChatMessage(text = "لینک فونت وزیرمتن و پالت رنگی دارک مود", time = "دیروز", isMe = true)
        )
    ),
    ChatThread(
        id = "5",
        name = "گروه دانشگاه",
        username = "@uni_ems",
        phone = "گروه دانشجویی",
        bio = "هماهنگی کلاس‌ها و جزوه‌های فوریت پزشکی",
        initials = "د",
        avatarColors = listOf(Color(0xFFF59E0B), Color(0xFFD97706)),
        status = "۳۸ عضو، ۶ آنلاین",
        isOnline = true,
        unreadCount = 1,
        lastTime = "دیروز",
        messages = listOf(
            ChatMessage(text = "جزوه آناتومی فردا رو کسی داره بفرسته؟", time = "دیروز", isMe = false)
        )
    )
)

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
                    primary = TelegramBlue,
                    background = Color(0xFF07090E),
                    surface = Color(0xFF121621)
                ),
                typography = AppTypography
            ) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    TelegramGlassApp()
                }
            }
        }
    }
}

@Composable
fun TelegramGlassApp() {
    val chats = remember { mutableStateListOf<ChatThread>().apply { addAll(sampleChats()) } }
    var screen by remember { mutableStateOf<ScreenState>(ScreenState.ChatList) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF07090E))
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF172554).copy(alpha = 0.42f), Color.Transparent),
                    center = Offset(150f, 120f),
                    radius = 950f
                )
            )
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF311B4E).copy(alpha = 0.28f), Color.Transparent),
                    center = Offset(950f, 1750f),
                    radius = 900f
                )
            )
    ) {
        AnimatedContent(
            targetState = screen,
            transitionSpec = {
                val forward = (initialState is ScreenState.ChatList && targetState is ScreenState.ChatDetail) ||
                    (initialState is ScreenState.ChatDetail && targetState is ScreenState.Profile)
                if (forward) {
                    (slideInHorizontally(tween(300)) { -it / 3 } + fadeIn(tween(300)))
                        .togetherWith(slideOutHorizontally(tween(260)) { it / 4 } + fadeOut(tween(200)))
                } else {
                    (slideInHorizontally(tween(300)) { it / 4 } + fadeIn(tween(300)))
                        .togetherWith(slideOutHorizontally(tween(260)) { -it / 3 } + fadeOut(tween(200)))
                }
            },
            label = "nav_transition"
        ) { current ->
            when (current) {
                is ScreenState.ChatList -> {
                    ChatListScreen(
                        chats = chats,
                        onOpenChat = { chatId ->
                            val idx = chats.indexOfFirst { it.id == chatId }
                            if (idx != -1 && chats[idx].unreadCount > 0) {
                                chats[idx] = chats[idx].copy(unreadCount = 0)
                            }
                            screen = ScreenState.ChatDetail(chatId)
                        }
                    )
                }

                is ScreenState.ChatDetail -> {
                    val chatIndex = chats.indexOfFirst { it.id == current.chatId }
                    if (chatIndex != -1) {
                        val chat = chats[chatIndex]
                        ChatDetailScreen(
                            chat = chat,
                            onBack = { screen = ScreenState.ChatList },
                            onOpenProfile = { screen = ScreenState.Profile(chat.id) },
                            onSendMessage = { text, replyTo ->
                                val now = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
                                val newMsg = ChatMessage(
                                    text = text,
                                    time = now,
                                    isMe = true,
                                    replyTo = replyTo
                                )
                                chats[chatIndex] = chat.copy(
                                    messages = chat.messages + newMsg,
                                    lastTime = now
                                )
                            },
                            onReactMessage = { msgId, emoji ->
                                val updatedMsgs = chat.messages.map { m ->
                                    if (m.id == msgId) m.copy(reaction = if (m.reaction == emoji) null else emoji) else m
                                }
                                chats[chatIndex] = chat.copy(messages = updatedMsgs)
                            }
                        )
                    }
                }

                is ScreenState.Profile -> {
                    val chat = chats.firstOrNull { it.id == current.chatId }
                    if (chat != null) {
                        ProfileScreen(
                            chat = chat,
                            onBack = { screen = ScreenState.ChatDetail(chat.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GlassCapsule(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    backgroundColor: Color = GlassSurfaceColor,
    content: @Composable () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(cornerRadius),
        color = backgroundColor,
        border = BorderStroke(1.dp, GlassBorderBrush),
        modifier = modifier
    ) {
        content()
    }
}

@Composable
fun AvatarCircle(
    initials: String,
    colors: List<Color>,
    size: Dp,
    isOnline: Boolean = false
) {
    Box(modifier = Modifier.size(size)) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(Brush.linearGradient(colors)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials,
                style = MaterialTheme.typography.titleMedium.copy(fontSize = (size.value * 0.38f).sp),
                color = Color.White
            )
        }
        if (isOnline) {
            Box(
                modifier = Modifier
                    .size(14.dp)
                    .align(Alignment.BottomStart)
                    .clip(CircleShape)
                    .background(Color(0xFF07090E))
                    .padding(2.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF22C55E))
            )
        }
    }
}

@Composable
fun ChatListScreen(
    chats: List<ChatThread>,
    onOpenChat: (String) -> Unit
) {
    var searchOpen by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableIntStateOf(0) }
    var selectedBottomTab by remember { mutableIntStateOf(2) }

    val filters = listOf("همه", "شخصی", "کانال‌ها", "نخوانده")

    val filtered = remember(chats.toList(), searchQuery, selectedFilter) {
        chats.filter { chat ->
            val matchesQuery = searchQuery.isBlank() ||
                chat.name.contains(searchQuery, ignoreCase = true) ||
                (chat.messages.lastOrNull()?.text?.contains(searchQuery, ignoreCase = true) == true)
            val matchesFilter = when (selectedFilter) {
                1 -> !chat.isChannel
                2 -> chat.isChannel
                3 -> chat.unreadCount > 0
                else -> true
            }
            matchesQuery && matchesFilter
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "گفتگوها",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color(0xFFF8FAFC)
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    GlassCapsule(
                        cornerRadius = 50.dp,
                        modifier = Modifier
                            .size(42.dp)
                            .clickable {
                                searchOpen = !searchOpen
                                if (!searchOpen) searchQuery = ""
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (searchOpen) Icons.Rounded.Close else Icons.Rounded.Search,
                                contentDescription = null,
                                tint = Color(0xFFE2E8F0),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    GlassCapsule(
                        cornerRadius = 50.dp,
                        modifier = Modifier
                            .size(42.dp)
                            .clickable { onOpenChat(chats.first().id) }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = null,
                                tint = TelegramBlue,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(
                visible = searchOpen,
                enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
                exit = shrinkVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeOut()
            ) {
                GlassCapsule(
                    cornerRadius = 18.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 12.dp)
                ) {
                    Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                        if (searchQuery.isEmpty()) {
                            Text(
                                text = "جستجو در گفتگوها و پیام‌ها...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF64748B)
                            )
                        }
                        BasicTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(color = Color.White),
                            cursorBrush = SolidColor(TelegramBlue),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                items(chats, key = { "story_${it.id}" }) { item ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable { onOpenChat(item.id) }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(CircleShape)
                                .border(
                                    width = 2.dp,
                                    brush = Brush.linearGradient(
                                        listOf(TelegramBlue, Color(0xFFA855F7), Color(0xFFEC4899))
                                    ),
                                    shape = CircleShape
                                )
                                .padding(4.dp)
                        ) {
                            AvatarCircle(
                                initials = item.initials,
                                colors = item.avatarColors,
                                size = 54.dp
                            )
                        }
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(
                            text = item.name.substringBefore(" "),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFCBD5E1),
                            maxLines = 1
                        )
                    }
                }
            }

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 10.dp)
            ) {
                items(filters.indices.toList()) { idx ->
                    val active = selectedFilter == idx
                    Surface(
                        onClick = { selectedFilter = idx },
                        shape = RoundedCornerShape(50.dp),
                        color = if (active) TelegramBlue.copy(alpha = 0.22f) else GlassSurfaceColor,
                        border = BorderStroke(
                            1.dp,
                            if (active) TelegramBlue.copy(alpha = 0.6f) else Color.White.copy(alpha = 0.08f)
                        )
                    ) {
                        Text(
                            text = filters[idx],
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 12.sp),
                            color = if (active) TelegramBlue else Color(0xFF94A3B8),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                        )
                    }
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(start = 12.dp, end = 12.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filtered, key = { it.id }) { chat ->
                    ChatRowItem(chat = chat, onClick = { onOpenChat(chat.id) })
                }
            }
        }

        GlassCapsule(
            cornerRadius = 32.dp,
            backgroundColor = Color(0xFF121724).copy(alpha = 0.86f),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 24.dp, vertical = 14.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomNavItem(Icons.Rounded.Contacts, "مخاطبین", selectedBottomTab == 0) { selectedBottomTab = 0 }
                BottomNavItem(Icons.Rounded.Call, "تماس‌ها", selectedBottomTab == 1) { selectedBottomTab = 1 }
                BottomNavItem(Icons.Rounded.ChatBubble, "گفتگوها", selectedBottomTab == 2) { selectedBottomTab = 2 }
                BottomNavItem(Icons.Rounded.Settings, "تنظیمات", selectedBottomTab == 3) { selectedBottomTab = 3 }
            }
        }
    }
}

@Composable
private fun BottomNavItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (selected) TelegramBlue.copy(alpha = 0.16f) else Color.Transparent)
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected) TelegramBlue else Color(0xFF64748B),
            modifier = Modifier.size(21.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
            color = if (selected) TelegramBlue else Color(0xFF64748B)
        )
    }
}

@Composable
private fun ChatRowItem(
    chat: ChatThread,
    onClick: () -> Unit
) {
    val lastMsg = chat.messages.lastOrNull()
    GlassCapsule(
        cornerRadius = 22.dp,
        backgroundColor = Color(0xFF121622).copy(alpha = 0.65f),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AvatarCircle(
                initials = chat.initials,
                colors = chat.avatarColors,
                size = 52.dp,
                isOnline = chat.isOnline
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = chat.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFFF8FAFC),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (chat.isVerified) {
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = null,
                                tint = TelegramBlue,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (lastMsg?.isMe == true) {
                            Icon(
                                imageVector = Icons.Rounded.DoneAll,
                                contentDescription = null,
                                tint = TelegramBlue,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                        Text(
                            text = chat.lastTime,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF64748B)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = lastMsg?.text ?: "",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF94A3B8),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    if (chat.unreadCount > 0) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(TelegramBlue)
                                .padding(horizontal = 7.dp, vertical = 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = chat.unreadCount.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    } else if (chat.isPinned) {
                        Icon(
                            imageVector = Icons.Rounded.PushPin,
                            contentDescription = null,
                            tint = Color(0xFF64748B),
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ChatDetailScreen(
    chat: ChatThread,
    onBack: () -> Unit,
    onOpenProfile: () -> Unit,
    onSendMessage: (String, String?) -> Unit,
    onReactMessage: (String, String) -> Unit
) {
    var inputText by remember { mutableStateOf("") }
    var showEmojiPicker by remember { mutableStateOf(false) }
    var showAttachMenu by remember { mutableStateOf(false) }
    var replyingTo by remember { mutableStateOf<ChatMessage?>(null) }
    var activeReactionMsgId by remember { mutableStateOf<String?>(null) }
    val listState = rememberLazyListState()

    LaunchedEffect(chat.messages.size) {
        if (chat.messages.isNotEmpty()) {
            listState.animateScrollToItem(chat.messages.size - 1)
        }
    }

    BackHandler {
        when {
            showEmojiPicker -> showEmojiPicker = false
            showAttachMenu -> showAttachMenu = false
            activeReactionMsgId != null -> activeReactionMsgId = null
            else -> onBack()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        GlassCapsule(
            cornerRadius = 28.dp,
            backgroundColor = GlassSurfaceBright,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = null,
                        tint = Color(0xFFE2E8F0)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onOpenProfile() }
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    AvatarCircle(
                        initials = chat.initials,
                        colors = chat.avatarColors,
                        size = 40.dp,
                        isOnline = chat.isOnline
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = chat.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                maxLines = 1
                            )
                            if (chat.isVerified) {
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.Rounded.Verified,
                                    contentDescription = null,
                                    tint = TelegramBlue,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        }
                        Text(
                            text = chat.status,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (chat.isOnline) TelegramBlue else Color(0xFF94A3B8)
                        )
                    }
                }

                IconButton(onClick = onOpenProfile) {
                    Icon(
                        imageVector = Icons.Rounded.Call,
                        contentDescription = null,
                        tint = Color(0xFFE2E8F0),
                        modifier = Modifier.size(21.dp)
                    )
                }
            }
        }

        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            items(chat.messages, key = { it.id }) { msg ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = if (msg.isMe) Alignment.Start else Alignment.End
                ) {
                    AnimatedVisibility(
                        visible = activeReactionMsgId == msg.id,
                        enter = scaleIn(spring(dampingRatio = Spring.DampingRatioMediumBouncy)) + fadeIn(),
                        exit = scaleOut() + fadeOut()
                    ) {
                        GlassCapsule(
                            cornerRadius = 50.dp,
                            backgroundColor = Color(0xFF1C2333).copy(alpha = 0.95f),
                            modifier = Modifier.padding(bottom = 6.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                QuickReactions.forEach { emoji ->
                                    Text(
                                        text = emoji,
                                        fontSize = 18.sp,
                                        modifier = Modifier.clickable {
                                            onReactMessage(msg.id, emoji)
                                            activeReactionMsgId = null
                                        }
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Rounded.Reply,
                                    contentDescription = null,
                                    tint = TelegramBlue,
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clickable {
                                            replyingTo = msg
                                            activeReactionMsgId = null
                                        }
                                )
                            }
                        }
                    }

                    val bubbleShape = RoundedCornerShape(
                        topStart = 20.dp,
                        topEnd = 20.dp,
                        bottomStart = if (msg.isMe) 6.dp else 20.dp,
                        bottomEnd = if (msg.isMe) 20.dp else 6.dp
                    )

                    Box(
                        modifier = Modifier
                            .widthIn(max = 290.dp)
                            .clip(bubbleShape)
                            .background(
                                if (msg.isMe) {
                                    Brush.linearGradient(
                                        listOf(
                                            TelegramBlueDeep.copy(alpha = 0.92f),
                                            Color(0xFF2563EB).copy(alpha = 0.85f)
                                        )
                                    )
                                } else {
                                    Brush.linearGradient(
                                        listOf(
                                            Color(0xFF192030).copy(alpha = 0.88f),
                                            Color(0xFF141926).copy(alpha = 0.82f)
                                        )
                                    )
                                }
                            )
                            .border(1.dp, GlassBorderBrush, bubbleShape)
                            .combinedClickable(
                                onClick = {
                                    activeReactionMsgId = if (activeReactionMsgId == msg.id) null else msg.id
                                },
                                onLongClick = {
                                    replyingTo = msg
                                }
                            )
                            .padding(horizontal = 13.dp, vertical = 9.dp)
                    ) {
                        Column {
                            if (msg.replyTo != null) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 6.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Color.Black.copy(alpha = 0.22f))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = msg.replyTo,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFE2E8F0),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }

                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFFF8FAFC)
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = msg.time,
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = Color.White.copy(alpha = 0.65f)
                                )
                                if (msg.isMe) {
                                    Icon(
                                        imageVector = Icons.Rounded.DoneAll,
                                        contentDescription = null,
                                        tint = Color.White.copy(alpha = 0.85f),
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                if (msg.reaction != null) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .background(Color.Black.copy(alpha = 0.28f))
                                            .padding(horizontal = 6.dp, vertical = 1.dp)
                                    ) {
                                        Text(text = msg.reaction, fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = replyingTo != null,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            replyingTo?.let { target ->
                GlassCapsule(
                    cornerRadius = 18.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Reply,
                            contentDescription = null,
                            tint = TelegramBlue,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = target.text,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFCBD5E1),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = null,
                            tint = Color(0xFF94A3B8),
                            modifier = Modifier
                                .size(18.dp)
                                .clickable { replyingTo = null }
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = showAttachMenu,
            enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            GlassCapsule(
                cornerRadius = 24.dp,
                backgroundColor = GlassSurfaceBright,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp, horizontal = 10.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    AttachItem(Icons.Rounded.Photo, "گالری", Color(0xFF38A1FF)) { showAttachMenu = false }
                    AttachItem(Icons.Rounded.InsertDriveFile, "فایل", Color(0xFFA855F7)) { showAttachMenu = false }
                    AttachItem(Icons.Rounded.LocationOn, "موقعیت", Color(0xFF22C55E)) { showAttachMenu = false }
                    AttachItem(Icons.Rounded.Person, "مخاطب", Color(0xFFF59E0B)) { showAttachMenu = false }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            GlassCapsule(
                cornerRadius = 26.dp,
                backgroundColor = GlassSurfaceBright,
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = {
                        showEmojiPicker = !showEmojiPicker
                        showAttachMenu = false
                    }) {
                        Icon(
                            imageVector = if (showEmojiPicker) Icons.Rounded.Keyboard else Icons.Rounded.SentimentSatisfiedAlt,
                            contentDescription = null,
                            tint = if (showEmojiPicker) TelegramBlue else Color(0xFF94A3B8)
                        )
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        if (inputText.isEmpty()) {
                            Text(
                                text = "پیام...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF64748B)
                            )
                        }
                        BasicTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            textStyle = MaterialTheme.typography.bodyMedium.copy(color = Color.White),
                            cursorBrush = SolidColor(TelegramBlue),
                            maxLines = 4,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    IconButton(onClick = {
                        showAttachMenu = !showAttachMenu
                        showEmojiPicker = false
                    }) {
                        Icon(
                            imageVector = Icons.Rounded.AttachFile,
                            contentDescription = null,
                            tint = if (showAttachMenu) TelegramBlue else Color(0xFF94A3B8)
                        )
                    }
                }
            }

            Surface(
                onClick = {
                    if (inputText.isNotBlank()) {
                        onSendMessage(inputText.trim(), replyingTo?.text)
                        inputText = ""
                        replyingTo = null
                    }
                },
                shape = CircleShape,
                color = if (inputText.isNotBlank()) TelegramBlue else GlassSurfaceBright,
                border = BorderStroke(1.dp, GlassBorderBrush),
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    AnimatedContent(
                        targetState = inputText.isNotBlank(),
                        transitionSpec = { (scaleIn() + fadeIn()).togetherWith(scaleOut() + fadeOut()) },
                        label = "send_icon"
                    ) { hasText ->
                        Icon(
                            imageVector = if (hasText) Icons.AutoMirrored.Rounded.Send else Icons.Rounded.Mic,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(21.dp)
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = showEmojiPicker,
            enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            GlassCapsule(
                cornerRadius = 24.dp,
                backgroundColor = Color(0xFF111623).copy(alpha = 0.94f),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .padding(horizontal = 12.dp)
                    .padding(bottom = 10.dp)
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(8),
                    contentPadding = PaddingValues(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(EmojiList) { emoji ->
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { inputText += emoji }
                                .padding(4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = emoji, fontSize = 24.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AttachItem(
    icon: ImageVector,
    label: String,
    tint: Color,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(tint.copy(alpha = 0.18f))
                .border(1.dp, tint.copy(alpha = 0.4f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(22.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xFFCBD5E1)
        )
    }
}

@Composable
fun ProfileScreen(
    chat: ChatThread,
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("رسانه‌ها", "فایل‌ها", "لینک‌ها", "ویس‌ها")

    BackHandler { onBack() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            GlassCapsule(
                cornerRadius = 50.dp,
                modifier = Modifier
                    .size(42.dp)
                    .clickable { onBack() }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            GlassCapsule(
                cornerRadius = 50.dp,
                modifier = Modifier.size(42.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.MoreVert,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AvatarCircle(
                initials = chat.initials,
                colors = chat.avatarColors,
                size = 96.dp,
                isOnline = chat.isOnline
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = chat.name,
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
                if (chat.isVerified) {
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.Rounded.Verified,
                        contentDescription = null,
                        tint = TelegramBlue,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Text(
                text = chat.status,
                style = MaterialTheme.typography.bodyMedium,
                color = if (chat.isOnline) TelegramBlue else Color(0xFF94A3B8)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ProfileActionPill(Icons.Rounded.Call, "تماس", Modifier.weight(1f))
            ProfileActionPill(Icons.Rounded.Videocam, "ویدیو", Modifier.weight(1f))
            ProfileActionPill(Icons.Rounded.Notifications, "بی‌صدا", Modifier.weight(1f))
            ProfileActionPill(Icons.Rounded.Search, "جستجو", Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(18.dp))

        GlassCapsule(
            cornerRadius = 22.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "شماره تماس", style = MaterialTheme.typography.labelSmall, color = Color(0xFF64748B))
                Text(text = chat.phone, style = MaterialTheme.typography.bodyMedium, color = Color.White)
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "نام کاربری", style = MaterialTheme.typography.labelSmall, color = Color(0xFF64748B))
                Text(text = chat.username, style = MaterialTheme.typography.bodyMedium, color = TelegramBlue)
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "بیوگرافی", style = MaterialTheme.typography.labelSmall, color = Color(0xFF64748B))
                Text(text = chat.bio, style = MaterialTheme.typography.bodyMedium, color = Color(0xFFE2E8F0))
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tabs.forEachIndexed { idx, title ->
                val active = selectedTab == idx
                Surface(
                    onClick = { selectedTab = idx },
                    shape = RoundedCornerShape(50.dp),
                    color = if (active) TelegramBlue.copy(alpha = 0.22f) else GlassSurfaceColor,
                    border = BorderStroke(
                        1.dp,
                        if (active) TelegramBlue.copy(alpha = 0.55f) else Color.White.copy(alpha = 0.08f)
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier.padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (active) TelegramBlue else Color(0xFF94A3B8)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileActionPill(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier
) {
    GlassCapsule(
        cornerRadius = 18.dp,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = TelegramBlue,
                modifier = Modifier.size(21.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFE2E8F0)
            )
        }
    }
}
