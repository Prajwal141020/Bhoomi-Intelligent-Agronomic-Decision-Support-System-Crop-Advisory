const { generateCultivationBlueprint } = require('../services/agronomicDataStore');

// In-memory active blueprints storage
let activeBlueprints = [];

// Seed an initial active blueprint for demonstration
activeBlueprints.push(generateCultivationBlueprint("plot-001", "var-mtu1010", "2026-08-15"));

const generateBlueprint = async (req, res, next) => {
  try {
    const { plotId, varietyId, sowingDate } = req.body;

    if (!plotId || !varietyId || !sowingDate) {
      return res.status(400).json({
        success: false,
        error: 'plotId, varietyId, and sowingDate are mandatory to generate a cultivation blueprint.'
      });
    }

    const blueprint = generateCultivationBlueprint(plotId, varietyId, sowingDate);

    // Replace or add
    const existingIndex = activeBlueprints.findIndex(b => b.plotId === plotId);
    if (existingIndex >= 0) {
      activeBlueprints[existingIndex] = blueprint;
    } else {
      activeBlueprints.push(blueprint);
    }

    res.status(201).json({
      success: true,
      message: 'Holistic Cultivation Blueprint generated relative to sowing date.',
      blueprint
    });
  } catch (err) {
    next(err);
  }
};

const getBlueprintByPlot = async (req, res, next) => {
  try {
    const { plotId } = req.params;
    let blueprint = activeBlueprints.find(b => b.plotId === plotId);

    if (!blueprint) {
      // Auto-generate fallback for requested plot
      blueprint = generateCultivationBlueprint(plotId, "var-mtu1010", new Date().toISOString().split('T')[0]);
      activeBlueprints.push(blueprint);
    }

    res.json({
      success: true,
      blueprint
    });
  } catch (err) {
    next(err);
  }
};

const updateTaskStatus = async (req, res, next) => {
  try {
    const { blueprintId, taskIndex, status, cultivatorNotes } = req.body;

    const blueprint = activeBlueprints.find(b => b.blueprintId === blueprintId) || activeBlueprints[0];
    if (!blueprint || !blueprint.tasks[taskIndex]) {
      return res.status(404).json({
        success: false,
        error: 'Cultivation task not found in the blueprint.'
      });
    }

    blueprint.tasks[taskIndex].status = status;
    if (cultivatorNotes) {
      blueprint.tasks[taskIndex].cultivatorNotes = cultivatorNotes;
    }

    res.json({
      success: true,
      message: `Task status updated to ${status}.`,
      updatedTask: blueprint.tasks[taskIndex]
    });
  } catch (err) {
    next(err);
  }
};

module.exports = {
  generateBlueprint,
  getBlueprintByPlot,
  updateTaskStatus
};
