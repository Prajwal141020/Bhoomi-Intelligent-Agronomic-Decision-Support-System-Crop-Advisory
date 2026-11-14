-- Bhoomi: Intelligent Agronomic Decision Support System & Crop Advisory
-- Database Schema: PostgreSQL 14+
-- Aligned with Bhoomi Functional Module Architecture (Phase-I)

CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- 1. Users / Farmers
CREATE TABLE IF NOT EXISTS users (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    full_name VARCHAR(120) NOT NULL,
    phone_number VARCHAR(15) UNIQUE NOT NULL,
    email VARCHAR(120) UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    geographic_zone VARCHAR(100) NOT NULL,
    landholding_scale VARCHAR(50) NOT NULL CHECK (landholding_scale IN ('Marginal (<1 ha)', 'Small (1-2 ha)', 'Semi-medium (2-4 ha)', 'Medium (4-10 ha)', 'Large (>10 ha)')),
    state VARCHAR(80) NOT NULL,
    district VARCHAR(80) NOT NULL,
    preferred_language VARCHAR(30) DEFAULT 'en',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 2. Farms and Plots (Supports geographic tagging and longitudinal management)
CREATE TABLE IF NOT EXISTS plots (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    plot_name VARCHAR(100) NOT NULL,
    survey_number VARCHAR(80),
    area_hectares NUMERIC(6, 2) NOT NULL CHECK (area_hectares > 0),
    soil_type VARCHAR(60) NOT NULL,
    irrigation_source VARCHAR(60) NOT NULL,
    latitude NUMERIC(10, 7),
    longitude NUMERIC(10, 7),
    active_crop_name VARCHAR(100),
    active_variety_name VARCHAR(100),
    current_stage VARCHAR(100),
    sowing_date DATE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 3. Longitudinal Plot Cultivation History
CREATE TABLE IF NOT EXISTS plot_cultivation_history (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    plot_id UUID NOT NULL REFERENCES plots(id) ON DELETE CASCADE,
    past_crop_name VARCHAR(100) NOT NULL,
    variety_name VARCHAR(100),
    seasonal_cycle VARCHAR(50) NOT NULL,
    year_cultivated INT NOT NULL,
    yield_realized_q_ha NUMERIC(6, 2),
    pest_outbreaks_recorded TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 4. Crops Catalog
CREATE TABLE IF NOT EXISTS crops (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    crop_name VARCHAR(80) NOT NULL UNIQUE,
    scientific_name VARCHAR(120),
    crop_category VARCHAR(60) NOT NULL,
    default_duration_days INT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 5. Varieties & Academic Package of Practices
CREATE TABLE IF NOT EXISTS varieties (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    crop_id UUID NOT NULL REFERENCES crops(id) ON DELETE CASCADE,
    variety_name VARCHAR(100) NOT NULL,
    breeder_institution VARCHAR(150),
    duration_days INT NOT NULL,
    potential_yield_q_ha NUMERIC(6, 2) NOT NULL,
    seasonal_suitability VARCHAR(100) NOT NULL,
    recommended_zones TEXT NOT NULL,
    soil_affinity TEXT NOT NULL,
    water_requirement VARCHAR(50),
    disease_resistance_profile TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 6. Longitudinal Market Price Dynamics & Regional Demand Data
CREATE TABLE IF NOT EXISTS market_price_observations (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    crop_id UUID NOT NULL REFERENCES crops(id) ON DELETE CASCADE,
    variety_id UUID REFERENCES varieties(id) ON DELETE SET NULL,
    market_center_mandi VARCHAR(120) NOT NULL,
    state VARCHAR(80) NOT NULL,
    observation_month VARCHAR(20) NOT NULL,
    observation_year INT NOT NULL,
    seasonal_cycle VARCHAR(40) NOT NULL,
    modal_price_per_quintal NUMERIC(8, 2) NOT NULL,
    min_price_per_quintal NUMERIC(8, 2) NOT NULL,
    max_price_per_quintal NUMERIC(8, 2) NOT NULL,
    monthly_arrivals_metric_ton NUMERIC(10, 2),
    demand_index_score NUMERIC(4, 2) CHECK (demand_index_score BETWEEN 0 AND 100),
    is_sample_data BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 7. Cultivation Blueprints (Chronological lifecycle generated relative to Sowing Date)
CREATE TABLE IF NOT EXISTS cultivation_blueprints (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    plot_id UUID NOT NULL REFERENCES plots(id) ON DELETE CASCADE,
    crop_id UUID NOT NULL REFERENCES crops(id),
    variety_id UUID NOT NULL REFERENCES varieties(id),
    sowing_date DATE NOT NULL,
    estimated_harvest_date DATE NOT NULL,
    current_growth_stage VARCHAR(100) NOT NULL,
    overall_status VARCHAR(40) DEFAULT 'ACTIVE' CHECK (overall_status IN ('PLANNED', 'ACTIVE', 'COMPLETED', 'ARCHIVED')),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 8. Cultivation Lifecycle Tasks
CREATE TABLE IF NOT EXISTS cultivation_tasks (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    blueprint_id UUID NOT NULL REFERENCES cultivation_blueprints(id) ON DELETE CASCADE,
    stage_order INT NOT NULL,
    stage_name VARCHAR(100) NOT NULL,
    task_title VARCHAR(150) NOT NULL,
    technical_description TEXT NOT NULL,
    days_after_sowing INT NOT NULL,
    scheduled_date DATE NOT NULL,
    category VARCHAR(60) NOT NULL CHECK (category IN ('Soil Conditioning', 'Sowing', 'Nutrient Scheduling', 'Irrigation & Maintenance', 'Pathology Mitigation', 'Harvest Intervention')),
    status VARCHAR(30) DEFAULT 'Upcoming' CHECK (status IN ('Upcoming', 'Due', 'Completed')),
    completed_at TIMESTAMP WITH TIME ZONE,
    cultivator_notes TEXT
);

-- 9. Precision Nutrient Schedules (Chemical and Organic split dosage protocols)
CREATE TABLE IF NOT EXISTS nutrient_schedules (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    variety_id UUID NOT NULL REFERENCES varieties(id) ON DELETE CASCADE,
    growth_stage VARCHAR(100) NOT NULL,
    days_after_sowing INT NOT NULL,
    nutrient_type VARCHAR(40) NOT NULL CHECK (nutrient_type IN ('Chemical', 'Organic')),
    fertilizer_or_input_name VARCHAR(120) NOT NULL,
    macronutrient_split VARCHAR(50), -- e.g. 'N:P:K 50:0:0' or 'Basal Organic'
    calibrated_dosage VARCHAR(100) NOT NULL, -- e.g. '45 kg Urea / ha'
    application_timing VARCHAR(100) NOT NULL,
    application_method VARCHAR(80) NOT NULL,
    agronomic_instructions TEXT NOT NULL
);

-- 10. Pathological Mitigation & Diagnostic Repository
CREATE TABLE IF NOT EXISTS pathology_catalog (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    crop_id UUID NOT NULL REFERENCES crops(id) ON DELETE CASCADE,
    pest_or_disease_name VARCHAR(120) NOT NULL,
    pathogen_category VARCHAR(60) NOT NULL CHECK (pathogen_category IN ('Fungal Blight', 'Bacterial Infection', 'Viral Disease', 'Insect Pest Infestation')),
    visual_symptoms TEXT NOT NULL,
    critical_stages_vulnerable VARCHAR(120) NOT NULL,
    preventative_spray_schedule TEXT NOT NULL,
    chemical_treatment_plan TEXT NOT NULL,
    organic_treatment_plan TEXT NOT NULL,
    agronomic_safety_precautions TEXT NOT NULL
);

-- 11. Automated Advisory & Notifications
CREATE TABLE IF NOT EXISTS notifications (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    title VARCHAR(150) NOT NULL,
    message TEXT NOT NULL,
    category VARCHAR(60) NOT NULL CHECK (category IN ('Cultivation Blueprint', 'Nutrient Schedule', 'Pathology Alert', 'Market Intelligence', 'System Advisory')),
    is_read BOOLEAN DEFAULT FALSE,
    action_route VARCHAR(80),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Performance indices
CREATE INDEX IF NOT EXISTS idx_plots_user_id ON plots(user_id);
CREATE INDEX IF NOT EXISTS idx_market_crop_zone ON market_price_observations(crop_id, seasonal_cycle);
CREATE INDEX IF NOT EXISTS idx_blueprints_plot ON cultivation_blueprints(plot_id);
CREATE INDEX IF NOT EXISTS idx_tasks_blueprint ON cultivation_tasks(blueprint_id);
CREATE INDEX IF NOT EXISTS idx_nutrients_variety ON nutrient_schedules(variety_id);
CREATE INDEX IF NOT EXISTS idx_pathology_crop ON pathology_catalog(crop_id);
CREATE INDEX IF NOT EXISTS idx_notifications_user ON notifications(user_id, is_read);
