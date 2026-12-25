const db = require('../config/sequelize');
const { QueryTypes } = require('sequelize');

async function getAll(req, res, next) {
  try {
    const rows = await db.query(
      'SELECT * FROM kategori ORDER BY id DESC',
      { type: QueryTypes.SELECT }
    );

    res.json(rows);
  } catch (err) {
    next(err);
  }
}

async function create(req, res, next) {
  try {
    const { nama_kategori, deskripsi = null } = req.body;

    if (!nama_kategori) {
      return res.status(400).json({
        message: 'nama_kategori wajib diisi.'
      });
    }

    const [rows] = await db.query(
      `INSERT INTO kategori (nama_kategori, deskripsi)
       VALUES (:nama_kategori, :deskripsi)
       RETURNING id, nama_kategori, deskripsi`,
      {
        replacements: { nama_kategori, deskripsi }
      }
    );

    res.status(201).json(rows[0]);
  } catch (err) {
    next(err);
  }
}

async function update(req, res, next) {
  try {
    const { nama_kategori, deskripsi = null } = req.body;

    const [rows] = await db.query(
      `UPDATE kategori
       SET nama_kategori = :nama_kategori,
           deskripsi = :deskripsi
       WHERE id = :id
       RETURNING id`,
      {
        replacements: {
          nama_kategori,
          deskripsi,
          id: req.params.id
        }
      }
    );

    if (!rows.length) {
      return res.status(404).json({
        message: 'Kategori tidak ditemukan.'
      });
    }

    res.json({
      message: 'Kategori berhasil diperbarui.'
    });
  } catch (err) {
    next(err);
  }
}

async function remove(req, res, next) {
  try {
    const [rows] = await db.query(
      `DELETE FROM kategori
       WHERE id = :id
       RETURNING id`,
      {
        replacements: { id: req.params.id }
      }
    );

    if (!rows.length) {
      return res.status(404).json({
        message: 'Kategori tidak ditemukan.'
      });
    }

    res.json({
      message: 'Kategori berhasil dihapus.'
    });
  } catch (err) {
    next(err);
  }
}

module.exports = { getAll, create, update, remove };