-- Bhoomi: Intelligent Agronomic Decision Support System & Crop Advisory
-- Seed Data: Sample & Demonstration Records
-- NOTE: All data herein is designated as "Sample/Demonstration Data" for development, testing, and evaluation.

-- 1. Insert Base Crops
INSERT INTO crops (id, crop_name, scientific_name, crop_category, default_duration_days) VALUES
('11111111-1111-1111-1111-111111111101', 'Paddy (Rice)', 'Oryza sativa', 'Cereal', 130),
('11111111-1111-1111-1111-111111111102', 'Maize (Corn)', 'Zea mays', 'Cereal', 105),
('11111111-1111-1111-1111-111111111103', 'Cotton', 'Gossypium hirsutum', 'Commercial Fiber', 160),
('11111111-1111-1111-1111-111111111104', 'Tomato', 'Solanum lycopersicum', 'Horticulture / Vegetable', 120),
('11111111-1111-1111-1111-111111111105', 'Groundnut (Peanut)', 'Arachis hypogaea', 'Oilseed', 115)
ON CONFLICT (crop_name) DO NOTHING;

-- 2. Insert Academic Crop Varieties
INSERT INTO varieties (id, crop_id, variety_name, breeder_institution, duration_days, potential_yield_q_ha, seasonal_suitability, recommended_zones, soil_affinity, water_requirement, disease_resistance_profile) VALUES
('22222222-2222-2222-2222-222222222201', '11111111-1111-1111-1111-111111111101', 'MTU-1010 (Cottondora Sannalu)', 'ANGRAU Regional Agricultural Research Station', 125, 55.0, 'Kharif / Rabi', 'Southern Dry Zone, Eastern Coastal Zone, Central Plateau', 'Clay Loam, Alluvial, Red Sandy Loam', 'High (1200-1400 mm)', 'Moderately resistant to blast; tolerant to lodging'),
('22222222-2222-2222-2222-222222222202', '11111111-1111-1111-1111-111111111101', 'BPT-5204 (Samba Mahsuri)', 'Acharya N.G. Ranga Agricultural University', 145, 60.0, 'Kharif', 'Southern Dry Zone, Northern Transition Zone', 'Heavy Black Clay, Alluvial soils', 'High (1300-1500 mm)', 'Susceptible to BPH; premium grain quality and high market demand'),
('22222222-2222-2222-2222-222222222203', '11111111-1111-1111-1111-111111111102', 'Pioneer-30R07 Hybrid', 'Pioneer Agriscience / Certified Trial', 105, 75.0, 'Kharif / Rabi', 'Southern Dry Zone, Central Plateau, Western Semi-Arid', 'Well-drained Sandy Loam to Black Cotton', 'Medium (500-600 mm)', 'High cob weight; tolerant to charcoal rot'),
('22222222-2222-2222-2222-222222222204', '11111111-1111-1111-1111-111111111103', 'RCH-2 Bt Cotton', 'Rasi Seeds / ICAR Coordinated Trial', 160, 28.0, 'Kharif', 'Central Plateau, Southern Dry Zone, Western Coastal Zone', 'Deep Black Soil, Well-aerated Loam', 'Medium-High (650-800 mm)', 'Bollworm protection via Cry1Ac; requires sucking pest monitoring'),
('22222222-2222-2222-2222-222222222205', '11111111-1111-1111-1111-111111111104', 'Arka Rakshak F1 Hybrid', 'ICAR - Indian Institute of Horticultural Research', 120, 80.0, 'Kharif / Rabi / Zaid', 'Southern Dry Zone, Central Plateau, Western Semi-Arid', 'Well-drained Sandy Loam with organic matter', 'Medium (600 mm with Drip)', 'Triple disease resistance to ToLCV, Early Blight, and Bacterial Wilt'),
('22222222-2222-2222-2222-222222222206', '11111111-1111-1111-1111-111111111105', 'Kadiri-6 (K-6)', 'Agricultural Research Station Kadiri', 110, 32.0, 'Kharif / Zaid', 'Southern Dry Zone, Rainfed Red Soils', 'Light Sandy Loam, Red Chalkas', 'Low-Medium (400-500 mm)', 'Tolerant to drought spells; uniform pod maturity')
ON CONFLICT (id) DO NOTHING;

