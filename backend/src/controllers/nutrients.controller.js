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

    const variety = VARIETIES.find(v => v.id === varietyId) ||
      VARIETIES.find(v => varietyId.toLowerCase().includes(v.cropId.replace('crop-', '')));
    let schedules = NUTRIENT_SCHEDULES.filter(s =>
      s.varietyId === varietyId ||
      s.cropId === varietyId ||
      (variety && s.cropId === variety.cropId)
    ).map(s => ({
      ...s,
      varietyId
    }));

    if (type) {
      schedules = schedules.filter(s => (s.nutrientType || '').toLowerCase() === type.toLowerCase());
    }

    if (schedules.length === 0) {
      return res.json({
        success: true,
        available: false,
        message: 'Verified advisory data is not available for this selection. Standard package of practice required.',
        varietyName: variety ? variety.varietyName : "Unknown Variety",
        schedule: [],
        schedules: []
      });
    }

    res.json({
      success: true,
      available: true,
      varietyId,
      varietyName: variety ? variety.varietyName : "Paddy MTU-1010",
      schedule: schedules,
      schedules,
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
