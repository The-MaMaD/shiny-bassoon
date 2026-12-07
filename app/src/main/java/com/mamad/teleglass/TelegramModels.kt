package com.mamad.teleglass

import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import java.util.UUID

object TgColors {
    val Surface = Color(0xFF17212B)
    val Background = Color(0xFF0E1621)
    val DrawerHeader = Color(0xFF1F2D3D)
    val Divider = Color(0xFF0E1621)
    val Accent = Color(0xFF5EB5F7)
    val Fab = Color(0xFF5288C1)
    val UnreadBadge = Color(0xFF5288C1)
    val MutedBadge = Color(0xFF3E546A)
    val BubbleIn = Color(0xFF182533)
    val BubbleOut = Color(0xFF2B5278)
    val TextPrimary = Color(0xFFF5F5F5)
    val TextSecondary = Color(0xFF7F91A4)
    val IconGray = Color(0xFF7F91A4)
    val OnlineGreen = Color(0xFF4DCD5E)
    val Danger = Color(0xFFEC3942)
}

val VazirmatnFamily = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_bold, FontWeight.Bold)
)

val TgTypography = Typography(
    headlineSmall = TextStyle(
        fontFamily = VazirmatnFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp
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
        lineHeight = 20.sp
    ),
    labelSmall = TextStyle(
        fontFamily = VazirmatnFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp
    )
)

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
    val avatarColor: Color,
    val status: String,
    val isOnline: Boolean = false,
    val isVerified: Boolean = false,
    val isPinned: Boolean = false,
    val isMuted: Boolean = false,
    val isChannel: Boolean = false,
    val isGroup: Boolean = false,
    val unreadCount: Int = 0,
    val lastTime: String,
    val messages: List<ChatMessage>
)

sealed interface TgScreen {
    data object ChatList : TgScreen
    data class ChatDetail(val chatId: String) : TgScreen
    data class Profile(val chatId: String) : TgScreen
    data object Settings : TgScreen
}

val EmojiPalette = listOf(
    "😂", "❤️", "🔥", "😍", "😎", "✨", "👍", "🙏",
    "😭", "🥺", "🤝", "💯", "🎉", "🚀", "💀", "👀",
    "🫡", "🫶", "😈", "🤩", "😴", "🤔", "👏", "💙",
    "🌙", "☕", "🎧", "📱", "💻", "⚡", "🎯", "👑"
)

val QuickReactions = listOf("❤️", "👍", "🔥", "😂", "😍", "🫡")

fun initialChats(): List<ChatThread> = listOf(
    ChatThread(
        id = "1",
        name = "مبینا",
        username = "@mobina_m",
        phone = "+۹۸ ۹۱۲ ۳۴۵ ۶۷۸۹",
        bio = "در حال لذت بردن از لحظه‌های خوب ✨",
        initials = "م",
        avatarColor = Color(0xFFE17076),
        status = "آنلاین",
        isOnline = true,
        isPinned = true,
        unreadCount = 2,
        lastTime = "۱۸:۴۲",
        messages = listOf(
            ChatMessage(text = "سلام ممد، چطوری؟", time = "۱۸:۳۵", isMe = false),
            ChatMessage(text = "سلام، عالیم تو چطوری؟ دارم دقیقاً عین تلگرام اندروید رو می‌سازم", time = "۱۸:۳۷", isMe = true),
            ChatMessage(text = "ایول! این یکی خیلی خفن‌تر می‌شه 😍", time = "۱۸:۴۲", isMe = false, reaction = "❤️")
        )
    ),
    ChatThread(
        id = "2",
        name = "تیم طراحی ریلفای",
        username = "@reelfy_dev",
        phone = "کانال عمومی",
        bio = "اخبار و آپدیت‌های رسمی پلتفرم ریلفای",
        initials = "ر",
        avatarColor = Color(0xFF65AADD),
        status = "۱۲٬۴۰۰ عضو",
        isVerified = true,
        isPinned = true,
        isChannel = true,
        unreadCount = 5,
        lastTime = "۱۷:۱۵",
        messages = listOf(
            ChatMessage(text = "نسخه جدید رابط کاربری با فونت وزیرمتن منتشر شد.", time = "۱۷:۱۰", isMe = false, reaction = "🔥"),
            ChatMessage(text = "سرعت لود ویدیوها روی کلودفلر ۴۰ درصد بهتر شد ⚡", time = "۱۷:۱۵", isMe = false)
        )
    ),
    ChatThread(
        id = "3",
        name = "امیرحسین",
        username = "@amir_dev",
        phone = "+۹۸ ۹۳۵ ۸۸۸ ۱۲۳۴",
        bio = "Android & Kotlin Developer",
        initials = "ا",
        avatarColor = Color(0xFF7BC862),
        status = "آنلاین",
        isOnline = true,
        unreadCount = 0,
        lastTime = "۱۵:۲۰",
        messages = listOf(
            ChatMessage(text = "بیلد گیت‌هاب اکشنز اوکی شد؟", time = "۱۵:۱۸", isMe = false),
            ChatMessage(text = "آره داش، ردیفه 🔥", time = "۱۵:۲۰", isMe = true, reaction = "👍")
        )
    ),
    ChatThread(
        id = "4",
        name = "گروه دانشگاه",
        username = "@uni_ems",
        phone = "گروه عمومی",
        bio = "هماهنگی کلاس‌ها و جزوه‌های فوریت پزشکی",
        initials = "د",
        avatarColor = Color(0xFFEE7AAE),
        status = "۳۸ عضو، ۶ آنلاین",
        isGroup = true,
        isMuted = true,
        unreadCount = 14,
        lastTime = "۱۴:۰۵",
        messages = listOf(
            ChatMessage(text = "جزوه آناتومی فردا رو کسی داره بفرسته؟", time = "۱۴:۰۵", isMe = false)
        )
    ),
    ChatThread(
        id = "5",
        name = "پیام‌های ذخیره شده",
        username = "@saved_messages",
        phone = "فضای ابری شخصی",
        bio = "یادداشت‌ها، لینک‌ها و فایل‌های مهم",
        initials = "ذ",
        avatarColor = Color(0xFF5288C1),
        status = "همیشه در دسترس",
        unreadCount = 0,
        lastTime = "دیروز",
        messages = listOf(
            ChatMessage(text = "کد رنگ‌های تم شب تلگرام اندروید", time = "دیروز", isMe = true)
        )
    )
)