-- 3. Insert Longitudinal Market Dynamics (Explicitly tagged as is_sample_data = TRUE)
INSERT INTO market_price_observations (crop_id, variety_id, market_center_mandi, state, observation_month, observation_year, seasonal_cycle, modal_price_per_quintal, min_price_per_quintal, max_price_per_quintal, monthly_arrivals_metric_ton, demand_index_score, is_sample_data) VALUES
('11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222201', 'Raichur APMC', 'Karnataka', 'June', 2025, 'Kharif', 2450.00, 2180.00, 2600.00, 4800.00, 78.50, TRUE),
('11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222201', 'Raichur APMC', 'Karnataka', 'July', 2025, 'Kharif', 2520.00, 2250.00, 2700.00, 3900.00, 81.20, TRUE),
('11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222201', 'Raichur APMC', 'Karnataka', 'August', 2025, 'Kharif', 2610.00, 2300.00, 2780.00, 3100.00, 84.00, TRUE),
('11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222201', 'Raichur APMC', 'Karnataka', 'September', 2025, 'Kharif', 2580.00, 2270.00, 2720.00, 4200.00, 79.00, TRUE),
('11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222202', 'Kurnool APMC', 'Andhra Pradesh', 'August', 2025, 'Kharif', 3150.00, 2800.00, 3450.00, 5200.00, 92.50, TRUE),
('11111111-1111-1111-1111-111111111101', '22222222-2222-2222-2222-222222222202', 'Kurnool APMC', 'Andhra Pradesh', 'September', 2025, 'Kharif', 3280.00, 2900.00, 3550.00, 4800.00, 94.00, TRUE),
('11111111-1111-1111-1111-111111111102', '22222222-2222-2222-2222-222222222203', 'Davangere APMC', 'Karnataka', 'August', 2025, 'Kharif', 2280.00, 1950.00, 2400.00, 6100.00, 76.00, TRUE),
('11111111-1111-1111-1111-111111111102', '22222222-2222-2222-2222-222222222203', 'Davangere APMC', 'Karnataka', 'September', 2025, 'Kharif', 2340.00, 2020.00, 2480.00, 5800.00, 78.40, TRUE),
('11111111-1111-1111-1111-111111111103', '22222222-2222-2222-2222-222222222204', 'Warangal APMC', 'Telangana', 'September', 2025, 'Kharif', 7350.00, 6800.00, 7800.00, 8200.00, 88.00, TRUE),
('11111111-1111-1111-1111-111111111104', '22222222-2222-2222-2222-222222222205', 'Kolar APMC', 'Karnataka', 'September', 2025, 'Kharif', 1850.00, 1200.00, 2600.00, 11400.00, 71.00, TRUE),
('11111111-1111-1111-1111-111111111105', '22222222-2222-2222-2222-222222222206', 'Anantapur APMC', 'Andhra Pradesh', 'September', 2025, 'Kharif', 6600.00, 5900.00, 7100.00, 3600.00, 82.50, TRUE)
ON CONFLICT DO NOTHING;

-- 4. Precision Nutrient Schedules (Chemical and Organic split dosage)
INSERT INTO nutrient_schedules (variety_id, growth_stage, days_after_sowing, nutrient_type, fertilizer_or_input_name, macronutrient_split, calibrated_dosage, application_timing, application_method, agronomic_instructions) VALUES
-- Paddy (MTU-1010) Chemical
('22222222-2222-2222-2222-222222222201', 'Basal / Land Preparation', 0, 'Chemical', 'DAP (Di-ammonium Phosphate) + MOP', 'N:P:K 18:46:60', '100 kg DAP + 50 kg MOP / ha', 'At final puddling / transplanting day', 'Broadcasting in puddled soil', 'Incorporate into the top 5 cm soil layer prior to final levelling.'),
('22222222-2222-2222-2222-222222222201', 'Active Tillering Stage', 25, 'Chemical', 'Neem Coated Urea + Zinc Sulphate', 'N:Zn 40:0 + 21% Zn', '65 kg Urea + 25 kg ZnSO4 / ha', '25-28 Days After Sowing (DAS)', 'Top dressing with drained water', 'Drain standing water to a thin film before application; re-flood after 24 hours.'),
('22222222-2222-2222-2222-222222222201', 'Panicle Initiation Stage', 55, 'Chemical', 'Neem Coated Urea + MOP', 'N:K 30:0:25', '50 kg Urea + 25 kg MOP / ha', '55-60 DAS (Jointing to Booting)', 'Even surface top dressing', 'Crucial for spikelet fertility and grain filling; maintain 3 cm standing water.'),
-- Paddy (MTU-1010) Organic
('22222222-2222-2222-2222-222222222201', 'Soil Conditioning', 0, 'Organic', 'Well-decomposed Farm Yard Manure (FYM)', 'Organic Carbon & Microbial Matrix', '10 tonnes / ha', '15 days before nursery or puddling', 'Even broadcasting & disk harrow incorporation', 'Improves soil water retention and promotes indigenous mycorrhizae.'),
('22222222-2222-2222-2222-222222222201', 'Seedling Treatment', 1, 'Organic', 'Azospirillum & PSB Biofertilizer slurry', 'Bio-N & Bio-P solubilizer', '2.5 kg each / ha roots dip', 'During transplanting', 'Root dipping for 30 minutes', 'Enhances root elongation and initial phosphorus uptake without chemical burn.'),
('22222222-2222-2222-2222-222222222201', 'Vegetative Flush', 35, 'Organic', 'Fermented Jeevamrit slurry', 'Enzymatic Bio-stimulant', '500 litres / ha', '35 DAS', 'Irrigation canal blending or drenching', 'Apply during cloudy morning or evening to preserve living microbial strains.'),
-- Tomato (Arka Rakshak) Chemical & Organic
('22222222-2222-2222-2222-222222222205', 'Basal Bed Preparation', 0, 'Chemical', 'Single Super Phosphate (SSP) + MOP', 'P:K 0:50:50', '250 kg SSP + 60 kg MOP / ha', 'During raised bed formation', 'Band placement 5 cm below seedling line', 'Supports robust root spread and early mycorrhizal establishment.'),
('22222222-2222-2222-2222-222222222205', 'Vegetative Branching', 20, 'Chemical', 'Water Soluble 19:19:19 + Micronutrient Chelate', 'N:P:K 19:19:19 + Fe,Mn,Zn,B', '5 kg / ha via Fertigation', '20-25 DAS', 'Drip Fertigation (twice weekly split)', 'Maintain electrical conductivity (EC) between 1.2 to 1.6 mS/cm.'),
('22222222-2222-2222-2222-222222222205', 'Flowering & Fruit Setting', 45, 'Chemical', 'Calcium Nitrate + Boron', 'Ca:B 18:0:0 + 1.5% B', '10 kg Calcium Nitrate + 1 kg Solubor / ha', '45-50 DAS', 'Foliar Spray & Fertigation', 'Prevents Blossom End Rot (BER) and minimizes flower abscission.')
ON CONFLICT DO NOTHING;

