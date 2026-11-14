const express = require('express');
const router = express.Router();
const cultivationController = require('../controllers/cultivation.controller');

router.post('/blueprint', cultivationController.generateBlueprint);
router.get('/blueprint/:plotId', cultivationController.getBlueprintByPlot);
router.patch('/tasks/status', cultivationController.updateTaskStatus);

module.exports = router;
