package com.example.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector = Icons.Default.Agriculture
) {
    object Login : Screen("login", "Sign In", Icons.Default.Lock)
    object Register : Screen("register", "Cultivator Registration", Icons.Default.PersonAdd)
    object Dashboard : Screen("dashboard", "Bhoomi Dashboard", Icons.Default.Home)
    object FarmerProfile : Screen("farmer_profile", "Cultivator Profile", Icons.Default.Person)
    object PlotProfile : Screen("plot_profile", "Plot Infrastructure", Icons.Default.Landscape)
    object MarketAnalysis : Screen("market_analysis", "Market Intelligence", Icons.AutoMirrored.Filled.TrendingUp)
    object Suitability : Screen("suitability", "Crop Suitability", Icons.Default.Verified)
    object CropSelection : Screen("crop_selection", "Select Optimal Variety", Icons.Default.Agriculture)
    object CultivationBlueprint : Screen("cultivation_blueprint", "Cultivation Blueprint", Icons.Default.EventNote)
    object NutrientSchedule : Screen("nutrient_schedule", "Precision Nutrient Schedule", Icons.Default.Science)
    object Pathology : Screen("pathology", "Pathology & Diagnostics", Icons.Default.BugReport)
    object Notifications : Screen("notifications", "Advisory Alerts", Icons.Default.Notifications)
    object Settings : Screen("settings", "Settings & Architecture", Icons.Default.Settings)
    object BharatVistaar : Screen("bharat_vistaar", "Bharat-VISTAAR AI (Phase II)", Icons.Default.RecordVoiceOver)

    companion object {
        val CropSuitability: Screen
            get() = Suitability
    }
}

val bottomNavScreens: List<Screen> = listOf(
    Screen.Dashboard,
    Screen.MarketAnalysis,
    Screen.Suitability,
    Screen.CultivationBlueprint,
    Screen.Pathology
)
