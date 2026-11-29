# Bhoomi Android App — Complete UX, Visual Redesign, Stability & Localization Upgrade Prompt

Use this prompt directly in **Google AI Studio**, **Android Studio Gemini**, or your coding assistant to apply every recommended improvement from the Bhoomi app review—including a full visual redesign of **Blueprint** and other visually cluttered or awkward screens—while preserving your offline-first Room architecture and deterministic agronomic guidelines.

## Recommended Model Settings (Code Refactoring)

| Parameter | Recommended Value | Why |
| :--- | :--- | :--- |
| **Temperature** | `0.1` | Keeps Kotlin/Jetpack Compose syntax deterministic and prevents invented APIs. |
| **Top-P** | `0.9` | Focuses token selection on idiomatic Material 3 and AndroidX Room patterns. |
| **Top-K** | `20` | Reduces unnecessary phrasing drift across multi-file edits. |
| **Max Output Tokens** | Maximum available | Prevents truncated Kotlin files; if applying all phases at once exceeds output limits, run **Phase 1** through **Phase 5** one phase per turn. |

---

## Master Prompt (Copy & Paste Below)

```text
### Role & Objective
Act as a Senior Android Engineer (Kotlin 2.2, Jetpack Compose Material 3, AndroidX Room 2.7) and Agritech Product Designer. Refactor and visually upgrade the **Bhoomi** Android application (`com.aistudio.bhoomi.kxmpzq`) so it is crash-free, visually cohesive and modern on compact Android screens (360dp width), and effortless for farmers in Karnataka to use in English, Kannada (`kn`), and Hindi (`hi`).

### Architecture Guardrails (Preserve Strictly)
1. Preserve the strict offline-first data flow (`API → BhoomiRepository → Room → BhoomiViewModel → Compose UI`) and never clear cached Room tables when offline.
2. Keep all agronomic Package of Practices (PoP) dosages and recommendations deterministic from verified local/Room data—never substitute unverified LLM-generated chemical dosages.
3. Keep all edits clean, compilable, and compatible with Kotlin 2.2.10, Jetpack Compose Material 3, Room 2.7.0, Retrofit 2.12.0, and `BhoomiLocalization.kt`.

---

### Phase 1 — Fix Critical Crash & Jetpack Compose Layout Wrapping (P0)
1. **Fix Suitability Screen Scroll Crash**:
   - Audit the `Crop & Multi-Tier Suitability` composable (`LazyColumn` / nested scroll containers, item keys, and `remember` / `StateFlow` collectors) where scrolling down into the 21 recommended varieties crashes the app to the Android home screen.
   - Eliminate any nested vertically scrollable containers inside `LazyColumn`, assign stable unique `key` values to every list item, and add null-safe/default guards for all variety fields.
2. **Eliminate Letter-by-Letter Vertical Text Wrapping**:
   - **Dashboard (`Active Lifecycle` / `ಸಕ್ರಿಯ ಬೆಳೆ ಚಕ್ರ` pill)**: Give the crop title column `Modifier.weight(1f)` and apply `maxLines = 1, softWrap = false` to the status badge (or place the badge cleanly above the title row).
   - **Blueprint Stage Cards (`Completed ✓` button & header dates)**: Move the stage completion toggle button to a full-width footer row at the bottom of each stage card so its label never wraps vertically. Add `Arrangement.spacedBy(12.dp)` between `Sowing Date` and `Estimated Harvest` so they never collide (`2025-02-01Estimated Harvest:`).
   - **Precision Nutrient Schedule (`50 DAS` pill)**: Place the `50 DAS` timing badge in the card header row next to the stage title with `softWrap = false` so it never collides with `per ha`.
   - **Plot Infrastructure (`+ New Plot` button)**: Replace the wrapping text button with a clean `FilledTonalButton` or `ExtendedFloatingActionButton` (`+ Add Plot`) with `maxLines = 1, softWrap = false`, and align `Active Crop` and `Current Status` cleanly using a two-column `Row` with `Modifier.weight(1f)`.
   - **Dashboard Plot Chips**: Remove the trailing orphan `•` separator on plot selector chips (or show the active crop name after it, e.g., `North Field • 1.4 ha • Paddy`) and normalize plot name capitalization.
3. **Fix Market Bar Chart Clipping**:
   - Wrap the `Wholesale Modal Price & Volatility Chart` bars inside a horizontally scrollable container (`Modifier.horizontalScroll(rememberScrollState())`) with a fixed column width (`92.dp` per bar) so the 4th bar (`₹2,840 Feb '25`) and its x-axis label render cleanly without squishing along the right edge.
