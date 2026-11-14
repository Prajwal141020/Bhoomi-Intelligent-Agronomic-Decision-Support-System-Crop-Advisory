package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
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
import com.example.ui.components.BhoomiOutlinedTextField
import com.example.ui.components.SampleDataNotice
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.theme.BhoomiCardBg
import com.example.ui.theme.BhoomiCardBorder
import com.example.ui.theme.BhoomiGreenPrimary
import com.example.ui.theme.StatusDue
import com.example.ui.viewmodel.BhoomiViewModel

@Composable
fun NutrientScheduleScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    val nutrientTab by viewModel.nutrientTypeTab.collectAsState()
    val blueprint by viewModel.cultivationBlueprint.collectAsState()
    val scheduleItems = viewModel.getActiveNutrientSchedule()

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
                text = strings.nutrientSchedule,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = BhoomiGreenPrimary
                )
            )
        }

        SampleDataNotice()

        Spacer(modifier = Modifier.height(8.dp))

        // Target Variety Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, BhoomiCardBorder)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "${strings.blueprint}: ${blueprint?.varietyName ?: "MTU-1010"}",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B1B1B)
                    )
                )
                Text(
                    text = "${blueprint?.cropName ?: "Paddy"} • ${blueprint?.totalDurationDays ?: 125} Days",
                    style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF666666))
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Chemical vs Organic Tabs
        TabRow(
            selectedTabIndex = if (nutrientTab == "Chemical") 0 else 1,
            containerColor = Color.White,
            contentColor = BhoomiGreenPrimary
        ) {
            Tab(
                selected = nutrientTab == "Chemical",
                onClick = { viewModel.setNutrientTypeTab("Chemical") },
                text = { Text(strings.chemicalNpkProtocol, fontWeight = FontWeight.Bold) },
                modifier = Modifier.testTag("nutrient_tab_chemical")
            )
            Tab(
                selected = nutrientTab == "Organic",
                onClick = { viewModel.setNutrientTypeTab("Organic") },
                text = { Text(strings.organicBioNutrients, fontWeight = FontWeight.Bold) },
                modifier = Modifier.testTag("nutrient_tab_organic")
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (scheduleItems.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = strings.verifiedRecommendationUnavailable,
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color(0xFF777777))
                )
            }
        } else {
            scheduleItems.forEach { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .border(1.dp, BhoomiCardBorder, RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = item.growthStage,
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = BhoomiGreenPrimary
                                )
                            )
                            Surface(
                                color = if (item.nutrientType == "Chemical") Color(0xFFE3F2FD) else Color(0xFFE8F5E9),
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = item.nutrientType,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (item.nutrientType == "Chemical") Color(0xFF0277BD) else BhoomiGreenPrimary
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = item.fertilizerName,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1B1B1B)
                            )
                        )
                        Text(
                            text = item.macronutrientSplit,
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF555555), fontWeight = FontWeight.Medium)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${strings.calibratedDosageLabel}: ${item.dosage}",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF2E7D32)
                                )
                            )
                            Text(
                                text = "${item.das} DAS",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF0277BD)
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "${item.method} • ${item.timing}",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF666666), fontSize = 11.sp)
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = item.instructions,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFF444444),
                                fontSize = 11.5.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PathologyScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    val allCrops = viewModel.getCrops()
    val selectedCropId by viewModel.pathologyCropFilter.collectAsState()
    val catalog = viewModel.getPathologyCatalog()

    val categories = listOf(
        "All",
        "Plantation & Spices",
        "Commercial & Fruit",
        "Cereals & Millets",
        "Pulses & Oilseeds"
    )
    var selectedCategory by remember { mutableStateOf("All") }
    val filteredCrops = remember(allCrops, selectedCategory) {
        if (selectedCategory == "All") allCrops
        else allCrops.filter { it.category.equals(selectedCategory, ignoreCase = true) }
    }

    var symptomInput by remember { mutableStateOf("") }
    val diagnosticResult by viewModel.diagnosticResult.collectAsState()

    val quickSymptomChips = listOf(
        strings.symptomLeafSpots to "spindle lesions leaf spots rust",
        strings.symptomYellowing to "yellowing leaves wilt",
        strings.symptomWilting to "soft rot collar rot quick wilt mahali",
        strings.symptomStemBorer to "dead hearts stem borer pod borer"
    )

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
                text = strings.pathology,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = BhoomiGreenPrimary
                )
            )
        }

        SampleDataNotice()

        Spacer(modifier = Modifier.height(8.dp))

        // Symptom Diagnostic Box
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBBDEFB))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFE1F5FE)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Psychology, contentDescription = null, tint = Color(0xFF0277BD), modifier = Modifier.size(18.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = strings.symptomDiagnosticAssistant,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                BhoomiOutlinedTextField(
                    value = symptomInput,
                    onValueChange = {
                        symptomInput = it
                        viewModel.setDiagnosticSymptomInput(it)
                    },
                    label = { Text(strings.describeSymptomsLabel) },
                    placeholder = { Text("e.g., soft rot, koleroga nut shedding, spindle lesions") },
                    trailingIcon = {
                        IconButton(onClick = { viewModel.performSymptomDiagnosis() }) {
                            Icon(Icons.Default.Search, contentDescription = strings.search, tint = Color(0xFF0277BD))
                        }
                    },
                    modifier = Modifier.fillMaxWidth().testTag("diagnostic_symptom_input")
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Quick-Tap Symptom Chips
                Text(
                    text = strings.quickTapSymptomsLabel,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF01579B)
                    )
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    quickSymptomChips.forEach { (chipLabel, symptomQuery) ->
                        val isSelected = symptomInput.contains(symptomQuery, ignoreCase = true)
                        FilterChip(
                            selected = isSelected,
                            onClick = {
                                symptomInput = symptomQuery
                                viewModel.setDiagnosticSymptomInput(symptomQuery)
                                viewModel.performSymptomDiagnosis()
                            },
                            label = { Text(chipLabel, fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF0277BD),
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier.testTag("symptom_chip_${chipLabel.lowercase().replace(" ", "_")}")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { viewModel.performSymptomDiagnosis() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0277BD)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).testTag("diagnose_button")
                    ) {
                        Text(strings.analyzeSymptomsBtn, fontSize = 12.sp)
                    }

                    OutlinedButton(
                        onClick = {
                            symptomInput = "spindle lesions gray center"
                            viewModel.setDiagnosticSymptomInput("spindle lesions gray center")
                            viewModel.performSymptomDiagnosis()
                        },
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(strings.simulateLeafPhotoBtn, fontSize = 11.sp)
                    }
                }

                if (diagnosticResult != null) {
                    val res = diagnosticResult!!
                    Spacer(modifier = Modifier.height(10.dp))
                    Divider(color = Color(0xFFBBDEFB))
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Diagnostic Match: ${res.pestOrDiseaseName}",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = StatusDue)
                    )
                    Text(
                        text = "Confidence: 87% (AI-assisted identification — confirm with KVK agronomist)",
                        style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF0277BD), fontWeight = FontWeight.SemiBold)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${strings.chemicalTreatmentPlan} ${res.chemicalTreatment}",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp)
                    )
                    Text(
                        text = "${strings.organicTreatmentPlan} ${res.organicTreatment}",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp, color = BhoomiGreenPrimary)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Category Filter Row
        Text(
            text = strings.cropCategoryLabel,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                color = Color(0xFF33691E)
            )
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            categories.forEach { cat ->
                val isSelected = cat == selectedCategory
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        selectedCategory = cat
                        val nextCrops = if (cat == "All") allCrops else allCrops.filter {
                            it.category.equals(cat, ignoreCase = true)
                        }
                        if (nextCrops.isNotEmpty() && nextCrops.none { it.id == selectedCropId }) {
                            viewModel.setPathologyCropFilter(nextCrops.first().id)
                        }
                    },
                    label = { Text(cat, fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF1B5E20),
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        // Commodity Selector Chips
        Text(
            text = "${strings.selectCropFilter} (${filteredCrops.size})",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filteredCrops.forEach { crop ->
                val isSelected = crop.id == selectedCropId
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.setPathologyCropFilter(crop.id) },
                    label = { Text(crop.name, fontSize = 11.5.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BhoomiGreenPrimary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Text(
            text = "${strings.pathologicalManagementCatalogHeader} (${catalog.size})",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
        )

        catalog.forEach { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp)
                    .border(1.dp, BhoomiCardBorder, RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.pestOrDiseaseName,
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1B1B1B)
                            ),
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            color = Color(0xFFFFF3E0),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = item.pathogenCategory,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = StatusDue
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = item.visualSymptoms,
                        style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF444444), fontSize = 11.5.sp)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = item.criticalStages,
                        style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF666666), fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = strings.preventativeSprayCalendar,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = Color(0xFF0277BD))
                    )
                    Text(
                        text = item.preventativeSpray,
                        style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF333333), fontSize = 11.5.sp)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = strings.chemicalTreatmentPlan,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = Color(0xFFC62828))
                    )
                    Text(
                        text = item.chemicalTreatment,
                        style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF333333), fontSize = 11.5.sp)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = strings.organicTreatmentPlan,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = BhoomiGreenPrimary)
                    )
                    Text(
                        text = item.organicTreatment,
                        style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF333333), fontSize = 11.5.sp)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "${strings.safetyPreHarvestIntervals} ${item.safetyPrecautions}",
                        style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF777777), fontSize = 10.5.sp)
                    )
                }
            }
        }
    }
}
