package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.ui.components.SampleDataNotice
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusBadge
import com.example.ui.localization.AgronomicContentLocalizer
import com.example.ui.localization.LocalAppLanguage
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.navigation.Screen
import com.example.ui.theme.*
import com.example.ui.viewmodel.BhoomiViewModel

@Composable
fun DashboardScreen(
    viewModel: BhoomiViewModel
) {
    val farmer by viewModel.farmerProfile.collectAsStateWithLifecycle()
    val plots by viewModel.plots.collectAsStateWithLifecycle()
    val activePlotId by viewModel.activePlotId.collectAsStateWithLifecycle()
    val blueprint by viewModel.cultivationBlueprint.collectAsStateWithLifecycle()
    val notifications by viewModel.notifications.collectAsStateWithLifecycle()
    val useAcres by viewModel.useAcresUnit.collectAsStateWithLifecycle()
    val usePerKg by viewModel.usePerKgPriceUnit.collectAsStateWithLifecycle()

    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current

    val activePlot = plots.find { it.id == activePlotId } ?: plots.firstOrNull()
    val activeMarketObservations = remember(activePlotId, blueprint, plots) {
        viewModel.getActivePlotMarketObservations().take(2)
    }
    val computedLandholding = remember(plots, lang) {
        viewModel.getComputedLandholdingScale()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .testTag("dashboard_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Hero Welcome Banner
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(142.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                BhoomiGreenPrimary,
                                Color(0xFF2E7D32)
                            )
                        )
                    )
                    .padding(16.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(
                        verticalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${strings.namaskaraGreeting}, ${farmer.fullName}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${farmer.district}, ${farmer.state} • ${AgronomicContentLocalizer.localizeZone(farmer.geographicZone, lang)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.9f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            StatusBadge(
                                text = strings.kharifActiveBadge,
                                backgroundColor = BhoomiGoldAccent,
                                contentColor = BhoomiTextPrimary
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = Color.White.copy(alpha = 0.18f),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = "${strings.scalePrefix}: $computedLandholding",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                            Surface(
                                color = Color.White.copy(alpha = 0.18f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .clickable { viewModel.navigateTo(Screen.FarmerProfile) }
                                    .testTag("dashboard_edit_profile_chip")
                            ) {
                                Text(
                                    text = strings.editProfileChip,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiGoldLight,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Single Compact Dismissible Demo Data Chip (Dashboard Only)
        SampleDataNotice()

        // 2. Active Plot Switcher Row
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.activePlotsTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = BhoomiTextPrimary,
                    fontWeight = FontWeight.Bold
                )
                TextButton(
                    onClick = { viewModel.navigateTo(Screen.PlotProfile) },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Landscape,
                        contentDescription = null,
                        tint = BhoomiGreenPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = strings.managePlotsMenu,
                        style = MaterialTheme.typography.labelMedium,
                        color = BhoomiGreenPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (plots.isEmpty()) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.navigateTo(Screen.PlotProfile) }
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.emptyPlotsTitle,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = BhoomiTextPrimary
                            )
                            Text(
                                text = strings.emptyPlotsSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = BhoomiTextSecondary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        FilledTonalButton(
                            onClick = { viewModel.navigateTo(Screen.PlotProfile) },
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = BhoomiGreenSurface,
                                contentColor = BhoomiGreenPrimary
                            )
                        ) {
                            Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(strings.newPlotBtn, maxLines = 1, softWrap = false)
                        }
                    }
                }
            } else {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    plots.forEach { plot ->
                        val isSelected = plot.id == activePlot?.id
                        val normalizedName = AgronomicContentLocalizer.normalizePlotName(plot.plotName)
                        val formattedArea = AgronomicContentLocalizer.formatArea(plot.areaHectares, useAcres, lang)
                        val rawCropName = plot.activeCropName ?: if (isSelected) blueprint?.cropName else null
                        val localizedCrop = if (!rawCropName.isNullOrBlank()) {
                            AgronomicContentLocalizer.localizeCropName(rawCropName, lang)
                        } else {
                            AgronomicContentLocalizer.localizeSoil(plot.soilType, lang)
                        }

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSelected) BhoomiGreenPrimary else Color.White,
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) BhoomiGreenPrimary else Color(0xFFE2E8E2)
                            ),
                            modifier = Modifier
                                .clickable { viewModel.setActivePlot(plot.id) }
                                .testTag("plot_selector_${plot.id}")
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                            ) {
                                Text(
                                    text = normalizedName,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isSelected) Color.White else BhoomiTextPrimary,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "$formattedArea • $localizedCrop",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) Color.White.copy(alpha = 0.88f) else BhoomiTextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3. Active Crop Progress Hero Card
        blueprint?.let { bp ->
            val stagesCount = bp.stages.size.coerceAtLeast(1)
            val completedCount = bp.stages.count { it.status == "Completed" }
            val currentDueStage = bp.stages.firstOrNull { it.status == "Due" }
                ?: bp.stages.firstOrNull { it.status != "Completed" }
                ?: bp.stages.lastOrNull()
            val activeStageNumber = currentDueStage?.stageOrder ?: completedCount.coerceAtLeast(1)
            val progressFraction = (completedCount.toFloat() / stagesCount.toFloat()).coerceIn(0.08f, 1f)
            val localizedCropName = AgronomicContentLocalizer.localizeCropName(bp.cropName, lang)
            val localizedStageTitle = AgronomicContentLocalizer.localizeStageTitle(
                currentDueStage?.stageTitle ?: bp.currentStage,
                lang
            )
            val friendlySowingDate = AgronomicContentLocalizer.formatFriendlyDate(bp.sowingDate)
            val friendlyHarvestDate = AgronomicContentLocalizer.computeHarvestDateFormatted(
                bp.sowingDate,
                bp.totalDurationDays
            )

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.navigateTo(Screen.CultivationBlueprint) }
                    .testTag("active_cultivation_card")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.activeCultivationProtocol,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiGreenPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "$localizedCropName • ${bp.varietyName}",
                                style = MaterialTheme.typography.titleMedium,
                                color = BhoomiTextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        StatusBadge(
                            text = "${strings.stageProgressPrefix} $activeStageNumber ${strings.stageOfLabel} $stagesCount",
                            backgroundColor = BhoomiGreenSurface,
                            contentColor = BhoomiGreenPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Progress bar
                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = BhoomiGreenPrimary,
                        trackColor = Color(0xFFE8EFE8)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Sowing & Estimated Harvest Dates (never colliding)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Event,
                                contentDescription = null,
                                tint = BhoomiTextSecondary,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${strings.sowingDatePrefix}: $friendlySowingDate",
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Agriculture,
                                contentDescription = null,
                                tint = BhoomiGreenPrimary,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${strings.estHarvestPrefix}: $friendlyHarvestDate",
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiGreenPrimary,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Due This Week strip
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFFFF8E1),
                        border = BorderStroke(1.dp, BhoomiGoldAccent.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${strings.dueThisWeekLabel}: $localizedStageTitle",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = BhoomiEarthDark,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = currentDueStage?.dayRange ?: "",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiEarthBrown,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                            if (currentDueStage != null) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = currentDueStage.recommendedInputs,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BhoomiTextPrimary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(
                        thickness = 1.dp,
                        color = Color(0xFFE8EFE8)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    val cleanYieldLabel = strings.expectedYieldLabel
                        .replace("(Q/ha)", "")
                        .trim()
                    val cleanYieldValue = bp.expectedYieldPerHectare
                        .replace("(ICAR Verified)", "• ICAR Verified")
                        .trim()

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "$cleanYieldLabel: $cleanYieldValue",
                            style = MaterialTheme.typography.bodySmall,
                            color = BhoomiTextSecondary,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.fillMaxWidth()
                        )
                        FilledTonalButton(
                            onClick = { viewModel.navigateTo(Screen.CultivationBlueprint) },
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = BhoomiGreenSurface,
                                contentColor = BhoomiGreenPrimary
                            ),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 42.dp)
                                .testTag("dashboard_view_schedule_btn")
                        ) {
                            Text(
                                text = "${strings.openScheduleLink} →",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // 4. Balanced 2x2 Quick-Action Grid
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            SectionHeader(
                title = strings.agronomicDecisionModules,
                subtitle = strings.agronomicDecisionSubtitle
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickActionCard(
                    title = strings.nutrientScheduleCardTitle,
                    subtitle = strings.nutrientScheduleCardSub,
                    icon = Icons.Default.Science,
                    onClick = { viewModel.navigateTo(Screen.NutrientSchedule) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("quick_action_nutrients")
                )
                QuickActionCard(
                    title = strings.pathologyGuidanceCardTitle,
                    subtitle = strings.pathologyGuidanceCardSub,
                    icon = Icons.Default.BugReport,
                    onClick = { viewModel.navigateTo(Screen.Pathology) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("quick_action_pathology")
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickActionCard(
                    title = strings.cropSuitabilityEngineCardTitle,
                    subtitle = strings.cropSuitabilityEngineCardSub,
                    icon = Icons.Default.Verified,
                    onClick = { viewModel.navigateTo(Screen.CropSuitability) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("quick_action_suitability")
                )
                QuickActionCard(
                    title = strings.plotInfrastructureCardTitle,
                    subtitle = strings.plotInfrastructureCardSub,
                    icon = Icons.Default.Landscape,
                    onClick = { viewModel.navigateTo(Screen.PlotProfile) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("quick_action_plots")
                )
            }
        }

        // 5. Plot-Linked Market Intelligence Preview Strip
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { viewModel.navigateTo(Screen.MarketAnalysis) }
                .testTag("market_preview_card")
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                            contentDescription = null,
                            tint = BhoomiGreenPrimary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings.marketPriceIntelligenceTitle,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = BhoomiTextPrimary
                        )
                    }
                    Text(
                        text = "${strings.analyzeTrendsLink} →",
                        style = MaterialTheme.typography.labelMedium,
                        color = BhoomiGreenPrimary,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        softWrap = false
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                activeMarketObservations.forEachIndexed { idx, obs ->
                    if (idx > 0) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 8.dp),
                            color = Color(0xFFEDF2ED)
                        )
                    }
                    val localizedCrop = AgronomicContentLocalizer.localizeCropName(obs.cropName, lang)
                    val perKg = obs.modalPricePerQuintal / 100.0
                    val primaryPrice = if (usePerKg) {
                        "₹${String.format("%.1f", perKg)}/kg"
                    } else {
                        "₹${obs.modalPricePerQuintal.toInt()}/Q"
                    }
                    val secondaryPrice = if (usePerKg) {
                        "₹${obs.modalPricePerQuintal.toInt()}/Q"
                    } else {
                        "₹${String.format("%.1f", perKg)}/kg"
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "$localizedCrop (${obs.varietyName})",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = BhoomiTextPrimary
                            )
                            Text(
                                text = "${obs.apmcMarketName} • ${obs.monthYear}",
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = primaryPrice,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = BhoomiGreenPrimary
                            )
                            Text(
                                text = secondaryPrice,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                        }
                    }
                }
            }
        }

        // 6. Urgent Alerts Preview (Plot-Scaled)
        if (notifications.isNotEmpty()) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.navigateTo(Screen.Notifications) }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.NotificationsActive,
                                contentDescription = null,
                                tint = BhoomiWarningAmber,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = strings.recentAgronomicAlerts,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = BhoomiTextPrimary
                            )
                        }
                        StatusBadge(
                            text = "${notifications.count { !it.isRead }}",
                            backgroundColor = Color(0xFFFFF8E1),
                            contentColor = BhoomiEarthDark
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    notifications.take(2).forEachIndexed { idx, alert ->
                        if (idx > 0) {
                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 8.dp),
                                color = Color(0xFFEDF2ED)
                            )
                        }
                        Row(verticalAlignment = Alignment.Top) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 5.dp)
                                    .size(8.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(if (alert.isRead) BhoomiTextSecondary else BhoomiWarningAmber)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = AgronomicContentLocalizer.localizeNotificationTitle(alert.title, lang),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = BhoomiTextPrimary
                                )
                                Text(
                                    text = AgronomicContentLocalizer.localizeNotificationMessage(alert.message, lang),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BhoomiTextSecondary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // 7. Ask Bhoomi Voice Assistant (Coming Soon) Friendly Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = BhoomiGreenSurface),
            border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.25f)),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { viewModel.navigateTo(Screen.BharatVistaar) }
                .testTag("bharat_vistaar_card")
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = BhoomiGreenPrimary,
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.RecordVoiceOver,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.askBhoomiVoiceCardTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = BhoomiGreenPrimary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = strings.askBhoomiVoiceCardSub,
                        style = MaterialTheme.typography.bodySmall,
                        color = BhoomiTextSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier
            .heightIn(min = 104.dp)
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = BhoomiGreenSurface,
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = BhoomiGreenPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = BhoomiTextPrimary,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = BhoomiTextSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
