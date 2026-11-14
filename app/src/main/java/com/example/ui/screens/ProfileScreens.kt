package com.example.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.WaterDrop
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.data.model.GeographicZone
import com.example.data.model.LandholdingScale
import com.example.data.model.PlotProfile
import com.example.data.model.SoilType
import com.example.ui.components.BhoomiDropdownField
import com.example.ui.components.BhoomiOutlinedTextField
import com.example.ui.components.SampleDataNotice
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.theme.BhoomiCardBg
import com.example.ui.theme.BhoomiCardBorder
import com.example.ui.theme.BhoomiGreenPrimary
import com.example.ui.theme.BhoomiTextPrimary
import com.example.ui.theme.BhoomiTextSecondary
import com.example.ui.viewmodel.BhoomiViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FarmerProfileScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    val profile by viewModel.farmerProfile.collectAsState()

    var fullName by remember(profile) { mutableStateOf(profile.fullName) }
    var phoneNumber by remember(profile) { mutableStateOf(profile.phoneNumber) }
    var email by remember(profile) { mutableStateOf(profile.email) }
    var state by remember(profile) { mutableStateOf(profile.state) }
    var district by remember(profile) { mutableStateOf(profile.district) }
    var selectedZone by remember(profile) { mutableStateOf(profile.geographicZone) }
    var selectedScale by remember(profile) { mutableStateOf(profile.landholdingScale) }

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
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = strings.cultivatorProfile,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = BhoomiGreenPrimary
                )
            )
        }

        SampleDataNotice()

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = BhoomiCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, BhoomiCardBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                BhoomiOutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = { Text(strings.fullName, fontWeight = FontWeight.SemiBold) },
                    modifier = Modifier.fillMaxWidth().testTag("profile_name_input")
                )
                Spacer(modifier = Modifier.height(12.dp))

                BhoomiOutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = { Text(strings.phoneNumber, fontWeight = FontWeight.SemiBold) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth().testTag("profile_phone_input")
                )
                Spacer(modifier = Modifier.height(12.dp))

                BhoomiOutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text(strings.emailAddress, fontWeight = FontWeight.SemiBold) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    BhoomiOutlinedTextField(
                        value = state,
                        onValueChange = { state = it },
                        label = { Text(strings.state, fontWeight = FontWeight.SemiBold) },
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    BhoomiOutlinedTextField(
                        value = district,
                        onValueChange = { district = it },
                        label = { Text(strings.district, fontWeight = FontWeight.SemiBold) },
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))

                // Geographic Zone Selector
                BhoomiDropdownField(
                    value = selectedZone,
                    label = strings.geographicZone,
                    options = GeographicZone.values().toList(),
                    getOptionLabel = { it.displayName },
                    onOptionSelected = { selectedZone = it.displayName },
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "profile_zone_dropdown"
                )
                Spacer(modifier = Modifier.height(14.dp))

                // Landholding Scale Selector
                BhoomiDropdownField(
                    value = selectedScale,
                    label = strings.landholdingScale,
                    options = LandholdingScale.values().toList(),
                    getOptionLabel = { it.displayName },
                    onOptionSelected = { selectedScale = it.displayName },
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "profile_scale_dropdown"
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        viewModel.saveFarmerProfile(fullName, phoneNumber, email, selectedZone, selectedScale, state, district)
                        onNavigateBack()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BhoomiGreenPrimary,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("save_profile_button")
                ) {
                    Text(
                        text = strings.saveProfileSuccess,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

@SuppressLint("MissingPermission")
private fun readDeviceLocation(context: Context): Location? {
    return try {
        val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
            ?: return null
        val providers = listOf(
            LocationManager.GPS_PROVIDER,
            LocationManager.NETWORK_PROVIDER,
            LocationManager.PASSIVE_PROVIDER
        )
        var bestLocation: Location? = null
        for (provider in providers) {
            val loc = runCatching { locationManager.getLastKnownLocation(provider) }.getOrNull()
            if (loc != null && (bestLocation == null || loc.accuracy < bestLocation.accuracy)) {
                bestLocation = loc
            }
        }
        bestLocation
    } catch (_: Exception) {
        null
    }
}

@Composable
fun PlotProfileScreen(
    viewModel: BhoomiViewModel,
    onNavigateBack: () -> Unit
) {
    BackHandler { onNavigateBack() }

    val context = LocalContext.current
    val strings = LocalBhoomiStrings.current
    val farmer by viewModel.farmerProfile.collectAsState()
    val plots by viewModel.plots.collectAsState()
    var showAddPlotDialog by remember { mutableStateOf(false) }

    var newPlotName by remember { mutableStateOf("") }
    var newSurveyNum by remember { mutableStateOf("") }
    var newVillageDistrict by remember(farmer) { mutableStateOf("${farmer.district}, ${farmer.state}") }
    var newArea by remember { mutableStateOf("1.0") }
    var newSoil by remember { mutableStateOf(SoilType.RED_SANDY_LOAM.displayName) }
    val irrigationOptions = remember {
        listOf(
            "Borewell + Drip",
            "Canal Gravity Flow",
            "Rainfed",
            "Open Well",
            "Sprinkler"
        )
    }
    var newIrrigation by remember { mutableStateOf(irrigationOptions.first()) }
    var newLatitude by remember { mutableStateOf("12.5263") }
    var newLongitude by remember { mutableStateOf("76.8951") }
    var gpsStatusMessage by remember { mutableStateOf<String?>(null) }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            val loc = readDeviceLocation(context)
            if (loc != null) {
                newLatitude = String.format("%.4f", loc.latitude)
                newLongitude = String.format("%.4f", loc.longitude)
                gpsStatusMessage = strings.gpsLocationCaptured
            } else {
                gpsStatusMessage = strings.gpsUnavailableFallback
            }
        } else {
            gpsStatusMessage = strings.gpsPermissionDeniedFallback
        }
    }

    val totalHectares = remember(plots) {
        plots.sumOf { it.areaHectares }
    }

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
                    text = strings.plotInfrastructure,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = BhoomiGreenPrimary
                    )
                )
            }

            Button(
                onClick = { showAddPlotDialog = !showAddPlotDialog },
                colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.testTag("add_plot_button")
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.White)
                Spacer(modifier = Modifier.width(4.dp))
                Text(strings.newPlot, fontSize = 12.sp, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }

        SampleDataNotice()

        Spacer(modifier = Modifier.height(10.dp))

        // Landholding Scale & Holdings Banner
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFC8E6C9))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = strings.landholdingScale,
                        style = MaterialTheme.typography.labelSmall.copy(color = BhoomiTextSecondary, fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = farmer.landholdingScale,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = BhoomiGreenPrimary)
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = strings.totalLandRegistered,
                        style = MaterialTheme.typography.labelSmall.copy(color = BhoomiTextSecondary, fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "${String.format("%.2f", totalHectares)} Hectares (${plots.size} Plots)",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = BhoomiTextPrimary)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (showAddPlotDialog) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = androidx.compose.foundation.BorderStroke(2.dp, BhoomiGreenPrimary)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = strings.registerNewFarmPlot,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = BhoomiTextPrimary)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    BhoomiOutlinedTextField(
                        value = newPlotName,
                        onValueChange = { newPlotName = it },
                        label = { Text(strings.plotNameLabel, fontWeight = FontWeight.SemiBold) },
                        modifier = Modifier.fillMaxWidth().testTag("new_plot_name_input")
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        BhoomiOutlinedTextField(
                            value = newSurveyNum,
                            onValueChange = { newSurveyNum = it },
                            label = { Text(strings.surveyNumber, fontWeight = FontWeight.SemiBold) },
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        BhoomiOutlinedTextField(
                            value = newArea,
                            onValueChange = { newArea = it },
                            label = { Text(strings.areaHectares, fontWeight = FontWeight.SemiBold) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))

                    BhoomiOutlinedTextField(
                        value = newVillageDistrict,
                        onValueChange = { newVillageDistrict = it },
                        label = { Text(strings.villageTalukDistrictLabel, fontWeight = FontWeight.SemiBold) },
                        leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null, tint = BhoomiGreenPrimary) },
                        modifier = Modifier.fillMaxWidth().testTag("new_plot_village_input")
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    // GPS Location Capture Button & Editable Coordinates
                    OutlinedButton(
                        onClick = {
                            val hasFine = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.ACCESS_FINE_LOCATION
                            ) == PackageManager.PERMISSION_GRANTED
                            val hasCoarse = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            ) == PackageManager.PERMISSION_GRANTED

                            if (hasFine || hasCoarse) {
                                val loc = readDeviceLocation(context)
                                if (loc != null) {
                                    newLatitude = String.format("%.4f", loc.latitude)
                                    newLongitude = String.format("%.4f", loc.longitude)
                                    gpsStatusMessage = strings.gpsLocationCaptured
                                } else {
                                    gpsStatusMessage = strings.gpsUnavailableFallback
                                }
                            } else {
                                locationPermissionLauncher.launch(
                                    arrayOf(
                                        Manifest.permission.ACCESS_FINE_LOCATION,
                                        Manifest.permission.ACCESS_COARSE_LOCATION
                                    )
                                )
                            }
                        },
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().testTag("use_gps_location_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.MyLocation,
                            contentDescription = null,
                            tint = BhoomiGreenPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = strings.useCurrentGpsLocation,
                            color = BhoomiGreenPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }

                    if (gpsStatusMessage != null) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = gpsStatusMessage!!,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFF0277BD),
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Medium
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        BhoomiOutlinedTextField(
                            value = newLatitude,
                            onValueChange = { newLatitude = it },
                            label = { Text(strings.latitudeLabel, fontWeight = FontWeight.SemiBold) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f).testTag("new_plot_lat_input")
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        BhoomiOutlinedTextField(
                            value = newLongitude,
                            onValueChange = { newLongitude = it },
                            label = { Text(strings.longitudeLabel, fontWeight = FontWeight.SemiBold) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f).testTag("new_plot_lng_input")
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))

                    BhoomiDropdownField(
                        value = newSoil,
                        label = strings.soilType,
                        options = SoilType.values().toList(),
                        getOptionLabel = { it.displayName },
                        onOptionSelected = { newSoil = it.displayName },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    // Irrigation Source Dropdown + Quick Chips
                    BhoomiDropdownField(
                        value = newIrrigation,
                        label = strings.irrigationSource,
                        options = irrigationOptions,
                        getOptionLabel = { it },
                        onOptionSelected = { newIrrigation = it },
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "new_plot_irrigation_dropdown"
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(top = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        irrigationOptions.forEach { option ->
                            val isSelected = newIrrigation.equals(option, ignoreCase = true)
                            FilterChip(
                                selected = isSelected,
                                onClick = { newIrrigation = option },
                                label = { Text(option, fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BhoomiGreenPrimary,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Button(
                            onClick = {
                                if (newPlotName.isNotBlank()) {
                                    val areaNum = newArea.toDoubleOrNull() ?: 1.0
                                    val latNum = newLatitude.toDoubleOrNull() ?: 12.5263
                                    val lngNum = newLongitude.toDoubleOrNull() ?: 76.8951
                                    viewModel.addPlot(
                                        name = newPlotName,
                                        survey = newSurveyNum,
                                        area = areaNum,
                                        soil = newSoil,
                                        irrigation = newIrrigation,
                                        latitude = latNum,
                                        longitude = lngNum,
                                        villageDistrict = newVillageDistrict
                                    )
                                    showAddPlotDialog = false
                                    newPlotName = ""
                                    gpsStatusMessage = null
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                            modifier = Modifier.testTag("submit_plot_button")
                        ) {
                            Text(strings.confirmAndGeotag, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        Text(
            text = "${strings.registeredPlotsHeader} (${plots.size})",
            style = MaterialTheme.typography.titleSmall.copy(
                fontWeight = FontWeight.Bold,
                color = BhoomiTextPrimary
            ),
            modifier = Modifier.padding(vertical = 4.dp)
        )

        plots.forEach { plot ->
            PlotCardItem(
                plot = plot,
                viewModel = viewModel
            )
        }
    }
}

@Composable
fun PlotCardItem(
    plot: PlotProfile,
    viewModel: BhoomiViewModel
) {
    val strings = LocalBhoomiStrings.current
    var isHistoryExpanded by remember { mutableStateOf(false) }
    var showAddHistoryDialog by remember { mutableStateOf(false) }

    val plotHistories by viewModel.getPlotHistory(plot.id).collectAsState(initial = emptyList())

    var pastCropName by remember { mutableStateOf("") }
    var pastSeason by remember { mutableStateOf("Kharif 2025") }
    var pastYear by remember { mutableStateOf("2025") }
    var pastYield by remember { mutableStateOf("50.0") }
    var pastRemarks by remember { mutableStateOf("") }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .border(1.dp, BhoomiCardBorder, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = BhoomiCardBg)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = plot.plotName,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = BhoomiTextPrimary
                    )
                )
                Surface(
                    color = Color(0xFFE8F5E9),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "${plot.areaHectares} ha",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = BhoomiGreenPrimary
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = BhoomiTextSecondary, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${strings.surveyNumber}: ${plot.surveyNumber} • Geo: ${plot.latitude}° N, ${plot.longitude}° E",
                    style = MaterialTheme.typography.bodySmall.copy(color = BhoomiTextSecondary, fontSize = 11.5.sp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.WaterDrop, contentDescription = null, tint = Color(0xFF0277BD), modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${strings.soilType}: ${plot.soilType} • ${strings.irrigationSource}: ${plot.irrigationSource}",
                    style = MaterialTheme.typography.bodySmall.copy(color = BhoomiTextSecondary, fontSize = 11.5.sp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            Divider(color = Color(0xFFE5E7EB), thickness = 1.dp)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = strings.activeCrop,
                        style = MaterialTheme.typography.labelSmall.copy(color = BhoomiTextSecondary, fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = plot.activeCropName ?: strings.noCropSelectedYet,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = BhoomiTextPrimary)
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = strings.currentStatus,
                        style = MaterialTheme.typography.labelSmall.copy(color = BhoomiTextSecondary, fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = plot.currentStage,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = BhoomiGreenPrimary
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Divider(color = Color(0xFFE5E7EB), thickness = 1.dp)
            Spacer(modifier = Modifier.height(4.dp))

            // Longitudinal Cultivation History Expandable Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isHistoryExpanded = !isHistoryExpanded }
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.History,
                        contentDescription = null,
                        tint = BhoomiGreenPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${strings.plotHistoryTitle} (${plotHistories.size})",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = BhoomiGreenPrimary
                        )
                    )
                }
                Icon(
                    imageVector = if (isHistoryExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = BhoomiTextSecondary
                )
            }

            if (isHistoryExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp)
                ) {
                    if (plotHistories.isEmpty()) {
                        Text(
                            text = strings.noPreviousSeasonalLogs,
                            style = MaterialTheme.typography.bodySmall.copy(color = BhoomiTextSecondary, fontSize = 11.sp),
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    } else {
                        plotHistories.forEach { hist ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                color = Color(0xFFF9FBE7),
                                shape = RoundedCornerShape(8.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE6EE9C))
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = "${hist.season}: ${hist.pastCropName}",
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = Color(0xFF33691E))
                                        )
                                        Text(
                                            text = "${hist.yieldRealizedQHa} Q/ha",
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                                        )
                                    }
                                    if (hist.remarks.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "${strings.notes}: ${hist.remarks}",
                                            style = MaterialTheme.typography.bodySmall.copy(color = BhoomiTextPrimary, fontSize = 11.sp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    TextButton(
                        onClick = { showAddHistoryDialog = true },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Icon(Icons.Default.AddCircleOutline, contentDescription = null, modifier = Modifier.size(16.dp), tint = BhoomiGreenPrimary)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(strings.recordPastHarvest, fontSize = 11.5.sp, color = BhoomiGreenPrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }

            if (showAddHistoryDialog) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BhoomiGreenPrimary)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = strings.recordHistoricalCultivationLog,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = BhoomiTextPrimary)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        BhoomiOutlinedTextField(
                            value = pastCropName,
                            onValueChange = { pastCropName = it },
                            label = { Text(strings.cropVarietyCultivated, fontWeight = FontWeight.SemiBold) },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth()) {
                            BhoomiOutlinedTextField(
                                value = pastSeason,
                                onValueChange = { pastSeason = it },
                                label = { Text(strings.seasonExampleLabel, fontWeight = FontWeight.SemiBold) },
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            BhoomiOutlinedTextField(
                                value = pastYield,
                                onValueChange = { pastYield = it },
                                label = { Text(strings.yieldRealized, fontWeight = FontWeight.SemiBold) },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        BhoomiOutlinedTextField(
                            value = pastRemarks,
                            onValueChange = { pastRemarks = it },
                            label = { Text(strings.notes, fontWeight = FontWeight.SemiBold) },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            TextButton(onClick = { showAddHistoryDialog = false }) {
                                Text(strings.cancel, color = BhoomiTextSecondary, fontWeight = FontWeight.Medium)
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Button(
                                onClick = {
                                    if (pastCropName.isNotBlank()) {
                                        val y = pastYield.toDoubleOrNull() ?: 0.0
                                        val yr = pastYear.toIntOrNull() ?: 2025
                                        viewModel.addPlotHistory(plot.id, pastCropName, pastSeason, yr, y, pastRemarks)
                                        showAddHistoryDialog = false
                                        pastCropName = ""
                                        pastRemarks = ""
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary)
                            ) {
                                Text(strings.save, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
