# Bhoomi: Intelligent Agronomic Decision Support System & Crop Advisory

> **Bhoomi** is a cloud-integrated mobile agricultural advisory framework designed to empower cultivators with market-driven variety selection based on seasonal profitability and an integrated, stage-specific agricultural cultivation blueprint.

---

## 1. Project Overview & Problem Addressed

Traditional agricultural planning is frequently conducted in the absence of structured wholesale price analysis or seasonal demand forecasting, leading directly to market gluts, unremunerative price realizations, and severe financial vulnerability for smallholder farmers. Furthermore, after sowing, cultivators often lack a scientific, stage-specific cultivation protocol detailing soil conditioning, scheduled split fertilizer dosages, maintenance intervals, and pathology mitigation.

**Bhoomi** synthesizes longitudinal market dynamics with authenticated university packages of practices into an actionable, unified mobile decision support framework.

---

## 2. Core Functional Modules (Phase-I Scope)

1. **User Authentication & Farm Profiling**
   - Secure cultivator authentication and identity management.
   - Farm plot geographic tagging (GPS coordinates, survey numbers, soil types, and irrigation sources).
   - Longitudinal maintenance of plot-specific cultivation histories and landholding scales (Marginal, Small, Semi-medium, Medium, Large).

2. **Market Analysis & Suitability Engine**
   - Benchmarking longitudinal wholesale commodity prices (Modal, Min, Max per quintal) across APMC mandis.
   - Regional commodity demand indices and seasonal viability analysis.
   - Dynamic suitability scoring (%) matching agro-climatic zones, seasonal cycles (Kharif, Rabi, Zaid), and soil affinities.

3. **Crop & Variety Selection Workflow**
   - Structured flow: Cultivator Parameters → Market Intelligence & Suitability Evaluation → Recommended Varieties → Selection → Cultivation Blueprint Generation.

4. **Holistic Cultivation Blueprint Generator**
   - Stage-by-stage chronological crop lifecycle dynamically calculated relative to the farmer's **Sowing Date**:
     - *Stage 1*: Soil Conditioning & Land Preparation
     - *Stage 2*: Sowing & Seed Bed Management
     - *Stage 3*: Basal Nutrient & Early Care
     - *Stage 4*: Active Vegetative Maintenance & Tillering
     - *Stage 5*: Precision Top-Dressing & Split Dosages
     - *Stage 6*: Panicle Initiation & Pathology Surveillance
     - *Stage 7*: Physiological Ripening & Harvest Intervention
   - Interactive task tracking with status: `Upcoming`, `Due`, and `Completed`.

5. **Precision Nutrient Scheduling Module**
   - Calibrated chemical NPK split-dosage schedules and organic bio-fertilizer protocols.
   - Aligned directly with phenological crop growth stages and days after sowing (DAS).
   - Clear indicators when verified advisory data is unavailable.

6. **Pathological Mitigation & Diagnostic Module**
   - Visual symptom-based identification keys for fungal blights, bacterial infections, and insect pests.
   - Preventative spraying calendars with safety intervals (PHI).
   - Both chemical treatment plans and organic/biological protocols (Trichoderma, Neem oil, Pseudomonas).
   - AI-assisted visual diagnostic assistant with clear non-guarantee disclosures.

7. **Automated Advisory & Notification Architecture**
   - Push advisory notifications for urgent field tasks, high-risk disease weather alerts, and wholesale mandi price trends.

---

## 3. Bharat-VISTAAR AI Integration — Phase II Status

> [!IMPORTANT]
> **Status: Phase-II Staging Architecture Only**
> As explicitly designated in the project synopsis, integration with the sovereign **Bharat-VISTAAR AI** digital public infrastructure is a **Phase-II deliverable**. Bhoomi does **NOT** claim live sovereign connectivity in Phase-I.
>
> An architectural staging adapter and schema boundary have been deployed to support future conversational multilingual voice queries, RAG pipelines over agricultural university packages, and Agri-Stack core registry synchronization.

---

## 4. Technical Architecture

| Component | Technology | Role |
| :--- | :--- | :--- |
| **Mobile Frontend** | Kotlin, Jetpack Compose, Material Design 3 | Native Android client for field-level cultivator interaction and offline rendering |
| **Local Persistence** | Android Room Database, KSP, Kotlin Flow | Offline-first caching of profiles, plots, tasks, and notifications |
| **Network Transport** | Retrofit 2, OkHttp 4, Moshi Kotlin | Asynchronous RESTful API communication with token auth |
| **Backend Runtime** | Node.js, Express.js | Modular REST services, business logic, suitability calculation |
| **Data Architecture** | PostgreSQL 14+ | Relational modeling for users, farms, crops, varieties, and market observations |
| **AI Integration** | Bharat-VISTAAR AI Adapter (Phase-II Staging) | Modular gateway for sovereign Agri-Stack public infrastructure |

---

## 5. Repository Structure

```
.
├── backend/
│   ├── src/
│   │   ├── config/          # Environment and Database configuration
│   │   ├── controllers/     # Route handlers for auth, farms, market, suitability, etc.
│   │   ├── middleware/      # JWT auth and centralized error handler
│   │   ├── routes/          # Express REST endpoint declarations
│   │   ├── services/        # Agronomic domain data store and blueprint generator
│   │   ├── database/
│   │   │   ├── schema.sql   # PostgreSQL relational DDL schema
│   │   │   └── seed.sql     # Verified sample agricultural datasets
│   │   └── server.js        # Express application entry point
│   ├── Dockerfile
│   └── package.json
├── app/
│   ├── src/main/
│   │   ├── java/com/example/
│   │   │   ├── data/
│   │   │   │   ├── local/   # Room DB, Entities, DAOs
│   │   │   │   ├── remote/  # Retrofit API Service, DTOs, Network Client
│   │   │   │   ├── model/   # Agronomic domain models & enums
│   │   │   │   ├── seed/    # Authenticated packages of practices
│   │   │   │   └── repository/ # Single source of truth (Room + Retrofit)
│   │   │   ├── ui/
│   │   │   │   ├── theme/   # Earth & harvest agrarian M3 theme
│   │   │   │   ├── navigation/ # Screen definitions
│   │   │   │   ├── components/ # TopBar, BottomBar, SampleDataNotice, Badges
│   │   │   │   ├── viewmodel/  # BhoomiViewModel with StateFlow
│   │   │   │   └── screens/    # 14 distinct screens conforming to synopsis
│   │   │   └── MainActivity.kt
│   │   └── res/             # Adaptive App Icon & XML resources
│   └── build.gradle.kts
└── README.md
```

---

## 6. Setup & Execution

### Running the Backend (Node.js & PostgreSQL)
```bash
cd backend
npm install
npm run dev
```
By default, the REST server listens on `http://localhost:5000/api/`.

### Running the Android Client
- Open the project in Android Studio or compile with Gradle:
```bash
gradle assembleDebug
```
- Run JVM & Robolectric tests:
```bash
gradle :app:testDebugUnitTest
```

---

## 7. Sample / Demonstration Data Notice

In compliance with the project guidelines:
- All historical market price observations and mandi arrival datasets are explicitly designated as **"Sample/Demonstration Data"**.
- No fabricated future prices or guaranteed profit algorithms are deployed.
- Verified academic packages of practices are sourced from accredited institutions (ANGRAU, ICAR, IIHR).
