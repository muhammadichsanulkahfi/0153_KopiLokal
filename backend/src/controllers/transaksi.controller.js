const { QueryTypes } = require('sequelize');
const db = require('../config/sequelize');

async function create(req, res, next) {
  try {
    const { pesanan_id, metode_pembayaran } = req.body;

    if (!pesanan_id || !metode_pembayaran) {
      return res.status(400).json({
        message: 'pesanan_id dan metode_pembayaran wajib diisi.'
      });
    }

    const orders = await db.query(
      `SELECT id, user_id FROM pesanan WHERE id = :id`,
      {
        replacements: { id: pesanan_id },
        type: QueryTypes.SELECT
      }
    );

    if (!orders.length) {
      return res.status(404).json({
        message: 'Pesanan tidak ditemukan.'
      });
    }

    if (
      String(orders[0].user_id) !== String(req.user.id) &&
      req.user.role !== 'admin'
    ) {
      return res.status(403).json({
        message: 'Tidak boleh membayar pesanan pengguna lain.'
      });
    }

    const [rows] = await db.query(
      `INSERT INTO transaksi
       (pesanan_id, metode_pembayaran, status_pembayaran)
       VALUES (:pesanan_id, :metode_pembayaran, :status)
       RETURNING id`,
      {
        replacements: {
          pesanan_id,
          metode_pembayaran,
          status: 'Belum Dibayar'
        }
      }
    );

    return res.status(201).json({
      message: 'Transaksi dibuat.',
      id: rows[0].id,
      status_pembayaran: 'Belum Dibayar'
    });
  } catch (err) {
    next(err);
  }
}

async function getMine(req, res, next) {
  try {
    const rows = await db.query(
      `SELECT t.*
       FROM transaksi t
       JOIN pesanan p ON p.id = t.pesanan_id
       WHERE p.user_id = :user_id
       ORDER BY t.id DESC`,
      {
        replacements: { user_id: req.user.id },
        type: QueryTypes.SELECT
      }
    );

    return res.json(rows);
  } catch (err) {
    next(err);
  }
}

async function updateStatus(req, res, next) {
  try {
    const { status_pembayaran } = req.body;

    const allowed = [
      'Belum Dibayar',
      'Dibayar',
      'Gagal',
      'Dibatalkan'
    ];

    if (!allowed.includes(status_pembayaran)) {
      return res.status(400).json({
        message: 'Status pembayaran tidak valid.'
      });
    }

    const [rows] = await db.query(
      `UPDATE transaksi
       SET status_pembayaran = :status_pembayaran
       WHERE id = :id
       RETURNING id`,
      {
        replacements: {
          status_pembayaran,
          id: req.params.id
        }
      }
    );

    if (!rows.length) {
      return res.status(404).json({
        message: 'Transaksi tidak ditemukan.'
      });
    }

    return res.json({
      message: 'Status pembayaran diperbarui.'
    });
  } catch (err) {
    next(err);
  }
}

module.exports = {
  create,
  getMine,
  updateStatus
};