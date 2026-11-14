require('dotenv').config();

module.exports = {
  PORT: process.env.BHOOMI_PORT || (process.env.PORT && process.env.PORT !== '8080' ? process.env.PORT : 5000),
  NODE_ENV: process.env.NODE_ENV || 'development',
  JWT_SECRET: process.env.JWT_SECRET || 'bhoomi_agronomic_jwt_secret_token_secure_2026',
  DATABASE_URL: process.env.DATABASE_URL || 'postgresql://postgres:postgres@localhost:5432/bhoomi_db',
  BHARAT_VISTAAR_STATUS: 'PHASE_II_STAGING'
};