-- 5. Pathological Mitigation & Diagnostic Repository
INSERT INTO pathology_catalog (crop_id, pest_or_disease_name, pathogen_category, visual_symptoms, critical_stages_vulnerable, preventative_spray_schedule, chemical_treatment_plan, organic_treatment_plan, agronomic_safety_precautions) VALUES
('11111111-1111-1111-1111-111111111101', 'Rice Blast (Magnaporthe oryzae)', 'Fungal Blight', 'Spindle-shaped elliptical lesions with gray-white centers and dark brown margins on leaf blades; brownish-black rotting on panicle neck joints.', 'Tillering and Panicle Emergence', 'Prophylactic spray during high relative humidity (>90%) with Tricyclazole 75% WP @ 0.6 g/L water.', 'Tricyclazole 75% WP @ 120 g/acre or Isoprothiolane 40% EC @ 300 mL/acre in 200 L water.', 'Foliar spray of Pseudomonas fluorescens (20 g/L) or 5% Neem Seed Kernel Extract (NSKE).', 'Avoid excess split doses of chemical nitrogen; maintain field drainage if water stagnant.'),
('11111111-1111-1111-1111-111111111101', 'Yellow Stem Borer (Scirpophaga incertulas)', 'Insect Pest Infestation', 'Dead hearts at active vegetative stage (central shoots turn yellow and dry up); white ears at reproductive stage devoid of grain.', 'Active Tillering and Flowering', 'Install 4 pheromone traps/acre at 20 DAS for surveillance; release Trichogramma chilonis egg parasitoids.', 'Cartap Hydrochloride 4G granules @ 10 kg/acre in root zone or Chlorantraniliprole 18.5% SC @ 60 mL/acre.', 'Spray Neem Oil 1500 ppm @ 3 mL/L water; light traps during peak adult flight.', 'Observe 15-day pre-harvest interval (PHI) for granular organophosphates; wear protective mask.'),
('11111111-1111-1111-1111-111111111102', 'Fall Armyworm (Spodoptera frugiperda)', 'Insect Pest Infestation', 'Pinholes and ragged windows on unfurling leaves; heavy frass (sawdust-like excreta) lodged in the central whorl.', 'V2 to V8 Vegetative Whorl Stage', 'Clean cultivation and intercropping with cowpea; scout 20 consecutive plants in 5 field locations.', 'Emamectin Benzoate 5% SG @ 80 g/acre or Spinetoram 11.7% SC @ 100 mL/acre directed inside leaf whorls.', 'Whirl application of Beauveria bassiana (1x10^8 CFU/g) @ 5 g/L or application of sand-lime mixture.', 'Spray early morning or late dusk when larvae feed actively in whorls.'),
('11111111-1111-1111-1111-111111111104', 'Tomato Early Blight (Alternaria solani)', 'Fungal Blight', 'Concentric dark target-board rings on lower older foliage; yellow chlorotic halos around lesions; stem girdling near soil line.', 'Vegetative to Fruit Development', 'Stake plants to avoid lower leaf ground contact; preventative spray with Copper Oxychloride 50% WP @ 2.5 g/L.', 'Azoxystrobin 18.2% + Difenoconazole 11.4% SC @ 200 mL/acre or Mancozeb 75% WP @ 500 g/acre.', 'Trichoderma viride root drenching @ 10 g/L and fermented sour butter milk spray (2% solution).', 'Remove and burn infected lower foliage; avoid overhead sprinkler irrigation.')
ON CONFLICT DO NOTHING;
