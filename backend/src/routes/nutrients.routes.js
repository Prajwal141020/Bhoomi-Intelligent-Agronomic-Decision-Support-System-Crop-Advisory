const express = require('express');
const router = express.Router();
const nutrientsController = require('../controllers/nutrients.controller');

router.get('/schedule', nutrientsController.getNutrientSchedule);

module.exports = router;
