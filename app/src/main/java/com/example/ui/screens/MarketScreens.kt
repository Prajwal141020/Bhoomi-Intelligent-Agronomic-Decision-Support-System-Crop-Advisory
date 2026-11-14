package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.VarietyItem
import com.example.ui.components.SampleDataNotice
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.theme.BhoomiCardBg
import com.example.ui.theme.BhoomiCardBorder
import com.example.ui.theme.BhoomiGreenPrimary
import com.example.ui.viewmodel.BhoomiViewModel
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToInt

private fun formatInr(amount: Number): String {
    return try {
        val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))
        "₹${formatter.format(amount.toLong())}"
    } catch (_: Exception) {
        "₹${amount.toLong()}"
    }
}

@Composable
fun MarketAnalysisScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToSuitability: () -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    val allCrops = viewModel.getCrops()
    val selectedCropId by viewModel.marketFilterCropId.collectAsState()
    val selectedSeason by viewModel.marketFilterSeason.collectAsState()
    val observations = viewModel.getMarketObservations()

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

    var inspectedBarIndex by remember(observations) { mutableIntStateOf(0) }
    val seasons = listOf("All", "Kharif", "Rabi", "Perennial")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFBFDF8))
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.back)
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = strings.marketIntelligenceTitle,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = BhoomiGreenPrimary
                    )
                )
            }

            Surface(
                color = Color(0xFFE8F5E9),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.clickable { onNavigateToSuitability() }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        strings.suitability,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = BhoomiGreenPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = BhoomiGreenPrimary,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }

        SampleDataNotice()

        Spacer(modifier = Modifier.height(8.dp))

        // 1. Category Filter Row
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
                .padding(vertical = 4.dp),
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
                            viewModel.setMarketCropFilter(nextCrops.first().id)
                        }
                    },
                    label = { Text(cat, fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF1B5E20),
                        selectedLabelColor = Color.White
                    ),
                    modifier = Modifier.testTag("market_cat_${cat.lowercase().replace(" ", "_")}")
                )
            }
        }

        // 2. Horizontally Scrollable Crop Selection Chips
        Text(
            text = "${strings.selectCommodity} (${filteredCrops.size})",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filteredCrops.forEach { crop ->
                val isSelected = crop.id == selectedCropId
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.setMarketCropFilter(crop.id) },
                    label = { Text(crop.name, fontSize = 11.5.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BhoomiGreenPrimary,
                        selectedLabelColor = Color.White
                    ),
                    modifier = Modifier.testTag("crop_chip_${crop.id}")
                )
            }
        }

        // 3. Season Filter Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${strings.seasonalCycle}:",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
            )
            seasons.forEach { season ->
                val isSelected = season == selectedSeason
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.setMarketSeasonFilter(season) },
                    label = { Text(season, fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF33691E),
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 4. Four-KPI Summary Strip
        if (observations.isNotEmpty()) {
            val peakModal = observations.maxOf { it.modalPriceQuintal }
            val avgModal = observations.map { it.modalPriceQuintal }.average()
            val minLow = observations.minOf { it.minPriceQuintal }
            val maxHigh = observations.maxOf { it.maxPriceQuintal }
            val topArrivalObs = observations.maxByOrNull { it.arrivalVolumeMT } ?: observations.first()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                MarketKpiBadge(
                    title = strings.peakModalLabel,
                    value = "${formatInr(peakModal)}/Q",
                    subValue = "₹${String.format(Locale.US, "%.1f", peakModal / 100.0)}/kg",
                    color = Color(0xFF1B5E20),
                    modifier = Modifier.weight(1f)
                )
                MarketKpiBadge(
                    title = strings.avgModalLabel,
                    value = "${formatInr(avgModal)}/Q",
                    subValue = "₹${String.format(Locale.US, "%.1f", avgModal / 100.0)}/kg",
                    color = Color(0xFF0277BD),
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                MarketKpiBadge(
                    title = strings.priceSpreadLabel,
                    value = "${formatInr(minLow)}–${formatInr(maxHigh)}",
                    subValue = "Spread: ${formatInr(maxHigh - minLow)}/Q",
                    color = Color(0xFFE65100),
                    modifier = Modifier.weight(1f)
                )
                MarketKpiBadge(
                    title = strings.topMandiArrivalLabel,
                    value = "${topArrivalObs.arrivalVolumeMT.toInt()} MT",
                    subValue = topArrivalObs.marketMandi.take(16),
                    color = Color(0xFF4A148C),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 5. Data-Rich Wholesale Price & Volatility Chart + Tap-to-Inspect Data Proof Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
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
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings.longitudinalModalPriceTrends,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = strings.wholesaleModalPricePerQuintal,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFF666666),
                                fontSize = 10.5.sp
                            )
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.ShowChart,
                        contentDescription = null,
                        tint = BhoomiGreenPrimary
                    )
                }

                // Chart Legend
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LegendDot(color = Color(0xFF2E7D32), label = "Modal ₹/Q")
                    LegendDot(color = Color(0xFF90A4AE), label = "Min–Max Spread")
                    LegendDot(color = Color(0xFFE65100), label = "Avg Modal Line")
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (observations.isNotEmpty()) {
                    val maxPrice = (observations.maxOfOrNull { it.maxPriceQuintal } ?: 8000.0).coerceAtLeast(100.0)
                    val avgModal = observations.map { it.modalPriceQuintal }.average()
                    val safeInspectedIndex = inspectedBarIndex.coerceIn(0, observations.lastIndex)

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(155.dp)
                            .padding(horizontal = 4.dp)
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val chartAreaHeight = size.height - 22.dp.toPx()
                            val count = observations.size
                            val barWidth = (size.width / (count * 2.2f)).coerceIn(20.dp.toPx(), 42.dp.toPx())
                            val spacing = (size.width - (barWidth * count)) / (count + 1)

                            // Horizontal grid lines (25%, 50%, 75%, 100%)
                            listOf(0.25f, 0.5f, 0.75f, 1.0f).forEach { fraction ->
                                val gy = chartAreaHeight * (1f - fraction * 0.85f)
                                drawLine(
                                    color = Color(0xFFE0E0E0),
                                    start = Offset(0f, gy),
                                    end = Offset(size.width, gy),
                                    strokeWidth = 1.dp.toPx()
                                )
                            }

                            observations.forEachIndexed { index, obs ->
                                val x = spacing + index * (barWidth + spacing)
                                val barHeight = ((obs.modalPriceQuintal / maxPrice) * (chartAreaHeight * 0.82f)).toFloat()
                                val y = chartAreaHeight - barHeight

                                val minHeight = ((obs.minPriceQuintal / maxPrice) * (chartAreaHeight * 0.82f)).toFloat()
                                val maxHeight = ((obs.maxPriceQuintal / maxPrice) * (chartAreaHeight * 0.82f)).toFloat()
                                val minY = chartAreaHeight - minHeight
                                val maxY = chartAreaHeight - maxHeight

                                // Min–Max Range Whisker Line + Caps
                                drawLine(
                                    color = Color(0xFF78909C),
                                    start = Offset(x + barWidth / 2, minY),
                                    end = Offset(x + barWidth / 2, maxY),
                                    strokeWidth = 3.dp.toPx()
                                )
                                drawLine(
                                    color = Color(0xFF546E7A),
                                    start = Offset(x + barWidth * 0.2f, maxY),
                                    end = Offset(x + barWidth * 0.8f, maxY),
                                    strokeWidth = 2.dp.toPx()
                                )
                                drawLine(
                                    color = Color(0xFF546E7A),
                                    start = Offset(x + barWidth * 0.2f, minY),
                                    end = Offset(x + barWidth * 0.8f, minY),
                                    strokeWidth = 2.dp.toPx()
                                )

                                // Modal Price Bar
                                val barColor = if (index == safeInspectedIndex) Color(0xFF1B5E20) else Color(0xFF43A047)
                                drawRoundRect(
                                    color = barColor,
                                    topLeft = Offset(x, y),
                                    size = Size(barWidth, barHeight),
                                    cornerRadius = CornerRadius(6f, 6f)
                                )
                            }

                            // Dashed Average Modal Reference Line
                            val avgHeight = ((avgModal / maxPrice) * (chartAreaHeight * 0.82f)).toFloat()
                            val avgY = chartAreaHeight - avgHeight
                            drawLine(
                                color = Color(0xFFE65100),
                                start = Offset(0f, avgY),
                                end = Offset(size.width, avgY),
                                strokeWidth = 2.dp.toPx(),
                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
                            )
                        }
                    }

                    // Interactive Bar Labels (Tap any column to inspect full data proof)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        observations.forEachIndexed { index, obs ->
                            val shortTag = obs.varietyName.substringBefore(" ").take(9)
                            val shortMandi = obs.marketMandi.substringBefore(" ").take(7)
                            val isInspected = index == safeInspectedIndex
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (isInspected) Color(0xFFE8F5E9) else Color.Transparent)
                                    .clickable { inspectedBarIndex = index }
                                    .padding(horizontal = 4.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = formatInr(obs.modalPriceQuintal),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp,
                                        color = if (isInspected) Color(0xFF1B5E20) else Color(0xFF222222)
                                    )
                                )
                                Text(
                                    text = "$shortTag ($shortMandi)",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = BhoomiGreenPrimary,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 8.5.sp
                                    ),
                                    maxLines = 1
                                )
                                Text(
                                    text = "${obs.month.take(3)} '${obs.year.toString().takeLast(2)}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF666666),
                                        fontSize = 9.sp
                                    )
                                )
                            }
                        }
                    }

                    // Tap-to-Inspect Data Proof Card
                    val inspected = observations[safeInspectedIndex]
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        color = Color(0xFFF1F8E9),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color(0xFFC5E1A5), RoundedCornerShape(8.dp))
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${inspected.varietyName} • ${inspected.marketMandi}",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1B5E20)
                                    )
                                )
                                Text(
                                    text = "${inspected.month} ${inspected.year}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF555555)
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Modal: ${formatInr(inspected.modalPriceQuintal)}/Q (₹${String.format(Locale.US, "%.2f", inspected.modalPriceQuintal / 100.0)}/kg) | Min–Max: ${formatInr(inspected.minPriceQuintal)} – ${formatInr(inspected.maxPriceQuintal)}/Q",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFF222222)
                                )
                            )
                            Text(
                                text = "Mandi Arrival Volume: ${inspected.arrivalVolumeMT.toInt()} MT • Demand Index: ${inspected.demandIndex}/100 • Sample Benchmark Data",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 10.sp,
                                    color = Color(0xFF555555)
                                )
                            )
                        }
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = strings.verifiedRecommendationUnavailable,
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF777777))
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Market Observations Table / Cards
        Text(
            text = strings.wholesaleMandiArrivalsHeader,
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(vertical = 4.dp)
        )

        observations.forEach { record ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .border(1.dp, BhoomiCardBorder, RoundedCornerShape(10.dp)),
                colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = record.varietyName,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1B1B1B)
                            )
                        )
                        Text(
                            text = "Modal: ${formatInr(record.modalPriceQuintal)}/Q (₹${(record.modalPriceQuintal / 100.0).roundToInt()}/kg)",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = BhoomiGreenPrimary
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${record.marketMandi}, ${record.state} • ${record.seasonalCycle}",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF666666), fontSize = 11.sp)
                        )
                        Text(
                            text = "Range: ${formatInr(record.minPriceQuintal)} - ${formatInr(record.maxPriceQuintal)}",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF555555), fontSize = 11.sp)
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${strings.monthlyArrivalsLabel}: ${record.arrivalVolumeMT.toInt()} MT",
                            style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF777777))
                        )
                        Surface(
                            color = Color(0xFFFFF9C4),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "${strings.demandIndexLabel}: ${record.demandIndex} / 100",
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFF57F17),
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MarketKpiBadge(
    title: String,
    value: String,
    subValue: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color.White,
        shape = RoundedCornerShape(10.dp),
        modifier = modifier.border(1.dp, BhoomiCardBorder, RoundedCornerShape(10.dp))
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = Color(0xFF666666),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold
                )
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall.copy(
                    color = color,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            )
            Text(
                text = subValue,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = Color(0xFF555555),
                    fontSize = 9.5.sp
                ),
                maxLines = 1
            )
        }
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(color, RoundedCornerShape(2.dp))
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 9.5.sp,
                color = Color(0xFF555555)
            )
        )
    }
}

