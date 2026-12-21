package com.example.chatpulse

import android.app.Activity
import android.text.format.DateUtils
import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Pause
import androidx.compose.foundation.border
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.Reply
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.outlined.AutoAwesome as OAuto
import androidx.compose.material.icons.outlined.Bolt as OBolt
import androidx.compose.material.icons.outlined.CalendarMonth as OCalendar
import androidx.compose.material.icons.outlined.Campaign as OCampaign
import androidx.compose.material.icons.outlined.CardGiftcard as OGift
import androidx.compose.material.icons.outlined.Group as OGroup
import androidx.compose.material.icons.outlined.Notifications as ONotif
import androidx.compose.material.icons.outlined.Person as OPerson
import androidx.compose.material.icons.outlined.Settings as OSettings
import androidx.compose.material.icons.outlined.Star as OStar
import androidx.compose.material.icons.outlined.Storefront as OStore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.example.chatpulse.ui.theme.PulseDark
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.roundToInt

// ---------- Цвета приложения ----------
private object Tg {
    @Composable fun bar() = if (isSystemInDarkTheme()) PulseDark.Surface else Color(0xFF204DAF)
    @Composable fun topBar() = MaterialTheme.colorScheme.surface
    @Composable fun chatBg() = if (isSystemInDarkTheme()) PulseSkin.Bg else Color(0xFFE0EBF9)
    @Composable fun myBubble() = if (isSystemInDarkTheme()) PulseDark.MyBubble else Color(0xFFD2E5FF)
    @Composable fun theirBubble() = if (isSystemInDarkTheme()) PulseDark.Card else Color.White
    @Composable fun bubbleText() = MaterialTheme.colorScheme.onSurface
    @Composable fun meta() = if (isSystemInDarkTheme()) PulseDark.MyMeta else Color(0xFF3A5881)
    @Composable fun tick() = if (isSystemInDarkTheme()) PulseDark.AccentSoft else Color(0xFF1A4EA4)
    @Composable fun listBg() = MaterialTheme.colorScheme.surface
    @Composable fun drawerBg() = MaterialTheme.colorScheme.surface
    @Composable fun drawerHeader() = if (isSystemInDarkTheme())
        Brush.linearGradient(listOf(PulseDark.Card, Color(0xFF204F73))) else pulseGradient
    @Composable fun navPill() = MaterialTheme.colorScheme.surface
    @Composable fun text() = MaterialTheme.colorScheme.onSurface
    @Composable fun secondary() = MaterialTheme.colorScheme.onSurfaceVariant
    @Composable fun divider() = MaterialTheme.colorScheme.outlineVariant
    @Composable fun searchBg() = MaterialTheme.colorScheme.surfaceVariant
    @Composable fun accent() = MaterialTheme.colorScheme.primary
}

private val pulseGradient = Brush.linearGradient(listOf(Color(0xFF4745CB), Color(0xFF245FD5), Color(0xFF007F93)))

@Composable
internal fun ChatPulseMark(size: Dp) {
    Canvas(Modifier.size(size).background(pulseGradient, RoundedCornerShape(34))) {
        val unit = this.size.width
        val heights = listOf(.15f, .35f, .62f, .28f, .12f)
        heights.forEachIndexed { i, height ->
            val x = unit * (.22f + i * .14f)
            drawLine(if (i >= 3) Color(0xFF83FFDF) else Color.White,
                Offset(x, unit * (.5f - height / 2)), Offset(x, unit * (.5f + height / 2)),
                strokeWidth = unit * .078f, cap = StrokeCap.Round)
        }
    }
}

// Красит статус-бар в цвет шапки (иконки светлые или тёмные — по яркости цвета)
@Suppress("DEPRECATION")
@Composable
private fun StatusBarColor(color: Color) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = color.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars =
                color.luminance() > 0.5f
        }
    }
}

// ---------- Утилиты ----------

// Локаль для дат (дни недели, месяцы) — по языку приложения
private fun appLocale(): Locale =
    if (Lang.current == AppLang.EN) Locale.ENGLISH else Locale.forLanguageTag("ru")

fun formatTime(ts: Long): String =
    SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(ts))

fun formatListTime(ts: Long): String = when {
    DateUtils.isToday(ts) -> formatTime(ts)
    System.currentTimeMillis() - ts < 6 * DateUtils.DAY_IN_MILLIS ->
        SimpleDateFormat("EEE", appLocale()).format(Date(ts))
    else -> SimpleDateFormat("dd.MM.yy", Locale.getDefault()).format(Date(ts))
}

fun dayLabel(ts: Long): String = when {
    DateUtils.isToday(ts) -> tr("Сегодня", "Today")
    DateUtils.isToday(ts + DateUtils.DAY_IN_MILLIS) -> tr("Вчера", "Yesterday")
    else -> SimpleDateFormat(
        if (Lang.current == AppLang.EN) "MMMM d, yyyy" else "d MMMM yyyy",
        appLocale()
    ).format(Date(ts))
}

// Avatar лежит в Avatar.kt

// ---------- «Заметки» (Saved messages) ----------

// Чат «Заметки»: личный чат, где собеседник — я сам.
// Его нельзя удалить: пункта меню нет, а во ViewModel/на сервере тоже есть проверка.
fun Chat.isSaved(myUid: String): Boolean =
    type == "private" && myUid.isNotEmpty() && otherUid == myUid

// Аватар «Заметок»: синий круг с закладкой
@Composable
private fun SavedAvatar(size: Dp) {
    Box(
        Modifier
            .size(size)
            .clip(CircleShape)
            .background(pulseGradient),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            Icons.Filled.Bookmark, null,
            tint = Color.White,
            modifier = Modifier.size(size * 0.5f)
        )
    }
}

// ---------- Список чатов ----------

// Пункт бокового меню: скруглённая «таблетка». highlight = синяя подсветка (как «Молнии» на макете).
// iconTint = свой цвет иконки (например, золотая звезда у «Премиума»)
@Composable
private fun DrawerItem(
    icon: ImageVector,
    title: String,
    highlight: Boolean = false,
    iconTint: Color? = null,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 2.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(if (highlight) Tg.accent().copy(alpha = 0.16f) else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = if (highlight) Tg.accent() else (iconTint ?: Tg.secondary()))
        Spacer(Modifier.width(20.dp))
        Text(
            title,
            color = if (highlight) Tg.accent() else Tg.text(),
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ChatListTopBar(
    badge: Int,
    navBottom: Boolean,
    showNews: Boolean,
    onMenu: () -> Unit,
    onSearchClick: () -> Unit
) {
    val accent = Tg.accent()
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Tg.topBar(),
            titleContentColor = Tg.text(),
            navigationIconContentColor = Tg.text(),
            actionIconContentColor = accent
        ),
        navigationIcon = {
            Box(Modifier.padding(start = 6.dp)) {
                ChatBarButton(Icons.Filled.Menu, tr("Меню", "Menu"), Tg.searchBg(), onMenu)
            }
        },
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.ic_chatpulse_plane),
                    contentDescription = null,
                    modifier = Modifier.size(36.dp)
                )
                Spacer(Modifier.width(7.dp))
                Text(
                    text = buildAnnotatedString {
                        append("Chat")
                        withStyle(SpanStyle(color = accent)) { append("Pulse") }
                    },
                    modifier = Modifier.weight(1f, fill = false),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.7).sp,
                    autoSize = TextAutoSize.StepBased(16.sp, 24.sp, 1.sp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                // Без нижней панели счётчик показываем рядом с названием
                if (badge > 0 && !navBottom) {
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .defaultMinSize(minWidth = 22.dp, minHeight = 22.dp)
                            .clip(CircleShape)
                            .background(Tg.accent())
                            .padding(horizontal = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            badge.toString(),
                            color = MaterialTheme.colorScheme.onPrimary,
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        },
        actions = {
            if (!showNews) {
                Spacer(Modifier.width(4.dp))
                ChatBarButton(
                    Icons.Filled.Search, tr("Поиск", "Search"),
                    MaterialTheme.colorScheme.primaryContainer, onSearchClick
                )
                Spacer(Modifier.width(6.dp))
            }
        }
    )
}

@Composable
private fun ChatBarButton(
    icon: ImageVector,
    description: String,
    background: Color,
    onClick: () -> Unit
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.94f else 1f, tween(if (pressed) 80 else 160), label = "chatBarPress"
    )
    val buttonColor by animateColorAsState(
        if (pressed) androidx.compose.ui.graphics.lerp(background, Tg.accent(), 0.18f) else background,
        tween(if (pressed) 80 else 160),
        label = "chatBarTint"
    )
    IconButton(
        onClick = onClick,
        interactionSource = interaction,
        colors = IconButtonDefaults.iconButtonColors(contentColor = LocalContentColor.current),
        modifier = Modifier.size(48.dp)
    ) {
        Box(
            Modifier.size(38.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .background(buttonColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, description, modifier = Modifier.size(23.dp))
        }
    }
}

