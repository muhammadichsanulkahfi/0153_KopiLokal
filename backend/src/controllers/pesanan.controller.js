const { QueryTypes } = require('sequelize');
const db = require('../config/sequelize');

async function create(req, res, next) {
  try {
    const { items } = req.body;

    if (!Array.isArray(items) || !items.length) {
      return res.status(400).json({
        message: 'items wajib berupa array dan tidak boleh kosong.'
      });
    }

    const result = await db.transaction(async (transaction) => {
      let total = 0;
      const normalized = [];

      for (const item of items) {
        const jumlah = Number(item.jumlah);

        if (!item.coffee_id || !Number.isInteger(jumlah) || jumlah < 1) {
          throw Object.assign(
            new Error('coffee_id dan jumlah yang valid wajib diisi.'),
            { status: 400 }
          );
        }

        const coffees = await db.query(
          `SELECT id, harga, stok
           FROM coffee
           WHERE id = :id
           FOR UPDATE`,
          {
            replacements: { id: item.coffee_id },
            type: QueryTypes.SELECT,
            transaction
          }
        );

        if (!coffees.length) {
          throw Object.assign(
            new Error(`Menu ${item.coffee_id} tidak ditemukan.`),
            { status: 404 }
          );
        }

        const coffee = coffees[0];

        if (Number(coffee.stok) < jumlah) {
          throw Object.assign(
            new Error(`Stok menu ${item.coffee_id} tidak mencukupi.`),
            { status: 400 }
          );
        }

        const harga = Number(coffee.harga);
        const subtotal = harga * jumlah;

        total += subtotal;

        normalized.push({
          coffee_id: coffee.id,
          jumlah,
          harga,
          subtotal
        });
      }

      const [orders] = await db.query(
        `INSERT INTO pesanan (user_id, total_harga, status)
         VALUES (:user_id, :total_harga, :status)
         RETURNING id`,
        {
          replacements: {
            user_id: req.user.id,
            total_harga: total,
            status: 'Menunggu'
          },
          transaction
        }
      );

      const pesananId = orders[0].id;

      for (const item of normalized) {
        await db.query(
          `INSERT INTO detail_pesanan
           (pesanan_id, coffee_id, jumlah, harga_satuan, subtotal)
           VALUES (:pesanan_id, :coffee_id, :jumlah, :harga, :subtotal)`,
          {
            replacements: {
              pesanan_id: pesananId,
              coffee_id: item.coffee_id,
              jumlah: item.jumlah,
              harga: item.harga,
              subtotal: item.subtotal
            },
            transaction
          }
        );

        await db.query(
          `UPDATE coffee
           SET stok = stok - :jumlah
           WHERE id = :id`,
          {
            replacements: {
              jumlah: item.jumlah,
              id: item.coffee_id
            },
            transaction
          }
        );
      }

      return {
        pesanan_id: pesananId,
        total_harga: total
      };
    });

    return res.status(201).json({
      message: 'Pesanan berhasil dibuat.',
      ...result
    });
  } catch (err) {
    next(err);
  }
}

async function getMine(req, res, next) {
  try {
    const orders = await db.query(
      `SELECT * FROM pesanan
       WHERE user_id = :user_id
       ORDER BY id DESC`,
      {
        replacements: { user_id: req.user.id },
        type: QueryTypes.SELECT
      }
    );

    for (const order of orders) {
      const items = await db.query(
        `SELECT d.*, c.nama, c.gambar
         FROM detail_pesanan d
         JOIN coffee c ON c.id = d.coffee_id
         WHERE d.pesanan_id = :pesanan_id`,
        {
          replacements: { pesanan_id: order.id },
          type: QueryTypes.SELECT
        }
      );

      order.items = items;
    }

    return res.json(orders);
  } catch (err) {
    next(err);
  }
}

async function updateStatus(req, res, next) {
  try {
    const { status } = req.body;

    const allowed = [
      'Menunggu',
      'Diproses',
      'Selesai',
      'Dibatalkan'
    ];

    if (!allowed.includes(status)) {
      return res.status(400).json({
        message: 'Status tidak valid.'
      });
    }

    const [rows] = await db.query(
      `UPDATE pesanan
       SET status = :status
       WHERE id = :id
       RETURNING id`,
      {
        replacements: {
          status,
          id: req.params.id
        }
      }
    );

    if (!rows.length) {
      return res.status(404).json({
        message: 'Pesanan tidak ditemukan.'
      });
    }

    return res.json({
      message: 'Status pesanan diperbarui.'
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