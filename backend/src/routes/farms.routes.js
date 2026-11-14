const express = require('express');
const router = express.Router();
const farmsController = require('../controllers/farms.controller');

router.get('/plots', farmsController.getPlots);
router.post('/plots', farmsController.createPlot);
router.get('/plots/:plotId/history', farmsController.getPlotHistory);

module.exports = router;
