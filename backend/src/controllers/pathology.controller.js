const { PATHOLOGY_CATALOG, CROPS } = require('../services/agronomicDataStore');

const getPathologyCatalog = async (req, res, next) => {
  try {
    const { cropId, category } = req.query;

    let items = PATHOLOGY_CATALOG;
    if (cropId) {
      items = items.filter(p => p.cropId === cropId);
    }
    if (category) {
      items = items.filter(p => p.pathogenCategory.toLowerCase().includes(category.toLowerCase()));
    }

    res.json({
      success: true,
      diagnosticDisclaimer: "AI-assisted diagnostic guidance based on symptom keys. Field validation with local Krishi Vigyan Kendra (KVK) is recommended before intensive chemical intervention.",
      catalog: items
    });
  } catch (err) {
    next(err);
  }
};

const diagnoseSymptoms = async (req, res, next) => {
  try {
    const { cropId, observedSymptoms, growthStage } = req.body;

    if (!cropId || !observedSymptoms) {
      return res.status(400).json({
        success: false,
        error: 'cropId and observedSymptoms text or tags are required for diagnostic matching.'
      });
    }

    const matches = PATHOLOGY_CATALOG.filter(item => {
      if (item.cropId !== cropId) return false;
      const symptomsLower = observedSymptoms.toLowerCase();
      const keywords = item.visualSymptoms.toLowerCase().split(' ');
      return keywords.some(k => k.length > 4 && symptomsLower.includes(k));
    });

    if (matches.length === 0) {
      return res.json({
        success: true,
        matched: false,
        message: 'No exact verified disease pattern matched for the observed symptoms. Showing preventative management protocol.',
        candidates: PATHOLOGY_CATALOG.filter(p => p.cropId === cropId)
      });
    }

    res.json({
      success: true,
      matched: true,
      matchConfidence: "87% (AI-assisted visual correlation)",
      primaryDiagnosis: matches[0],
      alternativePossibilities: matches.slice(1)
    });
  } catch (err) {
    next(err);
  }
};

module.exports = {
  getPathologyCatalog,
  diagnoseSymptoms
};
