package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import com.example.ui.components.BhoomiDropdownField
import com.example.ui.components.BhoomiOutlinedTextField
import com.example.ui.components.SampleDataNotice
import com.example.ui.components.StatusBadge
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.theme.BhoomiCardBg
import com.example.ui.theme.BhoomiCardBorder
import com.example.ui.theme.BhoomiGreenPrimary
import com.example.ui.theme.StatusCompleted
import com.example.ui.theme.StatusDue
import com.example.ui.theme.StatusUpcoming
import com.example.ui.viewmodel.BhoomiViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CropSelectionScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit,
    onBlueprintGenerated: () -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    val plots by viewModel.plots.collectAsState()
    val activePlotId by viewModel.activePlotId.collectAsState()
    val selectedVariety by viewModel.selectedVariety.collectAsState()

    var sowingDate by remember {
        mutableStateOf(SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()))
    }

    val currentPlot = plots.find { it.id == activePlotId } ?: plots.firstOrNull()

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
                text = strings.cropAndVarietyConfirmation,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = BhoomiGreenPrimary
                )
            )
        }

        SampleDataNotice()

        Spacer(modifier = Modifier.height(12.dp))

        if (selectedVariety != null) {
            val v = selectedVariety!!
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
                border = androidx.compose.foundation.BorderStroke(1.dp, BhoomiCardBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = strings.selectedVarietySpecifications,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = BhoomiGreenPrimary
                        )
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = v.varietyName, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                    Text(text = "${v.cropName} • ${v.breeder}", style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF666666)))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "• Maturity Duration: ${v.durationDays} Days", style = MaterialTheme.typography.bodySmall)
                    Text(text = "• Yield Benchmark: ${v.potentialYieldQHa} Q/ha", style = MaterialTheme.typography.bodySmall)
                    Text(text = "• Water Requirement: ${v.waterRequirement}", style = MaterialTheme.typography.bodySmall)
                    Text(text = "• Disease Resistance: ${v.resistanceProfile}", style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, BhoomiCardBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = strings.assignToPlotAndSowingCalendar,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Plot dropdown
                BhoomiDropdownField(
                    value = currentPlot?.let { "${it.plotName} (${it.areaHectares} ha)" } ?: strings.targetPlot,
                    label = strings.targetPlot,
                    options = plots,
                    getOptionLabel = { "${it.plotName} (${it.areaHectares} ha)" },
                    onOptionSelected = { plot -> viewModel.setActivePlot(plot.id) },
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "select_plot_dropdown"
                )

                Spacer(modifier = Modifier.height(14.dp))

                BhoomiOutlinedTextField(
                    value = sowingDate,
                    onValueChange = { sowingDate = it },
                    label = { Text(strings.scheduledSowingDateLabel) },
                    leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null, tint = BhoomiGreenPrimary) },
                    supportingText = { Text("All 7 cultivation stages will calculate dynamically from this date.") },
                    modifier = Modifier.fillMaxWidth().testTag("sowing_date_input")
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        viewModel.generateBlueprint(sowingDate)
                        onBlueprintGenerated()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("generate_blueprint_confirm_button")
                ) {
                    Icon(Icons.Default.AssignmentTurnedIn, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(strings.generateCultivationBlueprintBtn, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun CultivationBlueprintScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToNutrients: () -> Unit,
    onNavigateToPathology: () -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    val blueprint by viewModel.cultivationBlueprint.collectAsState()
    val plots by viewModel.plots.collectAsState()
    val activePlotId by viewModel.activePlotId.collectAsState()

    var expandedTaskIndex by remember { mutableStateOf<Int?>(null) }
    var taskNoteText by remember { mutableStateOf("") }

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
                    text = strings.blueprint,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = BhoomiGreenPrimary
                    )
                )
            }

            Surface(
                color = Color(0xFFE8F5E9),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.clickable { onNavigateToNutrients() }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(strings.nutrientSchedule, style = MaterialTheme.typography.labelSmall.copy(color = BhoomiGreenPrimary, fontWeight = FontWeight.Bold))
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = BhoomiGreenPrimary, modifier = Modifier.size(12.dp))
                }
            }
        }

        SampleDataNotice()

        // Top Plot Selector Row on Blueprint Screen
        if (plots.isNotEmpty()) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = strings.activeCultivationPlot,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                plots.forEach { plot ->
                    val isSelected = plot.id == activePlotId
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.setActivePlot(plot.id) },
                        label = { Text("${plot.plotName} (${plot.areaHectares} ha)", fontSize = 11.5.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BhoomiGreenPrimary,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.testTag("blueprint_plot_chip_${plot.id}")
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        if (blueprint != null) {
            val bp = blueprint!!
            val resolvedPlot = plots.find { it.id == bp.plotId }
                ?: plots.find { it.id == activePlotId }
                ?: plots.firstOrNull()
            val displayPlotName = resolvedPlot?.plotName ?: bp.plotId

            // Blueprint Header card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
                border = androidx.compose.foundation.BorderStroke(1.dp, BhoomiCardBorder)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = bp.varietyName, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                            Text(
                                text = "${bp.cropName} • $displayPlotName",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = BhoomiGreenPrimary,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                        }
                        StatusBadge(status = bp.overallStatus)
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Divider(color = Color(0xFFEEEEEE))
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "${strings.sowingDate}: ${bp.sowingDate}", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold))
                        Text(text = "${strings.estimatedHarvest}: ${bp.estimatedHarvestDate}", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold, color = BhoomiGreenPrimary))
                        Text(text = "${bp.totalDurationDays} Days", style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF666666)))
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = strings.chronologicalCropLifecycleHeader,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(vertical = 4.dp)
            )

            // Timeline items
            bp.tasks.forEachIndexed { index, task ->
                val isExpanded = expandedTaskIndex == index
                val isCompleted = task.status.equals("Completed", ignoreCase = true)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    // Vertical Timeline Node
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.width(36.dp)
                    ) {
                        val nodeColor = when (task.status.lowercase()) {
                            "completed" -> StatusCompleted
                            "due" -> StatusDue
                            else -> StatusUpcoming
                        }
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(nodeColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${task.stageOrder}",
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            )
                        }
                        if (index < bp.tasks.size - 1) {
                            Box(
                                modifier = Modifier
                                    .width(2.dp)
                                    .height(84.dp)
                                    .background(Color(0xFFE0E0E0))
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Task Content Card
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                expandedTaskIndex = if (isExpanded) null else index
                                taskNoteText = task.cultivatorNotes
                            }
                            .border(1.dp, if (task.status == "Due") StatusDue else BhoomiCardBorder, RoundedCornerShape(12.dp)),
                        colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = task.stageName,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF666666),
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )
                                StatusBadge(status = task.status)
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = task.taskTitle,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1B1B1B)
                                )
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = task.description,
                                style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF444444), fontSize = 11.5.sp)
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "Scheduled: ${task.scheduledDate} (${task.das} DAS)",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Medium,
                                            color = Color(0xFF0277BD)
                                        )
                                    )
                                    Text(
                                        text = task.category,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color(0xFF777777),
                                            fontSize = 10.sp
                                        )
                                    )
                                }

                                // Direct One-Tap Mark Completed / Status Button
                                OutlinedButton(
                                    onClick = {
                                        val nextStatus = if (isCompleted) "Due" else "Completed"
                                        viewModel.updateTaskStatus(task.stageOrder, nextStatus, task.cultivatorNotes)
                                    },
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = if (isCompleted) Color(0xFFE8F5E9) else Color.White,
                                        contentColor = BhoomiGreenPrimary
                                    ),
                                    modifier = Modifier.testTag("quick_complete_stage_${task.stageOrder}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        modifier = Modifier.size(14.dp),
                                        tint = BhoomiGreenPrimary
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = if (isCompleted) strings.completedStatusBadge else strings.markCompleted,
                                        fontSize = 10.5.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            // Interactive Status Toggles if expanded
                            if (isExpanded) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Divider(color = Color(0xFFEEEEEE))
                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = strings.updateFieldStatus,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    listOf("Upcoming", "Due", "Completed").forEach { statusOption ->
                                        val isCurrent = task.status.equals(statusOption, ignoreCase = true)
                                        OutlinedButton(
                                            onClick = {
                                                viewModel.updateTaskStatus(task.stageOrder, statusOption, taskNoteText)
                                            },
                                            shape = RoundedCornerShape(6.dp),
                                            colors = ButtonDefaults.outlinedButtonColors(
                                                containerColor = if (isCurrent) BhoomiGreenPrimary else Color.Transparent,
                                                contentColor = if (isCurrent) Color.White else Color(0xFF333333)
                                            ),
                                            modifier = Modifier.weight(1f).testTag("status_toggle_${task.stageOrder}_$statusOption")
                                        ) {
                                            Text(statusOption, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }

                                OutlinedTextField(
                                    value = taskNoteText,
                                    onValueChange = {
                                        taskNoteText = it
                                        viewModel.updateTaskStatus(task.stageOrder, task.status, it)
                                    },
                                    label = { Text(strings.fieldExecutionNotes) },
                                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
