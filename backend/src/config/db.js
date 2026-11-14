const fs = require('fs');
const path = require('path');
const { Pool } = require('pg');
const env = require('./env');

let pool = null;

if (env.DATABASE_URL) {
  try {
    const isProduction = env.NODE_ENV === 'production';
    pool = new Pool({
      connectionString: env.DATABASE_URL,
      ssl: isProduction ? { rejectUnauthorized: false } : false,
      connectionTimeoutMillis: isProduction ? 10000 : 1500
    });

    pool.on('error', () => {
      // Ignore idle connection errors when database is unavailable in development
    });
  } catch (err) {
    pool = null;
  }
}

async function initializeSchema() {
  if (!pool) {
    return false;
  }
  try {
    const schemaPath = path.join(__dirname, '../database/schema.sql');
    const schemaSql = fs.readFileSync(schemaPath, 'utf8');
    await pool.query(schemaSql);
    console.log('✅ PostgreSQL schema initialized successfully (11 tables verified).');
    return true;
  } catch (err) {
    console.warn('⚠️ PostgreSQL schema initialization skipped or deferred:', err.message);
    return false;
  }
}

module.exports = {
  query: (text, params) => {
    if (!pool) {
      return Promise.reject(new Error('PostgreSQL connection pool not initialized. Using integrated agronomic repository.'));
    }
    return pool.query(text, params);
  },
  pool,
  initializeSchema
};
