package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.BhoomiDatabase
import com.example.data.repository.BhoomiRepository
import com.example.ui.components.BhoomiBottomBar
import com.example.ui.components.BhoomiTopBar
import com.example.ui.localization.AppLanguage
import com.example.ui.localization.LocalBhoomiStrings
import com.example.ui.localization.LocalizationManager
import com.example.ui.navigation.Screen
import com.example.ui.screens.BharatVistaarScreen
import com.example.ui.screens.CropSelectionScreen
import com.example.ui.screens.CultivationBlueprintScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.FarmerProfileScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.MarketAnalysisScreen
import com.example.ui.screens.NotificationsScreen
import com.example.ui.screens.NutrientScheduleScreen
import com.example.ui.screens.PathologyScreen
import com.example.ui.screens.PlotProfileScreen
import com.example.ui.screens.RegisterScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SuitabilityScreen
import com.example.ui.theme.BhoomiGreenPrimary
import com.example.ui.theme.BhoomiTheme
import com.example.ui.viewmodel.BhoomiViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = BhoomiDatabase.getInstance(applicationContext)
        val repository = BhoomiRepository(database)
        val viewModel = BhoomiViewModel(repository)

        setContent {
            BhoomiTheme {
                BhoomiApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun BhoomiApp(viewModel: BhoomiViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val connectionState by viewModel.apiConnectionState.collectAsState()
    val notifications by viewModel.notifications.collectAsState()
    val currentLanguage by viewModel.currentLanguage.collectAsState()
    val unreadCount = remember(notifications) { notifications.count { !it.isRead } }

    val strings = remember(currentLanguage) { LocalizationManager.getStrings(currentLanguage) }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()

    // Handle system back navigation
    BackHandler(enabled = currentScreen != Screen.Dashboard && currentScreen != Screen.Login) {
        if (!viewModel.navigateBack()) {
            viewModel.navigateTo(Screen.Dashboard)
        }
    }

    CompositionLocalProvider(LocalBhoomiStrings provides strings) {
        val isAuthScreen = currentScreen == Screen.Login || currentScreen == Screen.Register

        if (isAuthScreen) {
            when (currentScreen) {
                Screen.Login -> LoginScreen(
                    viewModel = viewModel,
                    onLoginSuccess = { viewModel.navigateTo(Screen.Dashboard) },
                    onNavigateToRegister = { viewModel.navigateTo(Screen.Register) }
                )
                Screen.Register -> RegisterScreen(
                    viewModel = viewModel,
                    onRegisterSuccess = { viewModel.navigateTo(Screen.Dashboard) },
                    onNavigateBack = { viewModel.navigateTo(Screen.Login) }
                )
                else -> {}
            }
            return@CompositionLocalProvider
        }

        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet(
                    modifier = Modifier.width(300.dp),
                    drawerContainerColor = Color(0xFFFBFDF8)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(BhoomiGreenPrimary)
                            .padding(20.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Agriculture,
                                contentDescription = strings.appTitle,
                                tint = BhoomiGreenPrimary,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = strings.bhoomiAgronomicAdvisory,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = strings.cloudIntegratedDecisionSupport,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFFC8E6C9),
                                fontSize = 11.5.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Quick Language Switcher Row inside Drawer Header
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = strings.language,
                                tint = Color(0xFFE8F5E9),
                                modifier = Modifier.size(16.dp)
                            )
                            AppLanguage.values().forEach { lang ->
                                val isSelected = currentLanguage == lang
                                Surface(
                                    color = if (isSelected) Color.White else Color(0x33FFFFFF),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .clickable { viewModel.setLanguage(lang) }
                                        .testTag("drawer_lang_${lang.code}")
                                ) {
                                    Text(
                                        text = lang.nativeName,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = if (isSelected) BhoomiGreenPrimary else Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp
                                        )
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        DrawerItem(
                            label = strings.cultivatorProfile,
                            icon = Icons.Default.Person,
                            selected = currentScreen == Screen.FarmerProfile,
                            onClick = {
                                viewModel.navigateTo(Screen.FarmerProfile)
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                        DrawerItem(
                            label = strings.plotInfrastructure,
                            icon = Icons.Default.Landscape,
                            selected = currentScreen == Screen.PlotProfile,
                            onClick = {
                                viewModel.navigateTo(Screen.PlotProfile)
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                        DrawerItem(
                            label = strings.nutrientSchedule,
                            icon = Icons.Default.Science,
                            selected = currentScreen == Screen.NutrientSchedule,
                            onClick = {
                                viewModel.navigateTo(Screen.NutrientSchedule)
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                        DrawerItem(
                            label = strings.advisoryAlerts,
                            icon = Icons.Default.Notifications,
                            selected = currentScreen == Screen.Notifications,
                            badgeCount = unreadCount,
                            onClick = {
                                viewModel.navigateTo(Screen.Notifications)
                                coroutineScope.launch { drawerState.close() }
                            }
                        )

                        Divider(modifier = Modifier.padding(vertical = 8.dp), color = Color(0xFFE0E0E0))

                        DrawerItem(
                            label = strings.bharatVistaar,
                            icon = Icons.Default.Psychology,
                            selected = currentScreen == Screen.BharatVistaar,
                            onClick = {
                                viewModel.navigateTo(Screen.BharatVistaar)
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                        DrawerItem(
                            label = strings.settings,
                            icon = Icons.Default.Settings,
                            selected = currentScreen == Screen.Settings,
                            onClick = {
                                viewModel.navigateTo(Screen.Settings)
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                        DrawerItem(
                            label = strings.signOut,
                            icon = Icons.Default.Lock,
                            selected = false,
                            onClick = {
                                viewModel.navigateTo(Screen.Login)
                                coroutineScope.launch { drawerState.close() }
                            }
                        )
                    }
                }
            }
        ) {
            Scaffold(
                topBar = {
                    BhoomiTopBar(
                        title = strings.getScreenTitle(currentScreen.route),
                        unreadNotificationsCount = unreadCount,
                        connectionState = connectionState,
                        onMenuClick = {
                            coroutineScope.launch {
                                if (drawerState.isClosed) drawerState.open() else drawerState.close()
                            }
                        },
                        onNotificationClick = { viewModel.navigateTo(Screen.Notifications) },
                        onStatusClick = { viewModel.checkBackendHealth() }
                    )
                },
                bottomBar = {
                    BhoomiBottomBar(
                        currentScreen = currentScreen,
                        onNavigate = { screen -> viewModel.navigateTo(screen) }
                    )
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when (currentScreen) {
                        Screen.Dashboard -> DashboardScreen(
                            viewModel = viewModel,
                            onNavigate = { screen -> viewModel.navigateTo(screen) }
                        )
                        Screen.FarmerProfile -> FarmerProfileScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() }
                        )
                        Screen.PlotProfile -> PlotProfileScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() }
                        )
                        Screen.MarketAnalysis -> MarketAnalysisScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() },
                            onNavigateToSuitability = { viewModel.navigateTo(Screen.Suitability) }
                        )
                        Screen.Suitability -> SuitabilityScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() },
                            onSelectVariety = { variety -> viewModel.selectVarietyForCultivation(variety) }
                        )
                        Screen.CropSelection -> CropSelectionScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() },
                            onBlueprintGenerated = { viewModel.navigateTo(Screen.CultivationBlueprint) }
                        )
                        Screen.CultivationBlueprint -> CultivationBlueprintScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() },
                            onNavigateToNutrients = { viewModel.navigateTo(Screen.NutrientSchedule) },
                            onNavigateToPathology = { viewModel.navigateTo(Screen.Pathology) }
                        )
                        Screen.NutrientSchedule -> NutrientScheduleScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() }
                        )
                        Screen.Pathology -> PathologyScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() }
                        )
                        Screen.Notifications -> NotificationsScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() },
                            onNavigateToRoute = { route ->
                                when (route) {
                                    "nutrient_schedule" -> viewModel.navigateTo(Screen.NutrientSchedule)
                                    "pathology" -> viewModel.navigateTo(Screen.Pathology)
                                    "market_analysis" -> viewModel.navigateTo(Screen.MarketAnalysis)
                                    else -> viewModel.navigateTo(Screen.CultivationBlueprint)
                                }
                            }
                        )
                        Screen.Settings -> SettingsScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() }
                        )
                        Screen.BharatVistaar -> BharatVistaarScreen(
                            viewModel = viewModel,
                            onNavigateBack = { viewModel.navigateBack() }
                        )
                        else -> DashboardScreen(
                            viewModel = viewModel,
                            onNavigate = { screen -> viewModel.navigateTo(screen) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DrawerItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    badgeCount: Int = 0,
    onClick: () -> Unit
) {
    NavigationDrawerItem(
        label = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label,
                    fontSize = 13.5.sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                    color = if (selected) BhoomiGreenPrimary else Color(0xFF1F2937)
                )
                if (badgeCount > 0) {
                    Surface(
                        color = Color(0xFFD32F2F),
                        shape = CircleShape
                    ) {
                        Text(
                            text = "$badgeCount",
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        },
        selected = selected,
        onClick = onClick,
        icon = {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(20.dp),
                tint = if (selected) BhoomiGreenPrimary else Color(0xFF374151)
            )
        },
        colors = NavigationDrawerItemDefaults.colors(
            selectedContainerColor = Color(0xFFE8F5E9),
            unselectedContainerColor = Color.Transparent,
            selectedIconColor = BhoomiGreenPrimary,
            unselectedIconColor = Color(0xFF374151),
            selectedTextColor = BhoomiGreenPrimary,
            unselectedTextColor = Color(0xFF1F2937)
        ),
        modifier = Modifier.padding(vertical = 3.dp)
    )
}