@Composable
fun SuitabilityScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit,
    onSelectVariety: (VarietyItem) -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    val plots by viewModel.plots.collectAsState()
    val activePlotId by viewModel.activePlotId.collectAsState()
    val zone by viewModel.selectedZone.collectAsState()
    val season by viewModel.selectedSeason.collectAsState()
    val scale by viewModel.selectedLandScale.collectAsState()
    val soil by viewModel.selectedSoilType.collectAsState()
    val waterAvailability by viewModel.selectedWaterAvailability.collectAsState()
    val croppingMode by viewModel.selectedCroppingMode.collectAsState()
    val allSuitabilityResults by viewModel.suitabilityResults.collectAsState()

    val activePlot = plots.find { it.id == activePlotId } ?: plots.firstOrNull()
    val plotAreaHa = (activePlot?.areaHectares ?: 1.0).coerceAtLeast(0.1)

    val filteredResults = remember(allSuitabilityResults, croppingMode) {
        when (croppingMode) {
            "Multi-Tier Plantation" -> allSuitabilityResults.filter {
                it.cropCategory.contains("Plantation", ignoreCase = true) ||
                    it.intercropSystemName.contains("Multi-Tier", ignoreCase = true)
            }
            "Commercial & Fruit" -> allSuitabilityResults.filter {
                it.cropCategory.contains("Commercial", ignoreCase = true)
            }
            "Cereals, Millets & Pulses" -> allSuitabilityResults.filter {
                it.cropCategory.contains("Cereal", ignoreCase = true) ||
                    it.cropCategory.contains("Pulse", ignoreCase = true)
            }
            else -> allSuitabilityResults
        }
    }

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
                text = strings.cropAndVarietySuitability,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = BhoomiGreenPrimary
                )
            )
        }

        SampleDataNotice()

        Spacer(modifier = Modifier.height(8.dp))

        // Active Cultivator Parameters summary card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0xFFC8E6C9), RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.cultivatorInputParameters,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = BhoomiGreenPrimary
                        )
                    )
                    Text(
                        text = strings.interactiveEvaluation,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color(0xFF1B5E20),
                            fontWeight = FontWeight.Bold
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // 1. Select Registered Plot Chips (auto-fills Soil, Irrigation, and Area)
                if (plots.isNotEmpty()) {
                    Text(
                        text = strings.selectRegisteredPlot,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        plots.forEach { plot ->
                            val isSelected = plot.id == activePlotId
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    viewModel.setActivePlot(plot.id)
                                    val inferredWater = when {
                                        plot.irrigationSource.contains("Drip", ignoreCase = true) ||
                                            plot.irrigationSource.contains("Canal", ignoreCase = true) -> "HIGH"
                                        plot.irrigationSource.contains("Rainfed", ignoreCase = true) -> "LOW"
                                        else -> "MEDIUM"
                                    }
                                    viewModel.setParameters(
                                        zone = zone,
                                        season = season,
                                        scale = scale,
                                        soil = plot.soilType,
                                        waterAvailability = inferredWater,
                                        irrigationSource = plot.irrigationSource
                                    )
                                },
                                label = {
                                    Text(
                                        "${plot.plotName} (${plot.areaHectares} ha • ${plot.soilType})",
                                        fontSize = 11.sp
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BhoomiGreenPrimary,
                                    selectedLabelColor = Color.White
                                ),
                                modifier = Modifier.testTag("suitability_plot_chip_${plot.id}")
                            )
                        }
                    }
                }

                // 2. Interactive Season Selector Chips
                Text(
                    text = "${strings.seasonalCycle}:",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        "Kharif (Monsoon)",
                        "Rabi (Winter)",
                        "Zaid (Summer)",
                        "Perennial (Year-Round)"
                    ).forEach { sOption ->
                        val isSelected = season.contains(sOption.take(5), ignoreCase = true)
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.setParameters(zone, sOption, scale, soil) },
                            label = { Text(sOption.substringBefore(" "), fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BhoomiGreenPrimary,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                // 3. Interactive Soil Type Chips
                Text(
                    text = strings.plotSoilProfile,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        "Red Sandy Loam",
                        "Lateritic Soil",
                        "Forest Loam",
                        "Black Cotton Soil",
                        "Clay Loam",
                        "Alluvial Loam"
                    ).forEach { soilOption ->
                        val isSelected = soil.equals(soilOption, ignoreCase = true)
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.setParameters(zone, season, scale, soilOption) },
                            label = { Text(soilOption, fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF33691E),
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                // 4. Water Availability & Cropping System Mode Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${strings.waterAvailabilityLabel}:",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                    )
                    listOf("HIGH", "MEDIUM", "LOW").forEach { wLevel ->
                        val isSelected = waterAvailability.equals(wLevel, ignoreCase = true)
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.setWaterAvailability(wLevel) },
                            label = { Text(wLevel, fontSize = 10.5.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF0277BD),
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Text(
                    text = "${strings.croppingModeLabel}:",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        "All",
                        "Multi-Tier Plantation",
                        "Commercial & Fruit",
                        "Cereals, Millets & Pulses"
                    ).forEach { mode ->
                        val isSelected = croppingMode == mode
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.setCroppingMode(mode) },
                            label = { Text(mode, fontSize = 10.5.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF1B5E20),
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "${strings.geographicZone}: $zone",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = Color(0xFF444444))
                    )
                    Text(
                        "Plot: ${plotAreaHa} ha",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = BhoomiGreenPrimary
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "${strings.recommendedVarietiesHeader} (${filteredResults.size})",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(vertical = 4.dp)
        )

        filteredResults.forEach { result ->
            val variety = result.variety
            var proofExpanded by remember(variety.id) { mutableStateOf(false) }

            val soloNetPlot = (result.soloNetIncomePerHa * plotAreaHa).roundToInt()
            val totalNetPlot = (result.totalSystemNetIncomePerHa * plotAreaHa).roundToInt()
            val bonusNetPlot = (result.intercropNetBonusPerHa * plotAreaHa).roundToInt()

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .border(1.dp, BhoomiCardBorder, RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Header: Variety + Crop + Total 100-Pt Suitability Score Badge
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                color = Color(0xFFE8F5E9),
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = result.cropCategory,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 9.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = BhoomiGreenPrimary
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = variety.varietyName,
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1B1B1B)
                                )
                            )
                            Text(
                                text = "${variety.cropName} • ${variety.breeder}",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = Color(0xFF666666),
                                    fontSize = 11.sp
                                )
                            )
                        }

                        Surface(
                            color = if (result.suitabilityPercentage >= 80) Color(0xFFE8F5E9) else Color(0xFFFFF8E1),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            ) {
                                Text(
                                    text = "${result.suitabilityPercentage}%",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (result.suitabilityPercentage >= 80) BhoomiGreenPrimary else Color(0xFFF57F17)
                                    )
                                )
                                Text(
                                    text = result.suitabilityTier,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF444444)
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // 4-Pillar Suitability Score Breakdown (out of 25 each)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        PillarScoreMiniBar("Land/Soil", result.landSoilScore, Color(0xFF2E7D32), Modifier.weight(1f))
                        PillarScoreMiniBar("Water", result.waterScore, Color(0xFF0277BD), Modifier.weight(1f))
                        PillarScoreMiniBar("Weather", result.weatherScore, Color(0xFFEF6C00), Modifier.weight(1f))
                        PillarScoreMiniBar("Market/LER", result.marketScore, Color(0xFF6A1B9A), Modifier.weight(1f))
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Solo Yield: ${variety.potentialYieldQHa} Q/ha • ${variety.durationDays} Days • Spacing: ${variety.spacingCm}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF333333),
                            fontSize = 11.sp
                        )
                    )
                    Text(
                        text = "Irrigation (${result.waterRequirementMm} mm): ${result.recommendedIrrigationMethod}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color(0xFF01579B),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Multi-Tier / Row Intercropping System & Visual Income Comparison Card
                    Surface(
                        color = Color(0xFFF1F8E9),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color(0xFFC5E1A5), RoundedCornerShape(10.dp))
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = result.intercropSystemName,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1B5E20)
                                    ),
                                    modifier = Modifier.weight(1f)
                                )
                                Surface(
                                    color = Color(0xFF1B5E20),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "LER ${String.format(Locale.US, "%.2f", result.landEquivalentRatio)}",
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 9.5.sp
                                        )
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            // Visual Bar Comparison: Solo Monocrop Net Profit vs With Intercrop System Net Profit
                            val maxNet = maxOf(result.totalSystemNetIncomePerHa, result.soloNetIncomePerHa, 1).toFloat()
                            val soloFraction = (result.soloNetIncomePerHa / maxNet).coerceIn(0.15f, 1f)

                            Text(
                                text = "${strings.soloMonocropNetLabel}: ${formatInr(result.soloNetIncomePerHa)}/ha (${formatInr(soloNetPlot)} for ${plotAreaHa} ha)",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFF455A64),
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 10.5.sp
                                )
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(soloFraction)
                                    .height(10.dp)
                                    .padding(vertical = 1.dp)
                                    .background(Color(0xFF78909C), RoundedCornerShape(4.dp))
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${strings.intercropSystemNetLabel}: ${formatInr(result.totalSystemNetIncomePerHa)}/ha",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF1B5E20),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.5.sp
                                    )
                                )
                                Text(
                                    text = "+${formatInr(result.intercropNetBonusPerHa)}/ha (+${String.format(Locale.US, "%.1f", result.revenueUpliftPercent)}%)",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF2E7D32),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.5.sp
                                    )
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(12.dp)
                                    .padding(vertical = 1.dp)
                                    .background(Color(0xFF2E7D32), RoundedCornerShape(4.dp))
                            )
                            Text(
                                text = "Your Plot (${plotAreaHa} ha) Projected Net Income: ${formatInr(totalNetPlot)} (Includes +${formatInr(bonusNetPlot)} Intercrop Bonus)",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFF1B5E20),
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 10.sp
                                )
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            // Expandable Agronomic & Economic Proof Drawer Toggle
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { proofExpanded = !proofExpanded }
                                    .padding(vertical = 2.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Default.Verified,
                                        contentDescription = null,
                                        tint = Color(0xFF0277BD),
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = strings.viewAgronomicProofBtn,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color(0xFF0277BD),
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                                Icon(
                                    imageVector = if (proofExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = null,
                                    tint = Color(0xFF0277BD),
                                    modifier = Modifier.size(16.dp)
                                )
                            }

                            if (proofExpanded) {
                                Divider(color = Color(0xFFC5E1A5), modifier = Modifier.padding(vertical = 4.dp))
                                Text(
                                    text = "Companion Tiers / Rows:",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                                )
                                result.companionCropsList.forEach { comp ->
                                    Text(
                                        text = "• $comp",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontSize = 10.5.sp,
                                            color = Color(0xFF222222)
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Per-Hectare Economic Proof: Solo Gross ${formatInr(result.soloGrossPerHa)} - Cultivation Cost ${formatInr(result.soloCostPerHa)} = Solo Net ${formatInr(result.soloNetIncomePerHa)}/ha + Companion Net Bonus ${formatInr(result.intercropNetBonusPerHa)}/ha = ${formatInr(result.totalSystemNetIncomePerHa)}/ha.",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 10.5.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFF1B5E20)
                                    )
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = "Weather & Canopy Microclimate: ${result.weatherWindowProof}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 10.sp,
                                        color = Color(0xFF444444)
                                    )
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = "Scientific Citation: ${result.scientificProofCitation}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 10.sp,
                                        color = Color(0xFF01579B),
                                        fontWeight = FontWeight.Medium
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = { onSelectVariety(variety) },
                        colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                            .testTag("select_variety_${variety.id}")
                    ) {
                        Text(strings.selectForCultivationBlueprint, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(14.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun PillarScoreMiniBar(
    label: String,
    score: Int,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, color = Color(0xFF555555))
            )
            Text(
                text = "$score/25",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = color
                )
            )
        }
        LinearProgressIndicator(
            progress = { (score / 25f).coerceIn(0f, 1f) },
            color = color,
            trackColor = Color(0xFFE0E0E0),
            modifier = Modifier
                .fillMaxWidth()
                .height(5.dp)
                .clip(RoundedCornerShape(3.dp))
        )
    }
}
