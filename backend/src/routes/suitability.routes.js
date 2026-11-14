const express = require('express');
const router = express.Router();
const suitabilityController = require('../controllers/suitability.controller');

router.post('/evaluate', suitabilityController.evaluateSuitability);

module.exports = router;
