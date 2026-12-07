package com.mamad.teleglass

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.material.icons.rounded.AttachFile
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.InsertDriveFile
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Photo
import androidx.compose.material.icons.rounded.Reply
import androidx.compose.material.icons.rounded.SentimentSatisfiedAlt
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TgChatScreen(
    chat: ChatThread,
    onBack: () -> Unit,
    onOpenProfile: () -> Unit,
    onSendMessage: (String, String?) -> Unit,
    onReactMessage: (String, String) -> Unit
) {
    var text by remember { mutableStateOf("") }
    var showEmoji by remember { mutableStateOf(false) }
    var showAttach by remember { mutableStateOf(false) }
    var replyingTo by remember { mutableStateOf<ChatMessage?>(null) }
    var reactionTargetId by remember { mutableStateOf<String?>(null) }
    val listState = rememberLazyListState()

    LaunchedEffect(chat.messages.size) {
        if (chat.messages.isNotEmpty()) {
            listState.animateScrollToItem(chat.messages.size - 1)
        }
    }

    BackHandler {
        when {
            showEmoji -> showEmoji = false
            showAttach -> showAttach = false
            reactionTargetId != null -> reactionTargetId = null
            else -> onBack()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TgColors.Background)
            .navigationBarsPadding()
            .imePadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(TgColors.Surface)
                .statusBarsPadding()
                .height(56.dp)
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = null,
                    tint = TgColors.TextPrimary
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .weight(1f)
                    .clickable { onOpenProfile() }
                    .padding(vertical = 4.dp)
            ) {
                TgAvatar(
                    initials = chat.initials,
                    color = chat.avatarColor,
                    size = 40.dp,
                    isOnline = chat.isOnline
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = chat.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = TgColors.TextPrimary,
                            maxLines = 1
                        )
                        if (chat.isVerified) {
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = null,
                                tint = TgColors.Accent,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                    }
                    Text(
                        text = chat.status,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (chat.isOnline) TgColors.Accent else TgColors.TextSecondary
                    )
                }
            }

            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Rounded.Call,
                    contentDescription = null,
                    tint = TgColors.TextPrimary
                )
            }
            IconButton(onClick = onOpenProfile) {
                Icon(
                    imageVector = Icons.Rounded.MoreVert,
                    contentDescription = null,
                    tint = TgColors.TextPrimary
                )
            }
        }

        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            items(chat.messages, key = { it.id }) { msg ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = if (msg.isMe) Alignment.Start else Alignment.End
                ) {
                    AnimatedVisibility(visible = reactionTargetId == msg.id) {
                        Row(
                            modifier = Modifier
                                .padding(bottom = 4.dp)
                                .clip(RoundedCornerShape(50.dp))
                                .background(TgColors.Surface)
                                .padding(horizontal = 10.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            QuickReactions.forEach { emoji ->
                                Text(
                                    text = emoji,
                                    fontSize = 18.sp,
                                    modifier = Modifier.clickable {
                                        onReactMessage(msg.id, emoji)
                                        reactionTargetId = null
                                    }
                                )
                            }
                            Icon(
                                imageVector = Icons.Rounded.Reply,
                                contentDescription = null,
                                tint = TgColors.Accent,
                                modifier = Modifier
                                    .size(20.dp)
                                    .clickable {
                                        replyingTo = msg
                                        reactionTargetId = null
                                    }
                            )
                        }
                    }

                    val shape = RoundedCornerShape(
                        topStart = 14.dp,
                        topEnd = 14.dp,
                        bottomStart = if (msg.isMe) 4.dp else 14.dp,
                        bottomEnd = if (msg.isMe) 14.dp else 4.dp
                    )

                    Box(
                        modifier = Modifier
                            .widthIn(max = 290.dp)
                            .clip(shape)
                            .background(if (msg.isMe) TgColors.BubbleOut else TgColors.BubbleIn)
                            .combinedClickable(
                                onClick = {
                                    reactionTargetId = if (reactionTargetId == msg.id) null else msg.id
                                },
                                onLongClick = { replyingTo = msg }
                            )
                            .padding(horizontal = 11.dp, vertical = 7.dp)
                    ) {
                        Column {
                            if (msg.replyTo != null) {
                                Row(
                                    modifier = Modifier
                                        .padding(bottom = 5.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(Color.Black.copy(alpha = 0.2f))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .width(2.dp)
                                            .height(16.dp)
                                            .background(TgColors.Accent)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = msg.replyTo,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TgColors.TextPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }

                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TgColors.TextPrimary
                            )

                            Spacer(modifier = Modifier.height(3.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = msg.time,
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = Color.White.copy(alpha = 0.55f)
                                )
                                if (msg.isMe) {
                                    Icon(
                                        imageVector = Icons.Rounded.DoneAll,
                                        contentDescription = null,
                                        tint = TgColors.Accent,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                if (msg.reaction != null) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .background(Color.Black.copy(alpha = 0.25f))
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

        AnimatedVisibility(visible = replyingTo != null) {
            replyingTo?.let { target ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(TgColors.Surface)
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Reply,
                        contentDescription = null,
                        tint = TgColors.Accent,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = target.text,
                        style = MaterialTheme.typography.labelSmall,
                        color = TgColors.TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = null,
                        tint = TgColors.IconGray,
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { replyingTo = null }
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = showAttach,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(TgColors.Surface)
                    .padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                TgAttachOption(Icons.Rounded.Photo, "گالری", Color(0xFF4EA4F5)) { showAttach = false }
                TgAttachOption(Icons.Rounded.InsertDriveFile, "فایل", Color(0xFF8B72E8)) { showAttach = false }
                TgAttachOption(Icons.Rounded.LocationOn, "موقعیت", Color(0xFF4DCD5E)) { showAttach = false }
                TgAttachOption(Icons.Rounded.Person, "مخاطب", Color(0xFFF2994A)) { showAttach = false }
            }
        }

        HorizontalDivider(color = TgColors.Divider, thickness = 0.8.dp)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(TgColors.Surface)
                .padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {
                showEmoji = !showEmoji
                showAttach = false
            }) {
                Icon(
                    imageVector = if (showEmoji) Icons.Rounded.Keyboard else Icons.Rounded.SentimentSatisfiedAlt,
                    contentDescription = null,
                    tint = if (showEmoji) TgColors.Accent else TgColors.IconGray
                )
            }

            Box(modifier = Modifier.weight(1f)) {
                if (text.isEmpty()) {
                    Text(
                        text = "پیام",
                        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp),
                        color = TgColors.TextSecondary
                    )
                }
                BasicTextField(
                    value = text,
                    onValueChange = { text = it },
                    textStyle = MaterialTheme.typography.bodyMedium.copy(
                        color = TgColors.TextPrimary,
                        fontSize = 15.sp
                    ),
                    cursorBrush = SolidColor(TgColors.Accent),
                    maxLines = 4,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (text.isBlank()) {
                IconButton(onClick = {
                    showAttach = !showAttach
                    showEmoji = false
                }) {
                    Icon(
                        imageVector = Icons.Rounded.AttachFile,
                        contentDescription = null,
                        tint = if (showAttach) TgColors.Accent else TgColors.IconGray
                    )
                }
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Rounded.Mic,
                        contentDescription = null,
                        tint = TgColors.IconGray
                    )
                }
            } else {
                IconButton(onClick = {
                    onSendMessage(text.trim(), replyingTo?.text)
                    text = ""
                    replyingTo = null
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Send,
                        contentDescription = null,
                        tint = TgColors.Accent
                    )
                }
            }
        }

        AnimatedVisibility(visible = showEmoji) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(8),
                contentPadding = PaddingValues(10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(TgColors.Background)
            ) {
                items(EmojiPalette) { emoji ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { text += emoji }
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

@Composable
private fun TgAttachOption(
    icon: ImageVector,
    label: String,
    color: Color,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(22.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = TgColors.TextSecondary)
    }
}

@Composable
fun TgProfileScreen(
    chat: ChatThread,
    onBack: () -> Unit
) {
    var notificationsEnabled by remember { mutableStateOf(!chat.isMuted) }
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("رسانه‌ها", "فایل‌ها", "لینک‌ها", "ویس‌ها")

    BackHandler { onBack() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TgColors.Background)
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(TgColors.DrawerHeader)
                .statusBarsPadding()
                .padding(bottom = 18.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = null,
                        tint = TgColors.TextPrimary
                    )
                }
                Row {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Rounded.Call,
                            contentDescription = null,
                            tint = TgColors.TextPrimary
                        )
                    }
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Rounded.MoreVert,
                            contentDescription = null,
                            tint = TgColors.TextPrimary
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TgAvatar(
                    initials = chat.initials,
                    color = chat.avatarColor,
                    size = 64.dp,
                    isOnline = chat.isOnline
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = chat.name,
                            style = MaterialTheme.typography.headlineSmall,
                            color = TgColors.TextPrimary
                        )
                        if (chat.isVerified) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = null,
                                tint = TgColors.Accent,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Text(
                        text = chat.status,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (chat.isOnline) TgColors.Accent else TgColors.TextSecondary
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(TgColors.Surface)
                .padding(horizontal = 18.dp, vertical = 14.dp)
        ) {
            Text(text = "اطلاعات", style = MaterialTheme.typography.titleMedium, color = TgColors.Accent)
            Spacer(modifier = Modifier.height(14.dp))
            Text(text = chat.phone, style = MaterialTheme.typography.bodyMedium, color = TgColors.TextPrimary)
            Text(text = "شماره موبایل", style = MaterialTheme.typography.labelSmall, color = TgColors.TextSecondary)
            HorizontalDivider(color = TgColors.Divider, modifier = Modifier.padding(vertical = 12.dp))
            Text(text = chat.username, style = MaterialTheme.typography.bodyMedium, color = TgColors.TextPrimary)
            Text(text = "نام کاربری", style = MaterialTheme.typography.labelSmall, color = TgColors.TextSecondary)
            HorizontalDivider(color = TgColors.Divider, modifier = Modifier.padding(vertical = 12.dp))
            Text(text = chat.bio, style = MaterialTheme.typography.bodyMedium, color = TgColors.TextPrimary)
            Text(text = "بیوگرافی", style = MaterialTheme.typography.labelSmall, color = TgColors.TextSecondary)
            HorizontalDivider(color = TgColors.Divider, modifier = Modifier.padding(vertical = 12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(text = "اعلان‌ها", style = MaterialTheme.typography.bodyMedium, color = TgColors.TextPrimary)
                    Text(
                        text = if (notificationsEnabled) "روشن" else "خاموش",
                        style = MaterialTheme.typography.labelSmall,
                        color = TgColors.TextSecondary
                    )
                }
                Switch(
                    checked = notificationsEnabled,
                    onCheckedChange = { notificationsEnabled = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = TgColors.Accent
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = TgColors.Surface,
            contentColor = TgColors.Accent,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    height = 3.dp,
                    color = TgColors.Accent
                )
            }
        ) {
            tabs.forEachIndexed { idx, title ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 13.sp),
                            color = if (selectedTab == idx) TgColors.Accent else TgColors.TextSecondary
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun TgSettingsScreen(onBack: () -> Unit) {
    BackHandler { onBack() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TgColors.Background)
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(TgColors.DrawerHeader)
                .statusBarsPadding()
                .padding(bottom = 18.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = null,
                        tint = TgColors.TextPrimary
                    )
                }
                Text(
                    text = "تنظیمات",
                    style = MaterialTheme.typography.headlineSmall,
                    color = TgColors.TextPrimary
                )
            }

            Row(
                modifier = Modifier.padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TgAvatar(initials = "م", color = TgColors.Fab, size = 62.dp, isOnline = true)
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = "ممد", style = MaterialTheme.typography.headlineSmall, color = TgColors.TextPrimary)
                    Text(text = "آنلاین", style = MaterialTheme.typography.bodyMedium, color = TgColors.Accent)
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(TgColors.Surface)
                .padding(vertical = 8.dp)
        ) {
            Text(
                text = "تنظیمات",
                style = MaterialTheme.typography.titleMedium,
                color = TgColors.Accent,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp)
            )
            SettingsRow(Icons.Outlined.Notifications, "اعلان‌ها و صداها")
            SettingsRow(Icons.Outlined.Lock, "حریم خصوصی و امنیت")
            SettingsRow(Icons.Outlined.Storage, "داده‌ها و حافظه")
            SettingsRow(Icons.Outlined.ChatBubbleOutline, "تنظیمات گفتگو")
            SettingsRow(Icons.Outlined.Folder, "پوشه‌های گفتگو")
            SettingsRow(Icons.Outlined.Devices, "دستگاه‌ها")
            SettingsRow(Icons.Outlined.Language, "زبان", "فارسی")
        }
    }
}

@Composable
private fun SettingsRow(
    icon: ImageVector,
    title: String,
    value: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {}
            .padding(horizontal = 18.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = TgColors.IconGray,
            modifier = Modifier.size(23.dp)
        )
        Spacer(modifier = Modifier.width(20.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp),
            color = TgColors.TextPrimary,
            modifier = Modifier.weight(1f)
        )
        if (value != null) {
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = TgColors.Accent
            )
        }
    }
}
