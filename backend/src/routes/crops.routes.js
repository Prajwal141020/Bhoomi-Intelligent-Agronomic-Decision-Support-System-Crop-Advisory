const express = require('express');
const router = express.Router();
const { CROPS, VARIETIES } = require('../services/agronomicDataStore');

router.get('/', (req, res) => {
  res.json({
    success: true,
    crops: CROPS
  });
});

router.get('/varieties', (req, res) => {
  const { cropId } = req.query;
  const filtered = cropId ? VARIETIES.filter(v => v.cropId === cropId) : VARIETIES;
  res.json({
    success: true,
    varieties: filtered
  });
});

module.exports = router;