@Composable
private fun SearchPill(
    query: String,
    focusRequester: FocusRequester,
    onChange: (String) -> Unit
) {
    var focused by remember { mutableStateOf(false) }
    val rim by animateColorAsState(
        if (focused) Tg.accent() else Color.Transparent, tween(180), label = "searchBorder"
    )
    val fill by animateColorAsState(
        if (focused) Tg.topBar() else Tg.searchBg(), tween(180), label = "searchFill"
    )
    val iconColor by animateColorAsState(
        if (focused) Tg.accent() else Tg.secondary(), tween(180), label = "searchIcon"
    )
    val fieldStyle = MaterialTheme.typography.bodyLarge.copy(color = Tg.text(), letterSpacing = 0.sp)
    Box(
        Modifier.fillMaxWidth()
            .background(Tg.topBar(), RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
            .padding(start = 15.dp, top = 2.dp, end = 15.dp, bottom = 14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .clip(CircleShape)
                .background(fill)
                .border(1.5.dp, rim, CircleShape)
                .padding(start = 15.dp, end = 2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.Search, null, tint = iconColor, modifier = Modifier.size(21.dp))
            Spacer(Modifier.width(10.dp))
            BasicTextField(
                value = query,
                onValueChange = onChange,
                singleLine = true,
                textStyle = fieldStyle,
                cursorBrush = SolidColor(Tg.accent()),
                modifier = Modifier
                    .weight(1f)
                    .focusRequester(focusRequester)
                    .onFocusChanged { focused = it.isFocused },
                decorationBox = { input ->
                    Box(Modifier.fillMaxWidth().heightIn(min = 48.dp), contentAlignment = Alignment.CenterStart) {
                        if (query.isEmpty()) {
                            Text(
                                tr("Поиск людей и каналов", "Search people and channels"),
                                modifier = Modifier.padding(end = 12.dp, top = 6.dp, bottom = 6.dp),
                                style = fieldStyle,
                                color = Tg.secondary()
                            )
                        }
                        input()
                    }
                }
            )
            if (query.isNotEmpty()) {
                IconButton(onClick = { onChange("") }) {
                    Icon(Icons.Filled.Close, tr("Очистить", "Clear"), tint = Tg.secondary(), modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

// Диалог «Новый канал» в новом оформлении (поля — PulseTextField)
@Composable
private fun CreateChannelDialog(
    onDismiss: () -> Unit,
    onCreate: (name: String, username: String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    val usernameOk = USERNAME_REGEX.matches(username)
    val canCreate = name.isNotBlank() && usernameOk
    // Ошибку показываем только когда человек уже что-то ввёл
    val usernameError = username.isNotEmpty() && !usernameOk

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(28.dp),
        title = { Text(tr("Новый канал", "New channel"), fontSize = 22.sp) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    tr(
                        "Придумайте название и ссылку, по которой канал найдут в поиске.",
                        "Choose a name and a link people can use to find the channel in search."
                    ),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                PulseTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = tr("Название канала", "Channel name"),
                    maxLength = 64
                )
                PulseTextField(
                    value = username,
                    onValueChange = { v ->
                        username = v.lowercase()
                            .filter { it in 'a'..'z' || it in '0'..'9' || it == '_' }
                            .take(32)
                    },
                    label = tr("Юзернейм", "Username"),
                    prefix = "@",
                    isError = usernameError,
                    capitalization = KeyboardCapitalization.None,
                    imeAction = ImeAction.Done,
                    supportingText = if (usernameError)
                        tr(
                            "Минимум 5 символов, первая буква обязательна",
                            "At least 5 characters, must start with a letter"
                        )
                    else tr(
                        "5–32 символа: a–z, 0–9, _, начинается с буквы",
                        "5–32 characters: a–z, 0–9, _, starts with a letter"
                    )
                )
            }
        },
        confirmButton = {
            Button(
                enabled = canCreate,
                shape = RoundedCornerShape(14.dp),
                onClick = { onCreate(name.trim(), username) }
            ) { Text(tr("Создать", "Create")) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(tr("Отмена", "Cancel")) } }
    )
}

@Composable
private fun SectionHeader(text: String) {
    Text(
        text,
        color = Tg.accent(),
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier
            .fillMaxWidth()
            .background(Tg.searchBg())
            .padding(horizontal = 14.dp, vertical = 6.dp)
    )
}

@Composable
private fun SearchResultRow(title: String, subtitle: String?, photo: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 3.dp)
            .clip(MaterialTheme.shapes.large)
            .background(Tg.listBg())
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Avatar(title, 48.dp, photo)
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = Tg.text(), fontSize = 16.sp, fontWeight = FontWeight.Medium)
            if (subtitle != null) Text(subtitle, fontSize = 14.sp, color = Tg.accent())
        }
    }
}

// ---------- Нижняя плавающая панель ----------

// Одна вкладка панели: значок + подпись, выбранная подсвечена
@Composable
private fun NavTab(
    label: String,
    selected: Boolean,
    selectedColor: Color,
    normalColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    icon: @Composable (Color) -> Unit
) {
    val color by animateColorAsState(if (selected) selectedColor else normalColor, label = "tabTint")
    val indicator by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent, label = "tabPill"
    )
    Column(
        modifier = modifier.clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick).padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(Modifier.size(56.dp, 34.dp).background(indicator, CircleShape),
            contentAlignment = Alignment.Center) { icon(color) }
        Text(
            label,
            color = color,
            style = MaterialTheme.typography.labelMedium,
            autoSize = TextAutoSize.StepBased(10.sp, 12.sp, 0.5.sp),
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

// Плавающая панель «Чаты · Новости · Настройки · Профиль»
@Composable
private fun FloatingNavBar(
    badge: Int,
    myName: String,
    myPhoto: String,
    newsSelected: Boolean,          // true = сейчас открыта вкладка «Новости»
    onChats: () -> Unit,
    onNews: () -> Unit,
    onSettings: () -> Unit,
    onProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedColor = Tg.accent()
    val normalColor = Tg.secondary()

    Surface(
        modifier = modifier.padding(horizontal = 10.dp, vertical = 8.dp).widthIn(max = 560.dp),
        shape = RoundedCornerShape(26.dp),
        color = Tg.navPill(),
        border = BorderStroke(0.5.dp, Tg.divider()),
        shadowElevation = 5.dp
    ) {
        Row(
            modifier = Modifier.padding(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Чаты (выбрана, пока не открыты «Новости»)
            NavTab(
                label = tr("Чаты", "Chats"),
                selected = !newsSelected,
                selectedColor = selectedColor,
                normalColor = normalColor,
                modifier = Modifier.weight(1f),
                onClick = onChats
            ) { tint ->
                Box {
                    Icon(Icons.Filled.ChatBubble, null, tint = tint, modifier = Modifier.size(26.dp))
                    if (badge > 0) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = 12.dp, y = (-6).dp)
                                .defaultMinSize(minWidth = 18.dp, minHeight = 18.dp)
                                .clip(CircleShape)
                                .background(pulseGradient)
                                .padding(horizontal = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                if (badge > 99) "99+" else badge.toString(),
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
            // Новости (экран NewsScreen из News.kt)
            NavTab(
                label = tr("Новости", "News"),
                selected = newsSelected,
                selectedColor = selectedColor,
                normalColor = normalColor,
                modifier = Modifier.weight(1f),
                onClick = onNews
            ) { tint ->
                Icon(Icons.Filled.Newspaper, null, tint = tint, modifier = Modifier.size(26.dp))
            }
            NavTab(
                label = tr("Настройки", "Settings"),
                selected = false,
                selectedColor = selectedColor,
                normalColor = normalColor,
                modifier = Modifier.weight(1f),
                onClick = onSettings
            ) { tint ->
                Icon(Icons.Filled.Settings, null, tint = tint, modifier = Modifier.size(26.dp))
            }
            NavTab(
                label = tr("Профиль", "Profile"),
                selected = false,
                selectedColor = selectedColor,
                normalColor = normalColor,
                modifier = Modifier.weight(1f),
                onClick = onProfile
            ) { _ ->
                Avatar(myName.ifBlank { "?" }, 28.dp, myPhoto)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatListScreen(
    chats: List<Chat>,
    myName: String,
    myUid: String = "",                 // мой uid: по нему находим чат «Заметки»
    myPhoto: String = "",
    photos: Map<String, String> = emptyMap(),
    userResults: List<UserInfo> = emptyList(),
    channelResults: List<ChannelInfo> = emptyList(),
    onSearch: (String) -> Unit = {},
    onLoadPhoto: (String) -> Unit = {},
    onOpen: (Chat) -> Unit,
    onPickUser: (UserInfo) -> Unit,
    onPickChannel: (ChannelInfo) -> Unit,
    onCreateGroup: () -> Unit,
    onCreateChannel: (name: String, username: String) -> Unit,
    onProfile: () -> Unit,
    onNotifications: () -> Unit = {},   // открыть экран «Уведомления»
    onGifts: () -> Unit = {},           // открыть экран «Подарки»
    onBolt: () -> Unit = {},            // открыть экран «Молния» (наша валюта)
    onSettings: () -> Unit,
    onDeleteChat: (Chat) -> Unit = {},         // удалить личный чат только у себя
    onDeleteChatForBoth: (Chat) -> Unit = {},  // удалить личный чат у обоих
    onLeaveChat: (Chat) -> Unit = {},   // покинуть группу или канал
    onSignOut: () -> Unit,
    navBottom: Boolean = true           // true = показывать нижнюю панель (боковое меню есть всегда)
) {
    var query by remember { mutableStateOf("") }
    var showChannelDialog by remember { mutableStateOf(false) }
    var menuChatId by remember { mutableStateOf<String?>(null) }   // чат с открытым меню
    var deleteTarget by remember { mutableStateOf<Chat?>(null) }   // чат на подтверждении удаления
    var fabMenu by remember { mutableStateOf(false) }              // меню кнопки-карандаша
    var showNews by remember { mutableStateOf(false) }             // открыта вкладка «Новости»
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val searchFocus = remember { FocusRequester() }

    // «Назад» на вкладке «Новости» возвращает к чатам
    BackHandler(enabled = showNews) { showNews = false }

    // Юзернейм для шапки бокового меню читаем из профиля в Firestore
    var myUsername by remember(myUid) { mutableStateOf("") }
    LaunchedEffect(myUid) {
        if (myUid.isNotEmpty()) {
            FirebaseFirestore.getInstance().collection("users").document(myUid).get()
                .addOnSuccessListener { myUsername = it.getString("username") ?: "" }
        }
    }

    // Рамка моего аватара для шапки бокового меню.
    // Premium-рамка показывается только пока подписка активна
    val myFrameData = rememberPulseFrameData(myUid)
    val myPremium = rememberUserHasPremium(myUid)
    val myFrame = PulseFrames.byId(myFrameData.equipped).let {
        if (it.kind == PulseFrameKind.PREMIUM && !myPremium) PulseFrames.none else it
    }

    // Настройки уведомлений и число для счётчика
    val notifPrefs = NotifPrefs.get(LocalContext.current)
    val badge = if (notifPrefs.badgeOn) unreadBadge(chats, notifPrefs) else 0

    // NEW4: версия приложения для низа бокового меню (из versionName в build.gradle)
    // Версия задана вручную. Чтобы поменять, исправьте число здесь.
    val appVersion = "2.1"

    StatusBarColor(Tg.topBar())

    val q = query.trim()
    val savedTitle = tr("Заметки", "Notes")
    // «Заметки» всегда первые (сортировка стабильная — остальной порядок сохраняется),
    // а поиск по ним работает по названию «Заметки», а не по моему имени
    val visible = remember(chats, q, myUid, savedTitle) {
        chats
            .filter { (if (it.isSaved(myUid)) savedTitle else it.name).contains(q, ignoreCase = true) }
            .sortedByDescending { it.isSaved(myUid) }
    }

    if (showChannelDialog) {
        CreateChannelDialog(
            onDismiss = { showChannelDialog = false },
            onCreate = { name, username ->
                showChannelDialog = false
                onCreateChannel(name, username)
            }
        )
    }

    // Удаление личного чата: у меня или у обоих
    deleteTarget?.let { chat ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text(tr("Удалить чат?", "Delete chat?")) },
            text = {
                Text(
                    tr(
                        "Как удалить переписку с «${chat.name}»?\n\n" +
                                "«У обоих» нельзя отменить: переписка пропадёт и у собеседника.",
                        "How do you want to delete your conversation with “${chat.name}”?\n\n" +
                                "“For both” can't be undone: the conversation will also disappear for the other person."
                    )
                )
            },
            confirmButton = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.End
                ) {
                    TextButton(onClick = { deleteTarget = null; onDeleteChatForBoth(chat) }) {
                        Text(tr("Удалить у обоих", "Delete for both"), color = Color(0xFFE53935))
                    }
                    TextButton(onClick = { deleteTarget = null; onDeleteChat(chat) }) {
                        Text(tr("Удалить у меня", "Delete for me"), color = Color(0xFFE53935))
                    }
                    TextButton(onClick = { deleteTarget = null }) { Text(tr("Отмена", "Cancel")) }
                }
            }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Tg.drawerBg(),
                modifier = Modifier.widthIn(max = 320.dp)
            ) {
                Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
                    // Шапка меню: аватар (с рамкой), имя и юзернейм
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .background(Tg.drawerHeader())
                            .statusBarsPadding()
                            .padding(horizontal = 20.dp, vertical = 18.dp)
                    ) {
                        if (myFrame.kind == PulseFrameKind.NONE) {
                            Avatar(myName.ifBlank { "?" }, 64.dp, myPhoto)
                        } else {
                            PulseFramedAvatar(myFrame, size = 80.dp) { inner ->
                                Avatar(myName.ifBlank { "?" }, inner, myPhoto)
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                myName,
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false)
                            )
                            // Золотая звезда, если у меня активен Premium
                            if (myUid.isNotEmpty()) {
                                Spacer(Modifier.width(6.dp))
                                PremiumStar(myUid, size = 18.dp)
                            }
                        }
                        if (myUsername.isNotBlank()) {
                            Text(
                                "@$myUsername",
                                color = Color.White.copy(alpha = 0.7f),
                                fontSize = 14.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    DrawerItem(Icons.Outlined.OPerson, tr("Мой профиль", "My profile")) {
                        scope.launch { drawerState.close() }
                        onProfile()
                    }
                    DrawerItem(Icons.Outlined.OGroup, tr("Создать группу", "New group")) {
                        scope.launch { drawerState.close() }
                        onCreateGroup()
                    }
                    DrawerItem(Icons.Outlined.OCampaign, tr("Создать канал", "New channel")) {
                        scope.launch { drawerState.close() }
                        showChannelDialog = true
                    }
                    // Новости: открывают ту же вкладку, что и в нижней панели
                    DrawerItem(Icons.Filled.Newspaper, tr("Новости", "News")) {
                        scope.launch { drawerState.close() }
                        showNews = true
                    }
                    // Кнопка «Подарки»
                    DrawerItem(Icons.Outlined.OGift, tr("Подарки", "Gifts")) {
                        scope.launch { drawerState.close() }
                        onGifts()
                    }
                    // NEW4: «Рынок» — продать или купить подарок у других людей (Market.kt)
                    DrawerItem(Icons.Outlined.OStore, tr("Рынок", "Market")) {
                        scope.launch { drawerState.close() }
                        MarketNav.open = true
                    }
                    // «Аксессуары»: рамки для аватара за молнии (AccessoriesFeature.kt)
                    DrawerItem(
                        Icons.Outlined.OAuto,
                        tr("Аксессуары", "Accessories"),
                        iconTint = Color(0xFF9C7BFF)
                    ) {
                        scope.launch { drawerState.close() }
                        AccessoriesNav.open = true
                    }
                    // Новогодний календарь подарков: виден, пока календарь не закрылся (CalendarScreen.kt)
                    if (isCalendarVisible()) {
                        DrawerItem(
                            Icons.Outlined.OCalendar,
                            tr("Календарь", "Calendar"),
                            iconTint = Color(0xFF64B5F6)
                        ) {
                            scope.launch { drawerState.close() }
                            CalendarNav.open = true
                        }
                    }
                    // Кнопка «Молния» — наша валюта, выделена синим
                    DrawerItem(Icons.Outlined.OBolt, tr("Молния", "Bolt"), highlight = true) {
                        scope.launch { drawerState.close() }
                        onBolt()
                    }
                    // Премиум: тарифы на 3, 6 и 12 месяцев (PremiumScreen.kt)
                    DrawerItem(
                        Icons.Outlined.OStar,
                        tr("Премиум", "Premium"),
                        iconTint = Color(0xFFFFB300)
                    ) {
                        scope.launch { drawerState.close() }
                        PremiumNav.open = true
                    }
                    // Кнопка «Уведомления»
                    DrawerItem(Icons.Outlined.ONotif, tr("Уведомления", "Notifications")) {
                        scope.launch { drawerState.close() }
                        onNotifications()
                    }
                    DrawerItem(Icons.Outlined.OSettings, tr("Настройки", "Settings")) {
                        scope.launch { drawerState.close() }
                        onSettings()
                    }
                    DrawerItem(Icons.AutoMirrored.Filled.ExitToApp, tr("Выйти", "Sign out")) {
                        scope.launch { drawerState.close() }
                        onSignOut()
                    }
                    // NEW4: версия приложения в самом низу меню
                    Spacer(Modifier.weight(1f))
                    if (appVersion.isNotBlank()) {
                        Text(
                            "v$appVersion",
                            color = Tg.secondary(),
                            fontSize = 13.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .navigationBarsPadding()
                                .padding(vertical = 12.dp)
                        )
                    }
                }
            }
        }
    ) {
        // Фон с узорами лежит под всем экраном; Scaffold прозрачный, чтобы узор был виден
        PulseBackground {
            Scaffold(
                containerColor = Color.Transparent,
                topBar = {
                    ChatListTopBar(
                        badge = badge,
                        navBottom = navBottom,
                        showNews = showNews,
                        onMenu = { scope.launch { drawerState.open() } },
                        onSearchClick = { runCatching { searchFocus.requestFocus() } }
                    )
                }
            ) { padding ->
                Box(Modifier.padding(padding).fillMaxSize()) {
                    // Вкладка «Новости»: лента публикаций админа (News.kt)
                    if (showNews) NewsScreen(
                        modifier = Modifier.padding(bottom = if (navBottom) 96.dp else 0.dp)
                    )

                    if (!showNews) Column(Modifier.fillMaxSize()) {
                        SearchPill(query, searchFocus) {
                            query = it
                            onSearch(it.trim())
                        }

                        val showUsers = q.isNotEmpty() && userResults.isNotEmpty()
                        val showChannels = q.isNotEmpty() && channelResults.isNotEmpty()
                        val nothing = visible.isEmpty() && !showUsers && !showChannels

                        if (nothing) {
                            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                                Text(
                                    if (q.isEmpty()) tr(
                                        "Пока нет чатов.\nНайди человека или канал через поиск",
                                        "No chats yet.\nFind a person or channel using search"
                                    )
                                    else tr("Ничего не найдено", "Nothing found"),
                                    modifier = Modifier.padding(24.dp).background(Tg.listBg(), MaterialTheme.shapes.large)
                                        .padding(horizontal = 22.dp, vertical = 20.dp),
                                    color = Tg.secondary(),
                                    textAlign = TextAlign.Center
                                )
                            }
                        } else {
                            LazyColumn(
                                Modifier.weight(1f),
                                // Снизу оставляем место, чтобы панель не закрывала последние чаты
                                contentPadding = PaddingValues(bottom = if (navBottom) 164.dp else 92.dp)
                            ) {
                                // Мои чаты (долгое нажатие — меню)
                                items(visible, key = { "chat_${it.id}" }, contentType = { "chat" }) { chat ->
                                    val saved = chat.isSaved(myUid)
                                    Box(Modifier.animateItem(fadeOutSpec = null)) {
                                        ChatRow(
                                            chat = chat,
                                            saved = saved,
                                            // У групп и каналов своё фото, у личных — фото собеседника
                                            photo = if (chat.type == "private") photos[chat.otherUid] ?: ""
                                            else chat.photo,
                                            onLoadPhoto = onLoadPhoto,
                                            muted = notifPrefs.isMuted(chat.id),
                                            // «Заметки» удалить нельзя: меню не открываем
                                            onLongClick = { if (!saved) menuChatId = chat.id }
                                        ) { onOpen(chat) }

                                        DropdownMenu(
                                            expanded = !saved && menuChatId == chat.id,
                                            onDismissRequest = { menuChatId = null }
                                        ) {
                                            if (chat.type == "private") {
                                                DropdownMenuItem(
                                                    text = { Text(tr("Удалить чат", "Delete chat")) },
                                                    leadingIcon = { Icon(Icons.Filled.Delete, null) },
                                                    onClick = { menuChatId = null; deleteTarget = chat }
                                                )
                                            } else {
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            if (chat.type == "channel")
                                                                tr("Покинуть канал", "Leave channel")
                                                            else tr("Покинуть группу", "Leave group")
                                                        )
                                                    },
                                                    leadingIcon = {
                                                        Icon(Icons.AutoMirrored.Filled.ExitToApp, null)
                                                    },
                                                    onClick = { menuChatId = null; onLeaveChat(chat) }
                                                )
                                            }
                                        }
                                    }

                                }

                                // Люди
                                if (showUsers) {
                                    item(key = "h_users") { SectionHeader(tr("Люди", "People")) }
                                    items(userResults, key = { "user_${it.uid}" }) { user ->
                                        SearchResultRow(
                                            title = user.name,
                                            subtitle = listOfNotNull(
                                                user.username.takeIf { it.isNotEmpty() }?.let { "@$it" },
                                                user.userId.takeIf { it.isNotEmpty() }?.let { "ID: $it" }
                                            ).joinToString(" · ").takeIf { it.isNotEmpty() },
                                            photo = user.photo
                                        ) { onPickUser(user) }
                                    }
                                }

                                // Каналы
                                if (showChannels) {
                                    item(key = "h_channels") { SectionHeader(tr("Каналы", "Channels")) }
                                    items(channelResults, key = { "ch_${it.id}" }) { ch ->
                                        SearchResultRow(
                                            title = ch.name,
                                            subtitle = "@${ch.username}",
                                            photo = ""
                                        ) { onPickChannel(ch) }
                                    }
                                }
                            }
                        }
                    }

                    // Синяя кнопка-карандаш над нижней панелью: создать группу или канал
                    if (!showNews) Box(
                        Modifier
                            .align(Alignment.BottomEnd)
                            .padding(end = 20.dp, bottom = if (navBottom) 96.dp else 24.dp)
                    ) {
                        FloatingActionButton(
                            onClick = { fabMenu = true },
                            containerColor = Tg.accent(),
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Icon(Icons.Filled.Edit, tr("Создать", "Create"))
                        }
                        DropdownMenu(expanded = fabMenu, onDismissRequest = { fabMenu = false }) {
                            DropdownMenuItem(
                                text = { Text(tr("Создать группу", "New group")) },
                                leadingIcon = { Icon(Icons.Filled.Group, null) },
                                onClick = { fabMenu = false; onCreateGroup() }
                            )
                            DropdownMenuItem(
                                text = { Text(tr("Создать канал", "New channel")) },
                                leadingIcon = { Icon(Icons.Filled.Campaign, null) },
                                onClick = { fabMenu = false; showChannelDialog = true }
                            )
                        }
                    }

                    // Плавающая нижняя панель поверх списка: Чаты, Новости, Настройки, Профиль
                    if (navBottom) {
                        FloatingNavBar(
                            badge = badge,
                            myName = myName,
                            myPhoto = myPhoto,
                            newsSelected = showNews,
                            onChats = { showNews = false },
                            onNews = { showNews = true },
                            onSettings = onSettings,
                            onProfile = onProfile,
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ChatRow(
    chat: Chat,
    saved: Boolean = false,          // это чат «Заметки»
    photo: String = "",
    onLoadPhoto: (String) -> Unit = {},
    muted: Boolean = false,          // уведомления в этом чате выключены
    onLongClick: () -> Unit = {},    // долгое нажатие — меню чата
    onClick: () -> Unit
) {
    // Для «Заметок» фото грузить не нужно: рисуем значок закладки
    LaunchedEffect(chat.otherUid) { if (!saved) onLoadPhoto(chat.otherUid) }

    val unread = !saved && chat.unread > 0 && !muted
    val background by animateColorAsState(
        if (saved) MaterialTheme.colorScheme.primaryContainer else Tg.listBg(), label = "chatSurface"
    )
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 3.dp)
            .clip(MaterialTheme.shapes.large)
            .background(background)
            .combinedClickable(onClick = onClick, onLongClick = onLongClick)
            .padding(start = 10.dp, end = 14.dp, top = 10.dp, bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(56.dp), contentAlignment = Alignment.Center) {
            if (saved) SavedAvatar(52.dp) else Avatar(chat.name, 52.dp, photo)
            if (chat.type == "channel" || chat.type == "group") {
                Icon(if (chat.type == "channel") Icons.Filled.Campaign else Icons.Filled.Group,
                    if (chat.type == "channel") tr("Канал", "Channel") else tr("Группа", "Group"),
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.align(Alignment.BottomEnd).size(22.dp)
                        .background(background, CircleShape).padding(2.dp)
                        .background(Tg.accent(), CircleShape).padding(2.dp))
            }
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    if (saved) tr("Заметки", "Notes") else chat.name,
                    modifier = Modifier.weight(1f),
                    color = Tg.text(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                // Значок «без уведомлений»
                if (muted) {
                    Icon(
                        Icons.Filled.NotificationsOff, null,
                        tint = Tg.secondary(),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                }
                if (chat.lastMine && !saved) {
                    Icon(
                        Icons.Filled.Check, null,
                        tint = Tg.tick(),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(2.dp))
                }
                Text(
                    if (chat.lastTs > 0) formatListTime(chat.lastTs) else "",
                    fontSize = 12.sp,
                    fontWeight = if (unread) FontWeight.SemiBold else FontWeight.Normal,
                    color = if (unread) Tg.accent() else Tg.secondary()
                )
            }
            Spacer(Modifier.height(3.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    when {
                        saved && chat.lastText.isBlank() ->
                            tr("Ваши записи и ссылки", "Your notes and links")
                        chat.lastMine && !saved -> tr("Вы: ${chat.lastText}", "You: ${chat.lastText}")
                        else -> chat.lastText
                    },
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    fontWeight = if (unread) FontWeight.Medium else FontWeight.Normal,
                    color = when {
                        unread -> Tg.text()
                        saved -> MaterialTheme.colorScheme.onPrimaryContainer
                        else -> Tg.secondary()
                    }
                )
                if (chat.unread > 0 && !saved) {
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .defaultMinSize(minWidth = 22.dp, minHeight = 22.dp)
                            .clip(CircleShape)
                            // У чатов без уведомлений кружок серый, как в Telegram
                            .background(if (muted) Tg.secondary() else Tg.accent())
                            .padding(horizontal = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            chat.unread.toString(),
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

// ---------- Экран переписки ----------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    name: String,
    settings: ChatSettings,
    photo: String = "",
    isSaved: Boolean = false,     // чат «Заметки»: без звонков, «печатает», меню и подписей авторов
    isGroup: Boolean = false,     // показывать имя автора над чужими сообщениями
    canWrite: Boolean = true,     // false = в канале пишет только владелец
    isChannel: Boolean = false,   // для текстов «Покинуть канал» / «Покинуть группу»
    isMember: Boolean = true,     // false = канал открыт для просмотра, внизу кнопка «Вступить»
    muted: Boolean = false,                   // уведомления чата выключены
    onToggleMute: (() -> Unit)? = null,       // переключить уведомления чата
    onJoin: () -> Unit = {},
    onLeave: (() -> Unit)? = null, // null = пункта «Покинуть» нет (личные чаты)
    onGiveGift: (() -> Unit)? = null,         // NEW: null = пункта «Подарить подарок» нет
    onTrade: (() -> Unit)? = null,            // NEW2: null = пункта «Продать подарок» нет
    onSendBolts: ((Int) -> Unit)? = null,     // NEW3: null = пункта «Передать молнии» нет
    myBolts: Int = 0,                         // NEW3: мой баланс молний (для окна перевода)
    canDelete: (Message) -> Boolean = { it.isMine },
    senderPhoto: (String) -> String = { "" },               // uid отправителя -> фото
    senderBadges: (String) -> List<String> = { emptyList() }, // uid отправителя -> значки
    replyingTo: Message? = null,                // на что сейчас пишем ответ
    onReply: ((Message) -> Unit)? = null,       // null = отвечать нельзя (например, в чужом канале)
    onCancelReply: () -> Unit = {},
    // Закреплённое сообщение (pinnedId пусто = ничего не закреплено)
    pinnedId: String = "",
    pinnedName: String = "",
    pinnedText: String = "",
    onPin: ((Message) -> Unit)? = null,         // null = закреплять нельзя
    onUnpin: (() -> Unit)? = null,              // null = откреплять нельзя
    // Редактирование своих сообщений
    editingMsg: Message? = null,                // какое сообщение сейчас правим
    canEdit: (Message) -> Boolean = { false },
    onEdit: ((Message) -> Unit)? = null,        // null = пункта «Изменить» нет
    onCancelEdit: () -> Unit = {},
    subtitle: (@Composable () -> Unit)? = null, // строка под ником (в сети / был в ... / печатает…)
    onTyping: (Boolean) -> Unit = {},           // true = печатаю, false = перестал
    onCall: (() -> Unit)? = null,               // CALL: null = кнопки звонка нет (группы, каналы)
    onProfile: () -> Unit,
    messages: List<Message>,
    onBack: () -> Unit,
    onSend: (String) -> Unit,
    // Голосовое: микрофон зажали, говорили и отпустили (base64 звука и длительность в мс).
    // Значения по умолчанию нет: если забыть подключить, Android Studio покажет ошибку.
    onSendVoice: (base64: String, durationMs: Long) -> Unit,
    // Фото: выбрали в галерее (base64 сжатого JPEG, ширина и высота в пикселях).
    onSendPhoto: (base64: String, width: Int, height: Int) -> Unit,
    onDeleteMessage: (String) -> Unit
) {
    var input by remember { mutableStateOf("") }
    var topMenu by remember { mutableStateOf(false) }
    var confirmLeave by remember { mutableStateOf(false) }
    var showSendBolts by remember { mutableStateOf(false) }   // NEW3: окно «Передать молнии»
    val listState = rememberLazyListState()

    // Первую загруженную историю принимаем за исходную: старые сообщения не запускают снег.
    val messageIds = remember(messages) { messages.map { it.id } }
    var knownMessageIds by remember { mutableStateOf(emptySet<String>()) }
    var hasLoadedInitialMessages by remember { mutableStateOf(false) }
    var incomingSnowIds by remember { mutableStateOf(emptySet<String>()) }
    var ownSendBaseline by remember { mutableStateOf<Set<String>?>(null) }
    val snowScope = rememberCoroutineScope()

    LaunchedEffect(messageIds) {
        val currentIds = messageIds.toSet()

        // Пока история ещё загружается, не считаем её старые сообщения новыми.
        if (!hasLoadedInitialMessages) {
            if (currentIds.isEmpty()) return@LaunchedEffect

            val baseline = ownSendBaseline
            val justSentIds = if (baseline != null) {
                messages.filter { it.id !in baseline && it.isMine }.map { it.id }.toSet()
            } else {
                emptySet()
            }

            knownMessageIds = currentIds
            hasLoadedInitialMessages = true

            if (justSentIds.isNotEmpty()) {
                incomingSnowIds = incomingSnowIds + justSentIds
                ownSendBaseline = null
                snowScope.launch {
                    delay(2300)
                    incomingSnowIds = incomingSnowIds - justSentIds
                }
            }
            return@LaunchedEffect
        }

        val addedIds = currentIds - knownMessageIds
        knownMessageIds = currentIds

        val baseline = ownSendBaseline
        val newMessages = messages.filter { it.id in addedIds }
        val snowIds = buildSet {
            addAll(newMessages.filter { !it.isMine }.map { it.id })
            if (baseline != null) {
                addAll(newMessages.filter { it.isMine && it.id !in baseline }.map { it.id })
            }
        }

        if (baseline != null && newMessages.any { it.isMine && it.id !in baseline }) {
            ownSendBaseline = null
        }

        if (snowIds.isNotEmpty()) {
            incomingSnowIds = incomingSnowIds + snowIds
            snowScope.launch {
                delay(2300)
                incomingSnowIds = incomingSnowIds - snowIds
            }
        }
    }

    StatusBarColor(Tg.bar())

    // Начали править сообщение: кладём его текст в поле ввода
    LaunchedEffect(editingMsg?.id) {
        if (editingMsg != null) input = editingMsg.text
    }

    // Lang.current в ключах: при смене языка подписи дат («Сегодня» / «Today») пересчитываются
    val rows = remember(messages, Lang.current) {
        val out = mutableListOf<Any>()
        var lastDay = ""
        messages.forEach { m ->
            val d = dayLabel(m.timestamp)
            if (d != lastDay) { out += d; lastDay = d }
            out += m
        }
        out
    }

    LaunchedEffect(rows.size) {
        if (rows.isNotEmpty()) listState.scrollToItem(rows.lastIndex)
    }

    // Нажали на цитату: прокручиваем к исходному сообщению (если оно ещё не удалено)
    val listScope = rememberCoroutineScope()
    val jumpTo: (String) -> Unit = { id ->
        val idx = rows.indexOfFirst { it is Message && it.id == id }
        if (idx >= 0) listScope.launch { listState.animateScrollToItem(idx) }
    }

    if (confirmLeave && onLeave != null) {
        AlertDialog(
            onDismissRequest = { confirmLeave = false },
            title = {
                Text(
                    if (isChannel) tr("Покинуть канал?", "Leave channel?")
                    else tr("Покинуть группу?", "Leave group?")
                )
            },
            text = {
                Text(
                    if (isChannel) tr(
                        "Вы выйдете, и этот канал пропадёт из вашего списка чатов.",
                        "You will leave, and this channel will disappear from your chat list."
                    ) else tr(
                        "Вы выйдете, и эта группа пропадёт из вашего списка чатов.",
                        "You will leave, and this group will disappear from your chat list."
                    )
                )
            },
            confirmButton = {
                TextButton(onClick = { confirmLeave = false; onLeave() }) {
                    Text(tr("Покинуть", "Leave"))
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmLeave = false }) { Text(tr("Отмена", "Cancel")) }
            }
        )
    }

    // NEW3: окно «Передать молнии» (SendBoltsDialog лежит в BoltTransfer.kt)
    if (showSendBolts && onSendBolts != null) {
        SendBoltsDialog(
            balance = myBolts,
            toName = name,
            onSend = { amount ->
                showSendBolts = false
                onSendBolts(amount)
            },
            onDismiss = { showSendBolts = false }
        )
    }

    Box(Modifier.fillMaxSize()) {
        // Обои лежат под всем экраном и не сжимаются клавиатурой
        WallpaperBackground(settings, Tg.chatBg(), Modifier.fillMaxSize())

        Scaffold(
            modifier = Modifier.imePadding(),
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Tg.bar(),
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White,
                        actionIconContentColor = Color.White
                    ),
                    title = {
                        Row(
                            // У «Заметок» профиля нет: нажатие на шапку ничего не делает
                            modifier = Modifier.clickable(enabled = !isSaved, onClick = onProfile),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (isSaved) SavedAvatar(40.dp) else Avatar(name, 40.dp, photo)
                            Spacer(Modifier.width(10.dp))
                            Column {
                                Text(
                                    name,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 17.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                // Под ником: «в сети» / «был(а) в ...» / «печатает…»
                                if (!isSaved) subtitle?.invoke()
                            }
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, tr("Назад", "Back"))
                        }
                    },
                    actions = {
                        // CALL: кнопка звонка слева от трёх точек (только в личных чатах)
                        if (isMember && onCall != null && !isSaved) {
                            IconButton(onClick = onCall) {
                                Icon(Icons.Filled.Call, tr("Позвонить", "Call"))
                            }
                        }
                        // Меню «⋮»: уведомления (все чаты), «Подарить подарок», «Продать подарок»
                        // и «Передать молнии» (личные чаты) и «Покинуть» (группы и каналы).
                        // В «Заметках» меню нет: ни выключить уведомления, ни покинуть
                        if (isMember && !isSaved &&
                            (onToggleMute != null || onLeave != null ||
                                    onGiveGift != null || onTrade != null || onSendBolts != null)
                        ) {
                            Box {
                                IconButton(onClick = { topMenu = true }) {
                                    Icon(Icons.Filled.MoreVert, tr("Ещё", "More"))
                                }
                                DropdownMenu(expanded = topMenu, onDismissRequest = { topMenu = false }) {
                                    if (onToggleMute != null) {
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    if (muted) tr("Включить уведомления", "Unmute notifications")
                                                    else tr("Отключить уведомления", "Mute notifications")
                                                )
                                            },
                                            onClick = { topMenu = false; onToggleMute() }
                                        )
                                    }
                                    // NEW: открывает окно со своими подарками, выбранный уходит другу
                                    if (onGiveGift != null) {
                                        DropdownMenuItem(
                                            text = { Text(tr("Подарить подарок", "Send a gift")) },
                                            leadingIcon = { Icon(Icons.Filled.CardGiftcard, null) },
                                            onClick = { topMenu = false; onGiveGift() }
                                        )
                                    }
                                    // NEW2: окно «Продать или купить подарок»
                                    if (onTrade != null) {
                                        DropdownMenuItem(
                                            text = { Text(tr("Продать подарок", "Sell a gift")) },
                                            leadingIcon = { Icon(Icons.Filled.SwapHoriz, null) },
                                            onClick = { topMenu = false; onTrade() }
                                        )
                                    }
                                    // NEW3: окно «Передать молнии» (сумма, баланс, быстрые кнопки)
                                    if (onSendBolts != null) {
                                        DropdownMenuItem(
                                            text = { Text(tr("Передать молнии", "Send bolts")) },
                                            leadingIcon = {
                                                Box(Modifier.size(24.dp), contentAlignment = Alignment.Center) {
                                                    Image(
                                                        painter = painterResource(R.drawable.bolt),
                                                        contentDescription = null,
                                                        modifier = Modifier
                                                            .requiredSize(24.dp)
                                                            .graphicsLayer(scaleX = 4f, scaleY = 4f)
                                                    )
                                                }
                                            },
                                            onClick = { topMenu = false; showSendBolts = true }
                                        )
                                    }
                                    if (onLeave != null) {
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    if (isChannel) tr("Покинуть канал", "Leave channel")
                                                    else tr("Покинуть группу", "Leave group")
                                                )
                                            },
                                            onClick = { topMenu = false; confirmLeave = true }
                                        )
                                    }
                                }
                            }
                        }
                    }
                )
            },
            bottomBar = {
                if (!isMember) {
                    // Канал открыт для просмотра — предлагаем вступить
                    Surface(color = Tg.listBg(), shadowElevation = 2.dp) {
                        Button(
                            onClick = onJoin,
                            modifier = Modifier
                                .fillMaxWidth()
                                .navigationBarsPadding()
                                .padding(12.dp)
                        ) {
                            Text(tr("Вступить", "Join"))
                        }
                    }
                } else if (!canWrite) {
                    Surface(color = Tg.listBg(), shadowElevation = 2.dp) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .navigationBarsPadding()
                                .height(48.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                tr(
                                    "Писать в канал может только владелец",
                                    "Only the owner can post in this channel"
                                ),
                                color = Tg.secondary(),
                                fontSize = 14.sp
                            )
                        }
                    }
                } else {
                    Surface(
                        modifier = Modifier.navigationBarsPadding().padding(horizontal = 8.dp, vertical = 6.dp),
                        shape = RoundedCornerShape(28.dp), color = Tg.listBg(),
                        border = BorderStroke(0.5.dp, Tg.divider()), shadowElevation = 3.dp
                    ) {
                        Column {
                            // Над полем ввода: на что отвечаем (с крестиком отмены)
                            if (editingMsg != null) {
                                EditBar(editingMsg) { onCancelEdit(); input = "" }
                            } else if (replyingTo != null) {
                                ReplyBar(replyingTo, onCancelReply)
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 10.dp, end = 5.dp, top = 5.dp, bottom = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 44.dp)
                                        .padding(horizontal = 9.dp),
                                    contentAlignment = Alignment.CenterStart
                                ) {
                                    if (input.isEmpty()) {
                                        Text(
                                            tr("Сообщение", "Message"),
                                            color = Tg.secondary(),
                                            fontSize = 17.sp
                                        )
                                    }
                                    BasicTextField(
                                        value = input,
                                        // Печатаю: сообщаем собеседнику (пустое поле = перестал).
                                        // В «Заметках» собеседника нет, статус не шлём
                                        onValueChange = {
                                            input = it
                                            if (!isSaved) onTyping(it.isNotBlank())
                                        },
                                        maxLines = 6,
                                        textStyle = TextStyle(color = Tg.text(), fontSize = 17.sp),
                                        cursorBrush = SolidColor(Tg.accent()),
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                                if (input.isNotBlank()) {
                                    Box {
                                        IconButton(
                                            modifier = Modifier.size(48.dp).background(pulseGradient, CircleShape),
                                            onClick = {
                                                if (editingMsg == null) ownSendBaseline = messageIds.toSet()
                                                onSend(input.trim())
                                                input = ""
                                                if (!isSaved) onTyping(false)
                                            }
                                        ) {
                                            Crossfade(editingMsg != null, label = "composerAction") { edit ->
                                                Icon(
                                                    if (edit) Icons.Filled.Check else Icons.AutoMirrored.Filled.Send,
                                                    if (edit) tr("Сохранить", "Save") else tr("Отправить", "Send"),
                                                    tint = Color.White, modifier = Modifier.size(22.dp)
                                                )
                                            }
                                        }
                                    }
                                } else if (editingMsg == null) {
                                    // Поле пустое: рядом фото (галерея) и микрофон.
                                    // Фото: выбрал и оно ушло. Микрофон: зажал, говоришь, отпустил.
                                    PhotoPickButton(
                                        tint = Tg.secondary(),
                                        onPicked = onSendPhoto
                                    )
                                    VoiceRecordButton(
                                        onRecorded = onSendVoice,
                                        modifier = Modifier.padding(start = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        ) { padding ->
            Column(Modifier.padding(padding).fillMaxSize()) {
                // Закреплённое сообщение под шапкой: нажатие прокручивает к нему
                if (pinnedId.isNotEmpty()) {
                    PinnedBar(
                        name = pinnedName,
                        text = pinnedText,
                        onClick = { jumpTo(pinnedId) },
                        onUnpin = onUnpin
                    )
                }
                if (rows.isEmpty()) {
                    Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            if (isSaved) tr(
                                "Пишите сюда заметки, ссылки и фото",
                                "Save notes, links and photos here"
                            ) else tr("Здесь пока нет сообщений…", "No messages here yet…"),
                            color = Tg.bubbleText(),
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .background(Tg.theirBubble())
                                .padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                } else {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        itemsIndexed(
                            rows,
                            key = { _, it -> if (it is Message) "msg_${it.id}" else "day_$it" }
                        ) { i, row ->
                            if (row is Message) {
                                Box(Modifier.fillMaxWidth()) {
                                // Подарок: рисуем карточкой по центру, без обычного пузыря
                                val giftItem = if (row.gift.isNotEmpty()) giftById(row.gift) else null
                                if (row.boltTransfer.isNotEmpty()) {
                                    // NEW3: перевод молний: карточка по центру
                                    BoltTransferMessage(
                                        message = row,
                                        otherName = name,
                                        canDelete = canDelete(row)
                                    ) { onDeleteMessage(row.id) }
                                } else if (giftItem != null) {
                                    GiftMessage(
                                        gift = giftItem,
                                        message = row,
                                        otherName = name,
                                        canDelete = canDelete(row),
                                        snowBurst = row.id in incomingSnowIds
                                    ) { onDeleteMessage(row.id) }
                                } else {
                                    val prev = rows.getOrNull(i - 1)
                                    // Подряд от одного человека — плотнее, от другого — больший отступ
                                    val gap = if (prev is Message && prev.isMine == row.isMine) 0.dp else 6.dp
                                    Box(Modifier.padding(top = gap)) {
                                        SwipeToReply(
                                            enabled = onReply != null,
                                            onReply = { onReply?.invoke(row) }
                                        ) {
                                            MessageBubble(
                                                message = row,
                                                // Аватарка, имя и значки над первым сообщением в серии.
                                                // В «Заметках» все сообщения мои — подпись не нужна
                                                header = if (!isSaved &&
                                                    (prev !is Message || prev.senderUid != row.senderUid)
                                                )
                                                    SenderHeader(
                                                        name = row.senderName.ifBlank { "?" },
                                                        photo = senderPhoto(row.senderUid),
                                                        badges = senderBadges(row.senderUid)
                                                    )
                                                else null,
                                                canDelete = canDelete(row),
                                                textSize = settings.textSize,
                                                cornerRadius = settings.cornerRadius,
                                                onReply = onReply?.let { f -> { f(row) } },
                                                onEdit = if (onEdit != null && canEdit(row)) ({ onEdit(row) }) else null,
                                                pinned = row.id == pinnedId,
                                                onPin = onPin?.let { f -> { f(row) } },
                                                onUnpin = onUnpin,
                                                onQuoteClick = jumpTo,
                                                snowBurst = row.id in incomingSnowIds
                                            ) { onDeleteMessage(row.id) }
                                        }
                                    }
                                }
                                }
                            } else {
                                DateChip(row as String)
                            }
                        }
                    }
                }
            }
        }
    }
}

// Частицы снега разлетаются из центра пузыря или кнопки отправки.
@Composable
private fun SnowflakeBurst(
    modifier: Modifier = Modifier,
    spreadX: Float = 1.45f,
    spreadY: Float = 2.1f
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        progress.animateTo(1f, animationSpec = tween(1900))
    }

    Box(modifier) {
        Canvas(
            Modifier
                .matchParentSize()
                .graphicsLayer(
                    scaleX = spreadX,
                    scaleY = spreadY,
                    clip = false
                )
        ) {
            val t = progress.value
            val centerX = size.width / 2f
            val centerY = size.height / 2f
            val fade = 1f - ((t - 0.68f) / 0.32f).coerceIn(0f, 1f)

            // Много мелких снежинок-точек разлетаются во все стороны.
            repeat(46) { index ->
                val angle = index * 2.3999632f
                val variation = ((index * 17) % 23) / 23f
                val distance = size.minDimension * (0.18f + variation * 0.95f) * t
                val drift = ((index % 7) - 3) * size.minDimension * 0.035f * t
                val x = centerX + kotlin.math.cos(angle) * distance + drift
                val y = centerY + kotlin.math.sin(angle) * distance + t * size.minDimension * 0.12f
                val radius = (1.1f + (index % 4) * 0.55f) * density
                val tint = if (index % 3 == 0) Color(0xFFBDEBFF) else Color.White

                drawCircle(
                    color = tint.copy(alpha = fade * (0.72f + (index % 4) * 0.07f)),
                    radius = radius,
                    center = Offset(x, y)
                )
            }
        }
    }
}

// Подарок в чате: карточка по центру, как служебное сообщение в Telegram.
// Долгое нажатие открывает меню «Удалить» (если удалять можно).
// NEW2: сообщения с id «o_...» — это предложение продать или купить подарок,
// у них карточка с кнопками «Принять» и «Отклонить» (ChatOfferCard в GiftTrade.kt).
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun GiftMessage(
    gift: Gift,
    message: Message,
    otherName: String,
    canDelete: Boolean,
    snowBurst: Boolean = false,
    onDelete: () -> Unit
) {
    var menu by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier.combinedClickable(
                onClick = {},
                onLongClick = { if (canDelete) menu = true }
            )
        ) {
            if (message.id.startsWith("o_")) {
                ChatOfferCard(
                    gift = gift,
                    messageId = message.id,
                    // В личном чате тот, кому прислали предложение, видит имя собеседника
                    senderName = message.senderName.ifBlank { otherName },
                    isMine = message.isMine
                )
            } else {
                ChatGiftCard(
                    gift = gift,
                    messageId = message.id,
                    note = message.text,
                    // В личном чате получатель видит имя собеседника, это и есть отправитель
                    senderName = message.senderName.ifBlank { otherName },
                    isMine = message.isMine
                )
            }
            // Снег появляется только при новом реально полученном подарке.
            if (snowBurst && !message.isMine && !message.id.startsWith("o_")) {
                SnowflakeBurst(Modifier.matchParentSize(), spreadX = 1.8f, spreadY = 2.2f)
            }
            DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                DropdownMenuItem(
                    text = { Text(tr("Удалить", "Delete")) },
                    leadingIcon = { Icon(Icons.Filled.Delete, null) },
                    onClick = { menu = false; onDelete() }
                )
            }
        }
    }
}

// NEW3: слово «молния» в правильной форме (1 молния, 2 молнии, 5 молний)
private fun boltsWord(n: Long): String {
    val m100 = n % 100
    val m10 = n % 10
    return when {
        m100 in 11..14 -> "молний"
        m10 == 1L -> "молния"
        m10 in 2..4 -> "молнии"
        else -> "молний"
    }
}

// NEW3: перевод молний в чате: карточка по центру, как у подарка.
// Перед показом сверяем сообщение с записью в boltTransfers: если суммы или отправителя
// там нет или они другие, это подделка, и вместо суммы показываем предупреждение.
// Долгое нажатие открывает меню «Удалить» (если удалять можно).
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun BoltTransferMessage(
    message: Message,
    otherName: String,
    canDelete: Boolean,
    onDelete: () -> Unit
) {
    var menu by remember { mutableStateOf(false) }
    var invalid by remember(message.boltTransfer) { mutableStateOf(false) }

    LaunchedEffect(message.boltTransfer) {
        FirebaseFirestore.getInstance()
            .collection("boltTransfers").document(message.boltTransfer)
            .get()
            .addOnSuccessListener { d ->
                val ok = d.exists() &&
                        d.getString("from") == message.senderUid &&
                        d.getLong("amount") == message.bolts
                if (!ok) invalid = true
            }
    }

    val who = message.senderName.ifBlank { otherName }
    val title = if (message.isMine) tr("Вы передали", "You sent")
    else tr("$who передал(а) вам", "$who sent you")
    val amountText = tr(
        "${message.bolts} ${boltsWord(message.bolts)}",
        "${message.bolts} bolts"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier.combinedClickable(
                onClick = {},
                onLongClick = { if (canDelete) menu = true }
            )
        ) {
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(18.dp))
                    .background(Tg.theirBubble())
                    .padding(horizontal = 26.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (invalid) {
                    Text(
                        tr("Перевод не подтверждён", "Transfer not verified"),
                        color = Tg.secondary(),
                        fontSize = 14.sp
                    )
                } else {
                    Text("⚡", fontSize = 32.sp)
                    Spacer(Modifier.height(2.dp))
                    Text(title, color = Tg.secondary(), fontSize = 13.sp)
                    Text(
                        amountText,
                        color = Tg.text(),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    formatTime(message.timestamp),
                    color = Tg.secondary(),
                    fontSize = 11.sp
                )
            }
            DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                DropdownMenuItem(
                    text = { Text(tr("Удалить", "Delete")) },
                    leadingIcon = { Icon(Icons.Filled.Delete, null) },
                    onClick = { menu = false; onDelete() }
                )
            }
        }
    }
}

