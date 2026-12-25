const bcrypt = require('bcryptjs');
const jwt = require('jsonwebtoken');
const { QueryTypes } = require('sequelize');
const db = require('../config/sequelize');
const {
  createAccessToken,
  createRefreshToken,
  hashToken
} = require('../utils/token');

async function register(req, res, next) {
  try {
    const { nama, email, password } = req.body;

    if (!nama || !email || !password) {
      return res.status(400).json({
        message: 'Nama, email, dan password wajib diisi.'
      });
    }

    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
      return res.status(400).json({
        message: 'Format email tidak valid.'
      });
    }

    if (password.length < 8) {
      return res.status(400).json({
        message: 'Password minimal 8 karakter.'
      });
    }

    const existing = await db.query(
      'SELECT id FROM "user" WHERE email = :email',
      {
        replacements: { email },
        type: QueryTypes.SELECT
      }
    );

    if (existing.length) {
      return res.status(409).json({
        message: 'Email sudah terdaftar.'
      });
    }

    const passwordHash = await bcrypt.hash(password, 12);

    const [user] = await db.query(
      `INSERT INTO "user" (nama, email, password_hash, role)
       VALUES (:nama, :email, :passwordHash, 'pelanggan')
       RETURNING id, nama, email, role`,
      {
        replacements: { nama, email, passwordHash },
        type: QueryTypes.SELECT
      }
    );

    const accessToken = createAccessToken(user);
    const refreshToken = createRefreshToken(user);

    await db.query(
      `UPDATE "user"
       SET refresh_token_hash = :tokenHash,
           updated_at = CURRENT_TIMESTAMP
       WHERE id = :id`,
      {
        replacements: {
          tokenHash: hashToken(refreshToken),
          id: user.id
        }
      }
    );

    res.status(201).json({
      message: 'Registrasi berhasil.',
      user,
      accessToken,
      refreshToken
    });
  } catch (err) {
    if (err.name === 'SequelizeUniqueConstraintError') {
      return res.status(409).json({
        message: 'Email sudah terdaftar.'
      });
    }

    next(err);
  }
}

async function login(req, res, next) {
  try {
    const { email, password } = req.body;

    if (!email || !password) {
      return res.status(400).json({
        message: 'Email dan password wajib diisi.'
      });
    }

    const rows = await db.query(
      `SELECT id, nama, email, password_hash, role
       FROM "user" WHERE email = :email`,
      {
        replacements: { email },
        type: QueryTypes.SELECT
      }
    );

    if (
      !rows.length ||
      !(await bcrypt.compare(password, rows[0].password_hash))
    ) {
      return res.status(401).json({
        message: 'Email atau password salah.'
      });
    }

    const user = {
      id: rows[0].id,
      nama: rows[0].nama,
      email: rows[0].email,
      role: rows[0].role
    };

    const accessToken = createAccessToken(user);
    const refreshToken = createRefreshToken(user);

    await db.query(
      `UPDATE "user"
       SET refresh_token_hash = :tokenHash,
           updated_at = CURRENT_TIMESTAMP
       WHERE id = :id`,
      {
        replacements: {
          tokenHash: hashToken(refreshToken),
          id: user.id
        }
      }
    );

    res.json({
      message: 'Login berhasil.',
      user,
      accessToken,
      refreshToken
    });
  } catch (err) {
    next(err);
  }
}

async function refresh(req, res, next) {
  try {
    const { refreshToken } = req.body;

    if (!refreshToken) {
      return res.status(400).json({
        message: 'Refresh token wajib dikirim.'
      });
    }

    const payload = jwt.verify(
      refreshToken,
      process.env.JWT_REFRESH_SECRET
    );

    if (payload.type !== 'refresh') {
      return res.status(401).json({
        message: 'Refresh token tidak valid.'
      });
    }

    const rows = await db.query(
      `SELECT id, nama, email, role, refresh_token_hash
       FROM "user" WHERE id = :id`,
      {
        replacements: { id: payload.id },
        type: QueryTypes.SELECT
      }
    );

    if (
      !rows.length ||
      rows[0].refresh_token_hash !== hashToken(refreshToken)
    ) {
      return res.status(401).json({
        message: 'Refresh token tidak cocok.'
      });
    }

    const user = {
      id: rows[0].id,
      nama: rows[0].nama,
      email: rows[0].email,
      role: rows[0].role
    };

    const newAccessToken = createAccessToken(user);
    const newRefreshToken = createRefreshToken(user);

    await db.query(
      `UPDATE "user"
       SET refresh_token_hash = :tokenHash,
           updated_at = CURRENT_TIMESTAMP
       WHERE id = :id`,
      {
        replacements: {
          tokenHash: hashToken(newRefreshToken),
          id: user.id
        }
      }
    );

    res.json({
      accessToken: newAccessToken,
      refreshToken: newRefreshToken
    });
  } catch (err) {
    if (
      err.name === 'JsonWebTokenError' ||
      err.name === 'TokenExpiredError'
    ) {
      return res.status(401).json({
        message: 'Refresh token tidak valid atau kedaluwarsa.'
      });
    }

    next(err);
  }
}

async function logout(req, res, next) {
  try {
    await db.query(
      `UPDATE "user"
       SET refresh_token_hash = NULL,
           updated_at = CURRENT_TIMESTAMP
       WHERE id = :id`,
      {
        replacements: { id: req.user.id }
      }
    );

    res.json({
      message: 'Logout berhasil.'
    });
  } catch (err) {
    next(err);
  }
}

module.exports = { register, login, refresh, logout };