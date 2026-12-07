package com.mamad.teleglass

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

@Composable
fun TgAvatar(
    initials: String,
    color: Color,
    size: Dp,
    isOnline: Boolean = false
) {
    Box(modifier = Modifier.size(size)) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(color),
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
                    .background(TgColors.Surface)
                    .padding(2.dp)
                    .clip(CircleShape)
                    .background(TgColors.OnlineGreen)
            )
        }
    }
}

@Composable
fun TgChatListScreen(
    chats: List<ChatThread>,
    onOpenChat: (String) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenSavedMessages: () -> Unit
) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var searchMode by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedTab by remember { mutableIntStateOf(0) }

    val folders = listOf("همه", "شخصی", "گروه‌ها", "کانال‌ها", "نخوانده")

    val filteredChats = remember(chats.toList(), searchQuery, selectedTab) {
        chats.filter { chat ->
            val matchText = searchQuery.isBlank() ||
                chat.name.contains(searchQuery, ignoreCase = true) ||
                (chat.messages.lastOrNull()?.text?.contains(searchQuery, ignoreCase = true) == true)
            val matchTab = when (selectedTab) {
                1 -> !chat.isChannel && !chat.isGroup
                2 -> chat.isGroup
                3 -> chat.isChannel
                4 -> chat.unreadCount > 0
                else -> true
            }
            matchText && matchTab
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = TgColors.Surface,
                modifier = Modifier.width(300.dp)
            ) {
                Column(modifier = Modifier.fillMaxHeight()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(TgColors.DrawerHeader)
                            .statusBarsPadding()
                            .padding(horizontal = 18.dp, vertical = 16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            TgAvatar(
                                initials = "م",
                                color = TgColors.Fab,
                                size = 60.dp
                            )
                            IconButton(onClick = {}) {
                                Icon(
                                    imageVector = Icons.Rounded.DarkMode,
                                    contentDescription = null,
                                    tint = Color.White
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "ممد",
                            style = MaterialTheme.typography.titleMedium,
                            color = TgColors.TextPrimary
                        )
                        Text(
                            text = "+۹۸ ۹۱۲ ۰۹۸ ۷۶۵۴",
                            style = MaterialTheme.typography.labelSmall,
                            color = TgColors.TextSecondary
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    DrawerMenuItem(Icons.Outlined.Person, "پروفایل من") {
                        scope.launch { drawerState.close() }
                        onOpenSettings()
                    }
                    HorizontalDivider(color = TgColors.Divider, thickness = 1.dp, modifier = Modifier.padding(vertical = 4.dp))
                    DrawerMenuItem(Icons.Outlined.Group, "گروه جدید") {
                        scope.launch { drawerState.close() }
                    }
                    DrawerMenuItem(Icons.Outlined.Person, "مخاطبین") {
                        scope.launch { drawerState.close() }
                    }
                    DrawerMenuItem(Icons.Outlined.Call, "تماس‌ها") {
                        scope.launch { drawerState.close() }
                    }
                    DrawerMenuItem(Icons.Outlined.BookmarkBorder, "پیام‌های ذخیره شده") {
                        scope.launch { drawerState.close() }
                        onOpenSavedMessages()
                    }
                    DrawerMenuItem(Icons.Outlined.Settings, "تنظیمات") {
                        scope.launch { drawerState.close() }
                        onOpenSettings()
                    }
                    HorizontalDivider(color = TgColors.Divider, thickness = 1.dp, modifier = Modifier.padding(vertical = 4.dp))
                    DrawerMenuItem(Icons.Outlined.PersonAdd, "دعوت از دوستان") {
                        scope.launch { drawerState.close() }
                    }
                    DrawerMenuItem(Icons.AutoMirrored.Rounded.HelpOutline, "ویژگی‌های تلگرام") {
                        scope.launch { drawerState.close() }
                    }
                }
            }
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(TgColors.Surface)
                .navigationBarsPadding()
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(TgColors.Surface)
                        .statusBarsPadding()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .padding(horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (!searchMode) {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(
                                    imageVector = Icons.Rounded.Menu,
                                    contentDescription = null,
                                    tint = TgColors.TextPrimary
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "تلگرام",
                                style = MaterialTheme.typography.headlineSmall,
                                color = TgColors.TextPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { searchMode = true }) {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = null,
                                    tint = TgColors.TextPrimary
                                )
                            }
                        } else {
                            IconButton(onClick = {
                                searchMode = false
                                searchQuery = ""
                            }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = null,
                                    tint = TgColors.TextPrimary
                                )
                            }
                            Box(modifier = Modifier.weight(1f)) {
                                if (searchQuery.isEmpty()) {
                                    Text(
                                        text = "جستجو...",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 16.sp),
                                        color = TgColors.TextSecondary
                                    )
                                }
                                BasicTextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.bodyMedium.copy(
                                        color = TgColors.TextPrimary,
                                        fontSize = 16.sp
                                    ),
                                    cursorBrush = SolidColor(TgColors.Accent),
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            AnimatedVisibility(visible = searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = null,
                                        tint = TgColors.IconGray
                                    )
                                }
                            }
                        }
                    }

                    ScrollableTabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = TgColors.Surface,
                        contentColor = TgColors.Accent,
                        edgePadding = 12.dp,
                        divider = { HorizontalDivider(color = TgColors.Divider, thickness = 1.dp) },
                        indicator = { tabPositions ->
                            TabRowDefaults.SecondaryIndicator(
                                modifier = Modifier
                                    .tabIndicatorOffset(tabPositions[selectedTab])
                                    .clip(RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp)),
                                height = 3.dp,
                                color = TgColors.Accent
                            )
                        }
                    ) {
                        folders.forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                text = {
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 13.sp),
                                        color = if (selectedTab == index) TgColors.Accent else TgColors.TextSecondary
                                    )
                                }
                            )
                        }
                    }
                }

                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(filteredChats, key = { it.id }) { chat ->
                        TgChatRow(chat = chat, onClick = { onOpenChat(chat.id) })
                        HorizontalDivider(
                            color = TgColors.Divider,
                            thickness = 0.8.dp,
                            modifier = Modifier.padding(start = 76.dp)
                        )
                    }
                }
            }

            FloatingActionButton(
                onClick = { onOpenChat(chats.first().id) },
                shape = CircleShape,
                containerColor = TgColors.Fab,
                contentColor = Color.White,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(18.dp)
                    .size(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Edit,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
private fun DrawerMenuItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = TgColors.IconGray,
            modifier = Modifier.size(23.dp)
        )
        Spacer(modifier = Modifier.width(22.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp),
            color = TgColors.TextPrimary
        )
    }
}