@Composable
fun DateChip(text: String) {
    Box(Modifier.fillMaxWidth().padding(vertical = 6.dp), contentAlignment = Alignment.Center) {
        Text(
            text,
            fontSize = 13.sp,
            color = Color.White,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .clip(RoundedCornerShape(14.dp))
                .background(Color.Black.copy(alpha = 0.3f))
                .padding(horizontal = 10.dp, vertical = 3.dp)
        )
    }
}

// Свайп сообщения влево = ответить (как в Telegram): пузырь тянется за пальцем,
// справа проявляется значок ответа, на пороге срабатывает вибрация
@Composable
private fun SwipeToReply(
    enabled: Boolean,
    onReply: () -> Unit,
    content: @Composable () -> Unit
) {
    val density = LocalDensity.current
    val threshold = with(density) { 56.dp.toPx() }   // сколько нужно протянуть
    val maxDrag = with(density) { 80.dp.toPx() }     // дальше не тянется
    val offset = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current
    val currentOnReply by rememberUpdatedState(onReply)
    var fired by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (enabled) Modifier.pointerInput(Unit) {
                    detectHorizontalDragGestures(
                        onDragStart = { fired = false },
                        onDragEnd = { scope.launch { offset.animateTo(0f, spring()) } },
                        onDragCancel = { scope.launch { offset.animateTo(0f, spring()) } },
                        onHorizontalDrag = { change, dx ->
                            change.consume()
                            // Тянем только влево
                            val next = (offset.value + dx).coerceIn(-maxDrag, 0f)
                            scope.launch { offset.snapTo(next) }
                            if (!fired && -next >= threshold) {
                                fired = true
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                currentOnReply()
                            }
                        }
                    )
                } else Modifier
            )
    ) {
        // Значок ответа проявляется по мере свайпа
        val progress = (-offset.value / threshold).coerceIn(0f, 1f)
        Icon(
            Icons.AutoMirrored.Filled.Reply, null,
            tint = Color.White,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 14.dp)
                .size(22.dp)
                .graphicsLayer {
                    alpha = progress
                    scaleX = 0.6f + 0.4f * progress
                    scaleY = 0.6f + 0.4f * progress
                }
        )
        Box(Modifier.offset { IntOffset(offset.value.roundToInt(), 0) }) { content() }
    }
}

