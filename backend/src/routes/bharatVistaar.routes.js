const express = require('express');
const router = express.Router();
const bharatVistaarController = require('../controllers/bharatVistaar.controller');

router.get('/status', bharatVistaarController.getIntegrationStatus);
router.post('/query-draft', bharatVistaarController.submitQueryDraft);

module.exports = router;
