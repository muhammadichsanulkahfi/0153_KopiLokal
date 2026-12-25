require('dotenv').config();

const express = require('express');
const cors = require('cors');
const db = require('./config/sequelize');
const apiRoutes = require('./routes/v1');
const { notFound, errorHandler } = require('./middlewares/error.middleware');

const app = express();

app.use(cors());
app.use(express.json());

app.get('/health', async (req, res, next) => {
  try {
    await db.authenticate();

    res.json({
      status: 'ok',
      message: 'KopiLokal API dan database terhubung.'
    });
  } catch (err) {
    next(err);
  }
});

app.use('/api/v1', apiRoutes);
app.use(notFound);
app.use(errorHandler);

const PORT = Number(process.env.PORT || 5000);

async function startServer() {
  try {
    await db.authenticate();

    console.log('Database PostgreSQL berhasil terhubung.');

    app.listen(PORT, () => {
      console.log(`KopiLokal API berjalan di http://localhost:${PORT}`);
    });
  } catch (err) {
    console.error('Koneksi database gagal:', err.message);
    process.exit(1);
  }
}

startServer();