4. **Remove Duplicate Headers & Reclaim Screen Real Estate**:
   - Remove the redundant secondary title + back-arrow header on top-level bottom-navigation screens (`Market`, `Suitability`, `Blueprint`, `Pathology`).
   - Replace the tall yellow `Sample/Demonstration Data: Longitudinal wholesale dynamics...` banner that repeats on every screen with a single compact, dismissible info chip (`Demo Data`) in the top bar or Dashboard only.

---

### Phase 2 — Visual Redesign of Blueprint & Odd/Cluttered Screens (Material 3 Polish)
Establish a unified, calm Material 3 design system across every screen: soft neutral background (`#F7F9F7`), crisp white cards (`16.dp` corner radius, `1.dp` subtle `#E2E8E2` border, `16.dp` uniform internal padding), consistent spacing grid (`12.dp` between sibling cards, `20.dp` between sections), and cohesive agronomic green primary (`#1B5E20` / `#2E7D32`) accents instead of clashing blue/orange/green button mixes.

1. **Redesign Blueprint Screen (Fix Hollow Timeline Cards & Walls of Text)**:
   - Add a crisp **Crop Lifecycle Progress Header** at the top showing `Stage X of 7`, a linear progress bar, active plot name, sowing date, and computed harvest date (`Est. Harvest: 1 Jun 2025`).
   - Convert the 7 stage cards into **clean expandable accordion timeline cards** connected by a slim vertical timeline spine:
     - **Completed stages**: Collapsed by default into a compact 1-row summary (green checkmark, stage title, date window, tap to expand).
     - **Current active stage**: Expanded by default with a highlighted green border, removing the empty top whitespace and duplicate titles.
     - **Upcoming stages**: Collapsed by default with muted styling until tapped.
   - Inside each expanded stage card, replace the dense paragraph + inline `•` wall of text with 3 scannable sections: **Action Steps** (short bulleted checklist), **Inputs Needed** (plot-scaled quantities), and a full-width bottom button (`Mark Stage Completed` / `Completed ✓`).
2. **Redesign Suitability Screen (Stop Hiding Recommendations Below the Fold)**:
   - Auto-fill Soil Profile, Water Availability, and Agro-Climatic Zone silently from the selected active plot instead of stacking 5 rows of filter chips across the entire first viewport.
   - Collapse filters into a single compact **"Plot Filters (Red Sandy Loam • Kharif • Medium Water) — Edit"** expandable bar at the top so the **Top Recommended Crops** appear immediately without scrolling.
   - Style each recommendation card cleanly with a visual match-percentage badge, season/duration chips, and a concise 1-line reason why it fits the plot.
3. **Redesign Market Intelligence Screen (Declutter Stacked Carousels)**:
   - Replace the 3 stacked chip bars (`Crop Category` + `20 Commodities` + `Seasonal Cycle`) with a clean **Searchable Crop Selector** plus quick-tap **"My Crops"** chips pinned first.
   - Remove the redundant green summary box below the bar chart by showing the selected bar's details directly as a clean highlighted header above the chart.
   - Redesign APMC benchmark cards for fast scanning: APMC name + district + season on the left, prominent bold `₹/kg` and `₹/Q` on the right, and a subtle pill for Arrival Volume & Demand Index.
4. **Redesign Pathology Screen (Replace Text Walls with Tabbed Visual Cards)**:
   - Replace the boxy search form and mismatched blue/green buttons with a clean **Diagnose Crop Hero** (unified primary `Scan / Upload Leaf Photo` CTA + text search + 1-row quick symptom chips).
   - Default the catalog automatically to the active plot's crop (`Paddy`) with a simple crop-switcher dropdown instead of repeating Market's 20-commodity chip carousel.
   - Inside each disease/pest card, add a reference thumbnail area and use compact **segmented tabs** (`Prevent` | `Chemical` | `Organic` | `Safety / PHI`) so farmers only read the treatment method they want instead of scrolling through massive text blocks.
