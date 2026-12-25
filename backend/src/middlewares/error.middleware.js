function notFound(req, res) {
  res.status(404).json({ message: `Endpoint ${req.method} ${req.originalUrl} tidak ditemukan.` });
}

function errorHandler(err, req, res, next) {
  console.error(err);
  res.status(err.status || 500).json({
    message: err.status ? err.message : 'Terjadi kesalahan pada server.'
  });
}

module.exports = { notFound, errorHandler };
