const { QueryTypes } = require("sequelize");
const db = require("../config/sequelize");

exports.getAll = async (req, res) => {
  try {
    const rows = await db.query(
      `SELECT c.*, k.nama_kategori
       FROM coffee c
       JOIN kategori k ON c.kategori_id = k.id
       ORDER BY c.id DESC`,
      { type: QueryTypes.SELECT }
    );

    res.json(rows);
  } catch (error) {
    res.status(500).json({ message: error.message });
  }
};

exports.getOne = async (req, res) => {
  try {
    const rows = await db.query(
      `SELECT c.*, k.nama_kategori
       FROM coffee c
       JOIN kategori k ON c.kategori_id = k.id
       WHERE c.id = :id`,
      {
        replacements: { id: req.params.id },
        type: QueryTypes.SELECT
      }
    );

    if (!rows.length) {
      return res.status(404).json({
        message: "Menu tidak ditemukan."
      });
    }

    res.json(rows[0]);
  } catch (error) {
    res.status(500).json({ message: error.message });
  }
};

exports.create = async (req, res) => {
  try {
    const {
      nama,
      kategori_id,
      harga,
      deskripsi = null,
      stok = 0,
      gambar = null
    } = req.body;

    if (!nama || !kategori_id || harga == null) {
      return res.status(400).json({
        message: "Nama, kategori, dan harga wajib diisi."
      });
    }

    const [rows] = await db.query(
      `INSERT INTO coffee
       (nama, kategori_id, harga, deskripsi, stok, gambar)
       VALUES
       (:nama, :kategori_id, :harga, :deskripsi, :stok, :gambar)
       RETURNING id`,
      {
        replacements: {
          nama,
          kategori_id,
          harga,
          deskripsi,
          stok,
          gambar
        }
      }
    );

    res.status(201).json({
      message: "Menu berhasil ditambahkan.",
      id: rows[0].id
    });
  } catch (error) {
    res.status(500).json({ message: error.message });
  }
};

exports.update = async (req, res) => {
  try {
    const {
      nama,
      kategori_id,
      harga,
      deskripsi = null,
      stok = 0,
      gambar = null
    } = req.body;

    const [rows] = await db.query(
      `UPDATE coffee
       SET nama = :nama,
           kategori_id = :kategori_id,
           harga = :harga,
           deskripsi = :deskripsi,
           stok = :stok,
           gambar = :gambar
       WHERE id = :id
       RETURNING id`,
      {
        replacements: {
          id: req.params.id,
          nama,
          kategori_id,
          harga,
          deskripsi,
          stok,
          gambar
        }
      }
    );

    if (!rows.length) {
      return res.status(404).json({
        message: "Menu tidak ditemukan."
      });
    }

    res.json({
      message: "Menu berhasil diperbarui."
    });
  } catch (error) {
    res.status(500).json({ message: error.message });
  }
};

exports.remove = async (req, res) => {
  try {
    const [rows] = await db.query(
      `DELETE FROM coffee
       WHERE id = :id
       RETURNING id`,
      {
        replacements: { id: req.params.id }
      }
    );

    if (!rows.length) {
      return res.status(404).json({
        message: "Menu tidak ditemukan."
      });
    }

    res.json({
      message: "Menu berhasil dihapus."
    });
  } catch (error) {
    res.status(500).json({ message: error.message });
  }
};