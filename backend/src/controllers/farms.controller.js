const db = require('../config/db');

// Bhoomi Farm & Plot Profile Controller
// Supports geographic tagging and longitudinal plot-specific cultivation histories.

let plots = [
  {
    id: "plot-001",
    userId: "usr-demo-001",
    plotName: "North Field (Borewell Plot)",
    surveyNumber: "SY-142/3A",
    areaHectares: 1.4,
    soilType: "Red Sandy Loam",
    irrigationSource: "Borewell + Drip Irrigation",
    latitude: 12.5234,
    longitude: 76.8971,
    activeCropName: "Paddy (Rice)",
    activeVarietyName: "MTU-1010",
    currentStage: "Stage 3: Basal Nutrient & Early Care",
    sowingDate: "2026-08-15"
  },
  {
    id: "plot-002",
    userId: "usr-demo-001",
    plotName: "South Canal Plot",
    surveyNumber: "SY-145/1B",
    areaHectares: 0.8,
    soilType: "Clay Loam",
    irrigationSource: "Canal Gravity Flow",
    latitude: 12.5280,
    longitude: 76.8995,
    activeCropName: "Tomato",
    activeVarietyName: "Arka Rakshak F1",
    currentStage: "Stage 2: Sowing & Seed Bed Management",
    sowingDate: "2026-09-01"
  }
];

let plotHistories = [
  {
    id: "hist-001",
    plotId: "plot-001",
    pastCropName: "Maize (Corn)",
    varietyName: "Pioneer-30R07",
    season: "Rabi 2024-25",
    year: 2025,
    yieldRealizedQHa: 72.5,
    remarks: "Satisfactory harvest; minimal fall armyworm noticed."
  },
  {
    id: "hist-002",
    plotId: "plot-001",
    pastCropName: "Groundnut",
    varietyName: "Kadiri-6",
    season: "Kharif 2024",
    year: 2024,
    yieldRealizedQHa: 30.2,
    remarks: "Good biological nitrogen fixation recorded."
  }
];

const getPlots = async (req, res, next) => {
  try {
    let resultPlots = [...plots];
    try {
      const dbRes = await db.query('SELECT * FROM plots ORDER BY created_at DESC');
      if (dbRes && dbRes.rows && dbRes.rows.length > 0) {
        const dbPlots = dbRes.rows.map(row => ({
          id: row.id,
          userId: row.user_id,
          plotName: row.plot_name,
          surveyNumber: row.survey_number || 'N/A',
          areaHectares: parseFloat(row.area_hectares),
          soilType: row.soil_type,
          irrigationSource: row.irrigation_source,
          latitude: parseFloat(row.latitude) || 12.5200,
          longitude: parseFloat(row.longitude) || 76.8900,
          activeCropName: row.active_crop_name,
          activeVarietyName: row.active_variety_name,
          currentStage: row.current_stage || "Awaiting Crop Selection",
          sowingDate: row.sowing_date
        }));
        // Merge DB plots with demo plots if not already present
        const dbIds = new Set(dbPlots.map(p => p.id));
        resultPlots = [...dbPlots, ...plots.filter(p => !dbIds.has(p.id))];
      }
    } catch (_) {
      // Use in-memory plots
    }

    res.json({
      success: true,
      plots: resultPlots
    });
  } catch (err) {
    next(err);
  }
};

const createPlot = async (req, res, next) => {
  try {
    const { plotName, surveyNumber, areaHectares, soilType, irrigationSource, latitude, longitude } = req.body;

    if (!plotName || !areaHectares || !soilType || !irrigationSource) {
      return res.status(400).json({
        success: false,
        error: 'plotName, areaHectares, soilType, and irrigationSource are mandatory.'
      });
    }

    let createdPlot = null;

    try {
      // Find a valid user UUID for foreign key
      let userId = req.user ? req.user.id : null;
      // Check if userId is a valid UUID
      const isUUID = /^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$/i.test(userId);
      if (!isUUID) {
        const userRes = await db.query('SELECT id FROM users LIMIT 1');
        if (userRes && userRes.rows && userRes.rows.length > 0) {
          userId = userRes.rows[0].id;
        }
      }

      if (userId) {
        const insertRes = await db.query(
          `INSERT INTO plots (user_id, plot_name, survey_number, area_hectares, soil_type, irrigation_source, latitude, longitude, current_stage)
           VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9)
           RETURNING *`,
          [
            userId,
            plotName,
            surveyNumber || 'N/A',
            parseFloat(areaHectares),
            soilType,
            irrigationSource,
            latitude ? parseFloat(latitude) : 12.5200,
            longitude ? parseFloat(longitude) : 76.8900,
            "Awaiting Crop Selection"
          ]
        );
        if (insertRes && insertRes.rows && insertRes.rows.length > 0) {
          const row = insertRes.rows[0];
          createdPlot = {
            id: row.id,
            userId: row.user_id,
            plotName: row.plot_name,
            surveyNumber: row.survey_number,
            areaHectares: parseFloat(row.area_hectares),
            soilType: row.soil_type,
            irrigationSource: row.irrigation_source,
            latitude: parseFloat(row.latitude),
            longitude: parseFloat(row.longitude),
            activeCropName: row.active_crop_name,
            activeVarietyName: row.active_variety_name,
            currentStage: row.current_stage,
            sowingDate: row.sowing_date
          };
        }
      }
    } catch (dbErr) {
      console.warn('DB plot creation fallback to in-memory:', dbErr.message);
    }

    if (!createdPlot) {
      createdPlot = {
        id: `plot-${Date.now()}`,
        userId: req.user ? req.user.id : "usr-demo-001",
        plotName,
        surveyNumber: surveyNumber || 'N/A',
        areaHectares: parseFloat(areaHectares),
        soilType,
        irrigationSource,
        latitude: latitude ? parseFloat(latitude) : 12.5200,
        longitude: longitude ? parseFloat(longitude) : 76.8900,
        activeCropName: null,
        activeVarietyName: null,
        currentStage: "Awaiting Crop Selection",
        sowingDate: null
      };
    }

    plots.unshift(createdPlot);

    res.status(201).json({
      success: true,
      message: 'Plot created with geographic tagging.',
      plot: createdPlot
    });
  } catch (err) {
    next(err);
  }
};

const getPlotHistory = async (req, res, next) => {
  try {
    const { plotId } = req.params;
    const history = plotHistories.filter(h => h.plotId === plotId);
    res.json({
      success: true,
      plotId,
      history
    });
  } catch (err) {
    next(err);
  }
};

module.exports = {
  getPlots,
  createPlot,
  getPlotHistory
};
