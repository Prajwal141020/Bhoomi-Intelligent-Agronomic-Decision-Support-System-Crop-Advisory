package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.BhoomiDatabase
import com.example.data.model.PlotHistoryItem
import com.example.data.model.PlotProfile
import com.example.data.repository.BhoomiRepository
import com.example.ui.localization.AppLanguage
import com.example.ui.localization.LocalizationManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    private lateinit var db: BhoomiDatabase
    private lateinit var repository: BhoomiRepository

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, BhoomiDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = BhoomiRepository(db, context)
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun testAppNameStringResource() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Bhoomi", appName)
    }

    @Test
    fun testAllCropCatalogAndMultiTierIntercroppingRevenueEngine() = runBlocking {
        repository.initializeDatabase()

        // 1. Verify exhaustive 20-crop catalog across Plantation, Spices, Commercial, Fruit, Cereals, Millets & Pulses
        val crops = repository.getCrops()
        assertEquals(20, crops.size)
        val expectedIds = listOf(
            "crop-arecanut", "crop-coffee", "crop-pepper", "crop-cardamom",
            "crop-vanilla", "crop-cocoa", "crop-coconut", "crop-nutmeg",
            "crop-banana", "crop-ginger", "crop-turmeric", "crop-sugarcane",
            "crop-chilli", "crop-tomato", "crop-cotton", "crop-paddy",
            "crop-maize", "crop-ragi", "crop-redgram", "crop-groundnut"
        )
        expectedIds.forEach { id ->
            assertTrue("Missing crop $id", crops.any { it.id == id })
        }

        // 2. Verify Ginger Pythium Soft Rot (ಬಾಡು ಕೊಳೆ) soil drenching pathology protocol
        val gingerPathology = repository.getPathologyCatalog("crop-ginger")
        assertTrue(gingerPathology.isNotEmpty())
        val softRot = gingerPathology.first()
        assertTrue(softRot.pestOrDiseaseName.contains("Soft Rot") || softRot.pestOrDiseaseName.contains("ಬಾಡು ಕೊಳೆ"))
        assertTrue(softRot.chemicalTreatment.contains("Metalaxyl"))

        // 3. Verify 4-pillar Suitability & Multi-Tier Intercropping Revenue Proof Engine
        val results = repository.evaluateSuitability(
            zone = "Malnad / Hilly Zone",
            season = "Perennial (Year-Round)",
            landholding = "Small",
            soilType = "Lateritic Soil",
            waterAvailability = "HIGH",
            irrigationSource = "Drip Irrigation"
        )
        assertTrue(results.size >= 20)

        val arecaResult = results.find { it.variety.id == "var-mohitnagar" }
        assertNotNull(arecaResult)
        assertTrue(arecaResult!!.totalSystemNetIncomePerHa > arecaResult.soloNetIncomePerHa)
        assertTrue(arecaResult.landEquivalentRatio >= 1.50)
        assertTrue(arecaResult.intercropSystemName.contains("Arecanut"))
        assertTrue(arecaResult.scientificProofCitation.contains("CPCRI"))
        assertTrue(arecaResult.landSoilScore in 1..25)
        assertTrue(arecaResult.waterScore in 1..25)
        assertTrue(arecaResult.weatherScore in 1..25)
        assertTrue(arecaResult.marketScore in 1..25)
    }

    @Test
    fun testSuitabilityEvaluation() = runBlocking {
        repository.initializeDatabase()
        val results = repository.evaluateSuitability(
            zone = "Southern Dry Zone",
            season = "Kharif (Monsoon)",
            landholding = "Small",
            soilType = "Red Sandy Loam"
        )

        assertTrue(results.isNotEmpty())
        val topMatch = results.first()
        assertTrue(topMatch.suitabilityPercentage >= 70)
        assertNotNull(topMatch.variety.varietyName)
    }

    @Test
    fun testDynamicCultivationBlueprintGeneration() = runBlocking {
        repository.initializeDatabase()
        val blueprint = repository.generateAndSaveBlueprint("plot-001", "var-mtu1010", "2025-02-01")

        assertEquals("plot-001", blueprint.plotId)
        assertEquals("2025-02-01", blueprint.sowingDate)
        assertEquals(7, blueprint.stages.size)

        val firstStage = blueprint.stages[0]
        assertEquals("Completed", firstStage.status)

        val dueStage = blueprint.stages[2]
        assertEquals("Due", dueStage.status)

        // Test one-tap Mark Completed stage update
        repository.updateTaskStatus("plot-001", dueStage.stageOrder, "Completed", "Completed via one-tap button")
        val updatedBp = repository.getActiveBlueprint("plot-001")
        assertEquals("Completed", updatedBp.stages[2].status)
    }

    @Test
    fun testLongitudinalPlotHistoryPersistence() = runBlocking {
        repository.initializeDatabase()
        val item = PlotHistoryItem(
            id = "test-hist-01",
            plotId = "plot-001",
            pastCropName = "Groundnut + Redgram (8:2)",
            season = "Kharif",
            year = 2024,
            yieldRealizedQHa = 30.5,
            remarks = "Good yield with organic rhizobium inoculation"
        )
        repository.addPlotHistory(item)
        val history = repository.getPlotHistory("plot-001").first()
        assertTrue(history.any { it.id == "test-hist-01" })
    }

    @Test
    fun testNutrientSchedulingSplitDosage() = runBlocking {
        repository.initializeDatabase()
        val nutrients = repository.getNutrientSchedule("var-mtu1010")
        assertTrue(nutrients.isNotEmpty())
        val chemical = nutrients.filter { it.nutrientType == "Chemical" }
        val organic = nutrients.filter { it.nutrientType == "Organic" }

        assertTrue(chemical.isNotEmpty())
        assertTrue(organic.isNotEmpty())
        assertTrue(chemical.any { it.growthStage.contains("Basal") })
    }

    @Test
    fun testPathologyCatalogRetrieval() = runBlocking {
        repository.initializeDatabase()
        val pathology = repository.getPathologyCatalog("crop-paddy")
        assertTrue(pathology.isNotEmpty())
        assertTrue(pathology.any { it.pestOrDiseaseName.contains("Blast") })
    }

    @Test
    fun testMultilingualLocalizationAndGeotaggedPlotPersistence() = runBlocking {
        repository.initializeDatabase()

        val enStrings = LocalizationManager.getStrings(AppLanguage.ENGLISH)
        val knStrings = LocalizationManager.getStrings(AppLanguage.KANNADA)
        val hiStrings = LocalizationManager.getStrings(AppLanguage.HINDI)

        assertEquals("Bhoomi", enStrings.appTitle)
        assertEquals("ಭೂಮಿ", knStrings.appTitle)
        assertEquals("भूमि", hiStrings.appTitle)
        assertEquals("ರೈತರ ಪ್ರೊಫೈಲ್", knStrings.getScreenTitle("farmer_profile"))
        assertEquals("किसान प्रोफ़ाइल", hiStrings.getScreenTitle("farmer_profile"))

        val geoPlot = PlotProfile(
            id = "plot-gps-test",
            plotName = "Mandya South Field",
            surveyNumber = "SY-210/B (Maddur, Mandya)",
            areaHectares = 1.75,
            soilType = "Red Sandy Loam",
            irrigationSource = "Canal Gravity Flow",
            latitude = 12.5842,
            longitude = 77.0431,
            activeCropName = null,
            activeVarietyName = null,
            currentStage = "Awaiting Crop Selection",
            sowingDate = null
        )
        repository.addPlot(geoPlot)

        val savedPlots = repository.getAllPlots().first()
        val matched = savedPlots.find { it.id == "plot-gps-test" }
        assertNotNull(matched)
        assertEquals(12.5842, matched!!.latitude, 0.0001)
        assertEquals(77.0431, matched.longitude, 0.0001)
        assertEquals("Canal Gravity Flow", matched.irrigationSource)
    }
}
