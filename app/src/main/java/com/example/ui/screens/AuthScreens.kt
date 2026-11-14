package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.GeographicZone
import com.example.data.model.LandholdingScale
import com.example.data.remote.ApiConnectionState
import com.example.data.remote.NetworkClient
import com.example.ui.components.BhoomiDropdownField
import com.example.ui.components.BhoomiOutlinedTextField
import com.example.ui.components.SampleDataNotice
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.theme.BhoomiError
import com.example.ui.theme.BhoomiGreenPrimary
import com.example.ui.theme.BhoomiTextPrimary
import com.example.ui.theme.BhoomiTextSecondary
import com.example.ui.viewmodel.BhoomiViewModel

@Composable
fun LoginScreen(
    viewModel: BhoomiViewModel,
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    val strings = LocalBhoomiStrings.current
    var phoneNumber by remember { mutableStateOf("9876543210") }
    var password by remember { mutableStateOf("bhoomi2026") }

    val authError by viewModel.authError.collectAsState()
    val isAuthenticating by viewModel.isAuthenticating.collectAsState()
    val connectionState by viewModel.apiConnectionState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.clearAuthError()
        viewModel.checkBackendHealth()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFBFDF8))
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(BhoomiGreenPrimary),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Agriculture,
                contentDescription = "Bhoomi Logo",
                tint = Color.White,
                modifier = Modifier.size(40.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = strings.appTitle,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = BhoomiGreenPrimary
            )
        )
        Text(
            text = strings.appSubtitle,
            style = MaterialTheme.typography.bodyMedium.copy(
                color = BhoomiTextSecondary,
                fontSize = 13.sp
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Backend Connectivity Status Pill
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(
                containerColor = when (connectionState) {
                    ApiConnectionState.CONNECTED -> Color(0xFFE8F5E9)
                    ApiConnectionState.CONNECTING -> Color(0xFFE3F2FD)
                    else -> Color(0xFFFFF3E0)
                }
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = when (connectionState) {
                        ApiConnectionState.CONNECTED -> "${strings.apiConnectedPhase1} (${NetworkClient.getCurrentBaseUrl()})"
                        ApiConnectionState.CONNECTING -> "${strings.apiConnectingPhase1} (${NetworkClient.getCurrentBaseUrl()})"
                        else -> "${strings.apiOfflineLocalData} (${NetworkClient.getCurrentBaseUrl()})"
                    },
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = when (connectionState) {
                            ApiConnectionState.CONNECTED -> Color(0xFF2E7D32)
                            ApiConnectionState.CONNECTING -> Color(0xFF1565C0)
                            else -> Color(0xFFE65100)
                        },
                        fontWeight = FontWeight.SemiBold
                    ),
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = { viewModel.checkBackendHealth() },
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Recheck API Connectivity",
                        tint = BhoomiGreenPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        SampleDataNotice()

        Spacer(modifier = Modifier.height(16.dp))

        if (authError != null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 14.dp),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEF9A9A))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ErrorOutline,
                        contentDescription = "Error",
                        tint = BhoomiError,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = authError ?: "",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = BhoomiError,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = strings.cultivatorSignIn,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = BhoomiTextPrimary
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))

                BhoomiOutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = { Text(strings.phoneNumber, fontWeight = FontWeight.SemiBold) },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = BhoomiGreenPrimary) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("login_phone_input")
                )

                Spacer(modifier = Modifier.height(14.dp))

                BhoomiOutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text(strings.passwordLabel, fontWeight = FontWeight.SemiBold) },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = BhoomiGreenPrimary) },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("login_password_input")
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        viewModel.login(phoneNumber, password) {
                            onLoginSuccess()
                        }
                    },
                    enabled = !isAuthenticating,
                    colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("login_submit_button")
                ) {
                    if (isAuthenticating) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.authenticatingLabel, color = Color.White)
                    } else {
                        Text(strings.accessAdvisorySystemBtn, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }

                if (connectionState != ApiConnectionState.CONNECTED || authError != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = onLoginSuccess,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("login_offline_button")
                    ) {
                        Text(strings.continueOfflineModeBtn, color = BhoomiTextPrimary, fontWeight = FontWeight.SemiBold)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                TextButton(
                    onClick = onNavigateToRegister,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .testTag("go_to_register_button")
                ) {
                    Text(strings.newCultivatorRegisterPrompt, color = BhoomiGreenPrimary, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun RegisterScreen(
    viewModel: BhoomiViewModel,
    onRegisterSuccess: () -> Unit,
    onNavigateBack: () -> Unit
) {
    BackHandler { onNavigateBack() }

    val strings = LocalBhoomiStrings.current
    var fullName by remember { mutableStateOf("Prajwal Gowda") }
    var phoneNumber by remember { mutableStateOf("9876543210") }
    var email by remember { mutableStateOf("prajwal@bhoomi.agri") }
    var password by remember { mutableStateOf("bhoomi2026") }
    var state by remember { mutableStateOf("Karnataka") }
    var district by remember { mutableStateOf("Mandya") }
    var zone by remember { mutableStateOf("Southern Dry Zone") }
    var scale by remember { mutableStateOf("Small (1-2 ha)") }

    val authError by viewModel.authError.collectAsState()
    val isAuthenticating by viewModel.isAuthenticating.collectAsState()
    val connectionState by viewModel.apiConnectionState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.clearAuthError()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFBFDF8))
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = strings.cultivatorRegistrationTitle,
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Bold,
                color = BhoomiGreenPrimary
            )
        )
        Text(
            text = strings.appSubtitle,
            style = MaterialTheme.typography.bodySmall.copy(color = BhoomiTextSecondary)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (authError != null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEF9A9A))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ErrorOutline,
                        contentDescription = "Error",
                        tint = BhoomiError,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = authError ?: "",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = BhoomiError,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }

        BhoomiOutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            label = { Text(strings.fullName, fontWeight = FontWeight.SemiBold) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_name_input")
        )
        Spacer(modifier = Modifier.height(12.dp))

        BhoomiOutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text(strings.phoneNumber, fontWeight = FontWeight.SemiBold) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_phone_input")
        )
        Spacer(modifier = Modifier.height(12.dp))

        BhoomiOutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(strings.emailAddress, fontWeight = FontWeight.SemiBold) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reg_email_input")
        )
        Spacer(modifier = Modifier.height(12.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            BhoomiOutlinedTextField(
                value = state,
                onValueChange = { state = it },
                label = { Text(strings.state, fontWeight = FontWeight.SemiBold) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("reg_state_input")
            )
            Spacer(modifier = Modifier.width(12.dp))
            BhoomiOutlinedTextField(
                value = district,
                onValueChange = { district = it },
                label = { Text(strings.district, fontWeight = FontWeight.SemiBold) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("reg_district_input")
            )
        }
        Spacer(modifier = Modifier.height(14.dp))

        BhoomiDropdownField(
            value = zone,
            label = strings.geographicZone,
            options = GeographicZone.values().toList(),
            getOptionLabel = { it.displayName },
            onOptionSelected = { zone = it.displayName },
            modifier = Modifier.fillMaxWidth(),
            testTag = "reg_zone_input"
        )
        Spacer(modifier = Modifier.height(14.dp))

        BhoomiDropdownField(
            value = scale,
            label = strings.landholdingScale,
            options = LandholdingScale.values().toList(),
            getOptionLabel = { it.displayName },
            onOptionSelected = { scale = it.displayName },
            modifier = Modifier.fillMaxWidth(),
            testTag = "reg_scale_input"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.registerCultivator(
                    fullName = fullName,
                    phoneNumber = phoneNumber,
                    email = email,
                    zone = zone,
                    scale = scale,
                    state = state,
                    district = district,
                    password = password
                ) {
                    onRegisterSuccess()
                }
            },
            enabled = !isAuthenticating,
            colors = ButtonDefaults.buttonColors(containerColor = BhoomiGreenPrimary),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("reg_submit_button")
        ) {
            if (isAuthenticating) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(strings.authenticatingLabel, color = Color.White)
            } else {
                Text(strings.completeRegistrationBtn, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }

        if (connectionState != ApiConnectionState.CONNECTED || authError != null) {
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(
                onClick = {
                    viewModel.saveFarmerProfile(fullName, phoneNumber, email, zone, scale, state, district)
                    onRegisterSuccess()
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("reg_offline_button")
            ) {
                Text(strings.saveProfileLocallyBtn, color = BhoomiTextPrimary, fontWeight = FontWeight.SemiBold)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onNavigateBack,
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text(strings.back, color = BhoomiTextPrimary, fontWeight = FontWeight.Medium)
        }
    }
}