@Composable
private fun TgChatRow(
    chat: ChatThread,
    onClick: () -> Unit
) {
    val lastMsg = chat.messages.lastOrNull()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(TgColors.Surface)
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TgAvatar(
            initials = chat.initials,
            color = chat.avatarColor,
            size = 54.dp,
            isOnline = chat.isOnline
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    if (chat.isChannel) {
                        Icon(
                            imageVector = Icons.Rounded.Campaign,
                            contentDescription = null,
                            tint = TgColors.TextPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                    } else if (chat.isGroup) {
                        Icon(
                            imageVector = Icons.Rounded.Group,
                            contentDescription = null,
                            tint = TgColors.TextPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                    }

                    Text(
                        text = chat.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = TgColors.TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    if (chat.isVerified) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = null,
                            tint = TgColors.Accent,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    if (chat.isMuted) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Rounded.VolumeOff,
                            contentDescription = null,
                            tint = TgColors.IconGray,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (lastMsg?.isMe == true) {
                        Icon(
                            imageVector = Icons.Rounded.DoneAll,
                            contentDescription = null,
                            tint = TgColors.Accent,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                    }
                    Text(
                        text = chat.lastTime,
                        style = MaterialTheme.typography.labelSmall,
                        color = TgColors.TextSecondary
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
                    color = TgColors.TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                if (chat.unreadCount > 0) {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(if (chat.isMuted) TgColors.MutedBadge else TgColors.UnreadBadge)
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
                        tint = TgColors.IconGray,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}
