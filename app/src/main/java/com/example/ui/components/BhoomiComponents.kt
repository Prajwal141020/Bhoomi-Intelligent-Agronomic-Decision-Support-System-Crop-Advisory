package com.example.ui.components

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.remote.ApiConnectionState
import com.example.ui.localization.AppLanguage
import com.example.ui.localization.LocalAppLanguage
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.navigation.Screen
import com.example.ui.navigation.bottomNavScreens
import com.example.ui.theme.*
import java.util.Locale

@Composable
fun rememberBhoomiTts(language: AppLanguage = LocalAppLanguage.current): (String) -> Unit {
    val context = LocalContext.current
    var ttsInstance by remember { mutableStateOf<TextToSpeech?>(null) }
    var isReady by remember { mutableStateOf(false) }

    DisposableEffect(context) {
        var engine: TextToSpeech? = null
        engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                isReady = true
            }
        }
        ttsInstance = engine
        onDispose {
            try {
                engine.stop()
                engine.shutdown()
            } catch (_: Exception) {
            }
        }
    }

    return remember(ttsInstance, isReady, language) {
        { textToSpeak: String ->
            val engine = ttsInstance
            if (engine != null && isReady && textToSpeak.isNotBlank()) {
                try {
                    val targetLocale = when (language) {
                        AppLanguage.KANNADA -> Locale("kn", "IN")
                        AppLanguage.HINDI -> Locale("hi", "IN")
                        AppLanguage.ENGLISH -> Locale("en", "IN")
                    }
                    val result = engine.setLanguage(targetLocale)
                    if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                        engine.setLanguage(Locale.US)
                    }
                    engine.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, "bhoomi_tts_${System.currentTimeMillis()}")
                } catch (_: Exception) {
                }
            }
        }
    }
}

@Composable
fun TtsSpeakButton(
    textToSpeak: String,
    enabled: Boolean = true,
    label: String? = null,
    modifier: Modifier = Modifier
) {
    if (!enabled) return
    val strings = LocalBhoomiStrings.current
    val speak = rememberBhoomiTts()
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = BhoomiGreenSurface,
        border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.25f)),
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable { speak(textToSpeak) }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                contentDescription = label ?: strings.listenAudioLabel,
                tint = BhoomiGreenPrimary,
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = label ?: strings.listenAudioLabel,
                style = MaterialTheme.typography.labelSmall,
                color = BhoomiGreenPrimary,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BhoomiTopBar(
    title: String,
    showBack: Boolean = false,
    onBackClick: () -> Unit = {},
    onMenuClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    unreadCount: Int = 0,
    unreadNotificationsCount: Int = unreadCount,
    isBackendOnline: Boolean = false,
    connectionState: ApiConnectionState? = null,
    onStatusClick: () -> Unit = {}
) {
    val strings = LocalBhoomiStrings.current
    val online = connectionState == ApiConnectionState.CONNECTED || isBackendOnline
    val badgeCount = maxOf(unreadCount, unreadNotificationsCount)

    TopAppBar(
        title = {
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { onStatusClick() }
                ) {
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(if (online) Color(0xFF81C784) else BhoomiGoldAccent)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = if (online) strings.cloudSyncActive else strings.offlineReadyStatus,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.90f),
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        },
        navigationIcon = {
            if (showBack) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.testTag("topbar_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = strings.backButton,
                        tint = Color.White
                    )
                }
            } else {
                IconButton(
                    onClick = onMenuClick,
                    modifier = Modifier.testTag("topbar_menu_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = strings.openNavigationDrawer,
                        tint = Color.White
                    )
                }
            }
        },
        actions = {
            IconButton(
                onClick = onNotificationClick,
                modifier = Modifier.testTag("topbar_notifications_button")
            ) {
                BadgedBox(
                    badge = {
                        if (badgeCount > 0) {
                            Badge(
                                containerColor = BhoomiGoldAccent,
                                contentColor = BhoomiTextPrimary
                            ) {
                                Text(text = badgeCount.toString(), fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = strings.notificationsTitle,
                        tint = Color.White
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = BhoomiGreenPrimary,
            titleContentColor = Color.White
        )
    )
}

@Composable
fun BhoomiBottomBar(
    currentScreen: Screen,
    onNavigate: (Screen) -> Unit
) {
    val strings = LocalBhoomiStrings.current
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        bottomNavScreens.forEach { screen ->
            val isSelected = currentScreen.route == screen.route
            val localizedTabTitle = when (screen.route) {
                Screen.Dashboard.route -> strings.navHome
                Screen.MarketAnalysis.route -> strings.navMarket
                Screen.Suitability.route -> strings.navSuitability
                Screen.CultivationBlueprint.route -> strings.navBlueprint
                Screen.Pathology.route -> strings.navPathology
                else -> strings.getScreenTitle(screen.route)
            }
            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavigate(screen) },
                icon = {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = localizedTabTitle
                    )
                },
                label = {
                    Text(
                        text = localizedTabTitle,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = BhoomiGreenPrimary,
                    selectedTextColor = BhoomiGreenPrimary,
                    indicatorColor = BhoomiGreenSurface,
                    unselectedIconColor = BhoomiTextSecondary,
                    unselectedTextColor = BhoomiTextSecondary
                ),
                modifier = Modifier.testTag("bottom_nav_${screen.route}")
            )
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    subtitle: String? = null,
    icon: ImageVector? = null,
    onBackClick: (() -> Unit)? = null
) {
    val strings = LocalBhoomiStrings.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (onBackClick != null) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(36.dp)
                        .testTag("section_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = strings.backButton,
                        tint = BhoomiGreenPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
            }
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = BhoomiGreenPrimary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = BhoomiTextPrimary,
                fontWeight = FontWeight.Bold
            )
        }
        if (!subtitle.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = BhoomiTextSecondary
            )
        }
    }
}

