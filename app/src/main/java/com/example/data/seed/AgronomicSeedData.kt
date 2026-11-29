package com.example.data.seed

import com.example.data.model.AdvisoryNotification
import com.example.data.model.CropItem
import com.example.data.model.CultivationBlueprint
import com.example.data.model.CultivationStageTask
import com.example.data.model.FarmerProfile
import com.example.data.model.GeographicZone
import com.example.data.model.LandholdingScale
import com.example.data.model.MarketPriceRecord
import com.example.data.model.NutrientScheduleItem
import com.example.data.model.PathologyRecord
import com.example.data.model.PlotHistoryItem
import com.example.data.model.PlotProfile
import com.example.data.model.SeasonalCycle
import com.example.data.model.SoilType
import com.example.data.model.SuitabilityResult
import com.example.data.model.VarietyItem

object AgronomicSeedData {

    val defaultFarmer = FarmerProfile(
        id = "FARMER-KA-2025",
        fullName = "Ramesh Gowda",
        phoneNumber = "+91 98450 67890",
        email = "ramesh.gowda@bhoomi.ag",
        geographicZone = GeographicZone.SOUTHERN_DRY.displayName,
        landholdingScale = LandholdingScale.SMALL.displayName,
        state = "Karnataka",
        district = "Mandya",
        preferredLanguage = "en"
    )

    val defaultPlots = listOf(
        PlotProfile(
            id = "plot-001",
            plotName = "Cauvery Command Block A",
            surveyNumber = "SY-142/2A",
            areaHectares = 1.45,
            soilType = SoilType.RED_SANDY_LOAM.displayName,
            irrigationSource = "Canal + Borewell Conjunctive",
            latitude = 12.5218,
            longitude = 76.8951,
            activeCropName = "Paddy (Oryza sativa)",
            activeVarietyName = "MTU-1010",
            currentStage = "Active Tillering & Top Dressing",
            sowingDate = "2025-02-01"
        ),
        PlotProfile(
            id = "plot-002",
            plotName = "Malnad Spice & Areca Garden",
            surveyNumber = "SY-88/1B",
            areaHectares = 1.20,
            soilType = SoilType.LATERITIC.displayName,
            irrigationSource = "Drip Irrigation",
            latitude = 13.9299,
            longitude = 75.5681,
            activeCropName = "Arecanut + Pepper + Ginger",
            activeVarietyName = "Mohitnagar / Mangala (CPCRI)",
            currentStage = "Multi-Tier Canopy & Basin Nutrition",
            sowingDate = "2025-01-15"
        )
    )

    val defaultPlotHistory = listOf(
        PlotHistoryItem(
            id = "hist-1",
            plotId = "plot-001",
            pastCropName = "Paddy (IR-64)",
            season = "Kharif",
            year = 2024,
            yieldRealizedQHa = 56.5,
            remarks = "Good panicle weight; minor stem borer incidence managed via pheromone traps."
        ),
        PlotHistoryItem(
            id = "hist-2",
            plotId = "plot-001",
            pastCropName = "Finger Millet (Ragi GPU-28) + Redgram (8:2)",
            season = "Rabi",
            year = 2023,
            yieldRealizedQHa = 34.0,
            remarks = "Akkadi intercrop added 6.2 Q/ha bonus Redgram with low irrigation requirement."
        ),
        PlotHistoryItem(
            id = "hist-3",
            plotId = "plot-002",
            pastCropName = "Arecanut + Black Pepper + Ginger (HDMSCS)",
            season = "Perennial",
            year = 2024,
            yieldRealizedQHa = 32.0,
            remarks = "32 Q/ha chali + 6.5 Q/ha dry pepper + 90 Q/ha inter-row ginger on raised beds."
        )
    )

