package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.remote.ApiConnectionState
import com.example.data.remote.NetworkClient
import com.example.ui.components.BhoomiOutlinedTextField
import com.example.ui.components.SampleDataNotice
import com.example.ui.localization.AppLanguage
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.theme.BhoomiCardBg
import com.example.ui.theme.BhoomiCardBorder
import com.example.ui.theme.BhoomiGreenPrimary
import com.example.ui.theme.BhoomiHarvestGold
import com.example.ui.theme.StatusDue
import com.example.ui.viewmodel.BhoomiViewModel

@Composable
fun NotificationsScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToRoute: (String) -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    val notifications by viewModel.notifications.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFBFDF8))
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.back)
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = strings.advisoryAlerts,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = BhoomiGreenPrimary
                )
            )
        }

        SampleDataNotice()

        Spacer(modifier = Modifier.height(10.dp))

        if (notifications.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(strings.noAdvisoryAlerts, color = Color.Gray)
            }
        } else {
            notifications.forEach { notif ->
                val icon = when (notif.category) {
                    "Nutrient Schedule" -> Icons.Default.Science
                    "Pathology Alert" -> Icons.Default.Warning
                    "Market Intelligence" -> Icons.Default.TrendingUp
                    else -> Icons.Default.Assignment
                }
                val iconTint = when (notif.category) {
                    "Nutrient Schedule" -> BhoomiGreenPrimary
                    "Pathology Alert" -> StatusDue
                    "Market Intelligence" -> BhoomiHarvestGold
                    else -> Color(0xFF0277BD)
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                        .clickable {
                            viewModel.markNotificationRead(notif.id)
                            onNavigateToRoute(notif.actionRoute)
                        }
                        .border(
                            1.dp,
                            if (notif.isRead) BhoomiCardBorder else BhoomiGreenPrimary.copy(alpha = 0.5f),
                            RoundedCornerShape(12.dp)
                        ),
                    colors = CardDefaults.cardColors(
                        containerColor = if (notif.isRead) BhoomiCardBg else Color(0xFFF1F8E9)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(iconTint.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(18.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = notif.title,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = if (notif.isRead) FontWeight.SemiBold else FontWeight.Bold,
                                        color = Color(0xFF1B1B1B)
                                    )
                                )
                                if (!notif.isRead) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .clip(CircleShape)
                                            .background(BhoomiGreenPrimary)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = notif.message,
                                style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF555555), fontSize = 11.5.sp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = notif.category, style = MaterialTheme.typography.labelSmall.copy(color = iconTint, fontWeight = FontWeight.Bold))
                                Text(text = notif.createdAt, style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF888888)))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    val currentLanguage by viewModel.currentLanguage.collectAsState()
    var serverUrl by remember { mutableStateOf(NetworkClient.getCurrentBaseUrl()) }
    val connectionState by viewModel.apiConnectionState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFBFDF8))
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.back)
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = strings.settings,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = BhoomiGreenPrimary
                )
            )
        }

        SampleDataNotice()

        Spacer(modifier = Modifier.height(12.dp))

        // Live Application Language Selector Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("settings_language_card"),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, BhoomiCardBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Language,
                        contentDescription = strings.language,
                        tint = BhoomiGreenPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = strings.selectLanguage,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AppLanguage.values().forEach { lang ->
                        val isSelected = currentLanguage == lang
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.setLanguage(lang) },
                            label = {
                                Text(
                                    text = "${lang.nativeName} (${lang.displayName})",
                                    fontSize = 11.5.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BhoomiGreenPrimary,
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("settings_lang_${lang.code}")
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Backend Connection Settings
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, BhoomiCardBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = when (connectionState) {
                                ApiConnectionState.CONNECTED -> Icons.Default.CloudDone
                                ApiConnectionState.CONNECTING -> Icons.Default.Sync
                                else -> Icons.Default.CloudOff
                            },
                            contentDescription = null,
                            tint = when (connectionState) {
                                ApiConnectionState.CONNECTED -> Color(0xFF2E7D32)
                                ApiConnectionState.CONNECTING -> Color(0xFF1565C0)
                                else -> Color(0xFFE65100)
                            }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings.restfulBackendEndpoint,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                        )
                    }

                    // Live Status Chip
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = when (connectionState) {
                                ApiConnectionState.CONNECTED -> Color(0xFFE8F5E9)
                                ApiConnectionState.CONNECTING -> Color(0xFFE3F2FD)
                                else -> Color(0xFFFFF3E0)
                            }
                        )
                    ) {
                        Text(
                            text = when (connectionState) {
                                ApiConnectionState.CONNECTED -> strings.apiConnectedPhase1
                                ApiConnectionState.CONNECTING -> strings.apiConnectingPhase1
                                else -> strings.apiOfflineLocalData
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = when (connectionState) {
                                    ApiConnectionState.CONNECTED -> Color(0xFF2E7D32)
                                    ApiConnectionState.CONNECTING -> Color(0xFF1565C0)
                                    else -> Color(0xFFE65100)
                                },
                                fontWeight = FontWeight.Bold
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                BhoomiOutlinedTextField(
                    value = serverUrl,
                    onValueChange = {
                        serverUrl = it
                        NetworkClient.updateBaseUrl(it)
                    },
                    label = { Text(strings.cloudApiHostBaseUrl) },
                    supportingText = { Text("Standard Android Emulator host: http://10.0.2.2:5000/") },
                    modifier = Modifier.fillMaxWidth().testTag("server_url_input")
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            viewModel.updateApiBaseUrl(serverUrl)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).testTag("test_connection_button")
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.testConnectionBtn)
                    }

                    OutlinedButton(
                        onClick = {
                            serverUrl = "http://10.0.2.2:5000/"
                            viewModel.updateApiBaseUrl("http://10.0.2.2:5000/")
                        },
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Default 10.0.2.2", fontSize = 12.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // System Specifications
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, BhoomiCardBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = strings.bhoomiTechStackSpecs,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("• Mobile Frontend: Native Kotlin, Jetpack Compose, Material 3", style = MaterialTheme.typography.bodySmall)
                Text("• Local Persistence: Room Database with KSP & Flow", style = MaterialTheme.typography.bodySmall)
                Text("• Network Layer: Retrofit 2 & OkHttp 4 Transport", style = MaterialTheme.typography.bodySmall)
                Text("• Cloud Backend: Node.js / Express.js RESTful Services", style = MaterialTheme.typography.bodySmall)
                Text("• Database Architecture: PostgreSQL 14+ Relational Modeling", style = MaterialTheme.typography.bodySmall)
                Text("• Security: JWT Session Tokens & Encrypted Transmission", style = MaterialTheme.typography.bodySmall)
                Text("• AI Integration: Sovereign Bharat-VISTAAR AI (Phase-II Staging)", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun BharatVistaarScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    val info = viewModel.getBharatVistaarInfo()
    val draftText by viewModel.bharatVistaarDraftText.collectAsState()
    val previewResponse by viewModel.bharatVistaarResponsePreview.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFBFDF8))
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.back)
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = strings.bharatVistaar,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF01579B)
                )
            )
        }

        // Prominent Phase-II Notice Badge
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            color = Color(0xFFE1F5FE),
            shape = RoundedCornerShape(10.dp),
            border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF0288D1))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = Color(0xFF0288D1), modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = strings.bharatVistaarBannerTitle,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF01579B)
                        )
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = info.operationalNotice,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color(0xFF0277BD),
                        fontSize = 11.5.sp,
                        lineHeight = 16.sp
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Planned Capabilities Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, BhoomiCardBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Phase-II Public Digital Infrastructure Capabilities",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(8.dp))
                info.plannedCapabilities.forEach { cap ->
                    Row(
                        modifier = Modifier.padding(vertical = 3.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null, tint = Color(0xFF0277BD), modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = cap, style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF333333), fontSize = 11.5.sp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Architectural Query Adapter Staging Simulation
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF81D4FA))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Agronomic Query Adapter Staging (Design Review)",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = Color(0xFF01579B))
                )
                Text(
                    text = "Test query serialization into sovereign Agri-Stack payload schemas.",
                    style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF777777), fontSize = 11.sp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                BhoomiOutlinedTextField(
                    value = draftText,
                    onValueChange = { viewModel.setBharatVistaarDraftText(it) },
                    label = { Text("Type field inquiry (or regional dialect query)") },
                    placeholder = { Text("e.g., How to handle leaf folder in MTU-1010 under cloudy weather?") },
                    trailingIcon = {
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Mic, contentDescription = "Voice Input Staging", tint = Color(0xFF0277BD))
                        }
                    },
                    modifier = Modifier.fillMaxWidth().testTag("bharat_vistaar_input")
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = { viewModel.submitBharatVistaarQueryDraft() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0277BD)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().testTag("submit_bharat_vistaar_query_button")
                ) {
                    Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Submit Query to Phase-II Adapter Queue", fontSize = 12.sp)
                }

                if (previewResponse != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        color = Color(0xFFF1F8FE),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = previewResponse!!,
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFF01579B),
                                fontSize = 11.5.sp,
                                lineHeight = 16.sp
                            )
                        )
                    }
                }
            }
        }
    }
}
