const { CROPS, VARIETIES, MARKET_OBSERVATIONS } = require('../services/agronomicDataStore');

const getMarketAnalysis = async (req, res, next) => {
  try {
    const { cropId, seasonalCycle, zone } = req.query;

    let filteredObservations = MARKET_OBSERVATIONS;
    if (cropId) {
      filteredObservations = filteredObservations.filter(o => o.cropId === cropId);
    }
    if (seasonalCycle) {
      filteredObservations = filteredObservations.filter(o => o.seasonalCycle.toLowerCase() === seasonalCycle.toLowerCase());
    }

    // Summary analytics
    const avgModalPrice = filteredObservations.length > 0
      ? Math.round(filteredObservations.reduce((acc, curr) => acc + curr.modalPriceQuintal, 0) / filteredObservations.length)
      : 0;

    res.json({
      success: true,
      dataSourceNotice: "Sample/Demonstration Data: Longitudinal wholesale dynamics compiled for testing.",
      crops: CROPS,
      varieties: VARIETIES,
      observations: filteredObservations,
      summary: {
        totalObservations: filteredObservations.length,
        averageModalPricePerQuintal: avgModalPrice,
        priceBenchmarkUnit: "INR per Quintal (100 kg)",
        isSampleData: true
      }
    });
  } catch (err) {
    next(err);
  }
};

const getVarietyComparison = async (req, res, next) => {
  try {
    const { cropId } = req.params;
    const varieties = VARIETIES.filter(v => v.cropId === cropId);

    const comparison = varieties.map(v => {
      const priceObs = MARKET_OBSERVATIONS.filter(o => o.varietyId === v.id);
      const latestPrice = priceObs.length > 0 ? priceObs[priceObs.length - 1].modalPriceQuintal : "N/A";
      return {
        varietyId: v.id,
        varietyName: v.varietyName,
        breeder: v.breeder,
        durationDays: v.durationDays,
        potentialYieldQHa: v.potentialYieldQHa,
        seasonalSuitability: v.seasonalSuitability,
        soilAffinity: v.soilAffinity,
        commercialViabilityScore: v.commercialViabilityScore,
        latestObservedPriceQuintal: latestPrice,
        isSampleData: true
      };
    });

    res.json({
      success: true,
      dataSourceNotice: "Sample/Demonstration Data: Cross-varietal commercial benchmarking.",
      cropId,
      comparison
    });
  } catch (err) {
    next(err);
  }
};

module.exports = {
  getMarketAnalysis,
  getVarietyComparison
};
