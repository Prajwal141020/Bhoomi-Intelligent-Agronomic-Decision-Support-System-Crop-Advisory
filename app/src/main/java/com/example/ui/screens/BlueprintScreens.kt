package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.CultivationTaskStage
import com.example.ui.components.BhoomiOutlinedTextField
import com.example.ui.components.MetricChip
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusBadge
import com.example.ui.components.TtsSpeakButton
import com.example.ui.localization.AgronomicContentLocalizer
import com.example.ui.localization.LocalAppLanguage
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.navigation.Screen
import com.example.ui.theme.*
import com.example.ui.viewmodel.BhoomiViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CropSelectionScreen(
    viewModel: BhoomiViewModel
) {
    val selectedVariety by viewModel.selectedVariety.collectAsStateWithLifecycle()
    val plots by viewModel.plots.collectAsStateWithLifecycle()
    val activePlotId by viewModel.activePlotId.collectAsStateWithLifecycle()
    val useAcres by viewModel.useAcresUnit.collectAsStateWithLifecycle()
    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current
    val varieties = remember { viewModel.getVarieties() }
    val activePlot = plots.find { it.id == activePlotId } ?: plots.firstOrNull()

    var currentVariety by remember(selectedVariety) {
        mutableStateOf(selectedVariety ?: varieties.first())
    }
    var sowingDate by remember { mutableStateOf("2025-02-01") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .testTag("crop_selection_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = strings.cropConfirmationTitle,
            subtitle = strings.cropConfirmationSub,
            icon = Icons.Default.Agriculture,
            onBackClick = { viewModel.navigateBack() }
        )

        // Registered Plot Selector
        if (plots.isNotEmpty()) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = strings.selectRegisteredPlotTitle,
                        style = MaterialTheme.typography.labelMedium,
                        color = BhoomiGreenPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        plots.forEach { plot ->
                            val isSelected = plot.id == activePlotId
                            val normalizedName = AgronomicContentLocalizer.normalizePlotName(plot.plotName)
                            val areaLabel = AgronomicContentLocalizer.formatArea(plot.areaHectares, useAcres, lang)
                            FilterChip(
                                selected = isSelected,
                                onClick = { viewModel.setActivePlot(plot.id) },
                                label = {
                                    Text(
                                        text = "$normalizedName ($areaLabel)",
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BhoomiGreenPrimary,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }
        }

        // Variety Picker Chips
        Text(
            text = strings.selectCultivarHeader,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = BhoomiTextPrimary
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            varieties.forEach { v ->
                FilterChip(
                    selected = currentVariety.id == v.id,
                    onClick = { currentVariety = v },
                    label = {
                        Text(
                            text = "${AgronomicContentLocalizer.localizeCropName(v.cropName, lang)} • ${v.varietyName}",
                            maxLines = 1,
                            softWrap = false
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BhoomiGreenPrimary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        // Selected Variety Specification Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = strings.selectedCultivarSpecs,
                    style = MaterialTheme.typography.labelMedium,
                    color = BhoomiGreenPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${AgronomicContentLocalizer.localizeCropName(currentVariety.cropName, lang)} (${currentVariety.varietyName})",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = BhoomiTextPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = currentVariety.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = BhoomiTextSecondary
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MetricChip(
                        label = strings.durationMetricLabel,
                        value = "${currentVariety.durationDays} ${strings.daysSuffix}",
                        modifier = Modifier.weight(1f)
                    )
                    MetricChip(
                        label = strings.potentialYieldMetricLabel,
                        value = "${currentVariety.potentialYieldQuintalsPerHa} Q/ha",
                        modifier = Modifier.weight(1f)
                    )
                    MetricChip(
                        label = strings.waterDemandMetricLabel,
                        value = AgronomicContentLocalizer.localizeWaterLevel(currentVariety.waterRequirementLevel, lang),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Sowing Date Input
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = strings.targetPlotAndSowingConfig,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = BhoomiTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${strings.activePlotPrefix}: ${
                        AgronomicContentLocalizer.normalizePlotName(activePlot?.plotName ?: "Plot-001")
                    } (${
                        AgronomicContentLocalizer.formatArea(activePlot?.areaHectares ?: 1.45, useAcres, lang)
                    })",
                    style = MaterialTheme.typography.bodySmall,
                    color = BhoomiTextSecondary
                )
                Spacer(modifier = Modifier.height(10.dp))
                BhoomiOutlinedTextField(
                    value = sowingDate,
                    onValueChange = { sowingDate = it },
                    label = strings.sowingTransplantingDateLabel,
                    leadingIcon = Icons.Default.Event,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "sowing_date_input"
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${strings.sowingDatePrefix}: ${AgronomicContentLocalizer.formatFriendlyDate(sowingDate)}  •  ${strings.estHarvestPrefix}: ${
                        AgronomicContentLocalizer.computeHarvestDateFormatted(sowingDate, currentVariety.durationDays)
                    }",
                    style = MaterialTheme.typography.labelSmall,
                    color = BhoomiGreenPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = {
                        viewModel.selectVarietyForCultivation(currentVariety)
                        viewModel.generateBlueprint(sowingDate)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("generate_blueprint_confirm_btn")
                ) {
                    Icon(imageVector = Icons.Default.AutoGraph, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = strings.generateCultivationBlueprintBtn,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CultivationBlueprintScreen(
    viewModel: BhoomiViewModel
) {
    val blueprint by viewModel.cultivationBlueprint.collectAsStateWithLifecycle()
    val plots by viewModel.plots.collectAsStateWithLifecycle()
    val activePlotId by viewModel.activePlotId.collectAsStateWithLifecycle()
    val useAcres by viewModel.useAcresUnit.collectAsStateWithLifecycle()
    val ttsEnabled by viewModel.ttsEnabled.collectAsStateWithLifecycle()

    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current
    val activePlot = plots.find { it.id == activePlotId } ?: plots.firstOrNull()
    val plotAreaHa = activePlot?.areaHectares ?: 1.45
    val plotDisplayName = AgronomicContentLocalizer.normalizePlotName(
        activePlot?.plotName ?: strings.activePlotPrefix
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .testTag("blueprint_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Active Plot Switcher Chips
        if (plots.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                plots.forEach { plot ->
                    val isSelected = plot.id == activePlotId
                    val normalizedName = AgronomicContentLocalizer.normalizePlotName(plot.plotName)
                    val formattedArea = AgronomicContentLocalizer.formatArea(plot.areaHectares, useAcres, lang)
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.setActivePlot(plot.id) },
                        label = {
                            Text(
                                text = "$normalizedName • $formattedArea",
                                style = MaterialTheme.typography.labelSmall,
                                maxLines = 1,
                                softWrap = false
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Landscape,
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BhoomiGreenPrimary,
                            selectedLabelColor = Color.White,
                            selectedLeadingIconColor = Color.White
                        ),
                        modifier = Modifier.testTag("blueprint_plot_chip_${plot.id}")
                    )
                }
            }
        }

        val bp = blueprint
        if (bp == null) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = strings.noActiveBlueprintMsg,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { viewModel.navigateTo(Screen.CropSelection) },
                        colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary)
                    ) {
                        Text(strings.configureCropSowingDateBtn)
                    }
                }
            }
            return@Column
        }

        // Crop Lifecycle Progress Header Card
        val totalStages = bp.stages.size.coerceAtLeast(1)
        val completedStages = bp.stages.count { it.status == "Completed" }
        val activeStage = bp.stages.firstOrNull { it.status == "Due" }
            ?: bp.stages.firstOrNull { it.status != "Completed" }
            ?: bp.stages.lastOrNull()
        val activeStageOrder = activeStage?.stageOrder ?: completedStages.coerceAtLeast(1)
        val progressFraction = (completedStages.toFloat() / totalStages.toFloat()).coerceIn(0.08f, 1f)
        val localizedCropName = AgronomicContentLocalizer.localizeCropName(bp.cropName, lang)
        val friendlySowingDate = AgronomicContentLocalizer.formatFriendlyDate(bp.sowingDate)
        val friendlyHarvestDate = AgronomicContentLocalizer.computeHarvestDateFormatted(
            bp.sowingDate,
            bp.totalDurationDays
        )
        val formattedPlotArea = AgronomicContentLocalizer.formatArea(plotAreaHa, useAcres, lang)

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = BhoomiGreenPrimary),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "$plotDisplayName ($formattedPlotArea)",
                            style = MaterialTheme.typography.labelSmall,
                            color = BhoomiGoldLight,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "$localizedCropName • ${bp.varietyName}",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    StatusBadge(
                        text = "${strings.stageProgressPrefix} $activeStageOrder ${strings.stageOfLabel} $totalStages",
                        backgroundColor = BhoomiGoldAccent,
                        contentColor = BhoomiTextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                LinearProgressIndicator(
                    progress = { progressFraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = BhoomiGoldAccent,
                    trackColor = Color.White.copy(alpha = 0.22f)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Sowing Date & Computed Harvest Date with explicit spacing so they never collide
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = Color.White.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)) {
                            Text(
                                text = strings.sowingDatePrefix,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.80f),
                                maxLines = 1
                            )
                            Text(
                                text = friendlySowingDate,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                    Surface(
                        color = Color.White.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)) {
                            Text(
                                text = strings.estHarvestPrefix,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiGoldLight,
                                maxLines = 1
                            )
                            Text(
                                text = friendlyHarvestDate,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${strings.expectedYieldLabel}: ${bp.expectedYieldPerHectare}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.90f),
                        fontWeight = FontWeight.Medium
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(
                            color = Color.White.copy(alpha = 0.18f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.clickable { viewModel.navigateTo(Screen.NutrientSchedule) }
                        ) {
                            Text(
                                text = strings.nutrientScheduleCardTitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                        Surface(
                            color = Color.White.copy(alpha = 0.18f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .clickable { viewModel.navigateTo(Screen.CropSelection) }
                                .testTag("change_variety_blueprint_btn")
                        ) {
                            Text(
                                text = strings.changeVarietyBtn,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiGoldLight,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }

        // Accordion Stage Timeline Cards
        bp.stages.forEachIndexed { idx, task ->
            val isLast = idx == bp.stages.lastIndex
            BlueprintStageAccordionCard(
                task = task,
                sowingDateIso = bp.sowingDate,
                plotAreaHa = plotAreaHa,
                useAcres = useAcres,
                plotDisplayName = plotDisplayName,
                ttsEnabled = ttsEnabled,
                isLastStage = isLast,
                onStatusChange = { newStatus, note ->
                    viewModel.updateTaskStatus(idx, newStatus, note)
                }
            )
        }
    }
}

@Composable
private fun BlueprintStageAccordionCard(
    task: CultivationTaskStage,
    sowingDateIso: String,
    plotAreaHa: Double,
    useAcres: Boolean,
    plotDisplayName: String,
    ttsEnabled: Boolean,
    isLastStage: Boolean,
    onStatusChange: (String, String) -> Unit
) {
    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current

    val isCompleted = task.status == "Completed"
    val isDue = task.status == "Due"

    // Default expanded only for the current "Due" stage; completed & upcoming collapsed by default
    var expanded by remember(task.stageOrder, task.status) {
        mutableStateOf(isDue)
    }
    var notesText by remember(task.farmerNotes) { mutableStateOf(task.farmerNotes) }

    val localizedStageTitle = AgronomicContentLocalizer.localizeStageTitle(task.stageTitle, lang)
    val calendarWindow = AgronomicContentLocalizer.computeStageCalendarWindow(sowingDateIso, task.dayRange)
    val scaledInputs = AgronomicContentLocalizer.scaleDosageForPlot(
        rawDosage = task.recommendedInputs,
        areaHa = plotAreaHa,
        useAcres = useAcres,
        plotName = plotDisplayName,
        lang = lang
    )

    val nodeColor = when (task.status) {
        "Completed" -> BhoomiSuccessGreen
        "Due" -> BhoomiWarningAmber
        else -> Color(0xFFB0BEC5)
    }
    val cardBorderColor = when (task.status) {
        "Due" -> BhoomiGreenPrimary
        "Completed" -> BhoomiSuccessGreen.copy(alpha = 0.35f)
        else -> Color(0xFFE2E8E2)
    }
    val cardBorderWidth = if (isDue) 1.5.dp else 1.dp

    val localizedActionText = remember(task.stageOrder, task.actionRequired, lang) {
        AgronomicContentLocalizer.localizeStageAction(task.stageOrder, task.actionRequired, lang)
    }
    val localizedIrrigationTarget = remember(task.stageOrder, task.irrigationTarget, lang) {
        AgronomicContentLocalizer.localizeIrrigationTarget(task.stageOrder, task.irrigationTarget, lang)
    }

    // Split instructions into readable bullet points
    val bulletSteps = remember(localizedActionText) {
        localizedActionText
            .split(". ", "। ")
            .map { it.trim().trimEnd('.', '।') }
            .filter { it.isNotBlank() }
    }

    val speechPayload = remember(localizedStageTitle, calendarWindow, localizedActionText, scaledInputs) {
        "$localizedStageTitle. $calendarWindow. $localizedActionText. $scaledInputs"
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        // Slim Vertical Timeline Spine
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .width(26.dp)
                .padding(top = 14.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = nodeColor,
                modifier = Modifier.size(20.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(13.dp)
                        )
                    } else {
                        Text(
                            text = task.stageOrder.toString(),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            if (!isLastStage) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(if (expanded) 220.dp else 44.dp)
                        .background(nodeColor.copy(alpha = 0.35f))
                )
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isCompleted && !expanded) Color(0xFFFDFEFD) else Color.White
            ),
            border = BorderStroke(cardBorderWidth, cardBorderColor),
            elevation = CardDefaults.cardElevation(defaultElevation = if (isDue) 2.dp else 0.dp),
            modifier = Modifier
                .weight(1f)
                .testTag("stage_card_${task.stageOrder}")
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                // Collapsed/Header Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expanded = !expanded },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = localizedStageTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = BhoomiTextPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "$calendarWindow  •  ${task.dayRange}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isDue) BhoomiGreenPrimary else BhoomiTextSecondary,
                            fontWeight = if (isDue) FontWeight.SemiBold else FontWeight.Normal
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val badgeBg = when (task.status) {
                            "Completed" -> BhoomiSuccessGreen.copy(alpha = 0.14f)
                            "Due" -> BhoomiWarningAmber.copy(alpha = 0.18f)
                            else -> Color(0xFFECEFF1)
                        }
                        val badgeFg = when (task.status) {
                            "Completed" -> BhoomiSuccessGreen
                            "Due" -> BhoomiEarthDark
                            else -> BhoomiTextSecondary
                        }
                        val statusText = when (task.status) {
                            "Completed" -> strings.completedStatusBtn
                            "Due" -> strings.inProgressStatusBtn
                            else -> strings.upcomingStatusBtn
                        }
                        StatusBadge(
                            text = statusText,
                            backgroundColor = badgeBg,
                            contentColor = badgeFg
                        )
                        Icon(
                            imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = if (expanded) strings.collapseDetailsLabel else strings.tapToExpandStage,
                            tint = BhoomiTextSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                // Expanded Accordion Content
                AnimatedVisibility(visible = expanded) {
                    Column(modifier = Modifier.padding(top = 12.dp)) {
                        HorizontalDivider(color = Color(0xFFEDF2ED))
                        Spacer(modifier = Modifier.height(10.dp))

                        // TTS Audio Read-Aloud Button + Section Label
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = strings.actionStepsLabel,
                                style = MaterialTheme.typography.labelMedium,
                                color = BhoomiGreenPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            TtsSpeakButton(
                                textToSpeak = speechPayload,
                                enabled = ttsEnabled
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        // Bulleted Action Steps
                        bulletSteps.forEach { step ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = "•",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = BhoomiGreenPrimary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(end = 8.dp)
                                )
                                Text(
                                    text = step,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BhoomiTextPrimary
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Plot-Scaled Inputs & Water Box
                        Surface(
                            color = BhoomiGreenSurface,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.2f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = strings.inputsAndWaterLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiGreenPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = scaledInputs,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BhoomiTextPrimary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "${strings.irrigationTargetPrefix}: $localizedIrrigationTarget",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BhoomiEarthDark
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Cultivator Field Observation Note
                        BhoomiOutlinedTextField(
                            value = notesText,
                            onValueChange = {
                                notesText = it
                                onStatusChange(task.status, it)
                            },
                            label = strings.cultivatorFieldNotesLabel,
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "stage_notes_${task.stageOrder}"
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Status Pills
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(
                                "Completed" to strings.completedStatusBtn,
                                "Due" to strings.inProgressStatusBtn,
                                "Upcoming" to strings.upcomingStatusBtn
                            ).forEach { (statusCode, localizedLabel) ->
                                val selected = task.status == statusCode
                                FilterChip(
                                    selected = selected,
                                    onClick = { onStatusChange(statusCode, notesText) },
                                    label = {
                                        Text(
                                            text = localizedLabel,
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = BhoomiGreenPrimary,
                                        selectedLabelColor = Color.White
                                    ),
                                    modifier = Modifier.testTag("stage_${task.stageOrder}_status_$statusCode")
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Full-Width Bottom Action Footer Button (never wraps vertically)
                Button(
                    onClick = {
                        val nextStatus = if (isCompleted) "Due" else "Completed"
                        onStatusChange(nextStatus, notesText)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isCompleted) BhoomiSuccessGreen else BhoomiGreenPrimary
                    ),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                        .testTag("quick_complete_stage_${task.stageOrder}")
                ) {
                    Icon(
                        imageVector = if (isCompleted) Icons.Default.CheckCircle else Icons.Default.Done,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isCompleted) "${strings.completedStatusBtn} ✓" else strings.markCompletedBtn,
                        style = MaterialTheme.typography.labelMedium,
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
