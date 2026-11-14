package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Warning
import com.example.data.remote.ApiConnectionState
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ui.localization.AppLanguage
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.navigation.Screen
import com.example.ui.theme.BhoomiBorderColor
import com.example.ui.theme.BhoomiCardBg
import com.example.ui.theme.BhoomiCardBorder
import com.example.ui.theme.BhoomiGreenPrimary
import com.example.ui.theme.BhoomiTextPlaceholder
import com.example.ui.theme.BhoomiTextPrimary
import com.example.ui.theme.BhoomiTextSecondary
import com.example.ui.theme.StatusCompleted
import com.example.ui.theme.StatusDue
import com.example.ui.theme.StatusUpcoming

@Composable
fun bhoomiTextFieldColors(): TextFieldColors {
    return OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color(0xFF111827),
        unfocusedTextColor = Color(0xFF111827),
        disabledTextColor = Color(0xFF4B5563),
        errorTextColor = Color(0xFFB91C1C),
        focusedContainerColor = Color.White,
        unfocusedContainerColor = Color.White,
        disabledContainerColor = Color(0xFFF3F4F6),
        cursorColor = BhoomiGreenPrimary,
        errorCursorColor = Color(0xFFB91C1C),
        focusedBorderColor = BhoomiGreenPrimary,
        unfocusedBorderColor = Color(0xFF6B7280),
        disabledBorderColor = Color(0xFF9CA3AF),
        errorBorderColor = Color(0xFFB91C1C),
        focusedLeadingIconColor = BhoomiGreenPrimary,
        unfocusedLeadingIconColor = Color(0xFF374151),
        disabledLeadingIconColor = Color(0xFF9CA3AF),
        errorLeadingIconColor = Color(0xFFB91C1C),
        focusedTrailingIconColor = BhoomiGreenPrimary,
        unfocusedTrailingIconColor = Color(0xFF374151),
        disabledTrailingIconColor = Color(0xFF9CA3AF),
        errorTrailingIconColor = Color(0xFFB91C1C),
        focusedLabelColor = BhoomiGreenPrimary,
        unfocusedLabelColor = Color(0xFF1F2937),
        disabledLabelColor = Color(0xFF4B5563),
        errorLabelColor = Color(0xFFB91C1C),
        focusedPlaceholderColor = Color(0xFF4B5563),
        unfocusedPlaceholderColor = Color(0xFF4B5563),
        disabledPlaceholderColor = Color(0xFF9CA3AF),
        errorPlaceholderColor = Color(0xFFB91C1C),
        focusedSupportingTextColor = Color(0xFF374151),
        unfocusedSupportingTextColor = Color(0xFF374151),
        disabledSupportingTextColor = Color(0xFF6B7280),
        errorSupportingTextColor = Color(0xFFB91C1C)
    )
}

@Composable
fun BhoomiOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    textStyle: TextStyle = TextStyle(
        color = Color(0xFF111827),
        fontSize = 15.sp,
        fontWeight = FontWeight.SemiBold
    ),
    label: @Composable (() -> Unit)? = null,
    placeholder: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    supportingText: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = false,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1
) {
    val wrappedLabel = label?.let { originalLabel ->
        @Composable {
            ProvideTextStyle(
                value = TextStyle(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.5.sp,
                    color = Color(0xFF1F2937)
                )
            ) {
                originalLabel()
            }
        }
    }

    val wrappedPlaceholder = placeholder?.let { originalPlaceholder ->
        @Composable {
            ProvideTextStyle(
                value = TextStyle(
                    color = Color(0xFF4B5563),
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp
                )
            ) {
                originalPlaceholder()
            }
        }
    }

    val wrappedSupporting = supportingText?.let { originalSupporting ->
        @Composable {
            ProvideTextStyle(
                value = TextStyle(
                    color = Color(0xFF374151),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            ) {
                originalSupporting()
            }
        }
    }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        enabled = enabled,
        readOnly = readOnly,
        textStyle = textStyle,
        label = wrappedLabel,
        placeholder = wrappedPlaceholder,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        supportingText = wrappedSupporting,
        isError = isError,
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        singleLine = singleLine,
        maxLines = maxLines,
        minLines = minLines,
        shape = RoundedCornerShape(8.dp),
        colors = bhoomiTextFieldColors()
    )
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
    testTag: String = ""
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        BhoomiOutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            label = { Text(label, fontWeight = FontWeight.SemiBold) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor()
                .then(if (testTag.isNotBlank()) Modifier.testTag(testTag) else Modifier)
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(Color.White)
                .border(1.dp, Color(0xFFD1D5DB), RoundedCornerShape(8.dp))
        ) {
            options.forEach { option ->
                val optionLabel = getOptionLabel(option)
                val isSelected = optionLabel.equals(value, ignoreCase = true)
                DropdownMenuItem(
                    text = {
                        Text(
                            text = optionLabel,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = if (isSelected) BhoomiGreenPrimary else Color(0xFF111827),
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 14.sp
                            )
                        )
                    },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    },
                    modifier = Modifier.background(
                        if (isSelected) Color(0xFFE8F5E9) else Color.White
                    )
                )
            }
        }
    }
}

