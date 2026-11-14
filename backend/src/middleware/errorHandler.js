const errorHandler = (err, req, res, next) => {
  console.error('[Bhoomi Server Error]:', err.stack || err.message);

  const statusCode = err.status || 500;
  res.status(statusCode).json({
    success: false,
    error: err.message || 'An unexpected agronomic server error occurred.',
    timestamp: new Date().toISOString()
  });
};

module.exports = errorHandler;
