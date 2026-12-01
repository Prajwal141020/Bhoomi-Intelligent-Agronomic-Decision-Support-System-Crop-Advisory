package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.GeographicZone
import com.example.data.model.SeasonalCycle
import com.example.data.model.SoilType
import com.example.data.model.SuitabilityResult
import com.example.ui.components.BhoomiOutlinedTextField
import com.example.ui.components.MetricChip
import com.example.ui.components.StatusBadge
import com.example.ui.localization.AgronomicContentLocalizer
import com.example.ui.localization.LocalAppLanguage
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.theme.*
import com.example.ui.viewmodel.BhoomiViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MarketAnalysisScreen(
    viewModel: BhoomiViewModel
) {
    val selectedCropId by viewModel.marketFilterCropId.collectAsStateWithLifecycle()
    val selectedSeason by viewModel.marketFilterSeason.collectAsStateWithLifecycle()
    val plots by viewModel.plots.collectAsStateWithLifecycle()
    val farmer by viewModel.farmerProfile.collectAsStateWithLifecycle()
    val usePerKg by viewModel.usePerKgPriceUnit.collectAsStateWithLifecycle()

    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current
    val crops = remember { viewModel.getCrops() }

    var cropSearchQuery by remember { mutableStateOf("") }
    var sortByHighestPrice by remember { mutableStateOf(false) }

    val plotCropIds = remember(plots) {
        plots.mapNotNull { plot ->
            plot.activeCropName?.let { viewModel.inferCropIdFromName(it) }
        }.distinct().ifEmpty { listOf("crop-paddy", "crop-arecanut") }
    }

    val filteredCrops = remember(crops, cropSearchQuery, lang) {
        if (cropSearchQuery.isBlank()) {
            crops
        } else {
            val q = cropSearchQuery.trim().lowercase()
            crops.filter { c ->
                c.cropName.lowercase().contains(q) ||
                    AgronomicContentLocalizer.localizeCropName(c.cropName, lang).lowercase().contains(q)
            }
        }
    }

    val rawObservations = remember(selectedCropId, selectedSeason) {
        viewModel.getMarketObservations()
    }

    val observations = remember(rawObservations, sortByHighestPrice, farmer.district) {
        if (sortByHighestPrice) {
            rawObservations.sortedByDescending { it.modalPricePerQuintal }
        } else {
            rawObservations.sortedByDescending {
                it.apmcMarketName.contains(farmer.district, ignoreCase = true)
            }
        }
    }

    var selectedBarIndex by remember(observations) {
        mutableIntStateOf(if (observations.isNotEmpty()) 0 else -1)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .testTag("market_analysis_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Searchable Crop Selector + Pinned "My Plot Crops" Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                BhoomiOutlinedTextField(
                    value = cropSearchQuery,
                    onValueChange = { cropSearchQuery = it },
                    label = strings.searchCropPlaceholder,
                    leadingIcon = Icons.Default.Search,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "market_crop_search_input"
                )

                Spacer(modifier = Modifier.height(10.dp))

                // My Plot Crops quick chips
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                ) {
                    Text(
                        text = "${strings.myPlotCropsLabel}:",
                        style = MaterialTheme.typography.labelSmall,
                        color = BhoomiGreenPrimary,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        softWrap = false
                    )
                    plotCropIds.forEach { plotCropId ->
                        val cropObj = crops.find { it.id == plotCropId }
                        if (cropObj != null) {
                            val isSelected = selectedCropId == cropObj.id
                            FilterChip(
                                selected = isSelected,
                                onClick = { viewModel.setMarketCropFilter(cropObj.id) },
                                label = {
                                    Text(
                                        text = "★ ${AgronomicContentLocalizer.localizeCropName(cropObj.cropName, lang)}",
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

                Spacer(modifier = Modifier.height(6.dp))

                // Horizontal Scrollable All-Crop Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedCropId == null,
                        onClick = { viewModel.setMarketCropFilter(null) },
                        label = {
                            Text(
                                text = strings.allCommoditiesChip,
                                maxLines = 1,
                                softWrap = false
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BhoomiGreenPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                    filteredCrops.forEach { crop ->
                        FilterChip(
                            selected = selectedCropId == crop.id,
                            onClick = { viewModel.setMarketCropFilter(crop.id) },
                            label = {
                                Text(
                                    text = AgronomicContentLocalizer.localizeCropName(crop.cropName, lang),
                                    maxLines = 1,
                                    softWrap = false
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BhoomiGreenPrimary,
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier.testTag("market_crop_chip_${crop.id}")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Compact Season Pills
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("All", "Kharif", "Rabi", "Zaid").forEach { season ->
                        val displaySeason = if (season == "All") {
                            strings.allSeasonsPrefix
                        } else {
                            AgronomicContentLocalizer.localizeSeason(season, lang)
                        }
                        FilterChip(
                            selected = selectedSeason == season,
                            onClick = { viewModel.setMarketSeasonFilter(season) },
                            label = {
                                Text(
                                    text = displaySeason,
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BhoomiEarthBrown,
                                selectedLabelColor = Color.White
                            ),
                            modifier = Modifier.testTag("market_season_chip_$season")
                        )
                    }
                }
            }
        }

        // 2. Summary Metrics Row
        if (observations.isNotEmpty()) {
            val avgModal = observations.map { it.modalPricePerQuintal }.average()
            val maxModal = observations.maxOf { it.modalPricePerQuintal }
            val minModal = observations.minOf { it.modalPricePerQuintal }
            val avgVolatility = observations.map { it.volatilityIndex }.average()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MetricChip(
                    label = strings.avgModalMetricLabel,
                    value = if (usePerKg) "₹${String.format("%.1f", avgModal / 100.0)}/kg" else "₹${avgModal.toInt()}/Q",
                    modifier = Modifier.weight(1f)
                )
                MetricChip(
                    label = strings.priceRangeMetricLabel,
                    value = "₹${minModal.toInt()}–${maxModal.toInt()}",
                    modifier = Modifier.weight(1f)
                )
                MetricChip(
                    label = strings.volatilityIdxMetricLabel,
                    value = String.format("%.2f", avgVolatility),
                    modifier = Modifier.weight(1f),
                    accentColor = if (avgVolatility < 0.15) BhoomiSuccessGreen else BhoomiWarningAmber
                )
            }
        }

        // 3. Interactive Horizontally Scrollable Price & Spread Bar Chart (Never Clips!)
        if (observations.isNotEmpty()) {
            val chartItems = observations.take(8)
            val maxPrice = (chartItems.maxOfOrNull { it.maxPricePerQuintal } ?: 3000.0).coerceAtLeast(1.0)
            val safeSelectedIdx = selectedBarIndex.coerceIn(0, chartItems.lastIndex)
            val selectedObs = chartItems.getOrNull(safeSelectedIdx)

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = strings.wholesaleModalChartTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = BhoomiTextPrimary
                    )
                    Text(
                        text = strings.wholesaleModalChartSub,
                        style = MaterialTheme.typography.labelSmall,
                        color = BhoomiTextSecondary
                    )

                    // Highlighted Selected Bar Header directly above the chart
                    if (selectedObs != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        val perKg = selectedObs.modalPricePerQuintal / 100.0
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = BhoomiGreenSurface,
                            border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.25f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${AgronomicContentLocalizer.localizeCropName(selectedObs.cropName, lang)} • ${selectedObs.varietyName}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = BhoomiGreenPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${selectedObs.apmcMarketName} • ${selectedObs.monthYear} • ${strings.minMaxSpreadPrefix}: ₹${selectedObs.minPricePerQuintal.toInt()}–₹${selectedObs.maxPricePerQuintal.toInt()}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = BhoomiTextSecondary
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "₹${selectedObs.modalPricePerQuintal.toInt()}/Q",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = BhoomiGreenPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "₹${String.format("%.1f", perKg)}/kg",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = BhoomiEarthDark,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Horizontally Scrollable Bar Chart Container (92.dp fixed column width prevents clipping)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(bottom = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        chartItems.forEachIndexed { idx, obs ->
                            val isSelected = idx == safeSelectedIdx
                            val ratio = (obs.modalPricePerQuintal / maxPrice).toFloat().coerceIn(0.22f, 1f)
                            val shortMandi = obs.apmcMarketName
                                .substringBefore(" ")
                                .replace("APMC", "")
                                .trim()
                            val shortVar = obs.varietyName.take(9)

                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Bottom,
                                modifier = Modifier
                                    .width(92.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (isSelected) BhoomiGreenSurface else Color.Transparent)
                                    .clickable { selectedBarIndex = idx }
                                    .padding(vertical = 8.dp, horizontal = 6.dp)
                            ) {
                                Text(
                                    text = "₹${obs.modalPricePerQuintal.toInt()}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) BhoomiGreenPrimary else BhoomiTextPrimary,
                                    maxLines = 1,
                                    softWrap = false
                                )
                                Text(
                                    text = "₹${String.format("%.0f", obs.modalPricePerQuintal / 100.0)}/kg",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiTextSecondary,
                                    maxLines = 1,
                                    softWrap = false
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Box(
                                    modifier = Modifier
                                        .width(34.dp)
                                        .height((110 * ratio).dp)
                                        .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                        .background(
                                            if (isSelected) BhoomiGoldAccent else BhoomiGreenPrimary
                                        )
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = shortVar,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiTextPrimary,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = "$shortMandi • ${obs.monthYear.take(3)} '${obs.monthYear.takeLast(2)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiTextSecondary,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }

        // 4. Sort Toggle + Regional APMC Benchmark Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = strings.apmcBenchmarkHeader,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = BhoomiTextPrimary,
                modifier = Modifier.weight(1f)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FilterChip(
                    selected = !sortByHighestPrice,
                    onClick = { sortByHighestPrice = false },
                    label = {
                        Text(
                            text = strings.sortByNearestMarket,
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
                FilterChip(
                    selected = sortByHighestPrice,
                    onClick = { sortByHighestPrice = true },
                    label = {
                        Text(
                            text = strings.sortByHighestPrice,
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

        observations.forEach { obs ->
            val localizedCrop = AgronomicContentLocalizer.localizeCropName(obs.cropName, lang)
            val localizedSeason = AgronomicContentLocalizer.localizeSeason(obs.season, lang)
            val perKg = obs.modalPricePerQuintal / 100.0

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
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "$localizedCrop • ${obs.varietyName}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = BhoomiTextPrimary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${obs.apmcMarketName} • $localizedSeason • ${obs.monthYear}",
                                style = MaterialTheme.typography.bodySmall,
                                color = BhoomiTextSecondary
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = if (usePerKg) "₹${String.format("%.1f", perKg)}/kg" else "₹${obs.modalPricePerQuintal.toInt()}/Q",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = BhoomiGreenPrimary
                            )
                            Text(
                                text = if (usePerKg) "₹${obs.modalPricePerQuintal.toInt()}/Q" else "₹${String.format("%.1f", perKg)}/kg",
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiEarthDark,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider(color = Color(0xFFEDF2ED))
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${strings.minMaxSpreadPrefix}: ₹${obs.minPricePerQuintal.toInt()} – ₹${obs.maxPricePerQuintal.toInt()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = BhoomiTextSecondary
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "${strings.arrivalsPrefix}: ${obs.arrivalQuintals} Q",
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                            StatusBadge(
                                text = AgronomicContentLocalizer.localizeDemandTrend(obs.demandTrend, lang),
                                backgroundColor = when (obs.demandTrend) {
                                    "High" -> BhoomiSuccessGreen.copy(alpha = 0.15f)
                                    "Moderate" -> BhoomiWarningAmber.copy(alpha = 0.2f)
                                    else -> BhoomiTextSecondary.copy(alpha = 0.15f)
                                },
                                contentColor = when (obs.demandTrend) {
                                    "High" -> BhoomiSuccessGreen
                                    "Moderate" -> BhoomiEarthDark
                                    else -> BhoomiTextSecondary
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuitabilityScreen(
    viewModel: BhoomiViewModel
) {
    val selectedZone by viewModel.selectedZone.collectAsStateWithLifecycle()
    val selectedSeason by viewModel.selectedSeason.collectAsStateWithLifecycle()
    val selectedScale by viewModel.selectedLandScale.collectAsStateWithLifecycle()
    val selectedSoil by viewModel.selectedSoilType.collectAsStateWithLifecycle()
    val selectedWater by viewModel.selectedWaterAvailability.collectAsStateWithLifecycle()
    val selectedIrrigation by viewModel.selectedIrrigationSource.collectAsStateWithLifecycle()
    val selectedMode by viewModel.selectedCroppingMode.collectAsStateWithLifecycle()
    val results by viewModel.suitabilityResults.collectAsStateWithLifecycle()
    val plots by viewModel.plots.collectAsStateWithLifecycle()
    val activePlotId by viewModel.activePlotId.collectAsStateWithLifecycle()
    val useAcres by viewModel.useAcresUnit.collectAsStateWithLifecycle()

    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current

    var selectedCategory by remember { mutableStateOf("All") }
    var filtersExpanded by remember { mutableStateOf(false) }

    val categories = remember {
        listOf(
            "All",
            "Plantation",
            "Spices",
            "Horticulture",
            "Commercial",
            "Cereals & Millets",
            "Pulses & Oilseeds"
        )
    }

    val filteredResults = remember(results, selectedCategory) {
        if (selectedCategory == "All") {
            results
        } else {
            results.filter { it.cropCategory.equals(selectedCategory, ignoreCase = true) }
        }
    }

    val activePlot = plots.find { it.id == activePlotId } ?: plots.firstOrNull()
    val localizedSoilSummary = AgronomicContentLocalizer.localizeSoil(selectedSoil, lang)
    val localizedSeasonSummary = AgronomicContentLocalizer.localizeSeason(selectedSeason.substringBefore(" "), lang)
    val localizedWaterSummary = AgronomicContentLocalizer.localizeWaterLevel(selectedWater, lang)

    // Single top-level LazyColumn with stable keys and zero nested vertical scroll containers (Fixes P0 Scroll Crash)
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .testTag("suitability_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Active Plot Selector + Compact Collapsible Plot Filter Summary Card
        item(key = "suitability_filter_header") {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Quick Registered Plot Chips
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
                                            text = "$normalizedName ($formattedArea)",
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
                                    modifier = Modifier.testTag("suitability_plot_chip_${plot.id}")
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    // Collapsed 1-line Summary Bar ("Plot Filters (Red Sandy Loam • Kharif • Medium Water) — Edit")
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = BhoomiGreenSurface,
                        border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.22f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { filtersExpanded = !filtersExpanded }
                            .testTag("toggle_suitability_filters_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${strings.plotFiltersCollapsedPrefix}: $localizedSoilSummary • $localizedSeasonSummary • $localizedWaterSummary",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = BhoomiGreenPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${AgronomicContentLocalizer.localizeZone(selectedZone, lang)} • ${
                                        AgronomicContentLocalizer.normalizePlotName(activePlot?.plotName ?: "Plot")
                                    }",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiTextSecondary
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = if (filtersExpanded) strings.collapseDetailsLabel else strings.editFiltersBtn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiGreenPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Icon(
                                    imageVector = if (filtersExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = null,
                                    tint = BhoomiGreenPrimary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    // Expandable Detailed Filter Controls
                    AnimatedVisibility(visible = filtersExpanded) {
                        Column(modifier = Modifier.padding(top = 12.dp)) {
                            Text(
                                text = strings.agroClimaticZoneLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                GeographicZone.entries.forEach { z ->
                                    FilterChip(
                                        selected = selectedZone == z.displayName,
                                        onClick = {
                                            viewModel.setParameters(
                                                z.displayName,
                                                selectedSeason,
                                                selectedScale,
                                                selectedSoil,
                                                selectedWater,
                                                selectedIrrigation
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = AgronomicContentLocalizer.localizeZone(z.displayName, lang),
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

                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = strings.seasonalCycleLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SeasonalCycle.entries.forEach { s ->
                                    FilterChip(
                                        selected = selectedSeason == s.displayName,
                                        onClick = {
                                            viewModel.setParameters(
                                                selectedZone,
                                                s.displayName,
                                                selectedScale,
                                                selectedSoil,
                                                selectedWater,
                                                selectedIrrigation
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = AgronomicContentLocalizer.localizeSeason(
                                                    s.displayName.substringBefore(" "),
                                                    lang
                                                ),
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

                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = strings.soilProfileLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SoilType.entries.forEach { soil ->
                                    FilterChip(
                                        selected = selectedSoil == soil.displayName,
                                        onClick = {
                                            viewModel.setParameters(
                                                selectedZone,
                                                selectedSeason,
                                                selectedScale,
                                                soil.displayName,
                                                selectedWater,
                                                selectedIrrigation
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = AgronomicContentLocalizer.localizeSoil(soil.displayName, lang),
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

                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = strings.waterIrrigationBudgetLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf("LOW", "MEDIUM", "HIGH").forEach { code ->
                                    FilterChip(
                                        selected = selectedWater.equals(code, ignoreCase = true),
                                        onClick = { viewModel.setWaterAvailability(code) },
                                        label = {
                                            Text(
                                                text = AgronomicContentLocalizer.localizeWaterLevel(code, lang),
                                                style = MaterialTheme.typography.labelSmall,
                                                maxLines = 1,
                                                softWrap = false
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = BhoomiEarthBrown,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Category Filter Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        categories.forEach { cat ->
                            FilterChip(
                                selected = selectedCategory == cat,
                                onClick = { selectedCategory = cat },
                                label = {
                                    Text(
                                        text = AgronomicContentLocalizer.localizeCategory(cat, lang),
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

        // 2. Top Recommended Varieties Count Header (Visible immediately above the fold)
        item(key = "suitability_results_header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${strings.recommendedVarietiesHeader} (${filteredResults.size})",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = BhoomiTextPrimary,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("All", "Multi-Tier Intercrop", "Monocrop").forEach { mode ->
                        val isModeSelected = selectedMode == mode
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isModeSelected) BhoomiGreenPrimary else Color.White,
                            border = BorderStroke(1.dp, if (isModeSelected) BhoomiGreenPrimary else Color(0xFFE2E8E2)),
                            modifier = Modifier.clickable { viewModel.setCroppingMode(mode) }
                        ) {
                            Text(
                                text = AgronomicContentLocalizer.localizeCroppingMode(mode, lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isModeSelected) Color.White else BhoomiTextSecondary,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        // 3. Lazy-loaded Variety Cards with Stable Unique Keys
        itemsIndexed(
            items = filteredResults,
            key = { index, item -> "${item.variety.id}_$index" }
        ) { _, item ->
            SuitabilityVarietyCard(
                item = item,
                selectedMode = selectedMode,
                onSelectVariety = { viewModel.selectVarietyForCultivation(item.variety) }
            )
        }
    }
}

@Composable
private fun SuitabilityVarietyCard(
    item: SuitabilityResult,
    selectedMode: String,
    onSelectVariety: () -> Unit
) {
    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current
    var showFullDetails by remember(item.variety.id) { mutableStateOf(false) }

    val badgeColor = when (item.suitabilityTier) {
        "Highly Suitable" -> BhoomiSuccessGreen
        "Moderately Suitable" -> BhoomiWarningAmber
        else -> BhoomiErrorRed
    }
    val localizedTier = when (item.suitabilityTier) {
        "Highly Suitable" -> strings.highlySuitableTier
        "Moderately Suitable" -> strings.moderatelySuitableTier
        else -> strings.marginalTier
    }
    val localizedCropName = AgronomicContentLocalizer.localizeCropName(item.variety.cropName, lang)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("suitability_card_${item.variety.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Card Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        StatusBadge(
                            text = AgronomicContentLocalizer.localizeCategory(item.cropCategory, lang),
                            backgroundColor = BhoomiGreenSurface,
                            contentColor = BhoomiGreenPrimary
                        )
                        StatusBadge(
                            text = "LER ${String.format("%.2f", item.landEquivalentRatio)}",
                            backgroundColor = Color(0xFFFFF8E1),
                            contentColor = BhoomiEarthDark
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "$localizedCropName • ${item.variety.varietyName}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = BhoomiTextPrimary
                    )
                    Text(
                        text = "${item.variety.durationDays} ${strings.daysSuffix} • ${item.variety.potentialYieldQuintalsPerHa} Q/ha • ${item.waterRequirementMm} mm",
                        style = MaterialTheme.typography.labelSmall,
                        color = BhoomiTextSecondary
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                StatusBadge(
                    text = "${item.suitabilityPercentage}% • $localizedTier",
                    backgroundColor = badgeColor.copy(alpha = 0.14f),
                    contentColor = if (item.suitabilityTier == "Moderately Suitable") BhoomiEarthDark else badgeColor
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4-Factor Suitability Breakdown Bars (Land, Water, Weather, Market)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ScoreMiniBar(
                    label = strings.landSoilScoreLabel,
                    score = item.landSoilScore,
                    modifier = Modifier.weight(1f)
                )
                ScoreMiniBar(
                    label = strings.waterIrrigationScoreLabel,
                    score = item.waterScore,
                    modifier = Modifier.weight(1f)
                )
                ScoreMiniBar(
                    label = strings.weatherWindowScoreLabel,
                    score = item.weatherScore,
                    modifier = Modifier.weight(1f)
                )
                ScoreMiniBar(
                    label = strings.marketSynergyScoreLabel,
                    score = item.marketScore,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Compact Revenue Comparison Box (Monocrop vs Multi-Crop Intercrop)
            if (selectedMode != "Monocrop") {
                val baseIncome = item.soloNetIncomePerHa.coerceAtLeast(1)
                val intercropIncome = item.totalSystemNetIncomePerHa.coerceAtLeast(baseIncome)

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = BhoomiGreenSurface,
                    border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.22f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = item.intercropSystemName,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = BhoomiGreenPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            StatusBadge(
                                text = "+${String.format("%.1f", item.revenueUpliftPercent)}%",
                                backgroundColor = BhoomiGreenPrimary,
                                contentColor = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${strings.monocropBaselineLabel}: ₹${formatInrNumber(baseIncome)}/ha",
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                            Text(
                                text = "${strings.intercropSystemNetLabel}: ₹${formatInrNumber(intercropIncome)}/ha",
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiGreenPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Expandable Scientific Proof & Limiting Factors Accordion
            TextButton(
                onClick = { showFullDetails = !showFullDetails },
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp)
            ) {
                Text(
                    text = if (showFullDetails) strings.collapseDetailsLabel else strings.intercropRevenueEngineTitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = BhoomiGreenPrimary,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    imageVector = if (showFullDetails) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = BhoomiGreenPrimary,
                    modifier = Modifier.size(16.dp)
                )
            }

            AnimatedVisibility(visible = showFullDetails) {
                Column(
                    modifier = Modifier.padding(bottom = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = item.variety.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = BhoomiTextSecondary
                    )
                    item.companionCropsList.forEach { comp ->
                        Text(
                            text = "• $comp",
                            style = MaterialTheme.typography.labelSmall,
                            color = BhoomiTextPrimary
                        )
                    }
                    Text(
                        text = "${strings.agronomicProofSourceLabel}: ${item.scientificProofSummary}",
                        style = MaterialTheme.typography.labelSmall,
                        color = BhoomiEarthDark
                    )
                    item.limitingFactors.take(2).forEach { lf ->
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = BhoomiWarningAmber,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = lf,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiEarthDark
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(
                thickness = 1.dp,
                color = Color(0xFFE8EFE8)
            )
            Spacer(modifier = Modifier.height(10.dp))

            val cleanYieldLabel = strings.expectedYieldLabel
                .replace("(Q/ha)", "")
                .trim()

            // Stacked Footer: Yield metadata on its own full-width line + full-width single-line CTA button
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "$cleanYieldLabel: ${item.variety.potentialYieldQuintalsPerHa} Q/ha • ICAR Verified",
                    style = MaterialTheme.typography.bodySmall,
                    color = BhoomiTextSecondary,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.fillMaxWidth()
                )

                FilledTonalButton(
                    onClick = onSelectVariety,
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = BhoomiGreenSurface,
                        contentColor = BhoomiGreenPrimary
                    ),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 42.dp)
                        .testTag("select_variety_btn_${item.variety.id}")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${strings.selectCultivarGenerateTimelineBtn} →",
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

@Composable
private fun ScoreMiniBar(
    label: String,
    score: Int,
    modifier: Modifier = Modifier
) {
    val safeScore = score.coerceIn(0, 25)
    val ratio = (safeScore / 25f).coerceIn(0f, 1f)
    val barColor = when {
        safeScore >= 21 -> BhoomiSuccessGreen
        safeScore >= 16 -> BhoomiWarningAmber
        else -> BhoomiErrorRed
    }
    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = BhoomiTextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "$safeScore/25",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = barColor,
                maxLines = 1,
                softWrap = false
            )
        }
        Spacer(modifier = Modifier.height(3.dp))
        LinearProgressIndicator(
            progress = { ratio },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = barColor,
            trackColor = Color(0xFFECEFF1)
        )
    }
}

private fun formatInrNumber(amount: Int): String {
    return when {
        amount >= 100000 -> String.format("%.2f L", amount / 100000.0)
        amount >= 1000 -> String.format("%,d", amount)
        else -> amount.toString()
    }
}