@Composable
fun SampleDataNotice(
    message: String? = null,
    modifier: Modifier = Modifier
) {
    val strings = LocalBhoomiStrings.current
    val resolvedMessage = message ?: strings.sampleDataNoticeDefault
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .testTag("sample_data_banner"),
        color = Color(0xFFFFF8E1),
        shape = RoundedCornerShape(8.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFD54F))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = strings.sampleDataLabel,
                tint = Color(0xFFF57F17),
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = resolvedMessage,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 11.5.sp,
                    lineHeight = 15.sp,
                    color = Color(0xFF5D4037),
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BhoomiTopBar(
    title: String,
    unreadNotificationsCount: Int = 0,
    connectionState: ApiConnectionState = ApiConnectionState.DISCONNECTED,
    isCloudSynced: Boolean = (connectionState == ApiConnectionState.CONNECTED),
    onMenuClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onStatusClick: (() -> Unit)? = null
) {
    val strings = LocalBhoomiStrings.current
    val (statusLabel, statusIcon, statusTint) = when (connectionState) {
        ApiConnectionState.CONNECTED -> Triple(strings.apiConnectedPhase1, Icons.Default.CloudDone, Color(0xFFA5D6A7))
        ApiConnectionState.CONNECTING -> Triple(strings.apiConnectingPhase1, Icons.Default.Sync, Color(0xFF90CAF9))
        ApiConnectionState.DISCONNECTED, ApiConnectionState.ERROR -> Triple(strings.apiOfflineLocalData, Icons.Default.CloudOff, Color(0xFFFFCC80))
    }

    CenterAlignedTopAppBar(
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable(enabled = onStatusClick != null) { onStatusClick?.invoke() }
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    ),
                    maxLines = 1
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = statusIcon,
                        contentDescription = statusLabel,
                        tint = statusTint,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = statusLabel,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            color = Color(0xFFE8F5E9)
                        )
                    )
                }
            }
        },
        navigationIcon = {
            IconButton(
                onClick = onMenuClick,
                modifier = Modifier.testTag("top_menu_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Open Navigation Menu",
                    tint = Color.White
                )
            }
        },
        actions = {
            IconButton(
                onClick = onNotificationClick,
                modifier = Modifier.testTag("top_notifications_button")
            ) {
                BadgedBox(
                    badge = {
                        if (unreadNotificationsCount > 0) {
                            Badge(
                                containerColor = Color(0xFFD32F2F),
                                contentColor = Color.White
                            ) {
                                Text("$unreadNotificationsCount")
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = strings.advisoryAlerts,
                        tint = Color.White
                    )
                }
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = BhoomiGreenPrimary
        )
    )
}

@Composable
fun BhoomiBottomBar(
    currentScreen: Screen,
    onNavigate: (Screen) -> Unit
) {
    val strings = LocalBhoomiStrings.current

    val items = listOf(
        Screen.Dashboard to (Icons.Default.Agriculture to strings.dashboard),
        Screen.MarketAnalysis to (Icons.Default.Analytics to strings.market),
        Screen.Suitability to (Icons.Default.Spa to strings.suitability),
        Screen.CultivationBlueprint to (Icons.Default.Assignment to strings.blueprint),
        Screen.Pathology to (Icons.Default.Warning to strings.pathology)
    )

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        items.forEach { (screen, iconTitle) ->
            val isSelected = currentScreen.route == screen.route
            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavigate(screen) },
                icon = {
                    Icon(
                        imageVector = iconTitle.first,
                        contentDescription = iconTitle.second
                    )
                },
                label = {
                    Text(
                        text = iconTitle.second,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = BhoomiGreenPrimary,
                    selectedTextColor = BhoomiGreenPrimary,
                    indicatorColor = Color(0xFFDCEDC8),
                    unselectedIconColor = Color(0xFF555555),
                    unselectedTextColor = Color(0xFF555555)
                ),
                modifier = Modifier.testTag("nav_${screen.route}")
            )
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val strings = LocalBhoomiStrings.current
    val (bgColor, textColor, icon) = when (status.lowercase()) {
        "completed" -> Triple(Color(0xFFE8F5E9), StatusCompleted, Icons.Default.CheckCircle)
        "due" -> Triple(Color(0xFFFFF3E0), StatusDue, Icons.Default.Schedule)
        else -> Triple(Color(0xFFE1F5FE), StatusUpcoming, Icons.Default.HourglassEmpty)
    }
    val localizedStatus = when (status.lowercase()) {
        "completed" -> strings.completed
        "due" -> strings.due
        "upcoming" -> strings.upcoming
        "active lifecycle", "active" -> strings.activeLifecycle
        else -> status
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = localizedStatus,
            tint = textColor,
            modifier = Modifier.size(13.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = localizedStatus,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                color = textColor,
                fontSize = 11.sp
            )
        )
    }
}