    val crops = listOf(
        // Plantation & Spices (8)
        CropItem(
            id = "crop-arecanut",
            name = "Arecanut (ಅಡಿಕೆ / सुपारी)",
            scientificName = "Areca catechu",
            category = "Plantation & Spices",
            supportedSeasons = listOf(SeasonalCycle.PERENNIAL.displayName, SeasonalCycle.KHARIF.displayName),
            primaryZones = listOf("Malnad / Hilly Zone", "Coastal Zone", "Southern Transition Zone", "Central Dry Zone"),
            waterRequirementMm = "1500 - 2000 mm",
            baseDurationDays = 365,
            description = "Anchor palm for High Density Multispecies Cropping System (Arecanut + Pepper + Banana + Ginger/Cardamom/Cocoa)."
        ),
        CropItem(
            id = "crop-coffee",
            name = "Coffee (ಕಾಫಿ / कॉफी)",
            scientificName = "Coffea arabica / canephora",
            category = "Plantation & Spices",
            supportedSeasons = listOf(SeasonalCycle.PERENNIAL.displayName, SeasonalCycle.KHARIF.displayName),
            primaryZones = listOf("Malnad / Hilly Zone", "Southern Transition Zone"),
            waterRequirementMm = "1500 - 2200 mm",
            baseDurationDays = 365,
            description = "Shade-grown plantation crop supporting Black Pepper on standards, Cardamom in valleys, and Banana."
        ),
        CropItem(
            id = "crop-pepper",
            name = "Black Pepper (ಕಾಳುಮೆಣಸು / काली मिर्च)",
            scientificName = "Piper nigrum",
            category = "Plantation & Spices",
            supportedSeasons = listOf(SeasonalCycle.PERENNIAL.displayName, SeasonalCycle.KHARIF.displayName),
            primaryZones = listOf("Malnad / Hilly Zone", "Coastal Zone", "Southern Transition Zone"),
            waterRequirementMm = "1400 - 2000 mm",
            baseDurationDays = 365,
            description = "High-value vertical spice vine trained on Arecanut, Coconut, and Coffee shade trees."
        ),
        CropItem(
            id = "crop-cardamom",
            name = "Cardamom Small (ಏಲಕ್ಕಿ / इलायची)",
            scientificName = "Elettaria cardamomum",
            category = "Plantation & Spices",
            supportedSeasons = listOf(SeasonalCycle.PERENNIAL.displayName, SeasonalCycle.KHARIF.displayName),
            primaryZones = listOf("Malnad / Hilly Zone", "Southern Transition Zone"),
            waterRequirementMm = "1600 - 2500 mm",
            baseDurationDays = 365,
            description = "Queen of Spices thriving in cool, filtered 50% shade beneath Arecanut and Coffee estates."
        ),
        CropItem(
            id = "crop-vanilla",
            name = "Vanilla (ವೆನಿಲ್ಲಾ / वनीला)",
            scientificName = "Vanilla planifolia",
            category = "Plantation & Spices",
            supportedSeasons = listOf(SeasonalCycle.PERENNIAL.displayName),
            primaryZones = listOf("Malnad / Hilly Zone", "Coastal Zone", "Southern Transition Zone"),
            waterRequirementMm = "1200 - 1600 mm",
            baseDurationDays = 365,
            description = "High-value orchid spice vine grown on Glyricidia/Arecanut standards under 50% filtered palm shade."
        ),
        CropItem(
            id = "crop-cocoa",
            name = "Cocoa (ಕೋಕೋ / कोको)",
            scientificName = "Theobroma cacao",
            category = "Plantation & Spices",
            supportedSeasons = listOf(SeasonalCycle.PERENNIAL.displayName),
            primaryZones = listOf("Coastal Zone", "Malnad / Hilly Zone", "Southern Transition Zone"),
            waterRequirementMm = "1200 - 1600 mm",
            baseDurationDays = 365,
            description = "Synergistic mid-canopy shade tree for Arecanut and Coconut gardens adding 4.2 t/ha leaf litter."
        ),
        CropItem(
            id = "crop-coconut",
            name = "Coconut (ತೆಂಗು / नारियल)",
            scientificName = "Cocos nucifera",
            category = "Plantation & Spices",
            supportedSeasons = listOf(SeasonalCycle.PERENNIAL.displayName, SeasonalCycle.KHARIF.displayName),
            primaryZones = listOf("Central Dry Zone", "Southern Dry Zone", "Coastal Zone", "Southern Transition Zone"),
            waterRequirementMm = "1100 - 1500 mm",
            baseDurationDays = 365,
            description = "Wide-spaced palm (7.5m x 7.5m) leaving 75% inter-space for Banana, Ginger, Turmeric, and Pepper."
        ),
        CropItem(
            id = "crop-nutmeg",
            name = "Nutmeg (ಜಾಯಿಕಾಯಿ / जायफल)",
            scientificName = "Myristica fragrans",
            category = "Plantation & Spices",
            supportedSeasons = listOf(SeasonalCycle.PERENNIAL.displayName),
            primaryZones = listOf("Coastal Zone", "Malnad / Hilly Zone", "Southern Transition Zone"),
            waterRequirementMm = "1400 - 1800 mm",
            baseDurationDays = 365,
            description = "Dual-spice tree (Nutmeg kernel & scarlet Mace) ideal for Coconut and Arecanut inter-rows."
        ),

        // Commercial & Fruit (7)
        CropItem(
            id = "crop-banana",
            name = "Banana (ಬಾಳೆ / केला)",
            scientificName = "Musa paradisiaca",
            category = "Commercial & Fruit",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.PERENNIAL.displayName),
            primaryZones = listOf("Southern Dry Zone", "Southern Transition Zone", "Central Dry Zone", "Malnad / Hilly Zone"),
            waterRequirementMm = "1200 - 1600 mm",
            baseDurationDays = 320,
            description = "High-cashflow fruit crop and nurse shade tier for Ginger, Turmeric, Arecanut, and Vanilla."
        ),
        CropItem(
            id = "crop-ginger",
            name = "Ginger (ಶುಂಠಿ / अदरक)",
            scientificName = "Zingiber officinale",
            category = "Commercial & Fruit",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName),
            primaryZones = listOf("Malnad / Hilly Zone", "Southern Transition Zone", "Southern Dry Zone", "Coastal Zone"),
            waterRequirementMm = "1000 - 1400 mm",
            baseDurationDays = 240,
            description = "High-value rhizome spice grown on 25cm raised beds with Maize/Arecanut shade and Pythium soft-rot protection."
        ),
        CropItem(
            id = "crop-turmeric",
            name = "Turmeric (ಅರಿಶಿನ / हल्दी)",
            scientificName = "Curcuma longa",
            category = "Commercial & Fruit",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName),
            primaryZones = listOf("Southern Dry Zone", "Southern Transition Zone", "Central Dry Zone"),
            waterRequirementMm = "1000 - 1300 mm",
            baseDurationDays = 250,
            description = "Curcumin-rich rhizome intercropped with early Onion and Maize/Castor partial shade rows."
        ),
        CropItem(
            id = "crop-sugarcane",
            name = "Sugarcane (ಕಬ್ಬು / गन्ना)",
            scientificName = "Saccharum officinarum",
            category = "Commercial & Fruit",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.PERENNIAL.displayName),
            primaryZones = listOf("Southern Dry Zone", "Northern Dry Zone", "Southern Transition Zone"),
            waterRequirementMm = "1500 - 1900 mm",
            baseDurationDays = 330,
            description = "Wide-row trench commercial crop supporting 90-day Onion, French Bean, or Chickpea bonus intercrops."
        ),
        CropItem(
            id = "crop-chilli",
            name = "Chilli / Byadgi (ಮೆಣಸಿನಕಾಯಿ / मिर्च)",
            scientificName = "Capsicum annuum",
            category = "Commercial & Fruit",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName),
            primaryZones = listOf("Northern Transition Zone", "Northern Dry Zone", "Central Dry Zone", "Southern Transition Zone"),
            waterRequirementMm = "550 - 750 mm",
            baseDurationDays = 165,
            description = "Export-grade spice & vegetable crop intercropped with Onion, Marigold trap rows, and Maize barrier."
        ),
        CropItem(
            id = "crop-tomato",
            name = "Tomato (ಟೊಮೆಟೊ / टमाटर)",
            scientificName = "Solanum lycopersicum",
            category = "Commercial & Fruit",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.ZAID.displayName),
            primaryZones = listOf("Southern Dry Zone", "Central Dry Zone", "North Eastern Dry Zone"),
            waterRequirementMm = "450 - 650 mm",
            baseDurationDays = 140,
            description = "High-value horticultural crop with 14:2 African Marigold IPM trap cropping and Coriander shoulder crop."
        ),
        CropItem(
            id = "crop-cotton",
            name = "Cotton (ಹತ್ತಿ / कपास)",
            scientificName = "Gossypium hirsutum",
            category = "Commercial & Fruit",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName),
            primaryZones = listOf("Northern Dry Zone", "Central Dry Zone", "Southern Dry Zone"),
            waterRequirementMm = "600 - 800 mm",
            baseDurationDays = 165,
            description = "Commercial fiber crop intercropped 1:2 with 65-day Greengram/Soybean and 6:1 Redgram strips."
        ),

        // Cereals & Millets (3)
        CropItem(
            id = "crop-paddy",
            name = "Paddy / Rice (ಭತ್ತ / धान)",
            scientificName = "Oryza sativa",
            category = "Cereals & Millets",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.ZAID.displayName),
            primaryZones = listOf("Southern Dry Zone", "Coastal Zone", "North Eastern Dry Zone", "Southern Transition Zone"),
            waterRequirementMm = "1100 - 1350 mm",
            baseDurationDays = 125,
            description = "Staple irrigated cereal paired with Azolla bio-nitrogen, Bund Redgram, and Rice-fallow relay pulses."
        ),
        CropItem(
            id = "crop-maize",
            name = "Maize / Corn (ಮೆಕ್ಕೆಜೋಳ / मक्का)",
            scientificName = "Zea mays",
            category = "Cereals & Millets",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.ZAID.displayName),
            primaryZones = listOf("Northern Dry Zone", "Central Dry Zone", "Southern Dry Zone", "Southern Transition Zone"),
            waterRequirementMm = "500 - 650 mm",
            baseDurationDays = 115,
            description = "Versatile C4 grain & fodder crop ideal for 4:2 paired-row intercropping with Redgram and Cowpea."
        ),
        CropItem(
            id = "crop-ragi",
            name = "Finger Millet / Ragi (ರಾಗಿ / रागी)",
            scientificName = "Eleusine coracana",
            category = "Cereals & Millets",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName),
            primaryZones = listOf("Southern Dry Zone", "Central Dry Zone", "Southern Transition Zone"),
            waterRequirementMm = "350 - 500 mm",
            baseDurationDays = 115,
            description = "Climate-resilient dryland millet grown in Karnataka's 8:2 Akkadi strip system with Redgram/Avare."
        ),

        // Pulses & Oilseeds (2)
        CropItem(
            id = "crop-redgram",
            name = "Redgram / Tur (ತೊಗರಿ / अरहर)",
            scientificName = "Cajanus cajan",
            category = "Pulses & Oilseeds",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName),
            primaryZones = listOf("North Eastern Dry Zone", "Northern Dry Zone", "Central Dry Zone", "Southern Dry Zone"),
            waterRequirementMm = "400 - 550 mm",
            baseDurationDays = 165,
            description = "Deep-rooted nitrogen-fixing pulse (GI Kalaburagi Tur) intercropped 1:2 with short-duration Greengram/Soybean."
        ),
        CropItem(
            id = "crop-groundnut",
            name = "Groundnut (ಶೇಂಗಾ / मूंगफली)",
            scientificName = "Arachis hypogaea",
            category = "Pulses & Oilseeds",
            supportedSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.ZAID.displayName),
            primaryZones = listOf("Central Dry Zone", "Northern Dry Zone", "Southern Dry Zone"),
            waterRequirementMm = "400 - 500 mm",
            baseDurationDays = 110,
            description = "Leguminous oilseed grown in 8:2 strip intercropping with deep-rooted Redgram and Castor trap border."
        )
    )

    val varieties = listOf(
        // 1. Arecanut
        VarietyItem(
            id = "var-mohitnagar",
            cropId = "crop-arecanut",
            cropName = "Arecanut",
            varietyName = "Mohitnagar / Mangala (CPCRI)",
            breeder = "ICAR-CPCRI Kasaragod / Vittal",
            durationDays = 365,
            potentialYieldQHa = 32.0,
            waterRequirementLevel = "High",
            grainOrProduceQuality = "Bold uniform nuts, high Chali & tender Saraku recovery",
            resistanceProfile = "Tolerant to yellow leaf; requires 1% Bordeaux prophylaxis against Koleroga (Mahali)",
            suitableZones = listOf("Malnad / Hilly Zone", "Coastal Zone", "Southern Transition Zone", "Central Dry Zone"),
            suitableSeasons = listOf(SeasonalCycle.PERENNIAL.displayName, SeasonalCycle.KHARIF.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium", "Large"),
            soilAffinity = listOf("Lateritic Soil", "Red Sandy Loam", "Clay Loam", "Forest Loam"),
            seedRateKgHa = "1,370 seedlings/ha",
            spacingCm = "270 cm x 270 cm"
        ),
        // 2. Coffee
        VarietyItem(
            id = "var-cauvery-s795",
            cropId = "crop-coffee",
            cropName = "Coffee",
            varietyName = "Arabica Cauvery / Robusta CxR",
            breeder = "CCRI Balehonnur (Coffee Board)",
            durationDays = 365,
            potentialYieldQHa = 18.5,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "Export-grade Plantation-A parchment & bold Robusta cherry",
            resistanceProfile = "Tolerant to Coffee Leaf Rust; two-tier shade suppresses White Stem Borer",
            suitableZones = listOf("Malnad / Hilly Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.PERENNIAL.displayName, SeasonalCycle.KHARIF.displayName),
            suitableLandholdings = listOf("Small", "Semi-Medium", "Medium", "Large"),
            soilAffinity = listOf("Forest Loam", "Lateritic Soil", "Red Sandy Loam"),
            seedRateKgHa = "2.5 kg/ha",
            spacingCm = "210 cm x 210 cm"
        ),
        // 3. Black Pepper
        VarietyItem(
            id = "var-panniyur1",
            cropId = "crop-pepper",
            cropName = "Black Pepper",
            varietyName = "Panniyur-1 / IISR Subhakara",
            breeder = "PRRS Panniyur & ICAR-IISR Kozhikode",
            durationDays = 365,
            potentialYieldQHa = 14.0,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "Long spikes, bold garbled berries, high piperine & oleoresin",
            resistanceProfile = "Apply Trichoderma + Metalaxyl-MZ basin drench against Phytophthora Quick Wilt",
            suitableZones = listOf("Malnad / Hilly Zone", "Coastal Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.PERENNIAL.displayName, SeasonalCycle.KHARIF.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium"),
            soilAffinity = listOf("Lateritic Soil", "Forest Loam", "Red Sandy Loam"),
            seedRateKgHa = "2 rooted cuttings/standard",
            spacingCm = "270 cm x 270 cm (on Arecanut/Silver Oak)"
        ),
        // 4. Cardamom
        VarietyItem(
            id = "var-mudigere1",
            cropId = "crop-cardamom",
            cropName = "Cardamom Small",
            varietyName = "Mudigere-1 / ICRI-2",
            breeder = "ZARS Mudigere (UAHS) & ICRI",
            durationDays = 365,
            potentialYieldQHa = 4.5,
            waterRequirementLevel = "High",
            grainOrProduceQuality = "Parrot-green 7–8 mm bold aromatic capsules",
            resistanceProfile = "Compact erect clump; tolerant to capsule rot with proper trench drainage",
            suitableZones = listOf("Malnad / Hilly Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.PERENNIAL.displayName, SeasonalCycle.KHARIF.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium"),
            soilAffinity = listOf("Forest Loam", "Lateritic Soil", "Red Sandy Loam"),
            seedRateKgHa = "3,086 suckers/ha",
            spacingCm = "180 cm x 180 cm"
        ),
        // 5. Vanilla
        VarietyItem(
            id = "var-vanilla-planifolia",
            cropId = "crop-vanilla",
            cropName = "Vanilla",
            varietyName = "Vanilla Planifolia (Certified)",
            breeder = "ICAR-IISR & Spices Board",
            durationDays = 365,
            potentialYieldQHa = 4.2,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "Gourmet cured beans (>2.2% natural vanillin)",
            resistanceProfile = "Requires aerated organic mulch mound + Trichoderma against Fusarium root rot",
            suitableZones = listOf("Malnad / Hilly Zone", "Coastal Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.PERENNIAL.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium"),
            soilAffinity = listOf("Forest Loam", "Lateritic Soil", "Red Sandy Loam"),
            seedRateKgHa = "2,000 1m vine cuttings/ha",
            spacingCm = "270 cm x 180 cm"
        ),
        // 6. Cocoa
        VarietyItem(
            id = "var-cocoa-forastero",
            cropId = "crop-cocoa",
            cropName = "Cocoa",
            varietyName = "CPCRI / IIHR Forastero Hybrid",
            breeder = "ICAR-CPCRI Vittal & CAMPCO",
            durationDays = 365,
            potentialYieldQHa = 11.0,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "High butterfat fermented dry cocoa beans (>1.1g bean weight)",
            resistanceProfile = "Tolerant to Vascular Streak Dieback (VSD); 1% Bordeaux prevents Black Pod Rot",
            suitableZones = listOf("Coastal Zone", "Malnad / Hilly Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.PERENNIAL.displayName),
            suitableLandholdings = listOf("Small", "Semi-Medium", "Medium", "Large"),
            soilAffinity = listOf("Lateritic Soil", "Red Sandy Loam", "Alluvial Loam"),
            seedRateKgHa = "685 grafts/ha",
            spacingCm = "270 cm x 540 cm (in Areca/Coconut)"
        ),
        // 7. Coconut
        VarietyItem(
            id = "var-tiptur-tall",
            cropId = "crop-coconut",
            cropName = "Coconut",
            varietyName = "Tiptur Tall / COD x WCT Hybrid",
            breeder = "HRS Arsikere (UHS Bagalkot) & CPCRI",
            durationDays = 365,
            potentialYieldQHa = 115.0,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "Sweet GI Tiptur Ball Copra & high oil content (68%)",
            resistanceProfile = "Drought-hardy; root-feed Hexaconazole + Neem/Trichoderma cake against Ganoderma",
            suitableZones = listOf("Central Dry Zone", "Southern Dry Zone", "Coastal Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.PERENNIAL.displayName, SeasonalCycle.KHARIF.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium", "Large"),
            soilAffinity = listOf("Red Sandy Loam", "Alluvial Loam", "Clay Loam", "Lateritic Soil"),
            seedRateKgHa = "175 seedlings/ha",
            spacingCm = "750 cm x 750 cm"
        ),
        // 8. Nutmeg
        VarietyItem(
            id = "var-viswashree",
            cropId = "crop-nutmeg",
            cropName = "Nutmeg",
            varietyName = "IISR Viswashree / Keralashree",
            breeder = "ICAR-IISR Kozhikode",
            durationDays = 365,
            potentialYieldQHa = 12.5,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "Dual yield of bold nutmeg kernels + bright scarlet mace aril",
            resistanceProfile = "Spray 1% Bordeaux pre-monsoon against Diplodia fruit rot & leaf fall",
            suitableZones = listOf("Coastal Zone", "Malnad / Hilly Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.PERENNIAL.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium"),
            soilAffinity = listOf("Lateritic Soil", "Alluvial Loam", "Red Sandy Loam"),
            seedRateKgHa = "275 epicotyl grafts/ha",
            spacingCm = "600 cm x 600 cm"
        ),
        // 9. Banana
        VarietyItem(
            id = "var-grandnaine",
            cropId = "crop-banana",
            cropName = "Banana",
            varietyName = "Grand Naine (G-9) / Yelakki Bale",
            breeder = "ICAR-NRCB & IIHR Bengaluru",
            durationDays = 320,
            potentialYieldQHa = 550.0,
            waterRequirementLevel = "High",
            grainOrProduceQuality = "Uniform cylindrical hands (G-9) / aromatic GI Nanjangud & Yelakki",
            resistanceProfile = "Virus-free TC plantlets; drench Pseudomonas/Carbendazim against Panama Wilt",
            suitableZones = listOf("Southern Dry Zone", "Southern Transition Zone", "Central Dry Zone", "Malnad / Hilly Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.PERENNIAL.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium"),
            soilAffinity = listOf("Red Sandy Loam", "Alluvial Loam", "Clay Loam", "Lateritic Soil"),
            seedRateKgHa = "3,086 TC plantlets/ha",
            spacingCm = "180 cm x 180 cm"
        ),
        // 10. Ginger
        VarietyItem(
            id = "var-iisr-varada",
            cropId = "crop-ginger",
            cropName = "Ginger",
            varietyName = "IISR Varada / Himachal / Mahima",
            breeder = "ICAR-IISR Kozhikode",
            durationDays = 240,
            potentialYieldQHa = 220.0,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "Plump low-fiber rhizomes, 22% dry recovery & high essential oil",
            resistanceProfile = "Raised beds + Trichoderma + Metalaxyl-MZ 0.125% soil drench against Pythium Soft Rot (ಬಾಡು ಕೊಳೆ)",
            suitableZones = listOf("Malnad / Hilly Zone", "Southern Transition Zone", "Southern Dry Zone", "Coastal Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium"),
            soilAffinity = listOf("Red Sandy Loam", "Lateritic Soil", "Forest Loam"),
            seedRateKgHa = "1,800 kg seed rhizomes/ha",
            spacingCm = "Raised bed 100cm x 25cm x 25cm"
        ),
        // 11. Turmeric
        VarietyItem(
            id = "var-iisr-pratibha",
            cropId = "crop-turmeric",
            cropName = "Turmeric",
            varietyName = "IISR Pratibha / Salem",
            breeder = "ICAR-IISR & HAREC Chamarajanagar",
            durationDays = 250,
            potentialYieldQHa = 62.0,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "High Curcumin (>6.2%) deep orange cured fingers",
            resistanceProfile = "Tolerant to rhizome rot and Colletotrichum leaf blotch",
            suitableZones = listOf("Southern Dry Zone", "Southern Transition Zone", "Central Dry Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium"),
            soilAffinity = listOf("Red Sandy Loam", "Clay Loam", "Alluvial Loam"),
            seedRateKgHa = "2,200 kg mother/finger rhizomes/ha",
            spacingCm = "45 cm x 20 cm"
        ),
        // 12. Sugarcane
        VarietyItem(
            id = "var-co86032",
            cropId = "crop-sugarcane",
            cropName = "Sugarcane",
            varietyName = "Co-86032 / Co-VC-18061",
            breeder = "ICAR-SBI Coimbatore & ZARS Mandya",
            durationDays = 330,
            potentialYieldQHa = 1150.0,
            waterRequirementLevel = "High",
            grainOrProduceQuality = "High sucrose (11.8%+ recovery), non-lodging, top jaggery quality",
            resistanceProfile = "Resistant to Red Rot, Smut, and drought spells",
            suitableZones = listOf("Southern Dry Zone", "Northern Dry Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.PERENNIAL.displayName),
            suitableLandholdings = listOf("Small", "Semi-Medium", "Medium", "Large"),
            soilAffinity = listOf("Black Cotton Soil", "Clay Loam", "Alluvial Loam", "Red Sandy Loam"),
            seedRateKgHa = "35,000 two-eye setts/ha",
            spacingCm = "Paired wide row 60cm - 150cm"
        ),
        // 13. Chilli
        VarietyItem(
            id = "var-byadgi-kaddi",
            cropId = "crop-chilli",
            cropName = "Chilli / Byadgi",
            varietyName = "Byadgi Kaddi GI / Arka Meghana F1",
            breeder = "UAS Dharwad (Haveri) & ICAR-IIHR",
            durationDays = 165,
            potentialYieldQHa = 26.0,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "High ASTA natural red oleoresin color (>1,50,000 color units)",
            resistanceProfile = "Tolerant to powdery mildew & viruses; Marigold + Maize barrier curbs Murda complex",
            suitableZones = listOf("Northern Dry Zone", "Central Dry Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium"),
            soilAffinity = listOf("Black Cotton Soil", "Red Sandy Loam", "Clay Loam"),
            seedRateKgHa = "1.0 kg/ha",
            spacingCm = "75 cm x 45 cm"
        ),
        // 14. Tomato (Preserving var-arkarakshak ID)
        VarietyItem(
            id = "var-arkarakshak",
            cropId = "crop-tomato",
            cropName = "Tomato",
            varietyName = "Arka Rakshak (F1 Hybrid)",
            breeder = "IIHR Bengaluru",
            durationDays = 140,
            potentialYieldQHa = 650.0,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "Deep Red Firm Oblong Fruit (Long Shelf Life)",
            resistanceProfile = "Triple Resistance: ToLCV, Bacterial Wilt, Early Blight",
            suitableZones = listOf("Southern Dry Zone", "Central Dry Zone", "North Eastern Dry Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.ZAID.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium"),
            soilAffinity = listOf("Red Sandy Loam", "Alluvial Loam", "Clay Loam"),
            seedRateKgHa = "0.4 kg/ha",
            spacingCm = "90 cm x 45 cm"
        ),
        // 15. Cotton (Preserving var-rch2 ID)
        VarietyItem(
            id = "var-rch2",
            cropId = "crop-cotton",
            cropName = "Cotton",
            varietyName = "RCH-2 Bt (BG-II) / DCH-32",
            breeder = "Rasi Seeds / UAS Dharwad",
            durationDays = 165,
            potentialYieldQHa = 28.0,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "Long Staple (29-31 mm), High Ginning Outturn",
            resistanceProfile = "Resistant to American, Spotted & Spiny Bollworms (BG-II)",
            suitableZones = listOf("Northern Dry Zone", "Central Dry Zone", "Southern Dry Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName),
            suitableLandholdings = listOf("Small", "Semi-Medium", "Medium", "Large"),
            soilAffinity = listOf("Black Cotton Soil", "Clay Loam", "Red Sandy Loam"),
            seedRateKgHa = "2.5 kg/ha",
            spacingCm = "90 cm x 60 cm"
        ),
        // 16a. Paddy MTU-1010
        VarietyItem(
            id = "var-mtu1010",
            cropId = "crop-paddy",
            cropName = "Paddy",
            varietyName = "MTU-1010 (Cottondora Sannalu)",
            breeder = "ANGRAU Maruteru",
            durationDays = 120,
            potentialYieldQHa = 58.0,
            waterRequirementLevel = "High",
            grainOrProduceQuality = "Long Slender Superfine Grain",
            resistanceProfile = "Tolerant to Brown Plant Hopper (BPH) and Blast",
            suitableZones = listOf("Southern Dry Zone", "Coastal Zone", "North Eastern Dry Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.ZAID.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium", "Large"),
            soilAffinity = listOf("Clay Loam", "Alluvial Loam", "Red Sandy Loam"),
            seedRateKgHa = "25 kg/ha",
            spacingCm = "20 cm x 15 cm"
        ),
        // 16b. Paddy BPT-5204
        VarietyItem(
            id = "var-bpt5204",
            cropId = "crop-paddy",
            cropName = "Paddy",
            varietyName = "BPT-5204 (Samba Mahsuri)",
            breeder = "ANGRAU Bapatla",
            durationDays = 145,
            potentialYieldQHa = 52.0,
            waterRequirementLevel = "High",
            grainOrProduceQuality = "Medium Slender Premium Table Rice (High Market Price)",
            resistanceProfile = "Moderate tolerance to Sheath Blight; susceptible to Blast",
            suitableZones = listOf("Southern Dry Zone", "Northern Dry Zone", "North Eastern Dry Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName),
            suitableLandholdings = listOf("Small", "Semi-Medium", "Medium", "Large"),
            soilAffinity = listOf("Clay Loam", "Black Cotton Soil", "Alluvial Loam"),
            seedRateKgHa = "20 kg/ha",
            spacingCm = "20 cm x 15 cm"
        ),
        // 17. Maize
        VarietyItem(
            id = "var-pioneer30r07",
            cropId = "crop-maize",
            cropName = "Maize",
            varietyName = "Pioneer-30R07 / NAH-1137",
            breeder = "Corteva / UAS Bengaluru",
            durationDays = 115,
            potentialYieldQHa = 68.0,
            waterRequirementLevel = "Medium",
            grainOrProduceQuality = "Bold Orange-Yellow Flint Grain (High Starch)",
            resistanceProfile = "Tolerant to Turcicum Leaf Blight & Downy Mildew",
            suitableZones = listOf("Northern Dry Zone", "Central Dry Zone", "Southern Dry Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium", "Large"),
            soilAffinity = listOf("Red Sandy Loam", "Black Cotton Soil", "Alluvial Loam"),
            seedRateKgHa = "20 kg/ha",
            spacingCm = "Paired row 45cm - 90cm x 20cm"
        ),
        // 18. Ragi
        VarietyItem(
            id = "var-ragi-gpu28",
            cropId = "crop-ragi",
            cropName = "Finger Millet / Ragi",
            varietyName = "GPU-28 / MR-1 (Blast Resistant)",
            breeder = "AICRP Small Millets (UAS GKVK Bengaluru)",
            durationDays = 115,
            potentialYieldQHa = 34.0,
            waterRequirementLevel = "Low",
            grainOrProduceQuality = "High-calcium nutrient-dense red grain (MSP Benchmark)",
            resistanceProfile = "Highly resistant to Neck & Finger Blast (Pyricularia grisea) and drought",
            suitableZones = listOf("Southern Dry Zone", "Central Dry Zone", "Southern Transition Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium"),
            soilAffinity = listOf("Red Sandy Loam", "Lateritic Soil", "Clay Loam"),
            seedRateKgHa = "10 kg/ha",
            spacingCm = "30 cm x 10 cm (8:2 Akkadi)"
        ),
        // 19. Redgram
        VarietyItem(
            id = "var-redgram-brg2",
            cropId = "crop-redgram",
            cropName = "Redgram / Tur",
            varietyName = "TS-3R (GI Kalaburagi) / BRG-2",
            breeder = "ZARS Kalaburagi (UAS Raichur) & UAS Bengaluru",
            durationDays = 165,
            potentialYieldQHa = 19.5,
            waterRequirementLevel = "Low",
            grainOrProduceQuality = "Bold dhal recovery (>74%), GI Kalaburagi Tur aroma",
            resistanceProfile = "Resistant to Fusarium Wilt and Sterility Mosaic Disease",
            suitableZones = listOf("North Eastern Dry Zone", "Northern Dry Zone", "Central Dry Zone", "Southern Dry Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium", "Large"),
            soilAffinity = listOf("Black Cotton Soil", "Red Sandy Loam", "Clay Loam"),
            seedRateKgHa = "12 kg/ha",
            spacingCm = "120 cm x 30 cm (1:2 with Greengram)"
        ),
        // 20. Groundnut
        VarietyItem(
            id = "var-kadiri6",
            cropId = "crop-groundnut",
            cropName = "Groundnut",
            varietyName = "Kadiri-6 (K-6) / Kadiri Lepakshi",
            breeder = "ARS Kadiri (ANGRAU)",
            durationDays = 110,
            potentialYieldQHa = 24.0,
            waterRequirementLevel = "Low",
            grainOrProduceQuality = "48% Oil Content, Uniform Tan Kernels, Early Bunch",
            resistanceProfile = "Drought-escape early maturity; moderate tolerance to Tikka Leaf Spot",
            suitableZones = listOf("Central Dry Zone", "Northern Dry Zone", "Southern Dry Zone"),
            suitableSeasons = listOf(SeasonalCycle.KHARIF.displayName, SeasonalCycle.RABI.displayName, SeasonalCycle.ZAID.displayName),
            suitableLandholdings = listOf("Marginal", "Small", "Semi-Medium", "Medium"),
            soilAffinity = listOf("Red Sandy Loam", "Alluvial Loam"),
            seedRateKgHa = "110 kg kernels/ha",
            spacingCm = "30 cm x 10 cm (8:2 with Redgram)"
        )
    )

    data class IntercropProofMeta(
        val cropCategory: String,
        val intercropSystemName: String,
        val companionCropsList: List<String>,
        val landEquivalentRatio: Double,
        val waterRequirementMm: Int,
        val recommendedIrrigationMethod: String,
        val weatherWindowProof: String,
        val soloCostPerHa: Int,
        val soloGrossPerHa: Int,
        val soloNetIncomePerHa: Int,
        val intercropNetBonusPerHa: Int,
        val totalSystemNetIncomePerHa: Int,
        val revenueUpliftPercent: Double,
        val scientificProofCitation: String
    )

    val intercropProofsByVarietyId: Map<String, IntercropProofMeta> = mapOf(
        "var-mohitnagar" to IntercropProofMeta(
            cropCategory = "Plantation & Spices",
            intercropSystemName = "Multi-Tier Plantation (Arecanut + Black Pepper + Banana + Ginger/Cardamom/Cocoa)",
            companionCropsList = listOf(
                "Tier 2 (Vine on Arecanut Trunk): Black Pepper (Panniyur-1 -> 650 kg dry/ha)",
                "Tier 3 (Mid-Canopy): Banana (Grand Naine / Yelakki -> 6,500 kg/ha)",
                "Tier 4 (Ground Rhizome/Shade): Ginger (IISR Varada) or Cardamom / Vanilla / Cocoa -> +₹1,45,000/ha"
            ),
            landEquivalentRatio = 1.68,
            waterRequirementMm = 1800,
            recommendedIrrigationMethod = "Drip + Micro-Sprinkler (16–20 L/palm/day)",
            weatherWindowProof = "20°C–34°C, RH 65–85%; 50% filtered canopy light ideal for Pepper, Cardamom, Vanilla & Ginger",
            soloCostPerHa = 240000,
            soloGrossPerHa = 1504000,
            soloNetIncomePerHa = 1264000,
            intercropNetBonusPerHa = 485000,
            totalSystemNetIncomePerHa = 1749000,
            revenueUpliftPercent = 38.4,
            scientificProofCitation = "ICAR-CPCRI Kasaragod HDMSCS Bulletin: 2.7m x 2.7m Arecanut leaves 65% inter-space & 55% solar PAR; Pepper on trunk + Banana + Ginger/Cardamom/Cocoa raises LER to 1.68 and net income by +38.4%."
        ),
        "var-cauvery-s795" to IntercropProofMeta(
            cropCategory = "Plantation & Spices",
            intercropSystemName = "Multi-Tier Estate (Coffee + Black Pepper on Silver Oak + Cardamom + Banana)",
            companionCropsList = listOf(
                "Tier 1 (Shade Standard): Silver Oak trained with Black Pepper (550 kg/ha)",
                "Tier 3 (Moist Valley Bottoms): Small Cardamom (Mudigere-1 -> 220 kg dry/ha)",
                "Mid-Tier Border: Banana (Yelakki Bale -> 4,000 kg/ha)"
            ),
            landEquivalentRatio = 1.62,
            waterRequirementMm = 1600,
            recommendedIrrigationMethod = "Overhead Blossom & Backing Sprinkler (35 mm in Feb–March)",
            weatherWindowProof = "15°C–28°C shade microclimate; blossom showers + SW Monsoon (1,600–2,500 mm)",
            soloCostPerHa = 165000,
            soloGrossPerHa = 592000,
            soloNetIncomePerHa = 427000,
            intercropNetBonusPerHa = 340000,
            totalSystemNetIncomePerHa = 767000,
            revenueUpliftPercent = 79.6,
            scientificProofCitation = "CCRI Balehonnur (Coffee Board) & UAS Mudigere Multi-Tier Cropping Trial: Pepper on shade trees + Cardamom in valleys + Banana adds ₹3.40 Lakh/ha net bonus (LER 1.62)."
        ),
        "var-panniyur1" to IntercropProofMeta(
            cropCategory = "Plantation & Spices",
            intercropSystemName = "Vertical Vine on Arecanut / Coffee Standards + Ginger/Cardamom Ground Tier",
            companionCropsList = listOf(
                "Host Standard: Arecanut or Coffee Silver Oak trees (zero extra land area)",
                "Ground Tier: Ginger (IISR Varada) or Turmeric in inter-row raised beds"
            ),
            landEquivalentRatio = 1.58,
            waterRequirementMm = 1500,
            recommendedIrrigationMethod = "Basin Drip Irrigation (8–10 L/vine/day Dec–May)",
            weatherWindowProof = "20°C–32°C humid microclimate; utilizes vertical trunk column with 55% filtered light",
            soloCostPerHa = 135000,
            soloGrossPerHa = 868000,
            soloNetIncomePerHa = 733000,
            intercropNetBonusPerHa = 280000,
            totalSystemNetIncomePerHa = 1013000,
            revenueUpliftPercent = 38.2,
            scientificProofCitation = "ICAR-IISR Kozhikode Vertical Intensification Protocol: Panniyur-1 on existing Arecanut/Coffee standards with Ginger/Turmeric beds achieves LER 1.58 and +38.2% net income."
        ),
        "var-mudigere1" to IntercropProofMeta(
            cropCategory = "Plantation & Spices",
            intercropSystemName = "Multi-Tier Understorey in Arecanut / Coffee / Pepper Estate",
            companionCropsList = listOf(
                "Overstorey Tier 1: Arecanut (Mohitnagar) or Coffee + Silver Oak shade",
                "Vertical Tier 2: Black Pepper vines on standards (+450 kg/ha)"
            ),
            landEquivalentRatio = 1.64,
            waterRequirementMm = 2000,
            recommendedIrrigationMethod = "Mist / Micro-Sprinkler every 10–12 days in summer",
            weatherWindowProof = "Cool humid understorey (15°C–28°C, RH >75%); palm canopy lowers leaf temperature by 3.5°C",
            soloCostPerHa = 210000,
            soloGrossPerHa = 990000,
            soloNetIncomePerHa = 780000,
            intercropNetBonusPerHa = 390000,
            totalSystemNetIncomePerHa = 1170000,
            revenueUpliftPercent = 50.0,
            scientificProofCitation = "ZARS Mudigere (UAHS Shivamogga) & ICRI Study: Cardamom intercropped in Arecanut/Coffee gardens yields 4.5 Q/ha dry capsules with +50% system profitability."
        ),
        "var-vanilla-planifolia" to IntercropProofMeta(
            cropCategory = "Plantation & Spices",
            intercropSystemName = "High-Value Orchid Vine in Arecanut / Coconut + Banana Garden",
            companionCropsList = listOf(
                "Tier 1 (50% Filtered Shade): Arecanut or Coconut palms",
                "Tier 3 (Humidity Nurse Crop): Banana (Yelakki Bale)"
            ),
            landEquivalentRatio = 1.55,
            waterRequirementMm = 1400,
            recommendedIrrigationMethod = "Micro-Jet / Fogger + Mulch Mound Drip (5 L/vine/day)",
            weatherWindowProof = "21°C–32°C under 50% filtered palm shade; saves ₹1.8L/ha artificial shade-net cost",
            soloCostPerHa = 260000,
            soloGrossPerHa = 924000,
            soloNetIncomePerHa = 664000,
            intercropNetBonusPerHa = 410000,
            totalSystemNetIncomePerHa = 1074000,
            revenueUpliftPercent = 61.7,
            scientificProofCitation = "ICAR-IISR & Spices Board Vanilla Agronomic Trial: Growing Vanilla on Glyricidia standards inside Arecanut/Coconut plantations boosts combined net return by +61.7% (LER 1.55)."
        ),
        "var-cocoa-forastero" to IntercropProofMeta(
            cropCategory = "Plantation & Spices",
            intercropSystemName = "Multi-Tier Arecanut / Coconut + Cocoa + Black Pepper Mixed Plantation",
            companionCropsList = listOf(
                "Overstorey: Arecanut (2.7m x 2.7m) or Coconut (7.5m x 7.5m double-row Cocoa)",
                "Vertical Tier: Black Pepper on palm trunks (+500 kg/ha)"
            ),
            landEquivalentRatio = 1.60,
            waterRequirementMm = 1400,
            recommendedIrrigationMethod = "Drip Irrigation (20 L/tree/day in summer)",
            weatherWindowProof = "Thrives in 50% palm shade (18°C–32°C); Cocoa leaf litter adds 4.2 t/ha organic mulch",
            soloCostPerHa = 95000,
            soloGrossPerHa = 352000,
            soloNetIncomePerHa = 257000,
            intercropNetBonusPerHa = 380000,
            totalSystemNetIncomePerHa = 637000,
            revenueUpliftPercent = 147.8,
            scientificProofCitation = "ICAR-CPCRI Vittal & CAMPCO Cocoa-Arecanut Mixed Cropping Study: Synergistic shade & litter fall increases Arecanut chali yield by 12% and delivers ₹6.37 Lakh/ha net profit (LER 1.60)."
        ),
        "var-tiptur-tall" to IntercropProofMeta(
            cropCategory = "Plantation & Spices",
            intercropSystemName = "Coconut Multi-Tier (Coconut + Banana + Ginger/Turmeric + Black Pepper/Cocoa)",
            companionCropsList = listOf(
                "Mid-Canopy Tier: Banana (Grand Naine / Yelakki, 500 plants/ha -> 9,000 kg/ha)",
                "Ground Rhizome Tier: Ginger (IISR Varada) or Turmeric in 50% inter-space beds",
                "Trunk Vine Tier: Black Pepper on Coconut trunks (+280 kg/ha)"
            ),
            landEquivalentRatio = 1.72,
            waterRequirementMm = 1300,
            recommendedIrrigationMethod = "Ring Basin Drip (45–60 L/palm/day in summer)",
            weatherWindowProof = "7.5m x 7.5m coconut roots use only 25% land area; 55% solar radiation reaches inter-row crops",
            soloCostPerHa = 92000,
            soloGrossPerHa = 345000,
            soloNetIncomePerHa = 253000,
            intercropNetBonusPerHa = 265000,
            totalSystemNetIncomePerHa = 518000,
            revenueUpliftPercent = 104.7,
            scientificProofCitation = "ICAR-CPCRI Kasaragod Coconut Multi-Tier System: Utilizing 75% unutilized inter-space with Banana + Ginger/Turmeric + Pepper doubles net farm income (+104.7%, LER 1.72)."
        ),
        "var-viswashree" to IntercropProofMeta(
            cropCategory = "Plantation & Spices",
            intercropSystemName = "Multi-Tier Coconut + Nutmeg + Banana + Black Pepper Spice Garden",
            companionCropsList = listOf(
                "Overstorey: Coconut (7.5m x 7.5m) providing 40% filtered shade",
                "Nurse Crop (Years 1–4): Banana (Yelakki Bale) + Ginger raised beds"
            ),
            landEquivalentRatio = 1.61,
            waterRequirementMm = 1500,
            recommendedIrrigationMethod = "Micro-Sprinkler / Drip (25 L/tree/day)",
            weatherWindowProof = "22°C–34°C humid climate; dual revenue from Nutmeg seed + scarlet Mace aril",
            soloCostPerHa = 140000,
            soloGrossPerHa = 625000,
            soloNetIncomePerHa = 485000,
            intercropNetBonusPerHa = 235000,
            totalSystemNetIncomePerHa = 720000,
            revenueUpliftPercent = 48.5,
            scientificProofCitation = "ICAR-IISR Kozhikode Grafted Nutmeg Intercropping Trial: Bushy grafted Viswashree interplanted in Coconut/Arecanut gardens raises combined net profit by +48.5% (LER 1.61)."
        ),
        "var-grandnaine" to IntercropProofMeta(
            cropCategory = "Commercial & Fruit",
            intercropSystemName = "Paired-Row Banana + Ginger / Turmeric / Vegetable Cowpea",
            companionCropsList = listOf(
                "Under-Canopy Bed (Months 1–7): Ginger (IISR Varada) or Turmeric (8,500 kg/ha)",
                "Short-Duration Legume (Months 1–3): Cowpea / Onion (4,000 kg/ha + 45 kg N/ha fixation)"
            ),
            landEquivalentRatio = 1.48,
            waterRequirementMm = 1500,
            recommendedIrrigationMethod = "Inline Drip Fertigation (18–25 L/plant/day)",
            weatherWindowProof = "20°C–35°C; wide inter-row space during first 150 days captures 70% sunlight for Ginger/Turmeric",
            soloCostPerHa = 215000,
            soloGrossPerHa = 880000,
            soloNetIncomePerHa = 665000,
            intercropNetBonusPerHa = 195000,
            totalSystemNetIncomePerHa = 860000,
            revenueUpliftPercent = 29.3,
            scientificProofCitation = "ICAR-NRCB Tiruchirappalli & IIHR Bengaluru Paired-Row Study: Intercropping Ginger/Turmeric or Onion in Banana during the first 6 months achieves LER 1.48 and adds ₹1.95 Lakh/ha net profit."
        ),
        "var-iisr-varada" to IntercropProofMeta(
            cropCategory = "Commercial & Fruit",
            intercropSystemName = "Ginger Raised Beds + Maize/Redgram Shade Border OR Arecanut Understorey",
            companionCropsList = listOf(
                "Border Shade Barrier (every 4th bed): Maize (2,200 kg/ha) or Redgram providing 30% afternoon shade",
                "Early Companion: Coriander / Green Chilli on bed shoulders (+₹65,000/ha)"
            ),
            landEquivalentRatio = 1.45,
            waterRequirementMm = 1200,
            recommendedIrrigationMethod = "Raised-Bed Drip / Micro-Sprinkler (zero water stagnation)",
            weatherWindowProof = "22°C–32°C with 25–30% filtered shade prevents leaf sun-scald and boosts rhizome bulking by 18%",
            soloCostPerHa = 320000,
            soloGrossPerHa = 1188000,
            soloNetIncomePerHa = 868000,
            intercropNetBonusPerHa = 165000,
            totalSystemNetIncomePerHa = 1033000,
            revenueUpliftPercent = 19.0,
            scientificProofCitation = "ICAR-IISR Kozhikode & KVK Shivamogga/Hassan Trial: Ginger on 25cm raised beds with Maize/Redgram shade lowers soil temp by 2.8°C, suppresses Pythium soft rot (ಬಾಡು ಕೊಳೆ), and adds ₹1.65 Lakh/ha net bonus."
        ),
        "var-iisr-pratibha" to IntercropProofMeta(
            cropCategory = "Commercial & Fruit",
            intercropSystemName = "Turmeric + Maize (3:1) + Early Onion + Castor Shade Border",
            companionCropsList = listOf(
                "Early Cash Crop (Days 1–95): Onion on ridge sides (6,000 kg/ha -> ₹1,08,000)",
                "Light Shade Row: Maize every 3rd ridge (2,500 kg/ha -> ₹55,000) + Castor border"
            ),
            landEquivalentRatio = 1.52,
            waterRequirementMm = 1150,
            recommendedIrrigationMethod = "Raised-Bed Drip Irrigation (every 4–5 days)",
            weatherWindowProof = "20°C–35°C; Onion harvests before Turmeric canopy closure at 100 DAS",
            soloCostPerHa = 175000,
            soloGrossPerHa = 775000,
            soloNetIncomePerHa = 600000,
            intercropNetBonusPerHa = 138000,
            totalSystemNetIncomePerHa = 738000,
            revenueUpliftPercent = 23.0,
            scientificProofCitation = "UAS Bengaluru / Chamarajanagar Turmeric Research Station: Intercropping Onion + Maize (3:1) in Turmeric utilizes early 90-day slow growth, achieving LER 1.52 and +₹1.38 Lakh/ha extra net profit."
        ),
        "var-co86032" to IntercropProofMeta(
            cropCategory = "Commercial & Fruit",
            intercropSystemName = "Wide-Row Trench Sugarcane + Onion / French Bean / Chickpea (1:2)",
            companionCropsList = listOf(
                "Inter-Trench Bed (Days 1–90): Onion (8,000 kg/ha) or French Bean / Chickpea (1,200 kg/ha)",
                "Bio-Nitrogen Bonus: Legume haulm incorporation adds 50 kg N/ha prior to earthing-up"
            ),
            landEquivalentRatio = 1.44,
            waterRequirementMm = 1700,
            recommendedIrrigationMethod = "Paired-Row Subsurface / Surface Drip (150cm trench)",
            weatherWindowProof = "Sugarcane takes 100 days for canopy closure; 150cm trench bed stays 80% sunlit for 90-day intercrops",
            soloCostPerHa = 145000,
            soloGrossPerHa = 402500,
            soloNetIncomePerHa = 257500,
            intercropNetBonusPerHa = 115000,
            totalSystemNetIncomePerHa = 372500,
            revenueUpliftPercent = 44.7,
            scientificProofCitation = "ICAR-SBI Coimbatore & ZARS Mandya Wide-Row (150cm) Sugarcane Trial: Short-duration Onion or French Bean/Chickpea finishes before earthing-up at 95 DAS, adding ₹1.15 Lakh/ha (+44.7%) without reducing cane yield."
        ),
        "var-byadgi-kaddi" to IntercropProofMeta(
            cropCategory = "Commercial & Fruit",
            intercropSystemName = "Chilli + Onion (2:2) + Tall Maize Barrier + Marigold Trap Row",
            companionCropsList = listOf(
                "Companion Cash Crop: Onion (2 rows between Chilli -> 5,500 kg/ha)",
                "IPM Trap & Barrier: African Marigold (every 12th row -> 2,200 kg/ha) + 2 border rows Maize"
            ),
            landEquivalentRatio = 1.46,
            waterRequirementMm = 650,
            recommendedIrrigationMethod = "Plastic Mulch + Inline Drip Irrigation",
            weatherWindowProof = "20°C–32°C; Onion bulb volatiles repel thrips while Maize border cuts viral vector entry by 62%",
            soloCostPerHa = 115000,
            soloGrossPerHa = 546000,
            soloNetIncomePerHa = 431000,
            intercropNetBonusPerHa = 112000,
            totalSystemNetIncomePerHa = 543000,
            revenueUpliftPercent = 26.0,
            scientificProofCitation = "UAS Dharwad (Haveri/Byadgi Chilli Station) & ICAR-IIHR Study: Chilli + Onion + Marigold trap cropping reduces Murda leaf-curl sprays by 40% and lifts net revenue by +26.0% (LER 1.46)."
        ),
        "var-arkarakshak" to IntercropProofMeta(
            cropCategory = "Commercial & Fruit",
            intercropSystemName = "Tomato + African Marigold (14:2 Trap System) + Coriander Shoulder Crop",
            companionCropsList = listOf(
                "IPM Trap Crop (14:2 ratio): Tall African Marigold (3,500 kg flowers/ha + borer/nematode control)",
                "35-Day Bed-Edge Catch Crop: Coriander Leaf / Palak (+₹38,000/ha before tomato staking)"
            ),
            landEquivalentRatio = 1.36,
            waterRequirementMm = 600,
            recommendedIrrigationMethod = "Silver-Black Mulch + Drip Fertigation (4–6 L/plant/day)",
            weatherWindowProof = "18°C–30°C; Marigold planted 15 days early draws Helicoverpa moths away from tomato trusses",
            soloCostPerHa = 165000,
            soloGrossPerHa = 910000,
            soloNetIncomePerHa = 745000,
            intercropNetBonusPerHa = 98000,
            totalSystemNetIncomePerHa = 843000,
            revenueUpliftPercent = 13.2,
            scientificProofCitation = "ICAR-IIHR Hesaraghatta (Bengaluru) Arka Rakshak + 14:2 Marigold Trap Protocol: Cuts fruit borer damage to <4%, suppresses root-knot nematodes, and adds ₹98,000/ha net bonus."
        ),
        "var-rch2" to IntercropProofMeta(
            cropCategory = "Commercial & Fruit",
            intercropSystemName = "Cotton + Greengram / Soybean (1:2) + Redgram (6:1 Strip)",
            companionCropsList = listOf(
                "65-Day Inter-Row Pulse: Greengram / Moong or Soybean (650 kg/ha -> ₹52,000/ha)",
                "Strip Border & Trap: Redgram (1 row per 6 cotton rows -> 350 kg/ha) + Okra/Castor border"
            ),
            landEquivalentRatio = 1.42,
            waterRequirementMm = 700,
            recommendedIrrigationMethod = "Alternate Furrow or Drip Irrigation",
            weatherWindowProof = "22°C–36°C; 90cm cotton row spacing stays open for 70 days allowing Greengram/Soybean full maturity",
            soloCostPerHa = 68000,
            soloGrossPerHa = 198800,
            soloNetIncomePerHa = 130800,
            intercropNetBonusPerHa = 58000,
            totalSystemNetIncomePerHa = 188800,
            revenueUpliftPercent = 44.3,
            scientificProofCitation = "ICAR-CICR Nagpur & UAS Raichur Cotton-Pulse Intercropping Recommendation: Cotton + Greengram/Soybean (1:2) fixes 40 kg N/ha, smothers weeds, and boosts net income by +44.3% (LER 1.42)."
        ),
        "var-mtu1010" to IntercropProofMeta(
            cropCategory = "Cereals & Millets",
            intercropSystemName = "Paddy + Bund Redgram/Sesame + Relay Paira Blackgram/Greengram + Azolla",
            companionCropsList = listOf(
                "Dual Bio-Fertilizer: Azolla pinnata mat in standing water (fixes 30 kg N/ha)",
                "Bund Cropping + Rice-Fallow Relay: Redgram on bunds (280 kg/ha) + Blackgram relay-sown (550 kg/ha)"
            ),
            landEquivalentRatio = 1.38,
            waterRequirementMm = 1150,
            recommendedIrrigationMethod = "Alternate Wetting & Drying (AWD) / SRI Method",
            weatherWindowProof = "Residual soil moisture after 120-day MTU-1010 harvest supports a zero-tillage 65-day pulse crop",
            soloCostPerHa = 58000,
            soloGrossPerHa = 136300,
            soloNetIncomePerHa = 78300,
            intercropNetBonusPerHa = 46000,
            totalSystemNetIncomePerHa = 124300,
            revenueUpliftPercent = 58.7,
            scientificProofCitation = "ICAR-NRRI Cuttack & ZARS VC Farm Mandya Rice-Pulse System: Azolla dual cropping + Bund Pigeonpea + Rice-fallow Blackgram adds ₹46,000/ha net profit (+58.7%)."
        ),
        "var-bpt5204" to IntercropProofMeta(
            cropCategory = "Cereals & Millets",
            intercropSystemName = "Samba Mahsuri + Bund Redgram/Cowpea + Relay Greengram",
            companionCropsList = listOf(
                "Bund Crop: Redgram (BRG-2) + Vegetable Cowpea along field bunds (300 kg/ha)",
                "Post-Harvest Residual Pulse: Greengram (500 kg/ha) + Azolla bio-nitrogen"
            ),
            landEquivalentRatio = 1.35,
            waterRequirementMm = 1250,
            recommendedIrrigationMethod = "AWD Field Pipe Irrigation (5 cm ponding at flowering)",
            weatherWindowProof = "High fine-grain price (₹2,750+/Q) paired with bund & fallow pulses maximizes command-area returns",
            soloCostPerHa = 62000,
            soloGrossPerHa = 148200,
            soloNetIncomePerHa = 86200,
            intercropNetBonusPerHa = 44000,
            totalSystemNetIncomePerHa = 130200,
            revenueUpliftPercent = 51.0,
            scientificProofCitation = "UAS Raichur Tungabhadra Command Area Study: BPT-5204 with bund Redgram and relay Greengram improves system WUE by 28% and adds ₹44,000/ha net return."
        ),
        "var-pioneer30r07" to IntercropProofMeta(
            cropCategory = "Cereals & Millets",
            intercropSystemName = "Maize + Redgram / Pigeonpea (4:2 Paired Row) + Cowpea Live Mulch",
            companionCropsList = listOf(
                "Long-Duration Pulse (4:2 ratio): Redgram / Tur (BRG-2 -> 850 kg/ha maturing 60 days after Maize)",
                "Live Legume Mulch: Cowpea in intra-row space (fixes 35 kg N/ha & feeds beneficial predators)"
            ),
            landEquivalentRatio = 1.54,
            waterRequirementMm = 550,
            recommendedIrrigationMethod = "Paired-Row Ridge & Furrow or Drip Irrigation",
            weatherWindowProof = "C4 Maize harvests at 115 DAS while deep-rooted C3 Redgram uses late North-East monsoon moisture (175 DAS)",
            soloCostPerHa = 46000,
            soloGrossPerHa = 155040,
            soloNetIncomePerHa = 109040,
            intercropNetBonusPerHa = 64000,
            totalSystemNetIncomePerHa = 173040,
            revenueUpliftPercent = 58.7,
            scientificProofCitation = "UAS Bengaluru & ICAR-IIMR Maize + Redgram (4:2) Paired-Row Trial: Temporal complementarity yields 95% of sole Maize + 59% of sole Redgram (LER 1.54), boosting net profit by +58.7%."
        ),
        "var-ragi-gpu28" to IntercropProofMeta(
            cropCategory = "Cereals & Millets",
            intercropSystemName = "Ragi + Redgram / Dolichos Lablab (Avare) (8:2 Akkadi Strip System)",
            companionCropsList = listOf(
                "Deep-Rooted Pulse (8:2 strip with moisture trench): Redgram (650 kg/ha) or Avare (900 kg pods/ha)",
                "Oilseed Border Row: Niger / Castor / Mustard every 16th row (+₹14,000/ha)"
            ),
            landEquivalentRatio = 1.49,
            waterRequirementMm = 400,
            recommendedIrrigationMethod = "Rainfed Conservation Furrows (protective irrigation at flowering)",
            weatherWindowProof = "Drought-hardy dryland design (350–500 mm rain); conservation furrow harvests runoff for both crops",
            soloCostPerHa = 34000,
            soloGrossPerHa = 136000,
            soloNetIncomePerHa = 102000,
            intercropNetBonusPerHa = 56000,
            totalSystemNetIncomePerHa = 158000,
            revenueUpliftPercent = 54.9,
            scientificProofCitation = "AICRP on Dryland Agriculture (UAS GKVK Bengaluru) Ragi + Redgram/Avare (8:2) with Conservation Furrow: Increases rainwater use efficiency by 34% and raises net income by +54.9% (LER 1.49)."
        ),
        "var-redgram-brg2" to IntercropProofMeta(
            cropCategory = "Pulses & Oilseeds",
            intercropSystemName = "Redgram + Greengram / Blackgram / Soybean (1:2 Broad-Bed & Furrow)",
            companionCropsList = listOf(
                "65-Day Inter-Row Cash Pulse: Greengram / Moong or Blackgram / Soybean (700 kg/ha -> ₹58,000/ha)",
                "Bird Perch & Trap: Sorghum/Sunflower (20 plants/ha) for predatory birds against pod borer"
            ),
            landEquivalentRatio = 1.51,
            waterRequirementMm = 450,
            recommendedIrrigationMethod = "Rainfed Broad-Bed & Furrow (BBF) or Drip at bud initiation",
            weatherWindowProof = "Redgram grows slowly during first 65 days; Greengram/Soybean captures 75% early monsoon rain & finishes before branching",
            soloCostPerHa = 42000,
            soloGrossPerHa = 185250,
            soloNetIncomePerHa = 143250,
            intercropNetBonusPerHa = 54000,
            totalSystemNetIncomePerHa = 197250,
            revenueUpliftPercent = 37.7,
            scientificProofCitation = "ZARS Kalaburagi (UAS Raichur) GI Tur Intercropping Package: Redgram + Greengram/Soybean (1:2) harvests a bonus 65-day pulse crop, raising LER to 1.51 and net profit by +37.7%."
        ),
        "var-kadiri6" to IntercropProofMeta(
            cropCategory = "Pulses & Oilseeds",
            intercropSystemName = "Groundnut + Redgram (8:2 Strip) + Cowpea / Castor Trap Border",
            companionCropsList = listOf(
                "Deep-Rooted Drought Insurance (8:2 ratio): Redgram (BRG-2 -> 600 kg/ha -> ₹57,000/ha)",
                "IPM Trap Border: Castor + Cowpea on border rows to trap Spodoptera & Red Hairy Caterpillar"
            ),
            landEquivalentRatio = 1.47,
            waterRequirementMm = 420,
            recommendedIrrigationMethod = "Rainfed Conservation Furrow or Sprinkler at pegging (45–55 DAS)",
            weatherWindowProof = "Shallow-rooted Groundnut (0–30 cm) and deep tap-rooted Redgram (120+ cm) partition soil moisture without root competition",
            soloCostPerHa = 52000,
            soloGrossPerHa = 158400,
            soloNetIncomePerHa = 106400,
            intercropNetBonusPerHa = 48000,
            totalSystemNetIncomePerHa = 154400,
            revenueUpliftPercent = 45.1,
            scientificProofCitation = "ICRISAT & ARS Pavagada/Hiriyur (UAS Bengaluru) Groundnut + Redgram (8:2) Dryland Trial: Complementary root architecture & nitrogen fixation delivers LER 1.47 and +45.1% net revenue stability."
        )
    )

    val marketObservations = listOf(
        // Plantation & Spices
        MarketPriceRecord("mkt-areca-1", "crop-arecanut", "Arecanut", "Mohitnagar Rashi", "Shivamogga APMC", "Karnataka", "Perennial", "Jan", 2025, 44500.0, 51200.0, 47800.0, 420.0, 94, true),
        MarketPriceRecord("mkt-areca-2", "crop-arecanut", "Arecanut", "Chali White Supari", "Sirsi APMC", "Karnataka", "Perennial", "Feb", 2025, 42000.0, 49500.0, 46200.0, 390.0, 91, true),
        MarketPriceRecord("mkt-areca-3", "crop-arecanut", "Arecanut", "Saraku Idi", "Channagiri APMC", "Karnataka", "Perennial", "Mar", 2025, 46800.0, 53400.0, 50100.0, 365.0, 96, true),

        MarketPriceRecord("mkt-coffee-1", "crop-coffee", "Coffee", "Arabica Parchment", "Chikkamagaluru", "Karnataka", "Perennial", "Jan", 2025, 31000.0, 35500.0, 33200.0, 280.0, 92, true),
        MarketPriceRecord("mkt-coffee-2", "crop-coffee", "Coffee", "Robusta Cherry AB", "Madikeri APMC", "Karnataka", "Perennial", "Feb", 2025, 27500.0, 32000.0, 29800.0, 340.0, 89, true),
        MarketPriceRecord("mkt-coffee-3", "crop-coffee", "Coffee", "Arabica Plantation A", "Sakleshpur APMC", "Karnataka", "Perennial", "Mar", 2025, 32800.0, 37200.0, 35100.0, 245.0, 94, true),

        MarketPriceRecord("mkt-pepper-1", "crop-pepper", "Black Pepper", "Panniyur-1 Garbled", "Sirsi APMC", "Karnataka", "Perennial", "Jan", 2025, 59000.0, 64500.0, 61800.0, 85.0, 93, true),
        MarketPriceRecord("mkt-pepper-2", "crop-pepper", "Black Pepper", "Malabar Bold", "Gonikoppal APMC", "Karnataka", "Perennial", "Feb", 2025, 60500.0, 66200.0, 63500.0, 92.0, 95, true),
        MarketPriceRecord("mkt-pepper-3", "crop-pepper", "Black Pepper", "Subhakara High Oil", "Shivamogga APMC", "Karnataka", "Perennial", "Mar", 2025, 61200.0, 67800.0, 64900.0, 78.0, 96, true),

        MarketPriceRecord("mkt-cardamom-1", "crop-cardamom", "Cardamom Small", "Mudigere-1 7mm", "Sakleshpur Auction", "Karnataka", "Perennial", "Jan", 2025, 205000.0, 238000.0, 221000.0, 28.0, 95, true),
        MarketPriceRecord("mkt-cardamom-2", "crop-cardamom", "Cardamom Small", "ICRI-2 Bold 8mm", "Madikeri Spice", "Karnataka", "Perennial", "Mar", 2025, 215000.0, 249000.0, 232000.0, 24.0, 97, true),

        MarketPriceRecord("mkt-vanilla-1", "crop-vanilla", "Vanilla", "Cured Bourbon Pods", "Puttur Spice Co-op", "Karnataka", "Perennial", "Jan", 2025, 195000.0, 235000.0, 218000.0, 8.5, 90, true),
        MarketPriceRecord("mkt-vanilla-2", "crop-vanilla", "Vanilla", "Grade-A Gourmet", "Sirsi Spice Market", "Karnataka", "Perennial", "Mar", 2025, 205000.0, 248000.0, 226000.0, 7.2, 92, true),

        MarketPriceRecord("mkt-cocoa-1", "crop-cocoa", "Cocoa", "Fermented Dry Beans", "Puttur CAMPCO", "Karnataka", "Perennial", "Jan", 2025, 29500.0, 34800.0, 32200.0, 115.0, 89, true),
        MarketPriceRecord("mkt-cocoa-2", "crop-cocoa", "Cocoa", "Forastero Grade-I", "Sirsi CAMPCO", "Karnataka", "Perennial", "Mar", 2025, 31000.0, 36500.0, 33800.0, 104.0, 91, true),

        MarketPriceRecord("mkt-coconut-1", "crop-coconut", "Coconut", "Tiptur Ball Copra", "Tiptur APMC", "Karnataka", "Perennial", "Jan", 2025, 11800.0, 13600.0, 12750.0, 610.0, 90, true),
        MarketPriceRecord("mkt-coconut-2", "crop-coconut", "Coconut", "Milling Copra", "Arsikere APMC", "Karnataka", "Perennial", "Mar", 2025, 12400.0, 14200.0, 13350.0, 540.0, 92, true),

        MarketPriceRecord("mkt-nutmeg-1", "crop-nutmeg", "Nutmeg", "Viswashree Nut", "Mangaluru APMC", "Karnataka", "Perennial", "Jan", 2025, 46000.0, 54000.0, 50200.0, 32.0, 88, true),
        MarketPriceRecord("mkt-nutmeg-2", "crop-nutmeg", "Nutmeg", "Whole Nut Grade-I", "Sirsi APMC", "Karnataka", "Perennial", "Mar", 2025, 48500.0, 56200.0, 52400.0, 29.0, 90, true),

        // Commercial & Fruit
        MarketPriceRecord("mkt-banana-1", "crop-banana", "Banana", "Grand Naine G-9", "Binny Mill Bengaluru", "Karnataka", "Kharif", "Jan", 2025, 1450.0, 1950.0, 1680.0, 780.0, 87, true),
        MarketPriceRecord("mkt-banana-2", "crop-banana", "Banana", "Yelakki Bale GI", "Mysuru APMC", "Karnataka", "Rabi", "Mar", 2025, 3800.0, 4900.0, 4350.0, 310.0, 94, true),

        MarketPriceRecord("mkt-ginger-1", "crop-ginger", "Ginger", "IISR Varada Fresh", "Hassan APMC", "Karnataka", "Kharif", "Jan", 2025, 4800.0, 5900.0, 5350.0, 490.0, 91, true),
        MarketPriceRecord("mkt-ginger-2", "crop-ginger", "Ginger", "Malnad Washed", "Shivamogga APMC", "Karnataka", "Kharif", "Mar", 2025, 5100.0, 6400.0, 5750.0, 410.0, 93, true),

        MarketPriceRecord("mkt-turmeric-1", "crop-turmeric", "Turmeric", "IISR Pratibha", "Chamarajanagar APMC", "Karnataka", "Kharif", "Jan", 2025, 11500.0, 13800.0, 12600.0, 340.0, 89, true),
        MarketPriceRecord("mkt-turmeric-2", "crop-turmeric", "Turmeric", "Salem Polished", "Belagavi APMC", "Karnataka", "Kharif", "Mar", 2025, 12100.0, 14500.0, 13250.0, 295.0, 91, true),

        MarketPriceRecord("mkt-sugarcane-1", "crop-sugarcane", "Sugarcane", "Co-86032 FRP", "Mandya Sugar Cluster", "Karnataka", "Kharif", "Jan", 2025, 340.0, 375.0, 355.0, 4200.0, 90, true),
        MarketPriceRecord("mkt-sugarcane-2", "crop-sugarcane", "Sugarcane", "Jaggery Cane", "Belagavi Cluster", "Karnataka", "Rabi", "Mar", 2025, 350.0, 395.0, 372.0, 3900.0, 92, true),

        MarketPriceRecord("mkt-chilli-1", "crop-chilli", "Chilli / Byadgi", "Byadgi Kaddi GI", "Byadgi APMC", "Karnataka", "Kharif", "Jan", 2025, 18500.0, 24500.0, 21200.0, 820.0, 95, true),
        MarketPriceRecord("mkt-chilli-2", "crop-chilli", "Chilli / Byadgi", "Byadgi Dabbi", "Hubballi APMC", "Karnataka", "Rabi", "Mar", 2025, 21000.0, 27800.0, 24100.0, 690.0, 96, true),

        // Preserving mkt-1 .. mkt-10 + Ragi & Redgram
        MarketPriceRecord("mkt-1", "crop-paddy", "Paddy", "MTU-1010", "Mandya APMC", "Karnataka", "Kharif", "Nov", 2024, 2180.0, 2450.0, 2320.0, 1420.0, 86, true),
        MarketPriceRecord("mkt-2", "crop-paddy", "Paddy", "MTU-1010", "Mandya APMC", "Karnataka", "Rabi", "Jan", 2025, 2240.0, 2510.0, 2390.0, 980.0, 89, true),
        MarketPriceRecord("mkt-3", "crop-paddy", "Paddy", "BPT-5204", "Raichur APMC", "Karnataka", "Kharif", "Dec", 2024, 2550.0, 2920.0, 2760.0, 2150.0, 94, true),
        MarketPriceRecord("mkt-4", "crop-paddy", "Paddy", "BPT-5204", "Davangere APMC", "Karnataka", "Rabi", "Feb", 2025, 2620.0, 3050.0, 2840.0, 1640.0, 95, true),
        MarketPriceRecord("mkt-5", "crop-maize", "Maize", "Pioneer-30R07", "Davangere APMC", "Karnataka", "Kharif", "Nov", 2024, 2050.0, 2340.0, 2210.0, 3100.0, 84, true),
        MarketPriceRecord("mkt-6", "crop-maize", "Maize", "Pioneer-30R07", "Haveri APMC", "Karnataka", "Rabi", "Jan", 2025, 2120.0, 2410.0, 2285.0, 2450.0, 87, true),
        MarketPriceRecord("mkt-7", "crop-cotton", "Cotton", "RCH-2 Bt", "Raichur APMC", "Karnataka", "Kharif", "Dec", 2024, 6850.0, 7620.0, 7280.0, 1890.0, 91, true),
        MarketPriceRecord("mkt-8", "crop-cotton", "Cotton", "RCH-2 Bt", "Hubballi APMC", "Karnataka", "Kharif", "Jan", 2025, 6980.0, 7790.0, 7410.0, 1520.0, 92, true),
        MarketPriceRecord("mkt-9", "crop-tomato", "Tomato", "Arka Rakshak", "Kolar APMC", "Karnataka", "Rabi", "Jan", 2025, 1400.0, 2600.0, 1950.0, 4200.0, 88, true),
        MarketPriceRecord("mkt-10", "crop-groundnut", "Groundnut", "Kadiri-6", "Challakere APMC", "Karnataka", "Kharif", "Dec", 2024, 6100.0, 6950.0, 6580.0, 1120.0, 85, true),
        MarketPriceRecord("mkt-groundnut-2", "crop-groundnut", "Groundnut", "Kadiri Lepakshi", "Pavagada APMC", "Karnataka", "Rabi", "Mar", 2025, 6250.0, 7120.0, 6720.0, 980.0, 88, true),

        MarketPriceRecord("mkt-ragi-1", "crop-ragi", "Finger Millet / Ragi", "GPU-28 MSP", "Tumakuru APMC", "Karnataka", "Kharif", "Jan", 2025, 3850.0, 4320.0, 4120.0, 520.0, 90, true),
        MarketPriceRecord("mkt-ragi-2", "crop-ragi", "Finger Millet / Ragi", "MR-1 Malnad Red", "Hassan APMC", "Karnataka", "Rabi", "Mar", 2025, 3980.0, 4480.0, 4290.0, 460.0, 92, true),

        MarketPriceRecord("mkt-redgram-1", "crop-redgram", "Redgram / Tur", "TS-3R GI Togari", "Kalaburagi APMC", "Karnataka", "Kharif", "Jan", 2025, 8900.0, 10200.0, 9550.0, 940.0, 95, true),
        MarketPriceRecord("mkt-redgram-2", "crop-redgram", "Redgram / Tur", "BRG-2 Bold Tur", "Yadgir APMC", "Karnataka", "Kharif", "Mar", 2025, 9150.0, 10550.0, 9820.0, 810.0, 96, true)
    )

    val nutrientSchedules = listOf(
        // Paddy (Chemical & Organic)
        NutrientScheduleItem("nut-1", "var-mtu1010", 1, "Basal Dose (At Puddling)", 0, "Chemical", "DAP + MOP + Zinc Sulphate", "N: 50 kg, P2O5: 50 kg, K2O: 25 kg, ZnSO4: 20 kg / ha", "110 kg DAP + 42 kg MOP + 20 kg ZnSO4 per ha", "Soil Incorporation", "Immediately prior to transplanting", "Apply ZnSO4 separately mixed with dry sand; do not pre-mix with DAP."),
        NutrientScheduleItem("nut-2", "var-mtu1010", 2, "Active Tillering Top-Dressing", 25, "Chemical", "Neem-Coated Urea", "N: 25 kg / ha (25% Nitrogen Split)", "55 kg Neem-Coated Urea per ha", "Broadcast in 2 cm standing water", "25-30 Days After Transplanting", "Drain excess water before broadcasting; re-irrigate 24 hours post application."),
        NutrientScheduleItem("nut-3", "var-mtu1010", 3, "Panicle Initiation Split", 50, "Chemical", "Neem-Coated Urea + MOP", "N: 25 kg, K2O: 25 kg / ha", "55 kg Urea + 42 kg MOP per ha", "Uniform Top-Dressing", "50-55 Days After Transplanting", "Boosts spikelet fertility, test weight, and lodging resistance."),
        NutrientScheduleItem("nut-4", "var-mtu1010", 1, "Pre-Puddling Bio-Enrichment", 0, "Organic", "Well-Decomposed FYM + Azospirillum", "Organic Carbon > 1.2%, Bio-N fixation", "10 Tonnes FYM + 2 kg Azospirillum + 2 kg PSB / ha", "Basal Incorporation", "10-15 days before transplanting", "Incorporate green manure (Sunnhemp/Dhaincha) at 50% flowering + Azolla dual mat."),
        NutrientScheduleItem("nut-5", "var-mtu1010", 2, "Vegetative Growth Booster", 30, "Organic", "Panchagavya + Neem Cake", "Slow-release N + Nitrification Inhibition", "250 kg Neem Cake/ha + 3% Panchagavya Foliar Spray", "Soil Broadcast & Foliar Spray", "30 Days After Transplanting", "Neem cake suppresses root nematodes while slowing nitrogen leaching."),

        // Arecanut
        NutrientScheduleItem("nut-areca-1", "var-mohitnagar", 1, "Pre-Monsoon Basin Application", 15, "Organic", "FYM + Neem Cake + Agricultural Lime", "Organic Carbon + pH Correction", "12 kg FYM + 2 kg Neem Cake + 500 g Lime per palm", "75 cm Radius Circular Basin", "May - June (Pre-Monsoon)", "Open 15 cm circular trench at 75 cm radius; incorporate organic manure & lime."),
        NutrientScheduleItem("nut-areca-2", "var-mohitnagar", 2, "Post-Monsoon Split NPK + Borax", 135, "Chemical", "Urea + Rock Phosphate + MOP + Borax", "100:40:140 g NPK + 20 g Borax per palm", "220 g Urea + 200 g Rock Phosphate + 235 g MOP + 20 g Borax/palm", "Basin Ring Placement", "September - October & February", "Borax prevents nut splitting and crown choking; mulch basin with areca husk."),

        // Coffee
        NutrientScheduleItem("nut-coffee-1", "var-cauvery-s795", 1, "Blossom & Pre-Monsoon Split", 20, "Chemical", "Urea + Rock Phosphate + MOP + Dolomite", "NPK 40:30:40 kg/ha", "90 kg Urea + 150 kg Rock Phosphate + 68 kg MOP/ha", "Drip Circle Placement", "March - May (Post-Blossom Shower)", "Apply Dolomite lime @ 1.2 t/ha if soil pH is below 5.5."),
        NutrientScheduleItem("nut-coffee-2", "var-cauvery-s795", 2, "Post-Monsoon Berry Filling", 160, "Organic", "Compost + Neem Cake + 0.25% ZnSO4 Spray", "Organic Humus + Zinc Micronutrient", "5 t/ha Compost + 500 g ZnSO4 in 200 L water", "Basin Mulch & Foliar Spray", "September - October", "Promotes uniform parchment berry filling and reduces berry drop."),

        // Black Pepper
        NutrientScheduleItem("nut-pepper-1", "var-panniyur1", 1, "Monsoon Onset Bio-Shield", 10, "Organic", "Trichoderma-Enriched Neem Cake + FYM", "Bio-fungicide + Organic N", "10 kg FYM + 1 kg Neem Cake + 50 g Trichoderma per vine", "30 cm Collar Basin", "May - June", "Never scrape soil around pepper collar; root injury invites Phytophthora Quick Wilt."),
        NutrientScheduleItem("nut-pepper-2", "var-panniyur1", 2, "Spike Initiation NPK + Micronutrient", 90, "Chemical", "Urea + Rock Phosphate + MOP + IISR Mix", "50:50:150 g NPK/vine", "110 g Urea + 250 g Rock Phosphate + 250 g MOP/vine", "Two Splits (June & Sept)", "August - September", "Foliar spray 5 g/L IISR Pepper Micronutrient mixture at spike emergence."),

        // Ginger
        NutrientScheduleItem("nut-ginger-1", "var-iisr-varada", 1, "Raised-Bed Planting Bio-Shield", 0, "Organic", "FYM + Neem Cake + Trichoderma harzianum", "25 t/ha FYM + 2 t/ha Neem Cake", "2 t/ha Neem Cake + 5 kg Trichoderma + 12 t/ha Green Leaf Mulch", "25 cm High Raised Beds", "At Planting (Day 0)", "Mandatory against Pythium soft rot (ಬಾಡು ಕೊಳೆ) along with deep drainage trenches."),
        NutrientScheduleItem("nut-ginger-2", "var-iisr-varada", 2, "Tillering & Rhizome Bulking Split", 45, "Chemical", "Urea + SSP + MOP + Ginger Booster", "NPK 75:50:50 kg/ha", "80 kg Urea + 85 kg MOP/ha at 45 & 90 DAS", "Row Side Placement + Earthing-Up", "45 & 90 Days After Sowing", "Drench beds with Metalaxyl-MZ 0.125% before earthing-up if heavy rain occurs."),

        // Maize, Cotton, Tomato, Ragi, Redgram, Groundnut
        NutrientScheduleItem("nut-6", "var-pioneer30r07", 1, "Basal Furrow Placement", 0, "Chemical", "DAP + MOP + Zinc Sulphate", "N: 45 kg, P2O5: 75 kg, K2O: 40 kg, ZnSO4: 25 kg / ha", "160 kg DAP + 65 kg MOP + 25 kg ZnSO4 per ha", "Band Placement 5 cm below seed", "At Sowing", "Ensures vigorous root establishment and prevents white-bud zinc deficiency."),
        NutrientScheduleItem("nut-7", "var-pioneer30r07", 2, "Knee-High & Tasseling Split", 30, "Chemical", "Neem-Coated Urea", "N: 105 kg / ha (Split at 30 & 50 DAS)", "115 kg Urea at 30 DAS + 115 kg Urea at 50 DAS", "Side-Dressing along rows", "30 & 50 Days After Sowing", "Earthing up immediately after 30 DAS application to prevent lodging."),
        NutrientScheduleItem("nut-8", "var-rch2", 1, "Square & Boll Development Split", 45, "Chemical", "Urea + MOP + 2% DAP & 1% MgSO4 Foliar", "N: 50 kg, K2O: 40 kg / ha", "110 kg Urea + 65 kg MOP per ha + 1% MgSO4 spray", "Ring Placement & Foliar Spray", "45 & 75 Days After Sowing", "1% MgSO4 + 0.5% Borax foliar spray prevents Tirak (bad boll opening) and leaf reddening."),
        NutrientScheduleItem("nut-9", "var-arkarakshak", 1, "Flowering & Fruit Set Fertigation", 35, "Chemical", "Water Soluble 19:19:19 + Calcium Nitrate", "N:P:K 1:1:1 + Ca + Boron", "5 kg/ha 19:19:19 weekly + 0.3% Calcium Nitrate spray", "Drip Fertigation & Foliar", "35 - 80 Days After Transplanting", "Calcium & Boron prevent blossom-end rot and fruit cracking.")
    )

    val pathologyCatalog = listOf(
        // Plantation & Spices
        PathologyRecord(
            id = "path-areca-1",
            cropId = "crop-arecanut",
            cropName = "Arecanut",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Koleroga / Mahali (Fruit Rot)",
            scientificName = "Phytophthora meadii",
            affectedParts = listOf("Nut Bunch", "Crown"),
            visualSymptoms = "Water-soaked dark green lesions near perianth, heavy premature shedding of tender nuts, white mycelial felt over fallen nuts.",
            criticalStages = "Monsoon Nut Development (June - September)",
            preventativeSpray = "Tie breathable polythene/kotte bunch covers and apply 1% Bordeaux mixture before SW monsoon onset (May end).",
            chemicalTreatment = "Spray 1% Bordeaux mixture (1 kg CuSO4 + 1 kg Lime in 100 L water) with resin-soda sticker to all bunches and repeat 40 days later (or Metalaxyl-MZ @ 2g/L).",
            organicTreatment = "Collect and burn fallen infected nuts & dead crowns; apply 2 kg Neem Cake + 50 g Trichoderma harzianum per palm basin.",
            safetyPrecautions = "Check Bordeaux neutrality with polished iron blade/litmus paper before spraying; PHI: 15 days."
        ),
        PathologyRecord(
            id = "path-coffee-1",
            cropId = "crop-coffee",
            cropName = "Coffee",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Coffee Leaf Rust & White Stem Borer",
            scientificName = "Hemileia vastatrix / Xylotrechus quadripes",
            affectedParts = listOf("Leaves", "Main Stem"),
            visualSymptoms = "Orange-yellow powdery rust pustules on lower leaf surface causing defoliation; raised annular ridges on main stem bark from White Stem Borer.",
            criticalStages = "Pre-Monsoon (May) & Post-Monsoon (Sept - Oct)",
            preventativeSpray = "Maintain 40–50% two-tier shade; bark scrubbing in March & Sept + 0.5% Bordeaux pre- and post-monsoon.",
            chemicalTreatment = "Spray 0.5% Bordeaux mixture or Hexaconazole 5% EC @ 2ml/L for leaf rust; swab main stem with Chlorpyrifos 20 EC @ 2.5ml/L if WSB exceeds ETL.",
            organicTreatment = "Install 25 WSB pheromone traps/ha; swab scrubbed stems with 10% Neem oil emulsion + Beauveria bassiana.",
            safetyPrecautions = "Wear protective goggles during overhead canopy spraying; PHI: 21 days."
        ),
        PathologyRecord(
            id = "path-pepper-1",
            cropId = "crop-pepper",
            cropName = "Black Pepper",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Phytophthora Foot Rot (Quick Wilt)",
            scientificName = "Phytophthora capsici",
            affectedParts = listOf("Collar", "Feeder Roots", "Leaves"),
            visualSymptoms = "Water-soaked black leaf spots with fimbriate margins, sudden yellowing & defoliation of vine, black rotting of collar and roots.",
            criticalStages = "Monsoon Onset & Peak Rain (June - August)",
            preventativeSpray = "Provide drainage channels; apply 1 kg Neem Cake + 50 g Trichoderma harzianum + Pseudomonas fluorescens per vine in May.",
            chemicalTreatment = "Spray 1% Bordeaux mixture on foliage and drench vine basin (3 L/vine) with Copper Oxychloride 0.2% (2g/L) or Potassium Phosphonate 0.3% (3ml/L) or Metalaxyl-MZ 0.125% (1.25g/L).",
            organicTreatment = "Multiply Trichoderma harzianum + Pochonia chlamydosporia in decomposed FYM and apply around vine base without root injury.",
            safetyPrecautions = "Never scrape or hoe soil close to pepper collar during monsoon."
        ),
        PathologyRecord(
            id = "path-cardamom-1",
            cropId = "crop-cardamom",
            cropName = "Cardamom Small",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Azhukal (Capsule & Rhizome Rot) + Katte Virus",
            scientificName = "Phytophthora meadii / Cardamom Mosaic Virus",
            affectedParts = listOf("Capsules", "Rhizome", "Leaves"),
            visualSymptoms = "Water-soaked brownish-black rotting of capsules and foul-smelling rhizome soft rot; pale green discontinuous mosaic streaks on leaves (Katte).",
            criticalStages = "Flowering & Capsule Development (June - September)",
            preventativeSpray = "Trash dry leaves & regulate shade in May; apply Trichoderma viride (1 kg in 50 kg FYM) to clump base.",
            chemicalTreatment = "Spray 1% Bordeaux mixture on panicles and drench clump base with Copper Oxychloride 0.25% (2.5g/L) or Fosetyl-Al 0.2%.",
            organicTreatment = "Rogue Katte-infected clumps immediately and spray Neem oil 0.5% against Pentalonia banana aphid vector.",
            safetyPrecautions = "Avoid spraying insecticides during peak morning bee foraging hours (8 AM - 12 PM)."
        ),
        PathologyRecord(
            id = "path-vanilla-1",
            cropId = "crop-vanilla",
            cropName = "Vanilla",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Fusarium Stem & Root Rot",
            scientificName = "Fusarium oxysporum f.sp. vanillae",
            affectedParts = listOf("Aerial Roots", "Stem Internodes"),
            visualSymptoms = "Browning and shriveling of terrestrial/aerial roots, sunken water-soaked brown rot at stem internodes, drooping of vine apex.",
            criticalStages = "Monsoon & Post-Pollination Pod Development",
            preventativeSpray = "Maintain aerated organic mulch mounds; avoid water stagnation and over-shading.",
            chemicalTreatment = "Excise rotted internodes and drench/spray Carbendazim 0.2% (2g/L) or Copper Oxychloride 0.25% (2.5g/L).",
            organicTreatment = "Apply Trichoderma harzianum + Pseudomonas fluorescens (50 g each/vine) in decomposed leaf mulch twice yearly.",
            safetyPrecautions = "Sterilize pruning secateurs with 70% alcohol between vines."
        ),
        PathologyRecord(
            id = "path-cocoa-1",
            cropId = "crop-cocoa",
            cropName = "Cocoa",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Black Pod Rot & Vascular Streak Dieback",
            scientificName = "Phytophthora palmivora / Oncobasidium theobromae",
            affectedParts = listOf("Pods", "Branches"),
            visualSymptoms = "Chocolate-brown lesion rapidly blackening entire cocoa pod with white fungal growth; yellowing of single leaves with brown vascular streaks.",
            criticalStages = "Monsoon Pod Development (June - September)",
            preventativeSpray = "Prune excess chupons/branches before May and remove mummified black pods.",
            chemicalTreatment = "Prophylactic spray of 1% Bordeaux mixture on pods and trunk before monsoon (May) and repeat after 45 days.",
            organicTreatment = "Bury infected pods outside garden; apply Trichoderma-enriched cocoa pod husk compost.",
            safetyPrecautions = "PHI: 14 days before pod harvesting."
        ),
        PathologyRecord(
            id = "path-coconut-1",
            cropId = "crop-coconut",
            cropName = "Coconut",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Basal Stem Rot (Anabe Roga) & Rhinoceros Beetle",
            scientificName = "Ganoderma lucidum / Oryctes rhinoceros",
            affectedParts = listOf("Basal Trunk", "Roots", "Crown Spear"),
            visualSymptoms = "Reddish-brown viscous oozing patches at lower trunk base, drooping of outer fronds; V-shaped cuts on unopened fronds from Rhinoceros beetle.",
            criticalStages = "Year-Round (Severe in Summer)",
            preventativeSpray = "Apply 5 kg Neem Cake + 50 g Trichoderma viride per palm basin every 6 months; avoid flood irrigation from infected palms.",
            chemicalTreatment = "Root feeding of Hexaconazole 5% EC (3 ml in 100 ml water in polythene pouch tied to active root) thrice a year.",
            organicTreatment = "Treat manure pits with Metarhizium anisopliae; fill top 3 leaf axils with 250 g Neem cake + sand (1:1).",
            safetyPrecautions = "Harvest mature nuts BEFORE tying root-feeding chemical pouch; wait 45 days for next harvest."
        ),
        PathologyRecord(
            id = "path-nutmeg-1",
            cropId = "crop-nutmeg",
            cropName = "Nutmeg",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Immature Fruit Rot & Leaf Fall",
            scientificName = "Diplodia natalensis / Phytophthora spp.",
            affectedParts = listOf("Fruits", "Mace", "Leaves"),
            visualSymptoms = "Dark brown water-soaked lesions at fruit stalk causing premature nut splitting, shedding, and dark brown leaf blight.",
            criticalStages = "Monsoon Fruit Maturation (June - August)",
            preventativeSpray = "Regulate overhead shade to 40% and spray 1% Bordeaux mixture before monsoon onset.",
            chemicalTreatment = "Spray 1% Bordeaux mixture or Copper Oxychloride 0.25% (2.5g/L) at May end and mid-July.",
            organicTreatment = "Clear fallen rotted pericarp husks and apply Trichoderma-enriched compost in basin.",
            safetyPrecautions = "Wash harvested nuts and mace thoroughly in clean water."
        ),

        // Commercial & Fruit
        PathologyRecord(
            id = "path-banana-1",
            cropId = "crop-banana",
            cropName = "Banana",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Panama Wilt & Sigatoka Leaf Spot",
            scientificName = "Fusarium oxysporum f.sp. cubense / Mycosphaerella musicola",
            affectedParts = listOf("Corm", "Pseudostem", "Leaves"),
            visualSymptoms = "Yellowing of older lower leaves from margin to midrib, longitudinal splitting of pseudostem base, reddish-brown vascular discoloration inside corm.",
            criticalStages = "Vegetative Grand Growth & Bunch Emergence (3 - 7 MAP)",
            preventativeSpray = "Plant certified virus-free tissue culture plantlets; dip suckers in Carbendazim 0.2% + intercrop with Marigold/Onion.",
            chemicalTreatment = "Drench corm basin with Carbendazim 0.2% (2g/L) at Months 3, 5 & 7; spray Propiconazole 25% EC @ 1ml/L for Sigatoka.",
            organicTreatment = "Apply 25 g Pseudomonas fluorescens + Trichoderma viride + 500 g Neem cake per pit at planting.",
            safetyPrecautions = "Do not transport soil or suckers from wilt-affected fields; PHI: 15 days."
        ),
        PathologyRecord(
            id = "path-ginger-1",
            cropId = "crop-ginger",
            cropName = "Ginger",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Rhizome Soft Rot / ಬಾಡು ಕೊಳೆ & Bacterial Wilt",
            scientificName = "Pythium aphanidermatum / Ralstonia solanacearum",
            affectedParts = listOf("Rhizome", "Collar", "Pseudostem"),
            visualSymptoms = "Water-soaked brown discoloration at collar, yellowing of lower leaf tips spreading downwards, pseudostems pull out easily with a gentle tug, foul-smelling soft decay of rhizomes.",
            criticalStages = "SW Monsoon Tillering & Rhizome Bulking (45 - 120 DAS)",
            preventativeSpray = "Plant on 25 cm high raised beds with deep drainage trenches; treat seed rhizomes for 30 mins in Metalaxyl-MZ (1.25g/L) before planting.",
            chemicalTreatment = "Rogue infected clumps immediately and drench soil around surrounding clumps with Metalaxyl-Mancozeb 0.125% (1.25g/L) or Copper Oxychloride 0.25% (2.5g/L).",
            organicTreatment = "Incorporate 2 t/ha Neem Cake + 5 kg Trichoderma harzianum multiplied in 250 kg FYM + bio-solarize beds prior to sowing.",
            safetyPrecautions = "Never walk through waterlogged channels from infected beds to healthy beds; sterilize digging tools."
        ),
        PathologyRecord(
            id = "path-turmeric-1",
            cropId = "crop-turmeric",
            cropName = "Turmeric",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Rhizome Rot & Colletotrichum Leaf Spot",
            scientificName = "Pythium graminicolum / Colletotrichum capsici",
            affectedParts = listOf("Rhizomes", "Leaves"),
            visualSymptoms = "Oblong brown spots with yellow halos on leaves; water-soaked soft brown rot of mother and finger rhizomes.",
            criticalStages = "60 - 130 DAS (Monsoon Humidity)",
            preventativeSpray = "Seed rhizome dip in Mancozeb 3g/L + Trichoderma viride soil application at planting.",
            chemicalTreatment = "Soil drench with Metalaxyl-MZ @ 1.25g/L for rhizome rot; foliar spray Propiconazole 25% EC @ 1ml/L for leaf spot.",
            organicTreatment = "Apply 1 t/ha Neem Cake + 5 kg/ha Trichoderma viride and plant Maize shade rows every 3rd ridge.",
            safetyPrecautions = "Ensure ridge drainage during heavy September rains; PHI: 20 days."
        ),
        PathologyRecord(
            id = "path-sugarcane-1",
            cropId = "crop-sugarcane",
            cropName = "Sugarcane",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Red Rot, Smut & Early Shoot Borer",
            scientificName = "Colletotrichum falcatum / Chilo infuscatellus",
            affectedParts = listOf("Cane Stalk", "Central Spindle"),
            visualSymptoms = "Reddening of internal pith with white transverse patches and sour alcoholic smell; dead-heart in 30–60 day young shoots.",
            criticalStages = "Germination, Tillering (30 - 60 DAS) & Grand Growth",
            preventativeSpray = "Plant Co-86032 setts dipped in Carbendazim 0.1% for 15 mins; trash mulching at 3 DAS.",
            chemicalTreatment = "Drench cane base with Chlorantraniliprole 18.5% SC @ 0.4ml/L at 30 DAS for Early Shoot Borer.",
            organicTreatment = "Release Trichogramma chilonis parasitoid cards (50,000/ha) at 30 & 45 DAS + earthing-up at 45 DAS.",
            safetyPrecautions = "Do not ratoon Red Rot infected fields."
        ),
        PathologyRecord(
            id = "path-chilli-1",
            cropId = "crop-chilli",
            cropName = "Chilli / Byadgi",
            pathogenCategory = "Insect Pest",
            pestOrDiseaseName = "Murda Leaf Curl Complex (Thrips & Mites) + Anthracnose",
            scientificName = "Scirtothrips dorsalis / Polyphagotarsonemus latus",
            affectedParts = listOf("Terminal Leaves", "Flowers", "Pods"),
            visualSymptoms = "Upward boat-shaped leaf curling (Thrips) and downward curling with elongated petioles (Yellow Mites); sunken concentric black rings on ripe pods.",
            criticalStages = "Vegetative Branching, Flowering & Pod Ripening",
            preventativeSpray = "Plant 2 border rows of tall Maize + Marigold trap rows and install 25 Blue/Yellow sticky traps/ha.",
            chemicalTreatment = "Spray Spinetoram 11.7% SC @ 1ml/L for Thrips, Diafenthiuron 50% WP @ 1g/L for Mites, and Azoxystrobin + Tebuconazole @ 1ml/L for Fruit Rot.",
            organicTreatment = "Alternate sprays of Neem Seed Kernel Extract (NSKE 5%) and Lecanicillium lecanii @ 5g/L.",
            safetyPrecautions = "Never mix pyrethroids repeatedly as they trigger mite resurgence; PHI: 10 days."
        ),

        // Preserving path-1 .. path-5 + Ragi, Redgram & Groundnut
        PathologyRecord(
            id = "path-1",
            cropId = "crop-paddy",
            cropName = "Paddy",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Leaf & Neck Blast",
            scientificName = "Magnaporthe oryzae (Pyricularia oryzae)",
            affectedParts = listOf("Leaves", "Nodes", "Panicle Neck"),
            visualSymptoms = "Spindle-shaped or diamond-shaped lesions with gray/white centers and reddish-brown necrotic borders; blackish lesions at the panicle neck causing chaffy grains.",
            criticalStages = "Maximum Tillering & Panicle Emergence (35 - 75 DAS)",
            preventativeSpray = "Seed treatment with Tricyclazole 75 WP @ 2g/kg seed or Pseudomonas fluorescens @ 10g/kg seed.",
            chemicalTreatment = "Foliar spray of Tricyclazole 75% WP @ 0.6 g/L or Isoprothiolane 40% EC @ 1.5 ml/L in 500 L water/ha.",
            organicTreatment = "Foliar spray of Pseudomonas fluorescens liquid formulation @ 5 ml/L + fermented buttermilk (5%). Avoid excessive nitrogen top-dressing.",
            safetyPrecautions = "Wear nitrile gloves and mask during spraying. Pre-Harvest Interval (PHI): 21 days."
        ),
        PathologyRecord(
            id = "path-2",
            cropId = "crop-paddy",
            cropName = "Paddy",
            pathogenCategory = "Insect Pest",
            pestOrDiseaseName = "Yellow Stem Borer",
            scientificName = "Scirpophaga incertulas",
            affectedParts = listOf("Central Shoot", "Stem", "Panicle"),
            visualSymptoms = "Drying of central shoot ('Dead Heart') during vegetative stage that pulls out easily; white chaffy panicles ('White Ear') at reproductive stage; frass inside stem.",
            criticalStages = "Nursery, Active Tillering & Booting Stage",
            preventativeSpray = "Clip seedling leaf tips before transplanting to remove egg masses; install pheromone traps @ 20/ha.",
            chemicalTreatment = "Apply Cartap Hydrochloride 4G @ 20 kg/ha in shallow standing water or spray Chlorantraniliprole 18.5% SC @ 0.3 ml/L.",
            organicTreatment = "Release egg parasitoid Trichogramma japonicum @ 1,00,000/ha thrice at weekly intervals starting 25 DAT; spray Neem Seed Kernel Extract (NSKE 5%).",
            safetyPrecautions = "Do not drain field water for 72 hours after granular application. PHI: 15 days."
        ),
        PathologyRecord(
            id = "path-3",
            cropId = "crop-maize",
            cropName = "Maize",
            pathogenCategory = "Insect Pest",
            pestOrDiseaseName = "Fall Armyworm (FAW)",
            scientificName = "Spodoptera frugiperda",
            affectedParts = listOf("Leaf Whorl", "Tassel", "Developing Cob"),
            visualSymptoms = "Elongated papery windows on young leaves, ragged whorl leaves with moist sawdust-like frass, larvae with inverted 'Y' mark on head and 4 dark spots on 8th abdominal segment.",
            criticalStages = "Early Whorl to Knee-High Stage (10 - 45 DAS)",
            preventativeSpray = "Deep summer ploughing; seed treatment with Cyantraniliprole 19.8% + Thiamethoxam 19.8% FS @ 6 ml/kg seed.",
            chemicalTreatment = "Direct whorl spray of Spinetoram 11.7% SC @ 0.5 ml/L or Emamectin Benzoate 5% SG @ 0.4 g/L.",
            organicTreatment = "Apply Metarhizium anisopliae (Nomuraea rileyi) @ 5 g/L or whorl application of sand + lime (9:1 ratio) + Azadirachtin 1500 ppm @ 5 ml/L.",
            safetyPrecautions = "Direct nozzle into the central leaf whorl during early morning or late evening. PHI: 14 days."
        ),
        PathologyRecord(
            id = "path-4",
            cropId = "crop-cotton",
            cropName = "Cotton",
            pathogenCategory = "Insect Pest",
            pestOrDiseaseName = "Pink Bollworm",
            scientificName = "Pectinophora gossypiella",
            affectedParts = listOf("Flowers", "Squares", "Bolls", "Lint"),
            visualSymptoms = "Rosetted blooms (petals twisted together), premature boll opening, stained lint, pinhole entry marks on green bolls, pink larvae feeding inside seeds.",
            criticalStages = "Flowering to Boll Maturation (50 - 130 DAS)",
            preventativeSpray = "Install Gossyplure pheromone traps @ 5/ha for monitoring and 25/ha for mass trapping from 45 DAS.",
            chemicalTreatment = "Spray Profenofos 50% EC @ 2 ml/L or Thiodicarb 75% WP @ 1.5 g/L at Economic Threshold Level (8 moths/trap/night for 3 consecutive nights).",
            organicTreatment = "Release parasitoid Trichogrammatoidea bactrae @ 1.5 lakh/ha at 60, 70, and 80 DAS + Neem Oil 2% spray.",
            safetyPrecautions = "Avoid synthetic pyrethroids prior to 100 DAS to prevent whitefly resurgence. PHI: 15 days."
        ),
        PathologyRecord(
            id = "path-5",
            cropId = "crop-tomato",
            cropName = "Tomato",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Early Blight (Target Spot)",
            scientificName = "Alternaria solani",
            affectedParts = listOf("Lower Leaves", "Stems", "Calyx", "Fruit"),
            visualSymptoms = "Dark brown circular lesions with concentric 'target-board' rings on older lower leaves, surrounded by yellow halos; sunken leathery spots near fruit stem-end.",
            criticalStages = "Flowering & Fruit Development (35 - 90 DAT)",
            preventativeSpray = "Stake plants to prevent soil splash; prune lower leaves touching the ground; spray Mancozeb 75% WP @ 2 g/L at 30 DAT.",
            chemicalTreatment = "Spray Azoxystrobin 23% SC @ 1 ml/L or Tebuconazole 50% + Trifloxystrobin 25% WG @ 0.6 g/L.",
            organicTreatment = "Foliar application of Trichoderma harzianum @ 10 g/L + Copper Oxychloride (Bordeaux mixture 1%) allowed in regulated organic regimes.",
            safetyPrecautions = "Observe strict 5-day Pre-Harvest Interval (PHI) before picking ripe fruit."
        ),
        PathologyRecord(
            id = "path-ragi-1",
            cropId = "crop-ragi",
            cropName = "Finger Millet / Ragi",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Neck & Finger Blast",
            scientificName = "Pyricularia grisea",
            affectedParts = listOf("Leaves", "Neck Node", "Earhead Fingers"),
            visualSymptoms = "Diamond-shaped grey lesions on leaves; olive-blackening of neck node below earhead causing shriveled chaffy fingers.",
            criticalStages = "50% Earhead Emergence & Milky Stage (65 - 85 DAS)",
            preventativeSpray = "Sow resistant GPU-28 / KMR-632 and treat seed with Pseudomonas fluorescens @ 10g/kg seed.",
            chemicalTreatment = "Spray Tricyclazole 75% WP @ 0.6 g/L or Carbendazim 50% WP @ 1 g/L at 50% earhead emergence.",
            organicTreatment = "Spray Pseudomonas fluorescens @ 10 g/L + avoid excess urea top-dressing.",
            safetyPrecautions = "PHI: 21 days before grain harvest."
        ),
        PathologyRecord(
            id = "path-redgram-1",
            cropId = "crop-redgram",
            cropName = "Redgram / Tur",
            pathogenCategory = "Insect Pest",
            pestOrDiseaseName = "Gram Pod Borer & Fusarium Wilt",
            scientificName = "Helicoverpa armigera / Fusarium udum",
            affectedParts = listOf("Flower Buds", "Pods", "Taproot Xylem"),
            visualSymptoms = "Circular bore holes on tur pods with larva half-inside and half-outside; gradual yellowing and wilting of plant with dark brown xylem streak.",
            criticalStages = "50% Flowering & Pod Filling (85 - 130 DAS)",
            preventativeSpray = "Sow wilt-resistant TS-3R treated with Trichoderma (10g/kg) + install 20 bird perches & 12 pheromone traps/ha.",
            chemicalTreatment = "Spray Chlorantraniliprole 18.5% SC @ 0.3 ml/L or Indoxacarb 14.5% SC @ 0.5 ml/L at pod initiation.",
            organicTreatment = "Spray HaNPV (250 LE/ha) in evening with 0.5% jaggery + NSKE 5% at bud initiation.",
            safetyPrecautions = "PHI: 15 days before harvesting dry pods."
        ),
        PathologyRecord(
            id = "path-groundnut-1",
            cropId = "crop-groundnut",
            cropName = "Groundnut",
            pathogenCategory = "Fungal",
            pestOrDiseaseName = "Tikka Leaf Spot & Collar Rot",
            scientificName = "Cercospora arachidicola / Aspergillus niger",
            affectedParts = listOf("Leaflets", "Seedling Collar"),
            visualSymptoms = "Circular dark brown spots with bright yellow halo on upper leaf surface causing defoliation; black sooty mold at seedling collar.",
            criticalStages = "Pegging & Pod Filling (40 - 75 DAS)",
            preventativeSpray = "Treat kernels with Trichoderma harzianum @ 10g/kg or Tebuconazole 2% DS @ 1.5g/kg kernel.",
            chemicalTreatment = "Spray Hexaconazole 5% EC @ 2 ml/L or Chlorothalonil 75% WP @ 2 g/L at 45 DAS.",
            organicTreatment = "Intercrop with Redgram (8:2), incorporate 500 kg/ha Neem cake, and spray 5% Neem leaf extract.",
            safetyPrecautions = "PHI: 15 days before haulm pulling."
        )
    )

    val defaultNotifications = listOf(
        AdvisoryNotification(
            id = "notif-1",
            title = "Stage Transition: Active Tillering",
            message = "Cauvery Command Block A (MTU-1010) has entered 25 DAS Active Tillering. Drain excess water prior to Neem-Coated Urea split application.",
            category = "Stage Transition",
            severity = "High",
            timestamp = "Today, 07:30 AM",
            plotName = "Cauvery Command Block A",
            isRead = false
        ),
        AdvisoryNotification(
            id = "notif-2",
            title = "Multi-Tier Spice Protection: Koleroga & Soft Rot",
            message = "Malnad Spice & Areca Garden: Pre-monsoon 1% Bordeaux spray for Arecanut/Pepper and raised-bed Trichoderma + Metalaxyl-MZ drench for Ginger soft rot (ಬಾಡು ಕೊಳೆ) recommended.",
            category = "Pathology Alert",
            severity = "High",
            timestamp = "Yesterday, 05:15 PM",
            plotName = "Malnad Spice & Areca Garden",
            isRead = false
        ),
        AdvisoryNotification(
            id = "notif-3",
            title = "APMC Price Benchmark Update",
            message = "Shivamogga APMC Arecanut Modal: ₹47,800/Q; Sirsi Black Pepper: ₹64,900/Q; Kalaburagi GI Tur: ₹9,820/Q (Sample Benchmark Data).",
            category = "Market Update",
            severity = "Normal",
            timestamp = "2 days ago",
            plotName = "Regional Market",
            isRead = true
        ),
        AdvisoryNotification(
            id = "notif-4",
            title = "Micronutrient Advisory",
            message = "Verify Zinc Sulphate basal incorporation record or schedule 0.5% foliar ZnSO4 + 0.25% lime spray if lower leaf bronzing appears.",
            category = "Nutrient Reminder",
            severity = "Info",
            timestamp = "3 days ago",
            plotName = "Cauvery Command Block A",
            isRead = true
        )
    )

    fun evaluateVarietiesWithIntercropProof(
        varietiesToEval: List<VarietyItem>,
        zone: String,
        season: String,
        landholding: String,
        soilType: String,
        waterAvailability: String = "MEDIUM",
        irrigationSource: String = "Borewell / Drip"
    ): List<SuitabilityResult> {
        return varietiesToEval.map { v ->
            val proof = intercropProofsByVarietyId[v.id]
            val cropCategory = proof?.cropCategory
                ?: crops.find { it.id == v.cropId }?.category
                ?: "Cereals & Millets"

            val matchingFactors = mutableListOf<String>()
            val limitingFactors = mutableListOf<String>()

            // 1. Land & Soil Compatibility (0 - 25 pts)
            val isHillShadeCropInDryZone = zone.contains("Dry", ignoreCase = true) &&
                !zone.contains("Malnad", ignoreCase = true) &&
                !zone.contains("Hilly", ignoreCase = true) &&
                !zone.contains("Coastal", ignoreCase = true) &&
                v.id in listOf("var-cauvery-s795", "var-mudigere1", "var-vanilla-planifolia", "var-viswashree")

            val zoneMatch = v.suitableZones.any {
                it.equals(zone, ignoreCase = true) || zone.contains(it.substringBefore(" "), ignoreCase = true)
            }
            val soilMatch = v.soilAffinity.any {
                it.equals(soilType, ignoreCase = true) || soilType.contains(it.substringBefore(" "), ignoreCase = true)
            }
            val landSoilScore = when {
                isHillShadeCropInDryZone -> {
                    limitingFactors.add("Requires high-rainfall Malnad/Hilly shade microclimate (>1500 mm); not recommended for open dry-zone plots")
                    8
                }
                zoneMatch && soilMatch -> {
                    matchingFactors.add("Optimal soil ($soilType) & zone ($zone) match (+25/25)")
                    25
                }
                soilMatch -> {
                    matchingFactors.add("Compatible with $soilType soil (+21/25)")
                    limitingFactors.add("Adaptable to $zone with microclimate/mulch management")
                    21
                }
                zoneMatch -> {
                    matchingFactors.add("Recommended for $zone (+19/25)")
                    limitingFactors.add("Requires organic FYM/raised-bed amendment in $soilType")
                    19
                }
                else -> {
                    limitingFactors.add("Best suited for ${v.soilAffinity.take(2).joinToString("/")} in ${v.suitableZones.firstOrNull() ?: zone}")
                    14
                }
            }

            // 2. Water & Irrigation Compatibility (0 - 25 pts)
            val waterMap = mapOf("LOW" to 1, "MEDIUM" to 2, "HIGH" to 3)
            val reqLevel = waterMap[v.waterRequirementLevel.uppercase()] ?: 2
            var availLevel = waterMap[waterAvailability.uppercase()] ?: 2
            if (irrigationSource.contains("Drip", ignoreCase = true) ||
                irrigationSource.contains("Canal", ignoreCase = true) ||
                irrigationSource.contains("Borewell", ignoreCase = true)
            ) {
                availLevel = maxOf(availLevel, 2)
            }
            val waterMm = proof?.waterRequirementMm ?: 750
            val irrMethod = proof?.recommendedIrrigationMethod ?: "Drip / Conservation Furrow"
            val waterScore = when {
                availLevel >= reqLevel -> {
                    matchingFactors.add("Water budget ($waterMm mm via $irrMethod) satisfied (+24/25)")
                    24
                }
                availLevel + 1 == reqLevel -> {
                    limitingFactors.add("Needs $waterMm mm water; adopt drip + mulching to save 35% irrigation")
                    17
                }
                else -> {
                    limitingFactors.add("High water demand ($waterMm mm) exceeds rainfed/low supply")
                    11
                }
            }

            // 3. Weather, Thermal & Shade Microclimate (0 - 25 pts)
            val seasonMatch = v.suitableSeasons.any {
                it.contains(season.take(4), ignoreCase = true) || season.contains(it.take(4), ignoreCase = true)
            } || v.durationDays >= 300 || cropCategory.contains("Plantation", ignoreCase = true)
            val weatherProofText = proof?.weatherWindowProof ?: "20°C–32°C optimal agronomic thermal & solar regime"
            val weatherScore = when {
                isHillShadeCropInDryZone -> {
                    limitingFactors.add("Thermal & humidity stress in $zone open fields")
                    10
                }
                seasonMatch -> {
                    matchingFactors.add("Weather & canopy window verified: $weatherProofText (+23/25)")
                    23
                }
                else -> {
                    limitingFactors.add("Requires protective irrigation & thermal mulch in $season")
                    17
                }
            }

            // 4. Market Stability & LER Revenue Synergy (0 - 25 pts)
            val ler = proof?.landEquivalentRatio ?: 1.45
            val uplift = proof?.revenueUpliftPercent ?: 35.0
            val totalNet = proof?.totalSystemNetIncomePerHa ?: 145000
            val marketScore = minOf(25, (16 + ((ler - 1.0) * 10).toInt() + if (uplift > 40.0) 3 else 1))
            matchingFactors.add("Intercrop LER ${String.format("%.2f", ler)} boosts net income by +${String.format("%.1f", uplift)}% (₹$totalNet/ha)")

            val totalScore = (landSoilScore + waterScore + weatherScore + marketScore).coerceIn(25, 99)
            val tier = when {
                totalScore >= 82 -> "Highly Suitable"
                totalScore >= 68 -> "Moderately Suitable"
                else -> "Marginal"
            }

            SuitabilityResult(
                variety = v,
                suitabilityPercentage = totalScore,
                zoneScore = landSoilScore,
                seasonScore = weatherScore,
                soilScore = waterScore,
                marketDemandScore = marketScore,
                suitabilityTier = tier,
                cropCategory = cropCategory,
                landSoilScore = landSoilScore,
                waterScore = waterScore,
                weatherScore = weatherScore,
                marketScore = marketScore,
                matchingFactors = matchingFactors,
                limitingFactors = limitingFactors,
                intercropSystemName = proof?.intercropSystemName ?: "Multi-Crop Companion System",
                companionCropsList = proof?.companionCropsList ?: listOf("Inter-row short-duration pulse (+40 kg N/ha)"),
                landEquivalentRatio = ler,
                waterRequirementMm = waterMm,
                recommendedIrrigationMethod = irrMethod,
                weatherWindowProof = weatherProofText,
                soloCostPerHa = proof?.soloCostPerHa ?: 60000,
                soloGrossPerHa = proof?.soloGrossPerHa ?: 160000,
                soloNetIncomePerHa = proof?.soloNetIncomePerHa ?: 100000,
                intercropNetBonusPerHa = proof?.intercropNetBonusPerHa ?: 45000,
                totalSystemNetIncomePerHa = totalNet,
                revenueUpliftPercent = uplift,
                scientificProofCitation = proof?.scientificProofCitation
                    ?: "ICAR / UAS Bengaluru Package of Practices for Mixed & Intercropping Systems."
            )
        }.sortedByDescending { it.suitabilityPercentage }
    }

    fun generateBlueprintForVariety(
        plotId: String,
        variety: VarietyItem,
        sowingDate: String
    ): CultivationBlueprint {
        val dur = variety.durationDays
        val proof = intercropProofsByVarietyId[variety.id]
        val intercropLabel = proof?.intercropSystemName ?: "Companion Intercropping System"
        val stages = listOf(
            CultivationStageTask(
                stageOrder = 1,
                stageName = "Seed/Rhizome Treatment & Raised-Bed / Trench Prep",
                startDas = 0,
                endDas = 15,
                scheduledDateRange = "Day 0 - Day 15",
                status = "Completed",
                primaryObjective = "Eliminate seed/soil-borne pathogens and establish ${variety.spacingCm} layout with drainage.",
                agronomicTasks = listOf(
                    "Treat seed/planting material (${variety.seedRateKgHa}) with Trichoderma harzianum @ 10g/kg or recommended fungicide.",
                    "Incorporate 10-25 t/ha well-decomposed FYM + Neem Cake into beds/trenches.",
                    "Lay out companion intercrop rows for: $intercropLabel."
                ),
                irrigationTarget = proof?.recommendedIrrigationMethod ?: "Maintain moist seedbed without waterlogging",
                executionNotes = "Basal bio-shield and intercrop layout verified."
            ),
            CultivationStageTask(
                stageOrder = 2,
                stageName = "Main Crop Establishment & Companion Tier Sowing",
                startDas = 16,
                endDas = 30,
                scheduledDateRange = "Day 16 - Day 30",
                status = "Completed",
                primaryObjective = "Achieve uniform plant stand and establish companion intercrop tier.",
                agronomicTasks = listOf(
                    "Maintain row-to-row and plant-to-plant spacing of ${variety.spacingCm}.",
                    "Sow/plant companion tier: ${proof?.companionCropsList?.firstOrNull() ?: "Short-duration pulse/spice companion"}.",
                    "Complete gap filling within 10-12 days to ensure 100% canopy & LER ${proof?.landEquivalentRatio ?: 1.45} target."
                ),
                irrigationTarget = "Light life-saving irrigation at 3-4 day intervals",
                executionNotes = "Stand establishment > 96%."
            ),
            CultivationStageTask(
                stageOrder = 3,
                stageName = "Vegetative Growth & Split-1 Top Dressing",
                startDas = 31,
                endDas = (dur * 0.42).toInt(),
                scheduledDateRange = "Day 31 - Day ${(dur * 0.42).toInt()}",
                status = "Due",
                primaryObjective = "Maximize vegetative vigour, mulch conservation, and weed suppression.",
                agronomicTasks = listOf(
                    "Perform inter-row weeding/mulching and earthing-up before fertilizer application.",
                    "Apply 1st split Nitrogen / Fertigation dose and install pheromone/sticky traps.",
                    "Scout collar & lower leaves for early disease symptoms (${variety.resistanceProfile})."
                ),
                irrigationTarget = "Maintain 50-60% available soil moisture; zero water stagnation in trenches",
                executionNotes = ""
            ),
            CultivationStageTask(
                stageOrder = 4,
                stageName = "Canopy Management & Companion Intercrop Harvest / Mulching",
                startDas = (dur * 0.42).toInt() + 1,
                endDas = (dur * 0.62).toInt(),
                scheduledDateRange = "Day ${(dur * 0.42).toInt() + 1} - Day ${(dur * 0.62).toInt()}",
                status = "Upcoming",
                primaryObjective = "Harvest short-duration companion tier or regulate shade & apply Split-2 nutrition.",
                agronomicTasks = listOf(
                    "Harvest short-duration pulse/vegetable intercrop pods and incorporate haulms as nitrogen-rich green mulch.",
                    "Apply 2nd split of Nitrogen + Potash (MOP) + Micronutrient foliar spray (Zinc + Boron).",
                    "Apply prophylactic Bordeaux / Trichoderma drench if monsoon humidity exceeds 80%."
                ),
                irrigationTarget = "Critical moisture stage — avoid water stress during bud/panicle differentiation",
                executionNotes = ""
            ),
            CultivationStageTask(
                stageOrder = 5,
                stageName = "Flowering, Pollination & Spike / Boll / Rhizome Initiation",
                startDas = (dur * 0.62).toInt() + 1,
                endDas = (dur * 0.78).toInt(),
                scheduledDateRange = "Day ${(dur * 0.62).toInt() + 1} - Day ${(dur * 0.78).toInt()}",
                status = "Upcoming",
                primaryObjective = "Protect reproductive flowers/spikes/rhizomes and maximize sink capacity.",
                agronomicTasks = listOf(
                    "Avoid spraying broad-spectrum insecticides during peak morning pollination hours.",
                    "Monitor closely for key pests and diseases affecting ${variety.cropName}.",
                    "Foliar spray of 1% KNO3 or 0.5% SOP to enhance flower retention and filling."
                ),
                irrigationTarget = "Maintain uniform root-zone moisture (${proof?.waterRequirementMm ?: 750} mm total budget)",
                executionNotes = ""
            ),
            CultivationStageTask(
                stageOrder = 6,
                stageName = "Grain / Capsule / Fruit / Rhizome Filling & Maturation",
                startDas = (dur * 0.78).toInt() + 1,
                endDas = dur - 10,
                scheduledDateRange = "Day ${(dur * 0.78).toInt() + 1} - Day ${dur - 10}",
                status = "Upcoming",
                primaryObjective = "Prevent late-season lodging, rot, and pod/capsule shattering.",
                agronomicTasks = listOf(
                    "Inspect field for late-stage bollworms, pod borers, or capsule/fruit rot.",
                    "Gradually taper off irrigation as produce reaches physiological maturity.",
                    "Prepare clean drying tarpaulins, curing floor, and moisture meter."
                ),
                irrigationTarget = "Terminal irrigation 12-15 days prior to harvest",
                executionNotes = ""
            ),
            CultivationStageTask(
                stageOrder = 7,
                stageName = "Harvesting, Curing, Grading & APMC Marketing",
                startDas = dur - 9,
                endDas = dur,
                scheduledDateRange = "Day ${dur - 9} - Day $dur",
                status = "Upcoming",
                primaryObjective = "Harvest at optimal moisture to realize ₹${proof?.totalSystemNetIncomePerHa ?: 145000}/ha combined net income.",
                agronomicTasks = listOf(
                    "Harvest when >85% of produce reaches physiological maturity (${variety.potentialYieldQHa} Q/ha solo potential).",
                    "Sun-dry / cure produce to safe moisture level and grade to FAQ standards.",
                    "Compare live APMC Modal vs Min-Max spread in Market Intelligence before dispatch."
                ),
                irrigationTarget = "Dry field condition required for mechanical or manual harvest",
                executionNotes = ""
            )
        )

        return CultivationBlueprint(
            id = "bp-${variety.id}",
            plotId = plotId,
            varietyId = variety.id,
            cropName = variety.cropName,
            varietyName = variety.varietyName,
            sowingDate = sowingDate,
            estimatedHarvestDate = "Day $dur Post-Sowing",
            totalDurationDays = dur,
            currentStage = "Vegetative Growth & Split-1 Top Dressing",
            progressPercentage = 0.35f,
            stages = stages
        )
    }
}