5. **Polish Dashboard, Plot Infrastructure & Precision Nutrient Schedule**:
   - **Dashboard**: Unify card geometry—compact plot switcher at top, one clean Hero Active Crop card (with progress bar and "Due This Week" task), a balanced 2×2 quick-action grid, and a plot-linked Market strip.
   - **Plot Infrastructure**: Give every plot card a clean header (`Plot Name` + `Area` chip), a 2-chip row (`Soil Type` + `Irrigation`), and an aligned active-crop footer row.
   - **Precision Nutrient Schedule**: Redesign each nutrient split as a clean **Dosage Card** with stage title + `50 DAS` / calendar date in the header, a bold highlighted **Total for Your Plot** box (e.g., `154 kg DAP ≈ 3 bags`), and concise application tips below.

---

### Phase 3 — Farmer-First Language, Auto-Scaled Dosages & Calendar Dates
1. **Hide Developer Internals from End-User Settings**:
   - Remove `RESTful Backend Endpoint`, `http://10.0.2.2:5000/`, Android emulator host text, and `Bhoomi Technical Stack Specifications` from the main `Settings` screen.
   - Move them into a hidden **Developer Options** dialog unlocked by tapping the app version number 5 times.
   - Populate the farmer-facing **Settings** screen with practical controls: **Language (English / ಕನ್ನಡ / हिन्दी)**, **Area Units (Acres / Hectares)**, **Price Units (₹/kg / ₹/Quintal)**, **Offline Sync Now** button with last-synced timestamp, and **Voice Read-Aloud (TTS)** toggle.
2. **Replace Engineering Jargon with Plain Farmer Copy**:
   - Rename `Cultivator Input Parameters` & `4-Pillar Proof Engine` → `Find Best Crops for Your Plot`.
   - Replace the Dashboard card `Bharat-VISTAAR AI Integration — Phase II (Multilingual voice & conversational query adapter interface staging)` with a friendly, farmer-oriented card: `Ask Bhoomi Voice Assistant (Coming Soon)`.
   - Make `Email Address` optional in `Cultivator Profile` and prioritize `Phone Number`, `Village / Taluk`, and `District`.
3. **Auto-Scale Dosages to the Farmer's Active Plot**:
   - On `Precision Nutrient Schedule` and `Pathology`, read the selected active plot's area (e.g., `1.4 ha`) from `BhoomiViewModel`.
   - Display **both** the exact total required for the active plot and practical field units—for example: `154 kg DAP (≈ 3 bags of 50 kg) for North Field (1.4 ha)` alongside the per-hectare reference rate (`110 kg/ha`), and show spray dosages per standard **15L knapsack sprayer tank** (`e.g., 9 g per 15L tank`).
   - Support dynamic switching between **Hectares** and **Acres** (`1 ha = 2.471 acres`) based on the Settings preference.
4. **Compute Real Calendar Dates from Sowing Date**:
   - Format sowing dates in friendly local style (`1 Feb 2025` instead of `2025-02-01`).
   - Compute actual calendar date ranges for every Blueprint stage and Estimated Harvest (`sowingDate.plusDays(120)` → `Est. Harvest: 1 Jun 2025`) instead of forcing farmers to calculate `Day 16 - Day 30 (16 DAS)` mentally.

---

### Phase 4 — End-to-End Kannada & Hindi Localization + Voice Accessibility
1. **Localize Agronomic Content (Not Just UI Chrome)**:
   - Extend `BhoomiLocalization.kt` (and Room/repository mappers) to provide Kannada (`kn`) and Hindi (`hi`) translations for all visible farming data: seasons (`Kharif`, `Rabi`, `Zaid`, `Perennial`), soil profiles (`Red Sandy Loam`, `Lateritic`, `Black Cotton`, `Clay Loam`), water levels (`HIGH`, `MEDIUM`, `LOW`), crop names, cultivation stage titles, and key blueprint/pathology instructions.
