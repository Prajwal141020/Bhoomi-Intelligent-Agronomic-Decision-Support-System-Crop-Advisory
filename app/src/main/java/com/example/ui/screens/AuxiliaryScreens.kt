package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.remote.ApiConnectionState
import com.example.data.remote.NetworkClient
import com.example.ui.components.BhoomiOutlinedTextField
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusBadge
import com.example.ui.localization.AgronomicContentLocalizer
import com.example.ui.localization.AppLanguage
import com.example.ui.localization.LocalAppLanguage
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.navigation.Screen
import com.example.ui.theme.*
import com.example.ui.viewmodel.BhoomiViewModel

@Composable
fun NotificationsScreen(
    viewModel: BhoomiViewModel
) {
    val notifications by viewModel.notifications.collectAsStateWithLifecycle()
    val plots by viewModel.plots.collectAsStateWithLifecycle()
    val activePlotId by viewModel.activePlotId.collectAsStateWithLifecycle()
    val useAcres by viewModel.useAcresUnit.collectAsStateWithLifecycle()

    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current
    val activePlot = plots.find { it.id == activePlotId } ?: plots.firstOrNull()
    val plotAreaHa = activePlot?.areaHectares ?: 1.45
    val plotName = AgronomicContentLocalizer.normalizePlotName(activePlot?.plotName ?: "Plot-001")
    val formattedArea = AgronomicContentLocalizer.formatArea(plotAreaHa, useAcres, lang)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .testTag("notifications_screen"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SectionHeader(
            title = strings.notificationsScreenTitle,
            subtitle = "$plotName ($formattedArea) • ${strings.notificationsScreenSub}",
            icon = Icons.Default.NotificationsActive,
            onBackClick = { viewModel.navigateBack() }
        )

        notifications.forEach { item ->
            val scaledDosageHint = remember(item.id, plotAreaHa, useAcres, lang) {
                when {
                    item.category.equals("Nutrient", ignoreCase = true) ||
                        item.message.contains("Urea", ignoreCase = true) -> {
                        AgronomicContentLocalizer.scaleDosageForPlot(
                            rawDosage = "65 kg/ha Urea",
                            areaHa = plotAreaHa,
                            useAcres = useAcres,
                            plotName = plotName,
                            lang = lang
                        )
                    }
                    item.category.equals("Pathology", ignoreCase = true) ||
                        item.message.contains("Blast", ignoreCase = true) -> {
                        AgronomicContentLocalizer.scaleSprayForKnapsack15L(
                            rawTreatment = "Tricyclazole 75 WP @ 0.6 g/L",
                            areaHa = plotAreaHa,
                            lang = lang
                        )
                    }
                    else -> null
                }
            }

            val targetScreen = when {
                item.category.equals("Nutrient", ignoreCase = true) -> Screen.NutrientSchedule
                item.category.equals("Market", ignoreCase = true) -> Screen.MarketAnalysis
                item.category.equals("Pathology", ignoreCase = true) -> Screen.Pathology
                else -> Screen.CultivationBlueprint
            }

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (item.isRead) Color(0xFFF9FBF9) else Color.White
                ),
                border = BorderStroke(
                    width = if (item.isRead) 1.dp else 1.5.dp,
                    color = if (item.isRead) Color(0xFFE2E8E2) else BhoomiWarningAmber
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        viewModel.markNotificationRead(item.id)
                        viewModel.navigateTo(targetScreen)
                    }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatusBadge(
                            text = AgronomicContentLocalizer.localizeCategory(item.category, lang),
                            backgroundColor = BhoomiGreenSurface,
                            contentColor = BhoomiGreenPrimary
                        )
                        Text(
                            text = AgronomicContentLocalizer.formatFriendlyDate(item.dateLabel),
                            style = MaterialTheme.typography.labelSmall,
                            color = BhoomiTextSecondary
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = AgronomicContentLocalizer.localizeNotificationTitle(item.title, lang),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = BhoomiTextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = AgronomicContentLocalizer.localizeNotificationMessage(item.message, lang),
                        style = MaterialTheme.typography.bodySmall,
                        color = BhoomiTextSecondary
                    )

                    if (scaledDosageHint != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = BhoomiGreenSurface,
                            border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.25f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = scaledDosageHint,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiGreenPrimary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${strings.openScheduleLink} →",
                            style = MaterialTheme.typography.labelSmall,
                            color = BhoomiGreenPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        if (!item.isRead) {
                            FilledTonalButton(
                                onClick = { viewModel.markNotificationRead(item.id) },
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = BhoomiGreenSurface,
                                    contentColor = BhoomiGreenPrimary
                                ),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.height(32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Done,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = strings.markDoneBtn,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        } else {
                            StatusBadge(
                                text = "${strings.completedStatusBtn} ✓",
                                backgroundColor = BhoomiSuccessGreen.copy(alpha = 0.14f),
                                contentColor = BhoomiSuccessGreen
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BharatVistaarScreen(
    viewModel: BhoomiViewModel
) {
    val draftText by viewModel.bharatVistaarDraftText.collectAsStateWithLifecycle()
    val responsePreview by viewModel.bharatVistaarResponsePreview.collectAsStateWithLifecycle()
    val strings = LocalBhoomiStrings.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .testTag("bharat_vistaar_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = strings.askBhoomiVoiceCardTitle,
            subtitle = strings.askBhoomiVoiceCardSub,
            icon = Icons.Default.RecordVoiceOver,
            onBackClick = { viewModel.navigateBack() }
        )

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = BhoomiGreenPrimary),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                StatusBadge(
                    text = strings.bharatVistaarGatewayStatus,
                    backgroundColor = BhoomiGoldAccent,
                    contentColor = BhoomiTextPrimary
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = strings.askBhoomiVoiceCardTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.askBhoomiVoiceCardSub,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = strings.stageAgronomicQueryTitle,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = BhoomiTextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.stageAgronomicQuerySub,
                    style = MaterialTheme.typography.bodySmall,
                    color = BhoomiTextSecondary
                )
                Spacer(modifier = Modifier.height(10.dp))
                BhoomiOutlinedTextField(
                    value = draftText,
                    onValueChange = { viewModel.setBharatVistaarDraftText(it) },
                    label = strings.enterCropSoilDiseaseQueryLabel,
                    leadingIcon = Icons.Default.Mic,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "vistaar_query_input"
                )
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = { viewModel.submitBharatVistaarQueryDraft() },
                    colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                        .testTag("vistaar_submit_btn")
                ) {
                    Text(strings.testGatewayPayloadStagingBtn, fontWeight = FontWeight.Bold)
                }

                responsePreview?.let { resp ->
                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        color = BhoomiGreenSurface,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = resp,
                            style = MaterialTheme.typography.bodySmall,
                            color = BhoomiTextPrimary,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: BhoomiViewModel
) {
    val connectionState by viewModel.apiConnectionState.collectAsStateWithLifecycle()
    val currentLanguage by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val useAcres by viewModel.useAcresUnit.collectAsStateWithLifecycle()
    val usePerKg by viewModel.usePerKgPriceUnit.collectAsStateWithLifecycle()
    val ttsEnabled by viewModel.ttsEnabled.collectAsStateWithLifecycle()
    val lastSynced by viewModel.lastSyncedTimestamp.collectAsStateWithLifecycle()

    val strings = LocalBhoomiStrings.current
    var endpointUrl by remember { mutableStateOf(NetworkClient.getCurrentBaseUrl()) }
    var versionTapCount by remember { mutableIntStateOf(0) }
    var showDeveloperDialog by remember { mutableStateOf(false) }

    if (showDeveloperDialog) {
        AlertDialog(
            onDismissRequest = { showDeveloperDialog = false },
            title = {
                Text(
                    text = strings.developerOptionsTitle,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = strings.restfulBackendEndpointTitle,
                        style = MaterialTheme.typography.labelMedium,
                        color = BhoomiGreenPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    BhoomiOutlinedTextField(
                        value = endpointUrl,
                        onValueChange = { endpointUrl = it },
                        label = strings.nodeExpressApiBaseUrlLabel,
                        leadingIcon = Icons.Default.Dns,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "api_url_input"
                    )
                    Text(
                        text = "${strings.techStackArchitecture}: ${strings.techStackArchitectureVal}\n" +
                            "${strings.techStackLocalPersistence}: ${strings.techStackLocalPersistenceVal}\n" +
                            "${strings.techStackRemoteBackend}: ${strings.techStackRemoteBackendVal}",
                        style = MaterialTheme.typography.labelSmall,
                        color = BhoomiTextSecondary
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.updateApiBaseUrl(endpointUrl)
                        showDeveloperDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary)
                ) {
                    Text(strings.applyTestConnectionBtn)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeveloperDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .testTag("settings_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = strings.settingsScreenTitle,
            subtitle = strings.settingsScreenSub,
            icon = Icons.Default.Settings,
            onBackClick = { viewModel.navigateBack() }
        )

        // 1. Language Switcher Card (English / ಕನ್ನಡ / हिन्दी)
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Translate,
                        contentDescription = null,
                        tint = BhoomiGreenPrimary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = strings.languageSettingsTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = BhoomiTextPrimary
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.languageSettingsSub,
                    style = MaterialTheme.typography.bodySmall,
                    color = BhoomiTextSecondary
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AppLanguage.entries.forEach { langOption ->
                        val isSelected = currentLanguage == langOption
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.setLanguage(langOption) },
                            label = {
                                Text(
                                    text = langOption.nativeLabel,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BhoomiGreenPrimary,
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier.testTag("settings_lang_${langOption.code}")
                        )
                    }
                }
            }
        }

        // 2. Farmer Unit Preferences Card (Area: Hectares vs Acres | Price: ₹/Quintal vs ₹/kg)
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Straighten,
                        contentDescription = null,
                        tint = BhoomiGreenPrimary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = strings.unitPreferencesTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = BhoomiTextPrimary
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.unitPreferencesSub,
                    style = MaterialTheme.typography.bodySmall,
                    color = BhoomiTextSecondary
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = strings.areaUnitLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = BhoomiTextPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = !useAcres,
                        onClick = { viewModel.setUseAcresUnit(false) },
                        label = {
                            Text(
                                text = strings.hectaresUnitOption,
                                maxLines = 1,
                                softWrap = false
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BhoomiGreenPrimary,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.weight(1f)
                    )
                    FilterChip(
                        selected = useAcres,
                        onClick = { viewModel.setUseAcresUnit(true) },
                        label = {
                            Text(
                                text = strings.acresUnitOption,
                                maxLines = 1,
                                softWrap = false
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BhoomiGreenPrimary,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = strings.priceUnitLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = BhoomiTextPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = !usePerKg,
                        onClick = { viewModel.setUsePerKgPriceUnit(false) },
                        label = {
                            Text(
                                text = strings.perQuintalOption,
                                maxLines = 1,
                                softWrap = false
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BhoomiGreenPrimary,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.weight(1f)
                    )
                    FilterChip(
                        selected = usePerKg,
                        onClick = { viewModel.setUsePerKgPriceUnit(true) },
                        label = {
                            Text(
                                text = strings.perKgOption,
                                maxLines = 1,
                                softWrap = false
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BhoomiGreenPrimary,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // 3. Voice Read-Aloud (TTS) Accessibility Toggle Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = null,
                        tint = BhoomiGreenPrimary
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = strings.voiceReadAloudTitle,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = BhoomiTextPrimary
                        )
                        Text(
                            text = strings.voiceReadAloudSub,
                            style = MaterialTheme.typography.bodySmall,
                            color = BhoomiTextSecondary
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Switch(
                    checked = ttsEnabled,
                    onCheckedChange = { viewModel.setTtsEnabled(it) },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = BhoomiGreenPrimary
                    )
                )
            }
        }

        // 4. Offline Data & Cloud Sync Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.CloudSync,
                            contentDescription = null,
                            tint = BhoomiGreenPrimary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings.offlineSyncCardTitle,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = BhoomiTextPrimary
                        )
                    }
                    StatusBadge(
                        text = if (connectionState == ApiConnectionState.CONNECTED) strings.cloudSyncActive else strings.offlineReadyStatus,
                        backgroundColor = if (connectionState == ApiConnectionState.CONNECTED) BhoomiSuccessGreen.copy(alpha = 0.15f) else BhoomiWarningAmber.copy(alpha = 0.2f),
                        contentColor = if (connectionState == ApiConnectionState.CONNECTED) BhoomiSuccessGreen else BhoomiEarthDark
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = strings.offlineSyncCardSub,
                    style = MaterialTheme.typography.bodySmall,
                    color = BhoomiTextSecondary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${strings.lastSyncedPrefix}: $lastSynced",
                    style = MaterialTheme.typography.labelSmall,
                    color = BhoomiGreenPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = { viewModel.checkBackendHealth() },
                    colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .testTag("test_api_connection_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.Sync,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = strings.syncNowBtn,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // 5. App Version Footer (Tap 5 times to unlock Developer Options)
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color.Transparent,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    versionTapCount += 1
                    if (versionTapCount >= 5) {
                        versionTapCount = 0
                        showDeveloperDialog = true
                    }
                }
                .testTag("developer_options_version_trigger")
        ) {
            Column(
                modifier = Modifier.padding(vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${strings.appTitle} • ${strings.appSubtitle}",
                    style = MaterialTheme.typography.labelMedium,
                    color = BhoomiTextSecondary,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = strings.appVersionTapHint,
                    style = MaterialTheme.typography.labelSmall,
                    color = BhoomiTextSecondary.copy(alpha = 0.75f)
                )
            }
        }
    }
}