@Composable
fun StatusBadge(
    text: String,
    backgroundColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
    ) {
        Text(
            text = text,
            color = contentColor,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun MetricChip(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    accentColor: Color = BhoomiGreenPrimary
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = BhoomiTextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                color = accentColor,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun SampleDataNotice(
    message: String? = null
) {
    val strings = LocalBhoomiStrings.current
    var dismissed by remember { mutableStateOf(false) }
    var showInfoDialog by remember { mutableStateOf(false) }

    if (dismissed) return

    if (showInfoDialog) {
        AlertDialog(
            onDismissRequest = { showInfoDialog = false },
            title = {
                Text(
                    text = strings.demoDataChipLabel,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = message ?: strings.sampleDataNotice,
                    style = MaterialTheme.typography.bodyMedium,
                    color = BhoomiTextSecondary
                )
            },
            confirmButton = {
                TextButton(onClick = { showInfoDialog = false }) {
                    Text("OK", color = BhoomiGreenPrimary, fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = Color(0xFFFFF8E1),
        border = BorderStroke(1.dp, BhoomiGoldAccent.copy(alpha = 0.45f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sample_data_banner")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showInfoDialog = true }
                .padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = strings.demoDataChipLabel,
                    tint = BhoomiEarthBrown,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "${strings.demoDataChipLabel} • ${message ?: strings.sampleDataNotice}",
                    style = MaterialTheme.typography.labelSmall,
                    color = BhoomiEarthDark,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Dismiss",
                tint = BhoomiEarthBrown,
                modifier = Modifier
                    .size(16.dp)
                    .clickable { dismissed = true }
            )
        }
    }
}

@Composable
fun BhoomiOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    singleLine: Boolean = true,
    readOnly: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    testTag: String? = null
) {
    val fieldColor = Color(0xFF1A241E)
    val labelColor = Color(0xFF3E4E42)

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label, color = labelColor) },
        singleLine = singleLine,
        readOnly = readOnly,
        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,
        leadingIcon = if (leadingIcon != null) {
            {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = label,
                    tint = BhoomiGreenPrimary
                )
            }
        } else null,
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = fieldColor,
            unfocusedTextColor = fieldColor,
            disabledTextColor = fieldColor,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            disabledContainerColor = Color(0xFFF5F7F5),
            cursorColor = BhoomiGreenPrimary,
            focusedBorderColor = BhoomiGreenPrimary,
            unfocusedBorderColor = BhoomiEarthBrown.copy(alpha = 0.45f),
            focusedLabelColor = BhoomiGreenPrimary,
            unfocusedLabelColor = labelColor
        ),
        shape = RoundedCornerShape(12.dp),
        modifier = if (testTag != null) modifier.testTag(testTag) else modifier
    )
}

@Composable
fun BhoomiOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null,
    singleLine: Boolean = true,
    readOnly: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    testTag: String? = null
) {
    val fieldColor = Color(0xFF1A241E)
    val labelColor = Color(0xFF3E4E42)

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = label,
        singleLine = singleLine,
        readOnly = readOnly,
        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,
        leadingIcon = leadingIcon,
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = fieldColor,
            unfocusedTextColor = fieldColor,
            disabledTextColor = fieldColor,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            disabledContainerColor = Color(0xFFF5F7F5),
            cursorColor = BhoomiGreenPrimary,
            focusedBorderColor = BhoomiGreenPrimary,
            unfocusedBorderColor = BhoomiEarthBrown.copy(alpha = 0.45f),
            focusedLabelColor = BhoomiGreenPrimary,
            unfocusedLabelColor = labelColor
        ),
        shape = RoundedCornerShape(12.dp),
        modifier = if (testTag != null) modifier.testTag(testTag) else modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BhoomiDropdownField(
    label: String,
    selectedValue: String,
    options: List<String>,
    onOptionSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    testTag: String? = null
) {
    var expanded by remember { mutableStateOf(false) }
    val fieldColor = Color(0xFF1A241E)
    val labelColor = Color(0xFF3E4E42)

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = selectedValue,
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            label = { Text(text = label, color = labelColor) },
            leadingIcon = if (leadingIcon != null) {
                {
                    Icon(
                        imageVector = leadingIcon,
                        contentDescription = label,
                        tint = BhoomiGreenPrimary
                    )
                }
            } else null,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = fieldColor,
                unfocusedTextColor = fieldColor,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = BhoomiGreenPrimary,
                unfocusedBorderColor = BhoomiEarthBrown.copy(alpha = 0.45f),
                focusedLabelColor = BhoomiGreenPrimary,
                unfocusedLabelColor = labelColor
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
                .let { if (testTag != null) it.testTag(testTag) else it }
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Color.White)
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            color = fieldColor,
                            fontWeight = if (option == selectedValue) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> BhoomiDropdownField(
    value: String,
    label: String,
    options: List<T>,
    getOptionLabel: (T) -> String,
    onOptionSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    testTag: String? = null
) {
    var expanded by remember { mutableStateOf(false) }
    val fieldColor = Color(0xFF1A241E)
    val labelColor = Color(0xFF3E4E42)

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            label = { Text(text = label, color = labelColor) },
            leadingIcon = if (leadingIcon != null) {
                {
                    Icon(
                        imageVector = leadingIcon,
                        contentDescription = label,
                        tint = BhoomiGreenPrimary
                    )
                }
            } else null,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = fieldColor,
                unfocusedTextColor = fieldColor,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = BhoomiGreenPrimary,
                unfocusedBorderColor = BhoomiEarthBrown.copy(alpha = 0.45f),
                focusedLabelColor = BhoomiGreenPrimary,
                unfocusedLabelColor = labelColor
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
                .let { if (testTag != null) it.testTag(testTag) else it }
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Color.White)
        ) {
            options.forEach { option ->
                val optionLabel = getOptionLabel(option)
                DropdownMenuItem(
                    text = {
                        Text(
                            text = optionLabel,
                            color = fieldColor,
                            fontWeight = if (optionLabel == value) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}