@Composable
fun MetricCard(
    title: String,
    value: String,
    subtitle: String? = null,
    icon: ImageVector? = null,
    iconTint: Color = BhoomiGreenPrimary,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .border(1.dp, BhoomiCardBorder, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = BhoomiCardBg)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (icon != null) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(iconTint.copy(alpha = 0.12f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = iconTint,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color(0xFF374151),
                        fontWeight = FontWeight.Medium
                    )
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = BhoomiTextPrimary
                )
            )
            if (subtitle != null) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color(0xFF6B7280),
                        fontSize = 11.sp
                    )
                )
            }
        }
    }
}

@Composable
fun LanguageSelectionDialog(
    currentLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit,
    onDismissRequest: () -> Unit
) {
    val strings = LocalBhoomiStrings.current
    var selectedLang by remember { mutableStateOf(currentLanguage) }

    Dialog(onDismissRequest = onDismissRequest) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .testTag("language_selection_dialog"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFE8F5E9)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Language,
                            contentDescription = null,
                            tint = BhoomiGreenPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = strings.selectLanguage,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = BhoomiTextPrimary
                        )
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                AppLanguage.values().forEach { lang ->
                    val isCurrent = selectedLang == lang
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedLang = lang }
                            .padding(vertical = 10.dp, horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (isCurrent) Icons.Default.RadioButtonChecked else Icons.Default.RadioButtonUnchecked,
                                contentDescription = null,
                                tint = if (isCurrent) BhoomiGreenPrimary else Color(0xFF6B7280),
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = lang.nativeName,
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isCurrent) BhoomiGreenPrimary else BhoomiTextPrimary
                                    )
                                )
                                Text(
                                    text = lang.displayName,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = Color(0xFF6B7280),
                                        fontSize = 12.sp
                                    )
                                )
                            }
                        }

                        if (isCurrent) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = BhoomiGreenPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    OutlinedButton(
                        onClick = onDismissRequest,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(strings.cancel, color = Color(0xFF374151), fontWeight = FontWeight.Medium)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            onLanguageSelected(selectedLang)
                            onDismissRequest()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("apply_language_button")
                    ) {
                        Text(strings.save, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
