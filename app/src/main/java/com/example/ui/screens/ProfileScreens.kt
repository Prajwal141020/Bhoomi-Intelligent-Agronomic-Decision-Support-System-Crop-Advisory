package com.example.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.location.LocationManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.GeographicZone
import com.example.data.model.SoilType
import com.example.ui.components.BhoomiDropdownField
import com.example.ui.components.BhoomiOutlinedTextField
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusBadge
import com.example.ui.localization.AgronomicContentLocalizer
import com.example.ui.localization.LocalAppLanguage
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.theme.*
import com.example.ui.viewmodel.BhoomiViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FarmerProfileScreen(
    viewModel: BhoomiViewModel
) {
    val profile by viewModel.farmerProfile.collectAsStateWithLifecycle()
    val plots by viewModel.plots.collectAsStateWithLifecycle()
    val useAcres by viewModel.useAcresUnit.collectAsStateWithLifecycle()
    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current

    var fullName by remember(profile.fullName) { mutableStateOf(profile.fullName) }
    var phone by remember(profile.phoneNumber) { mutableStateOf(profile.phoneNumber) }
    var email by remember(profile.email) { mutableStateOf(profile.email) }
    var state by remember(profile.state) { mutableStateOf(profile.state) }
    var district by remember(profile.district) { mutableStateOf(profile.district) }
    var selectedZone by remember(profile.geographicZone) { mutableStateOf(profile.geographicZone) }
    var savedBanner by remember { mutableStateOf(false) }

    val totalHa = remember(plots) { viewModel.getTotalRegisteredAreaHa() }
    val computedScale = remember(plots, lang) { viewModel.getComputedLandholdingScale() }
    val formattedTotalArea = remember(totalHa, useAcres, lang) {
        AgronomicContentLocalizer.formatArea(totalHa, useAcres, lang)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .testTag("farmer_profile_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        SectionHeader(
            title = strings.cultivatorProfileTitle,
            subtitle = strings.cultivatorProfileSub,
            icon = Icons.Default.Person,
            onBackClick = { viewModel.navigateBack() }
        )

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BhoomiOutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = strings.fullNameLabel,
                    leadingIcon = Icons.Default.Badge,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "farmer_name_input"
                )
                BhoomiOutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = strings.mobileNumberLabel,
                    leadingIcon = Icons.Default.Phone,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "farmer_phone_input"
                )
                BhoomiOutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = strings.emailAddressOptionalLabel,
                    leadingIcon = Icons.Default.Email,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BhoomiOutlinedTextField(
                        value = state,
                        onValueChange = { state = it },
                        label = strings.stateLabel,
                        modifier = Modifier.weight(1f)
                    )
                    BhoomiOutlinedTextField(
                        value = district,
                        onValueChange = { district = it },
                        label = strings.districtLabel,
                        modifier = Modifier.weight(1f)
                    )
                }

                Text(
                    text = strings.primaryAgroClimaticZoneLabel,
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
                    GeographicZone.entries.forEach { z ->
                        FilterChip(
                            selected = selectedZone == z.displayName,
                            onClick = { selectedZone = z.displayName },
                            label = {
                                Text(
                                    text = z.displayName,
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

                // Auto-Computed Landholding Scale Box (Bound to Sum of Registered Plots in Room)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = BhoomiGreenSurface,
                    border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "${strings.landholdingScaleLabel} (${strings.totalRegisteredLandLabel}: $formattedTotalArea)",
                            style = MaterialTheme.typography.labelSmall,
                            color = BhoomiGreenPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = computedScale,
                            style = MaterialTheme.typography.titleSmall,
                            color = BhoomiTextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Button(
                    onClick = {
                        viewModel.saveFarmerProfile(fullName, phone, email, selectedZone, computedScale, state, district)
                        savedBanner = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("save_farmer_profile_btn")
                ) {
                    Icon(imageVector = Icons.Default.Save, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(strings.saveCultivatorProfileBtn, fontWeight = FontWeight.Bold)
                }

                if (savedBanner) {
                    StatusBadge(
                        text = strings.profileSavedMsg,
                        backgroundColor = BhoomiSuccessGreen.copy(alpha = 0.15f),
                        contentColor = BhoomiSuccessGreen
                    )
                }
            }
        }
    }
}

@SuppressLint("MissingPermission")
private fun fetchCurrentDeviceLocation(
    context: Context,
    onResult: (Double, Double) -> Unit,
    onUnavailable: () -> Unit
) {
    try {
        val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
        val providers = listOf(
            LocationManager.GPS_PROVIDER,
            LocationManager.NETWORK_PROVIDER,
            LocationManager.PASSIVE_PROVIDER
        )
        for (provider in providers) {
            if (locationManager?.isProviderEnabled(provider) == true) {
                val loc = locationManager.getLastKnownLocation(provider)
                if (loc != null) {
                    onResult(loc.latitude, loc.longitude)
                    return
                }
            }
        }
        onUnavailable()
    } catch (_: Exception) {
        onUnavailable()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlotProfileScreen(
    viewModel: BhoomiViewModel
) {
    val plots by viewModel.plots.collectAsStateWithLifecycle()
    val activePlotId by viewModel.activePlotId.collectAsStateWithLifecycle()
    val useAcres by viewModel.useAcresUnit.collectAsStateWithLifecycle()
    val strings = LocalBhoomiStrings.current
    val lang = LocalAppLanguage.current
    val context = LocalContext.current

    var showNewPlotForm by remember { mutableStateOf(false) }
    var newPlotName by remember { mutableStateOf("") }
    var newSurveyNo by remember { mutableStateOf("") }
    var newArea by remember { mutableStateOf("1.5") }
    var newSoil by remember { mutableStateOf(SoilType.RED_SANDY_LOAM.displayName) }
    var newIrrigation by remember { mutableStateOf("Borewell + Drip") }
    var newLatitude by remember { mutableStateOf("12.5223") }
    var newLongitude by remember { mutableStateOf("76.8954") }
    var newVillageDistrict by remember { mutableStateOf("Mandya, Karnataka") }
    var gpsStatusMessage by remember { mutableStateOf<String?>(null) }

    val irrigationOptions = remember {
        listOf(
            "Canal + Borewell",
            "Borewell + Drip",
            "Rainfed",
            "Sprinkler",
            "Open Well",
            "Tank Irrigation"
        )
    }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            fetchCurrentDeviceLocation(
                context = context,
                onResult = { lat, lon ->
                    newLatitude = String.format(Locale.US, "%.4f", lat)
                    newLongitude = String.format(Locale.US, "%.4f", lon)
                    gpsStatusMessage = strings.gpsSuccessToast
                },
                onUnavailable = {
                    gpsStatusMessage = "${strings.gpsPermissionDeniedNote} (${newLatitude}° N, ${newLongitude}° E)"
                }
            )
        } else {
            gpsStatusMessage = strings.gpsPermissionDeniedNote
        }
    }

    val totalHa = remember(plots) { viewModel.getTotalRegisteredAreaHa() }
    val formattedTotalArea = remember(totalHa, useAcres, lang) {
        AgronomicContentLocalizer.formatArea(totalHa, useAcres, lang)
    }
    val computedScale = remember(plots, lang) { viewModel.getComputedLandholdingScale() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F9F7))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .testTag("plot_profile_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header Row with Non-Wrapping FilledTonalButton ("+ Add Plot")
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.weight(1f)) {
                SectionHeader(
                    title = strings.plotInfrastructureTitle,
                    subtitle = "$formattedTotalArea • $computedScale",
                    icon = Icons.Default.Landscape,
                    onBackClick = { viewModel.navigateBack() }
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            FilledTonalButton(
                onClick = { showNewPlotForm = !showNewPlotForm },
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = BhoomiGreenSurface,
                    contentColor = BhoomiGreenPrimary
                ),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier.testTag("toggle_new_plot_btn")
            ) {
                Icon(
                    imageVector = if (showNewPlotForm) Icons.Default.Close else Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = strings.newPlotBtn,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }

        if (showNewPlotForm) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BhoomiGreenPrimary.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = strings.registerNewFarmPlotTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = BhoomiGreenPrimary
                    )
                    BhoomiOutlinedTextField(
                        value = newPlotName,
                        onValueChange = { newPlotName = it },
                        label = strings.plotNameIdentifierLabel,
                        leadingIcon = Icons.Default.EditLocation,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "new_plot_name_input"
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        BhoomiOutlinedTextField(
                            value = newSurveyNo,
                            onValueChange = { newSurveyNo = it },
                            label = strings.surveyNumberLabel,
                            modifier = Modifier.weight(1f)
                        )
                        BhoomiOutlinedTextField(
                            value = newArea,
                            onValueChange = { newArea = it },
                            label = strings.areaHectaresLabel,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    BhoomiOutlinedTextField(
                        value = newVillageDistrict,
                        onValueChange = { newVillageDistrict = it },
                        label = strings.villageDistrictLabel,
                        leadingIcon = Icons.Default.LocationCity,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "new_plot_village_input"
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BhoomiOutlinedTextField(
                            value = newLatitude,
                            onValueChange = { newLatitude = it },
                            label = strings.latitudeLabel,
                            modifier = Modifier.weight(1f),
                            testTag = "new_plot_lat_input"
                        )
                        BhoomiOutlinedTextField(
                            value = newLongitude,
                            onValueChange = { newLongitude = it },
                            label = strings.longitudeLabel,
                            modifier = Modifier.weight(1f),
                            testTag = "new_plot_lon_input"
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            locationPermissionLauncher.launch(
                                arrayOf(
                                    Manifest.permission.ACCESS_FINE_LOCATION,
                                    Manifest.permission.ACCESS_COARSE_LOCATION
                                )
                            )
                        },
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("capture_gps_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.MyLocation,
                            contentDescription = null,
                            tint = BhoomiGreenPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings.captureGpsBtn,
                            color = BhoomiGreenPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    gpsStatusMessage?.let { msg ->
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.labelSmall,
                            color = BhoomiGreenPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    BhoomiDropdownField(
                        label = strings.irrigationSourceLabel,
                        selectedValue = newIrrigation,
                        options = irrigationOptions,
                        onOptionSelected = { newIrrigation = it },
                        leadingIcon = Icons.Default.WaterDrop,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "new_plot_irrigation_dropdown"
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SoilType.entries.forEach { s ->
                            FilterChip(
                                selected = newSoil == s.displayName,
                                onClick = { newSoil = s.displayName },
                                label = {
                                    Text(
                                        text = AgronomicContentLocalizer.localizeSoil(s.displayName, lang),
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

                    Button(
                        onClick = {
                            if (newPlotName.isNotBlank()) {
                                viewModel.addPlot(
                                    name = newPlotName,
                                    survey = newSurveyNo.ifBlank { "SY-99/1" },
                                    area = newArea.toDoubleOrNull() ?: 1.0,
                                    soil = newSoil,
                                    irrigation = newIrrigation,
                                    latitude = newLatitude.toDoubleOrNull() ?: 12.5223,
                                    longitude = newLongitude.toDoubleOrNull() ?: 76.8954,
                                    villageDistrict = newVillageDistrict
                                )
                                newPlotName = ""
                                newSurveyNo = ""
                                showNewPlotForm = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("confirm_add_plot_btn")
                    ) {
                        Text(strings.savePlotBtn, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Redesigned Plot Cards with Normalized Names, 2-Chip Metadata Row, and Aligned 2-Column Footer
        plots.forEach { plot ->
            val isActive = plot.id == activePlotId
            val normalizedName = AgronomicContentLocalizer.normalizePlotName(plot.plotName)
            val formattedArea = AgronomicContentLocalizer.formatArea(plot.areaHectares, useAcres, lang)
            val localizedSoil = AgronomicContentLocalizer.localizeSoil(plot.soilType, lang)
            val localizedCrop = plot.activeCropName?.let {
                "${AgronomicContentLocalizer.localizeCropName(it, lang)} (${plot.activeVarietyName ?: ""})"
            } ?: strings.fallowAwaitingSelection
            val localizedStage = plot.currentStage?.let {
                AgronomicContentLocalizer.localizeStageTitle(it, lang)
            } ?: strings.idleStatus

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(
                    width = if (isActive) 1.5.dp else 1.dp,
                    color = if (isActive) BhoomiGreenPrimary else Color(0xFFE2E8E2)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.setActivePlot(plot.id) }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = normalizedName,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = BhoomiTextPrimary
                            )
                            Text(
                                text = "${strings.surveyPrefix}: ${plot.surveyNumber} • $formattedArea",
                                style = MaterialTheme.typography.bodySmall,
                                color = BhoomiTextSecondary
                            )
                            Text(
                                text = "GPS: ${String.format(Locale.US, "%.4f", plot.latitude)}° N, ${String.format(Locale.US, "%.4f", plot.longitude)}° E",
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiGreenPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        if (isActive) {
                            StatusBadge(
                                text = strings.activePlotBadge,
                                backgroundColor = BhoomiGreenPrimary,
                                contentColor = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // 2-Chip Row: Soil Type + Irrigation Source
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFF3F7F3),
                            modifier = Modifier.weight(1f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Terrain,
                                    contentDescription = null,
                                    tint = BhoomiEarthBrown,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = localizedSoil,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiTextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFF3F7F3),
                            modifier = Modifier.weight(1f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.WaterDrop,
                                    contentDescription = null,
                                    tint = BhoomiGreenPrimary,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = plot.irrigationSource,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BhoomiTextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider(color = Color(0xFFEDF2ED))
                    Spacer(modifier = Modifier.height(8.dp))

                    // Aligned 2-Column Footer (Active Crop | Current Status, each with weight(1f))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.activeCropPrefix,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                            Text(
                                text = localizedCrop,
                                style = MaterialTheme.typography.bodySmall,
                                color = BhoomiTextPrimary,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.End
                        ) {
                            Text(
                                text = strings.stagePrefix,
                                style = MaterialTheme.typography.labelSmall,
                                color = BhoomiTextSecondary
                            )
                            Text(
                                text = localizedStage,
                                style = MaterialTheme.typography.bodySmall,
                                color = BhoomiGreenPrimary,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // Plot Seasonal History Log
            val historyList by viewModel.getPlotHistory(plot.id).collectAsStateWithLifecycle(initialValue = emptyList())
            if (historyList.isNotEmpty()) {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFE2E8E2)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "${strings.historicalRotationLogPrefix} — $normalizedName",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = BhoomiEarthDark
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        historyList.forEach { h ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${h.year} ${AgronomicContentLocalizer.localizeSeason(h.season, lang)}: ${AgronomicContentLocalizer.localizeCropName(h.pastCropName, lang)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = BhoomiTextPrimary
                                )
                                Text(
                                    text = "${h.yieldRealizedQHa} Q/ha",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BhoomiGreenPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