// Цитата внутри пузыря: кому и что отвечаем. Нажатие — прыжок к исходному сообщению
@Composable
private fun ReplyQuote(
    name: String,
    text: String,
    mine: Boolean,
    onClick: () -> Unit
) {
    val bar = if (mine) Tg.tick() else Tg.accent()
    Row(
        modifier = Modifier
            .padding(bottom = 4.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(bar.copy(alpha = 0.14f))
            .clickable(onClick = onClick)
            .height(IntrinsicSize.Min)
    ) {
        Box(
            Modifier
                .width(3.dp)
                .fillMaxHeight()
                .background(bar)
        )
        Column(Modifier.padding(horizontal = 8.dp, vertical = 3.dp)) {
            Text(
                name.ifBlank { "?" },
                color = bar,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text.ifBlank { tr("Сообщение", "Message") },
                color = Tg.bubbleText().copy(alpha = 0.85f),
                fontSize = 13.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

// Полоска над полем ввода: «Ответ для …» и крестик отмены
@Composable
private fun ReplyBar(message: Message, onCancel: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, top = 6.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.AutoMirrored.Filled.Reply, null,
            tint = Tg.accent(),
            modifier = Modifier.size(22.dp)
        )
        Spacer(Modifier.width(10.dp))
        Box(
            Modifier
                .width(3.dp)
                .height(34.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Tg.accent())
        )
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text(
                tr("Ответ для ", "Reply to ") + message.senderName.ifBlank { "?" },
                color = Tg.accent(),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                // У голосового вместо текста «🎤 Голосовое сообщение», у фото «📷 Фото»
                message.preview(),
                color = Tg.secondary(),
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        IconButton(onClick = onCancel) {
            Icon(Icons.Filled.Close, tr("Отменить ответ", "Cancel reply"), tint = Tg.secondary())
        }
    }
}

// Полоска над полем ввода: «Изменить сообщение» и крестик отмены
@Composable
private fun EditBar(message: Message, onCancel: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, top = 6.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Filled.Edit, null, tint = Tg.accent(), modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(10.dp))
        Box(
            Modifier
                .width(3.dp)
                .height(34.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Tg.accent())
        )
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text(
                tr("Изменить сообщение", "Edit message"),
                color = Tg.accent(),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                message.text,
                color = Tg.secondary(),
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        IconButton(onClick = onCancel) {
            Icon(Icons.Filled.Close, tr("Отменить", "Cancel"), tint = Tg.secondary())
        }
    }
}

// Закреплённое сообщение под шапкой чата
@Composable
private fun PinnedBar(
    name: String,
    text: String,
    onClick: () -> Unit,
    onUnpin: (() -> Unit)?
) {
    Surface(color = Tg.listBg(), shadowElevation = 2.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(start = 12.dp, top = 6.dp, bottom = 6.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .width(3.dp)
                    .height(34.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(Tg.accent())
            )
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    tr("Закреплённое сообщение", "Pinned message") +
                            if (name.isNotBlank()) " · $name" else "",
                    color = Tg.accent(),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text.ifBlank { tr("Сообщение", "Message") },
                    color = Tg.text(),
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (onUnpin != null) {
                IconButton(onClick = onUnpin) {
                    Icon(Icons.Filled.Close, tr("Открепить", "Unpin"), tint = Tg.secondary())
                }
            } else {
                Icon(
                    Icons.Filled.PushPin, null,
                    tint = Tg.secondary(),
                    modifier = Modifier.padding(end = 12.dp).size(18.dp)
                )
            }
        }
    }
}

// Подпись над сообщением: аватарка, имя и значки отправителя.
// Значки рисует BadgeRow из Badges.kt (те же, что в профиле).
data class SenderHeader(
    val name: String,
    val photo: String = "",
    val badges: List<String> = emptyList()
)

// Голосовое внутри обычного пузыря: кнопка play/pause, полоска прогресса и время.
// Звук скачивается при первом нажатии (VoicePlayer из VoiceMessages.kt).
@Composable
private fun VoiceContent(voiceId: String, durationMs: Long, mine: Boolean) {
    val ctx = LocalContext.current
    val playing = VoicePlayer.playingId == voiceId
    val loading = VoicePlayer.loadingId == voiceId
    var progress by remember { mutableFloatStateOf(0f) }
    var posMs by remember { mutableLongStateOf(0L) }

    // Прогресс обновляется через delay, а не через системный аниматор,
    // поэтому на телефоне с выключенными анимациями тоже работает
    LaunchedEffect(playing) {
        if (!playing) {
            progress = 0f
            posMs = 0L
            return@LaunchedEffect
        }
        while (true) {
            val p = VoicePlayer.positionMs().toLong()
            posMs = p
            progress = (p / durationMs.coerceAtLeast(1L).toFloat()).coerceIn(0f, 1f)
            delay(100)
        }
    }

    val accent = if (mine) Tg.tick() else Tg.accent()

    Row(
        modifier = Modifier.width(210.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(pulseGradient)
                .clickable { VoicePlayer.toggle(ctx, voiceId) },
            contentAlignment = Alignment.Center
        ) {
            if (loading) {
                CircularProgressIndicator(Modifier.size(22.dp), color = Color.White, strokeWidth = 2.dp)
            } else {
                Icon(if (playing) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    if (playing) tr("Пауза", "Pause") else tr("Воспроизвести", "Play"),
                    tint = Color.White, modifier = Modifier.size(26.dp))
            }
        }

        Spacer(Modifier.width(10.dp))

        Column(Modifier.weight(1f)) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(accent.copy(alpha = 0.28f))
            ) {
                Box(
                    Modifier
                        .fillMaxWidth(progress)
                        .height(4.dp)
                        .background(accent)
                )
            }
            Spacer(Modifier.height(5.dp))
            Text(
                formatVoiceTime(if (playing) posMs else durationMs),
                color = if (mine) Tg.meta() else Tg.secondary(),
                fontSize = 12.sp
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MessageBubble(
    message: Message,
    header: SenderHeader? = null,
    canDelete: Boolean = message.isMine,
    textSize: Float = DEFAULT_TEXT_SIZE,
    cornerRadius: Float = DEFAULT_CORNER,
    onReply: (() -> Unit)? = null,              // null = пункта «Ответить» нет
    onEdit: (() -> Unit)? = null,               // null = пункта «Изменить» нет
    pinned: Boolean = false,                    // это сообщение закреплено
    onPin: (() -> Unit)? = null,                // null = пункта «Закрепить» нет
    onUnpin: (() -> Unit)? = null,              // null = пункта «Открепить» нет
    onQuoteClick: (String) -> Unit = {},        // нажали на цитату (id исходного сообщения)
    snowBurst: Boolean = false,
    onDelete: () -> Unit
) {
    var menu by remember { mutableStateOf(false) }
    val clipboard = LocalClipboardManager.current
    val mine = message.isMine
    val isVoice = message.voiceId.isNotEmpty()
    val isPhoto = message.photoId.isNotEmpty()

    // «Хвостик» у нижнего угла остаётся маленьким, остальные углы — по настройке
    val r = cornerRadius.dp
    val tail = minOf(cornerRadius, 4f).dp
    val shape = if (mine) {
        RoundedCornerShape(topStart = r, topEnd = r, bottomEnd = tail, bottomStart = r)
    } else {
        RoundedCornerShape(topStart = r, topEnd = r, bottomEnd = r, bottomStart = tail)
    }

    // Метка «изм.» / «edited» на текущем языке
    val editedLabel = tr("изм. ", "edited ")

    // Сколько неразрывных пробелов нужно, чтобы освободить место под время (и галочку)
    val reserve = ceil(
        ((if (mine) 52f else 36f) +
                (if (message.edited) (if (Lang.current == AppLang.EN) 40f else 28f) else 0f) +
                (if (pinned) 14f else 0f)) /
                (textSize * 0.28f)
    ).toInt()

    // Цвет ссылок под цвет пузыря
    val linkColor = if (mine) Tg.tick() else Tg.accent()
    val bubbleColor = if (mine) Tg.myBubble() else Tg.theirBubble()
    val bubbleBrush = remember(mine, bubbleColor) {
        val end = if (mine) androidx.compose.ui.graphics.lerp(bubbleColor, Color(0xFF199DD1), .10f) else bubbleColor
        Brush.linearGradient(listOf(bubbleColor, end))
    }

    Row(
        modifier = Modifier.fillMaxWidth().padding(start = if (mine) 28.dp else 0.dp, end = if (mine) 0.dp else 28.dp),
        horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start
    ) {
        Box {
            Box(
                modifier = Modifier
                    .widthIn(max = 368.dp)
                    .clip(shape)
                    .background(bubbleBrush)
                    .combinedClickable(onClick = {}, onLongClick = { menu = true })
                    .animateContentSize()
                    .padding(start = 13.dp, end = 11.dp, top = 9.dp, bottom = 8.dp)
            ) {
                Column {
                    if (header != null) {
                        Row(
                            modifier = Modifier.padding(bottom = 3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Avatar(header.name, 22.dp, header.photo)
                            Spacer(Modifier.width(6.dp))
                            Text(
                                header.name,
                                // У своих сообщений цвет мягче, чтобы читалось на синем пузыре
                                color = if (mine) Tg.tick() else Tg.accent(),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false)
                            )
                            // Значки: галочка, корона, </>, TESTER, медаль «1»
                            if (header.badges.isNotEmpty()) {
                                Spacer(Modifier.width(4.dp))
                                BadgeRow(header.badges, size = 18.dp)
                            }
                        }
                    }
                    // Если это ответ, сверху показываем цитату исходного сообщения
                    if (message.replyId.isNotEmpty()) {
                        ReplyQuote(
                            name = message.replyName,
                            text = message.replyText,
                            mine = mine,
                            onClick = { onQuoteClick(message.replyId) }
                        )
                    }
                    if (isPhoto) {
                        // Фото: превью грузится само, нажатие открывает на весь экран
                        PhotoBubble(
                            photoId = message.photoId,
                            width = message.photoW,
                            height = message.photoH,
                            mine = mine
                        )
                        // Место под время и галочку в правом нижнем углу
                        Spacer(Modifier.height(14.dp))
                    } else if (isVoice) {
                        // Голосовое сообщение: play, полоска и длительность
                        VoiceContent(message.voiceId, message.voiceMs, mine)
                        // Место под время и галочку в правом нижнем углу
                        Spacer(Modifier.height(14.dp))
                    } else {
                        // Ссылки в тексте кликабельны; пробелы под время дописываются после них
                        LinkifiedText(
                            text = message.text,
                            trailing = "\u00A0".repeat(reserve),
                            color = Tg.bubbleText(),
                            linkColor = linkColor,
                            fontSize = textSize.sp
                        )
                    }
                }
                Row(
                    modifier = Modifier.align(Alignment.BottomEnd),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (pinned) {
                        Icon(
                            Icons.Filled.PushPin, null,
                            tint = if (mine) Tg.meta() else Tg.secondary(),
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(Modifier.width(3.dp))
                    }
                    if (message.edited) {
                        Text(
                            editedLabel,
                            color = if (mine) Tg.meta() else Tg.secondary(),
                            fontSize = 11.sp
                        )
                    }
                    Text(
                        formatTime(message.timestamp),
                        color = if (mine) Tg.meta() else Tg.secondary(),
                        fontSize = 11.sp
                    )
                    if (mine) {
                        Spacer(Modifier.width(3.dp))
                        // Статус доставки: часики → одна галочка → две галочки
                        when (message.status) {
                            MsgStatus.SENDING -> Icon(
                                Icons.Filled.Schedule,
                                tr("Отправляется", "Sending"),
                                tint = Tg.meta(),
                                modifier = Modifier.size(13.dp)
                            )
                            MsgStatus.SENT -> Icon(
                                Icons.Filled.Check,
                                tr("Отправлено", "Sent"),
                                tint = Tg.tick(),
                                modifier = Modifier.size(14.dp)
                            )
                            MsgStatus.READ -> Icon(
                                Icons.Filled.DoneAll,
                                tr("Прочитано", "Read"),
                                tint = Tg.tick(),
                                modifier = Modifier.size(15.dp)
                            )
                        }
                    }
                }
            }
            if (snowBurst) {
                SnowflakeBurst(Modifier.matchParentSize())
            }
            DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                if (onReply != null) {
                    DropdownMenuItem(
                        text = { Text(tr("Ответить", "Reply")) },
                        leadingIcon = { Icon(Icons.AutoMirrored.Filled.Reply, null) },
                        onClick = { menu = false; onReply() }
                    )
                }
                // У голосового и фото нечего копировать
                if (!isVoice && !isPhoto) {
                    DropdownMenuItem(
                        text = { Text(tr("Копировать", "Copy")) },
                        leadingIcon = { Icon(Icons.Filled.ContentCopy, null) },
                        onClick = { clipboard.setText(AnnotatedString(message.text)); menu = false }
                    )
                }
                // Править можно только свои текстовые сообщения
                if (onEdit != null && !isPhoto && !isVoice) {
                    DropdownMenuItem(
                        text = { Text(tr("Изменить", "Edit")) },
                        leadingIcon = { Icon(Icons.Filled.Edit, null) },
                        onClick = { menu = false; onEdit() }
                    )
                }
                if (pinned && onUnpin != null) {
                    DropdownMenuItem(
                        text = { Text(tr("Открепить", "Unpin")) },
                        leadingIcon = { Icon(Icons.Filled.PushPin, null) },
                        onClick = { menu = false; onUnpin() }
                    )
                } else if (!pinned && onPin != null) {
                    DropdownMenuItem(
                        text = { Text(tr("Закрепить", "Pin")) },
                        leadingIcon = { Icon(Icons.Filled.PushPin, null) },
                        onClick = { menu = false; onPin() }
                    )
                }
                // Кому можно удалять, решает ViewModel (canDelete)
                if (canDelete) {
                    DropdownMenuItem(
                        text = { Text(tr("Удалить", "Delete")) },
                        leadingIcon = { Icon(Icons.Filled.Delete, null) },
                        onClick = { menu = false; onDelete() }
                    )
                }
            }
        }
    }
}
