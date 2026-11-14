// Bhoomi: Intelligent Agronomic Decision Support System & Crop Advisory
// RESTful Backend Services Entry Point

const express = require('express');
const cors = require('cors');
const env = require('./config/env');
const errorHandler = require('./middleware/errorHandler');

// Route imports
const authRoutes = require('./routes/auth.routes');
const farmsRoutes = require('./routes/farms.routes');
const cropsRoutes = require('./routes/crops.routes');
const marketRoutes = require('./routes/market.routes');
const suitabilityRoutes = require('./routes/suitability.routes');
const cultivationRoutes = require('./routes/cultivation.routes');
const nutrientsRoutes = require('./routes/nutrients.routes');
const pathologyRoutes = require('./routes/pathology.routes');
const notificationsRoutes = require('./routes/notifications.routes');
const bharatVistaarRoutes = require('./routes/bharatVistaar.routes');

const app = express();

// Middlewares
app.use(cors());
app.use(express.json());

// System health endpoint
app.get('/api/health', async (req, res) => {
  let dbStatus = 'UNAVAILABLE';
  try {
    const db = require('./config/db');
    await db.query('SELECT 1');
    dbStatus = 'CONNECTED';
  } catch (err) {
    dbStatus = 'UNAVAILABLE';
  }

  const isHealthy = dbStatus === 'CONNECTED';

  res.status(200).json({
    status: isHealthy ? 'HEALTHY' : 'DEGRADED',
    api: 'UP',
    database: dbStatus,
    system: 'Bhoomi Intelligent Agronomic Decision Support System',
    timestamp: new Date().toISOString(),
    environment: env.NODE_ENV,
    activePhase: 'Phase-I (Phase-II Bharat-VISTAAR Staging)'
  });
});

// Mount module routes
app.use('/api/auth', authRoutes);
app.use('/api/farms', farmsRoutes);
app.use('/api/crops', cropsRoutes);
app.use('/api/market', marketRoutes);
app.use('/api/suitability', suitabilityRoutes);
app.use('/api/cultivation', cultivationRoutes);
app.use('/api/nutrients', nutrientsRoutes);
app.use('/api/pathology', pathologyRoutes);
app.use('/api/notifications', notificationsRoutes);
app.use('/api/bharat-vistaar', bharatVistaarRoutes);

// Global Error Handler
app.use(errorHandler);

const PORT = env.PORT;
const db = require('./config/db');

app.listen(PORT, async () => {
  console.log(`================================================================`);
  console.log(`🌾 Bhoomi Agronomic Decision Support Backend active on port ${PORT}`);
  console.log(`🌿 Database Target: PostgreSQL (${env.NODE_ENV})`);
  console.log(`🤖 Bharat-VISTAAR AI: Phase-II Staging Adapter Ready`);
  console.log(`================================================================`);
  await db.initializeSchema();
});

module.exports = app;
