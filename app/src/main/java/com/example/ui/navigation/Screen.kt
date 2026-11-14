package com.example.ui.navigation

sealed class Screen(val route: String, val title: String) {
    object Login : Screen("login", "Sign In")
    object Register : Screen("register", "Cultivator Registration")
    object Dashboard : Screen("dashboard", "Bhoomi Dashboard")
    object FarmerProfile : Screen("farmer_profile", "Cultivator Profile")
    object PlotProfile : Screen("plot_profile", "Plot Infrastructure")
    object MarketAnalysis : Screen("market_analysis", "Market Intelligence")
    object Suitability : Screen("suitability", "Crop Suitability")
    object CropSelection : Screen("crop_selection", "Select Optimal Variety")
    object CultivationBlueprint : Screen("cultivation_blueprint", "Cultivation Blueprint")
    object NutrientSchedule : Screen("nutrient_schedule", "Precision Nutrient Schedule")
    object Pathology : Screen("pathology", "Pathology & Diagnostics")
    object Notifications : Screen("notifications", "Advisory Alerts")
    object Settings : Screen("settings", "Settings & Architecture")
    object BharatVistaar : Screen("bharat_vistaar", "Bharat-VISTAAR AI (Phase II)")
}
