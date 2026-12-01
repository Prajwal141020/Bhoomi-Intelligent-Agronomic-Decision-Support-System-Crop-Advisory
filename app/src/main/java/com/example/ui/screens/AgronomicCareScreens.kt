package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.PathologyRecord
import com.example.ui.components.BhoomiDropdownField
import com.example.ui.components.BhoomiOutlinedTextField
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusBadge
import com.example.ui.components.TtsSpeakButton
import com.example.ui.localization.AgronomicContentLocalizer
import com.example.ui.localization.LocalAppLanguage
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.theme.*
import com.example.ui.viewmodel.BhoomiViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NutrientScheduleScreen(
    viewModel: BhoomiViewModel
) {
    val activeTab by viewModel.nutrientTypeTab.collectAsStateWithLifecycle()
    val blueprint by viewModel.cultivationBlueprint.collectAsStateWithLifecycle()
    val plots by viewModel.plots.collectAsStateWithLifecycle()
    val activePlotId by viewModel.activePlotId.collectAsStateWithLifecycle()
    val useAcres by viewModel.useAcresUnit.collectAsStateWithLifecycle()
    val ttsEnabled by viewModel.ttsEnabled.collectAsStateWithLifecycle()

    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current

    val activePlot = plots.find { it.id == activePlotId } ?: plots.firstOrNull()
    val plotAreaHa = activePlot?.areaHectares ?: 1.45
    val plotName = AgronomicContentLocalizer.normalizePlotName(activePlot?.plotName ?: "Plot-001")
    val formattedPlotArea = AgronomicContentLocalizer.formatArea(plotAreaHa, useAcres, lang)

    val scheduleItems = remember(activeTab, blueprint) {
        viewModel.getActiveNutrientSchedule()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .testTag("nutrient_schedule_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = strings.precisionNutrientTitle,
            subtitle = "$plotName ($formattedPlotArea) • ${
                AgronomicContentLocalizer.localizeCropName(blueprint?.cropName ?: "Paddy", lang)
            } (${blueprint?.varietyName ?: "MTU-1010"})",
            icon = Icons.Default.Science,
            onBackClick = { viewModel.navigateBack() }
        )

        // Plot Switcher Row
        if (plots.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                plots.forEach { plot ->
                    val isSelected = plot.id == activePlotId
                    val normName = AgronomicContentLocalizer.normalizePlotName(plot.plotName)
                    val areaStr = AgronomicContentLocalizer.formatArea(plot.areaHectares, useAcres, lang)
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.setActivePlot(plot.id) },
                        label = {
                            Text(
                                text = "$normName • $areaStr",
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

        // Segmented Toggle: Chemical NPK vs Organic & Bio-Input
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            listOf(
                "Chemical" to strings.chemicalNpkTab,
                "Organic" to strings.organicBioTab
            ).forEach { (typeCode, label) ->
                val isSelected = activeTab == typeCode
                Button(
                    onClick = { viewModel.setNutrientTypeTab(typeCode) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) BhoomiGreenPrimary else Color.White,
                        contentColor = if (isSelected) Color.White else BhoomiTextPrimary
                    ),
                    border = if (isSelected) null else BorderStroke(1.dp, Color(0xFFE2E8E2)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("nutrient_tab_$typeCode")
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Redesigned Dosage Cards (with 50 DAS pill in header & Total for Your Plot highlighted box)
        scheduleItems.forEach { item ->
            val localizedStage = AgronomicContentLocalizer.localizeStageTitle(item.growthStage, lang)
            val totalForPlotText = AgronomicContentLocalizer.scaleDosageForPlot(
                rawDosage = item.dosagePerHectare,
                areaHa = plotAreaHa,
                useAcres = useAcres,
                plotName = plotName,
                lang = lang
            )
            val calendarBadge = blueprint?.sowingDate?.let { sowingIso ->
                if (item.targetDaysAfterSowing > 0) {
                    AgronomicContentLocalizer.computeStageCalendarWindow(
                        sowingIso,
                        "Day ${item.targetDaysAfterSowing}–${item.targetDaysAfterSowing + 5}"
                    )
                } else {
                    AgronomicContentLocalizer.formatFriendlyDate(sowingIso)
                }
            } ?: "${item.targetDaysAfterSowing} ${strings.dasSuffix}"

            val speechText = "$localizedStage. ${item.inputName}. $totalForPlotText. ${item.applicationMethod}"

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Header with Stage Title + Non-Wrapping 50 DAS Pill
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = localizedStage,
                                style = MaterialTheme.typography.labelMedium,
                                color = BhoomiGreenPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = item.inputName,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = BhoomiTextPrimary
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        StatusBadge(
                            text = "${item.targetDaysAfterSowing} ${strings.dasSuffix} • $calendarBadge",
                            backgroundColor = Color(0xFFFFF8E1),
                            contentColor = BhoomiEarthDark
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Bold Highlighted Box: Total Required for Farmer's Active Plot
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = BhoomiGreenSurface,
                        border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${strings.totalForYourPlotPrefix} ($plotName • $formattedPlotArea)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiGreenPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                TtsSpeakButton(
                                    textToSpeak = speechText,
                                    enabled = ttsEnabled
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = totalForPlotText,
                                style = MaterialTheme.typography.titleSmall,
                                color = BhoomiTextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${strings.perHaRatePrefix}: ${AgronomicContentLocalizer.localizePerHaDosageSentence(item.dosagePerHectare, lang)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Concise Application Method & Micro-Nutrient Tip (Fertilizer names preserved in English)
                    Text(
                        text = "${strings.methodPrefix}: ${AgronomicContentLocalizer.localizeNutrientMethod(item.applicationMethod, lang)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = BhoomiTextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${strings.notePrefix}: ${AgronomicContentLocalizer.localizeNutrientNote(item.microNutrientNotes, lang)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = BhoomiTextSecondary
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PathologyScreen(
    viewModel: BhoomiViewModel
) {
    val selectedCropId by viewModel.pathologyCropFilter.collectAsStateWithLifecycle()
    val symptomInput by viewModel.diagnosticSymptomInput.collectAsStateWithLifecycle()
    val diagnosisResult by viewModel.diagnosticResult.collectAsStateWithLifecycle()
    val capturedBitmap by viewModel.capturedLeafBitmap.collectAsStateWithLifecycle()
    val capturedUri by viewModel.capturedLeafUri.collectAsStateWithLifecycle()
    val plots by viewModel.plots.collectAsStateWithLifecycle()
    val activePlotId by viewModel.activePlotId.collectAsStateWithLifecycle()
    val useAcres by viewModel.useAcresUnit.collectAsStateWithLifecycle()
    val ttsEnabled by viewModel.ttsEnabled.collectAsStateWithLifecycle()

    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current
    val crops = remember { viewModel.getCrops() }

    val activePlot = plots.find { it.id == activePlotId } ?: plots.firstOrNull()
    val plotAreaHa = activePlot?.areaHectares ?: 1.45
    val plotName = AgronomicContentLocalizer.normalizePlotName(activePlot?.plotName ?: "Plot-001")
    val formattedPlotArea = AgronomicContentLocalizer.formatArea(plotAreaHa, useAcres, lang)

    val catalog = remember(selectedCropId) { viewModel.getPathologyCatalog() }

    // Real Android Camera Capture Launcher (Zero-permission TakePicturePreview)
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            viewModel.setCapturedLeafBitmap(bitmap)
        }
    }

    // Real Android Photo Picker Launcher (Zero-permission PickVisualMedia)
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            viewModel.setCapturedLeafUri(uri.toString())
        }
    }

    val quickSymptomChips = remember(selectedCropId) {
        when (selectedCropId) {
            "crop-arecanut" -> listOf("Nut Shedding (Koleroga)", "Crown Rot", "Spindle Bug", "Yellow Leaf")
            "crop-coffee" -> listOf("Orange Leaf Rust", "White Stem Borer", "Berry Borer")
            "crop-pepper" -> listOf("Quick Wilt Collar Rot", "Pollu Beetle", "Yellowing Vines")
            "crop-cardamom" -> listOf("Capsule Rot (Azhukal)", "Thrips Scarring", "Rhizome Rot")
            "crop-banana" -> listOf("Yellow Lower Leaves", "Sigatoka Leaf Spot", "Pseudostem Splitting")
            else -> listOf("Spindle Leaf Lesions", "Neck Rot", "Hopperburn", "Dead Heart", "White Earhead")
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .testTag("pathology_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Clean "Diagnose Crop Hero" Card (Real Camera / Gallery Upload + Symptom Search)
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings.symptomMatcherTitle,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = BhoomiGreenPrimary
                        )
                        Text(
                            text = "$plotName ($formattedPlotArea)",
                            style = MaterialTheme.typography.labelSmall,
                            color = BhoomiTextSecondary
                        )
                    }
                    StatusBadge(
                        text = AgronomicContentLocalizer.localizeCropName(
                            crops.find { it.id == selectedCropId }?.cropName ?: "Paddy",
                            lang
                        ),
                        backgroundColor = BhoomiGreenSurface,
                        contentColor = BhoomiGreenPrimary
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Unified Camera Capture & Gallery Upload CTA Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { cameraLauncher.launch(null) },
                        colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .testTag("capture_leaf_camera_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.PhotoCamera,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = strings.scanUploadLeafPhotoBtn,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    FilledTonalButton(
                        onClick = {
                            galleryLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = BhoomiGreenSurface,
                            contentColor = BhoomiGreenPrimary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(44.dp)
                            .testTag("pick_leaf_gallery_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.PhotoLibrary,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Captured Leaf Photo Thumbnail Preview Banner
                if (capturedBitmap != null || capturedUri != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = BhoomiGreenSurface,
                        border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.3f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                if (capturedBitmap != null) {
                                    Image(
                                        bitmap = capturedBitmap!!.asImageBitmap(),
                                        contentDescription = "Captured Leaf",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .size(48.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                    )
                                } else {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = BhoomiGreenPrimary,
                                        modifier = Modifier.size(48.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Default.Image,
                                                contentDescription = null,
                                                tint = Color.White
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = strings.capturedLeafPreviewLabel,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = BhoomiGreenPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = capturedUri ?: "Camera Leaf Sample Ready",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = BhoomiTextSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            IconButton(onClick = { viewModel.clearCapturedLeafMedia() }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Clear",
                                    tint = BhoomiTextSecondary
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Symptom Search Field + Match Action
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BhoomiOutlinedTextField(
                        value = symptomInput,
                        onValueChange = { viewModel.setDiagnosticSymptomInput(it) },
                        label = strings.observedSymptomsInputLabel,
                        leadingIcon = Icons.Default.Search,
                        modifier = Modifier.weight(1f),
                        testTag = "symptom_input_field"
                    )
                    FilledTonalButton(
                        onClick = { viewModel.performSymptomDiagnosis() },
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = BhoomiGreenPrimary,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(54.dp)
                            .testTag("match_symptom_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Troubleshoot,
                            contentDescription = strings.matchSymptomsBtn
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // 1-Row Quick Symptom Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    quickSymptomChips.forEach { symptom ->
                        val localizedChip = AgronomicContentLocalizer.localizeQuickSymptomChip(symptom, lang)
                        SuggestionChip(
                            onClick = {
                                viewModel.setDiagnosticSymptomInput(symptom)
                                viewModel.performSymptomDiagnosis()
                            },
                            label = {
                                Text(
                                    text = localizedChip,
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            },
                            colors = SuggestionChipDefaults.suggestionChipColors(
                                containerColor = Color(0xFFF3F7F3),
                                labelColor = BhoomiGreenPrimary
                            )
                        )
                    }
                }

                // Diagnosis Match Result Card
                diagnosisResult?.let { diag ->
                    Spacer(modifier = Modifier.height(12.dp))
                    PathologyDiseaseCard(
                        item = diag,
                        plotAreaHa = plotAreaHa,
                        plotName = plotName,
                        formattedPlotArea = formattedPlotArea,
                        ttsEnabled = ttsEnabled,
                        isPrimaryMatch = true
                    )
                }
            }
        }

        // 2. Crop Switcher Dropdown + Pinned Crop Filter Chips
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                val cropDropdownOptions = remember(crops, lang) {
                    listOf(strings.allCropsChip) + crops.map {
                        "${AgronomicContentLocalizer.localizeCropName(it.cropName, lang)} (${it.cropName})"
                    }
                }
                val currentCropDisplay = remember(selectedCropId, crops, lang) {
                    val found = crops.find { it.id == selectedCropId }
                    if (found != null) {
                        "${AgronomicContentLocalizer.localizeCropName(found.cropName, lang)} (${found.cropName})"
                    } else {
                        strings.allCropsChip
                    }
                }

                BhoomiDropdownField(
                    label = strings.pathologyCatalogHeader,
                    selectedValue = currentCropDisplay,
                    options = cropDropdownOptions,
                    onOptionSelected = { chosen ->
                        if (chosen == strings.allCropsChip) {
                            viewModel.setPathologyCropFilter(null)
                        } else {
                            val matchedCrop = crops.find { chosen.contains(it.cropName, ignoreCase = true) }
                            viewModel.setPathologyCropFilter(matchedCrop?.id)
                        }
                    },
                    leadingIcon = Icons.Default.Spa,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedCropId == null,
                        onClick = { viewModel.setPathologyCropFilter(null) },
                        label = {
                            Text(
                                text = strings.allCropsChip,
                                maxLines = 1,
                                softWrap = false
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BhoomiGreenPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                    crops.forEach { c ->
                        FilterChip(
                            selected = selectedCropId == c.id,
                            onClick = { viewModel.setPathologyCropFilter(c.id) },
                            label = {
                                Text(
                                    text = AgronomicContentLocalizer.localizeCropName(c.cropName, lang),
                                    maxLines = 1,
                                    softWrap = false
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BhoomiGreenPrimary,
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier.testTag("pathology_crop_chip_${c.id}")
                        )
                    }
                }
            }
        }

        // 3. Pathology Catalog Cards with Segmented Tabs & 15L Knapsack Sprayer Dosage
        catalog.forEach { item ->
            PathologyDiseaseCard(
                item = item,
                plotAreaHa = plotAreaHa,
                plotName = plotName,
                formattedPlotArea = formattedPlotArea,
                ttsEnabled = ttsEnabled,
                isPrimaryMatch = false
            )
        }
    }
}

@Composable
private fun PathologyDiseaseCard(
    item: PathologyRecord,
    plotAreaHa: Double,
    plotName: String,
    formattedPlotArea: String,
    ttsEnabled: Boolean,
    isPrimaryMatch: Boolean
) {
    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current
    var activeTabIndex by remember(item.id) { mutableIntStateOf(1) } // Default to Chemical/Sprayer tab

    val localizedCrop = AgronomicContentLocalizer.localizeCropName(item.cropName, lang)
    val localizedDiseaseName = AgronomicContentLocalizer.localizePathologyName(item.name, lang)
    val localizedCategory = AgronomicContentLocalizer.localizePathologyCategory(item.category, lang)
    val localizedSymptoms = AgronomicContentLocalizer.localizePathologySymptoms(item.symptoms, lang)
    val localizedStage = AgronomicContentLocalizer.localizeStageTitle(item.susceptibleStage, lang)
    val knapsackGuidance = remember(item.chemicalControl, plotAreaHa, lang) {
        AgronomicContentLocalizer.scaleSprayForKnapsack15L(item.chemicalControl, plotAreaHa, lang)
    }

    val isFungalOrBacterial = item.category.contains("Fung", ignoreCase = true) ||
        item.category.contains("Disease", ignoreCase = true) ||
        item.category.contains("Bact", ignoreCase = true)

    val speechPayload = remember(localizedDiseaseName, localizedSymptoms, knapsackGuidance, item.chemicalControl) {
        "$localizedDiseaseName. $localizedSymptoms. $knapsackGuidance. ${item.chemicalControl}"
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isPrimaryMatch) Color(0xFFF4FAF4) else Color.White
        ),
        border = BorderStroke(
            width = if (isPrimaryMatch) 1.5.dp else 1.dp,
            color = if (isPrimaryMatch) BhoomiGreenPrimary else Color(0xFFE2E8E2)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Card Header with Visual Reference Icon Thumbnail + Title + TTS Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isFungalOrBacterial) Color(0xFFFFF3E0) else Color(0xFFE8F5E9),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isFungalOrBacterial) Icons.Default.Coronavirus else Icons.Default.BugReport,
                                contentDescription = localizedCategory,
                                tint = if (isFungalOrBacterial) BhoomiEarthBrown else BhoomiGreenPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        if (isPrimaryMatch) {
                            Text(
                                text = strings.primaryDiagnosticMatchLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiGreenPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "$localizedCrop • $localizedDiseaseName",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = BhoomiTextPrimary
                        )
                        Text(
                            text = "${item.scientificName} • $localizedStage",
                            style = MaterialTheme.typography.labelSmall,
                            color = BhoomiTextSecondary
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    StatusBadge(
                        text = localizedCategory,
                        backgroundColor = if (isFungalOrBacterial) BhoomiWarningAmber.copy(alpha = 0.2f) else BhoomiErrorRed.copy(alpha = 0.14f),
                        contentColor = if (isFungalOrBacterial) BhoomiEarthDark else BhoomiErrorRed
                    )
                    TtsSpeakButton(
                        textToSpeak = speechPayload,
                        enabled = ttsEnabled
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Symptoms Summary
            Text(
                text = "${strings.symptomsPrefix}: $localizedSymptoms",
                style = MaterialTheme.typography.bodySmall,
                color = BhoomiTextPrimary
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Highlighted 15L Knapsack Sprayer & Plot-Scaled Tank Dosage Box
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = BhoomiGreenSurface,
                border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.25f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Opacity,
                        contentDescription = null,
                        tint = BhoomiGreenPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "${strings.knapsack15LPrefix} • $plotName ($formattedPlotArea)",
                            style = MaterialTheme.typography.labelSmall,
                            color = BhoomiGreenPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = knapsackGuidance,
                            style = MaterialTheme.typography.labelMedium,
                            color = BhoomiTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Compact Segmented Tabs: Prevent | Chemical | Organic | Safety / PHI
            val tabs = listOf(
                strings.tabPrevent,
                strings.tabChemical,
                strings.tabOrganic,
                strings.tabSafetyPhi
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                tabs.forEachIndexed { idx, tabTitle ->
                    val isSelected = activeTabIndex == idx
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) BhoomiGreenPrimary else Color(0xFFF3F6F3),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { activeTabIndex = idx }
                    ) {
                        Text(
                            text = tabTitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isSelected) Color.White else BhoomiTextSecondary,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .padding(horizontal = 6.dp, vertical = 7.dp)
                                .wrapContentWidth(Alignment.CenterHorizontally)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Active Tab Content Box (Preserves chemical/bio-agent names in English)
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color(0xFFF9FBF9),
                border = BorderStroke(1.dp, Color(0xFFE8EFE8)),
                modifier = Modifier.fillMaxWidth()
            ) {
                val contentText = AgronomicContentLocalizer.localizePathologyTabContent(
                    tabIndex = activeTabIndex,
                    item = item,
                    lang = lang
                )
                val contentColor = when (activeTabIndex) {
                    1 -> BhoomiGreenPrimary
                    2 -> BhoomiSuccessGreen
                    3 -> BhoomiErrorRed
                    else -> BhoomiTextPrimary
                }
                Text(
                    text = contentText,
                    style = MaterialTheme.typography.bodySmall,
                    color = contentColor,
                    fontWeight = if (activeTabIndex == 1) FontWeight.SemiBold else FontWeight.Normal,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}