2. **Fix Kannada Layout Expansion**:
   - Shorten Kannada bottom-navigation labels so every tab fits cleanly on 1 line: `ಮುಖಪುಟ`, `ಮಾರುಕಟ್ಟೆ`, `ಬೆಳೆ ಆಯ್ಕೆ`, `ವೇಳಾಪಟ್ಟಿ`, `ರೋಗ`.
   - Ensure the offline status badge (`API ಆಫ್‌ಲೈನ್ • ಸ್ಥಳೀಯ ಡೇಟಾ`) and action buttons (`ಸಂಪರ್ಕ ಪರೀಕ್ಷಿಸಿ`) use responsive layouts (`FlowRow` or compact single-line pill `ಆಫ್‌ಲೈನ್`) so nothing wraps into vertical strips or clips at the bottom.
3. **Add Offline Audio Read-Aloud (TTS)**:
   - Add a lightweight speaker icon button on Blueprint stage cards, Precision Nutrient cards, and Pathology treatment cards powered by Android's built-in `android.speech.tts.TextToSpeech` using the active app locale (`en-IN`, `kn-IN`, `hi-IN`) so low-literacy farmers can listen to instructions offline.

---

### Phase 5 — Single-Source Active Plot Binding, Data Consistency & Real Camera Capture
1. **Unify Active Plot State Across Every Screen**:
   - **Dashboard Market Preview**: Bind the Dashboard market card to the active plot's crop and nearest APMC (e.g., Mandya APMC Paddy instead of hardcoded Shivamogga Areca / Sirsi Pepper), with a tap-through to browse all 20 crops.
   - **Market Intelligence**: Auto-highlight and scroll to the currently displayed commodity (`Paddy`), and allow sorting APMC cards by **Nearest Market** or **Highest Modal Price**.
   - **Auto-Computed Landholding Scale**: Compute `Landholding Scale` automatically from the sum of registered plots in Room (`<1 ha` Marginal, `1–2 ha` Small, `2–4 ha` Semi-Medium, `4–10 ha` Medium, `>10 ha` Large) so `5.20 ha` never displays as `Small (1-2 ha)`.
   - **Unified Nutrient & Alert Dosages**: Generate `Cultivation Task Due` alerts dynamically from the active plot's `Precision Nutrient Schedule` Room entity so alerts and schedule cards always report the exact same NPK quantities, and make every alert card tappable to open its target screen + include a `Mark Done` action.
2. **Calibrate Agro-Climatic Suitability Scoring**:
   - Audit the suitability scoring rules so hill/high-rainfall Malnad plantation crops (`Arabica Cauvery / Robusta CxR` Coffee) are strictly penalized or excluded for `Southern Dry Zone` (Mandya) open plots, surfacing realistic dry-zone crops (e.g., Paddy, Ragi, Sugarcane, Pulses, Coconut/Arecanut intercrops) at the top.
3. **Upgrade Pathology to Real Camera Capture**:
   - Replace `Simulate Leaf Photo` with a real Android `ActivityResultContracts.TakePicture` / `PickVisualMedia` camera & gallery flow (falling back gracefully to offline symptom matching with a clear preview thumbnail).

---

### Output & Verification Requirements
1. Start with a brief **Change Plan** listing the exact Kotlin files you will modify (`BhoomiViewModel.kt`, `BhoomiRepository.kt`, `BhoomiLocalization.kt`, theme/components, and each Compose screen).
2. Provide complete, drop-in Kotlin/Compose code for each updated section with proper imports and zero `TODO` placeholders.
3. End with a **Verification Checklist** covering:
   - Zero crashes while scrolling all 21 varieties in Suitability.
   - Clean, balanced visual layout on Blueprint (expandable timeline + progress header), Suitability (recommendations visible above the fold), Market, and Pathology at `360dp` width in both English and Kannada.
   - Verified plot-area dosage math (`1.4 ha` × per-ha rate) and consistent numbers across Dashboard, Market, Nutrient Schedule, and Alerts.
```
