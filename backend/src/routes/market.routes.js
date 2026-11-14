const express = require('express');
const router = express.Router();
const marketController = require('../controllers/market.controller');

router.get('/analysis', marketController.getMarketAnalysis);
router.get('/comparison/:cropId', marketController.getVarietyComparison);

module.exports = router;
