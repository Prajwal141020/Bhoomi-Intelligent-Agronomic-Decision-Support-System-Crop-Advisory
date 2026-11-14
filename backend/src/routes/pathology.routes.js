const express = require('express');
const router = express.Router();
const pathologyController = require('../controllers/pathology.controller');

router.get('/catalog', pathologyController.getPathologyCatalog);
router.post('/diagnose', pathologyController.diagnoseSymptoms);

module.exports = router;
