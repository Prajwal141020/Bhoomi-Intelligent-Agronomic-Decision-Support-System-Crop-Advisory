const { NUTRIENT_SCHEDULES, VARIETIES } = require('../services/agronomicDataStore');

const getNutrientSchedule = async (req, res, next) => {
  try {
    const { varietyId, type } = req.query;

    if (!varietyId) {
      return res.status(400).json({
        success: false,
        error: 'varietyId query parameter is required.'
      });
    }

    const variety = VARIETIES.find(v => v.id === varietyId);
    let schedules = NUTRIENT_SCHEDULES.filter(s => s.varietyId === varietyId);

    if (type) {
      schedules = schedules.filter(s => s.nutrientType.toLowerCase() === type.toLowerCase());
    }

    if (schedules.length === 0) {
      return res.json({
        success: true,
        available: false,
        message: 'Verified advisory data is not available for this selection. Standard package of practice required.',
        varietyName: variety ? variety.varietyName : "Unknown Variety",
        schedules: []
      });
    }

    res.json({
      success: true,
      available: true,
      varietyId,
      varietyName: variety ? variety.varietyName : "Paddy MTU-1010",
      chemicalSchedules: schedules.filter(s => s.nutrientType === 'Chemical'),
      organicSchedules: schedules.filter(s => s.nutrientType === 'Organic'),
      allSchedules: schedules
    });
  } catch (err) {
    next(err);
  }
};

module.exports = {
  getNutrientSchedule
};
