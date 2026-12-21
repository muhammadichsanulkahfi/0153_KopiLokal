
const pool = require('../config/db');
const bcrypt = require('bcryptjs');
const jwt = require('jsonwebtoken');
const crypto = require('crypto');

function hashToken(token) {
    return crypto.createHash('sha256').update(token).digest('hex');
}

function generateTokens(user) {
    const payload = {
        sub: user.id,
        role: user.role
    };

    const accessToken = jwt.sign(
        payload,
        process.env.JWT_ACCESS_SECRET,
        { expiresIn: process.env.ACCESS_TOKEN_EXPIRES || '15m' }
    );

    const refreshToken = jwt.sign(
        payload,
        process.env.JWT_REFRESH_SECRET,
        { expiresIn: process.env.REFRESH_TOKEN_EXPIRES || '7d' }
    );

    return { accessToken, refreshToken };
}

// REGISTER
exports.register = async (req, res) => {
    try {
        const { nama, email, password } = req.body;

        if (!nama || !email || !password) {
            return res.status(400).json({
                message: 'Nama, email, dan password wajib diisi'
            });
        }

        if (password.length < 8) {
            return res.status(400).json({
                message: 'Password minimal 8 karakter'
            });
        }

        const emailNormal = email.trim().toLowerCase();

        const passwordHash = await bcrypt.hash(password, 12);

        const result = await pool.query(
            `INSERT INTO users (nama, email, password_hash)
             VALUES ($1, $2, $3)
             RETURNING id, nama, email, role`,
            [nama.trim(), emailNormal, passwordHash]
        );

        const user = result.rows[0];
        const tokens = generateTokens(user);

        await pool.query(
            'UPDATE users SET refresh_token_hash = $1 WHERE id = $2',
            [hashToken(tokens.refreshToken), user.id]
        );

        return res.status(201).json({
            message: 'Registrasi berhasil',
            user,
            ...tokens
        });

    } catch (error) {
        if (error.code === '23505') {
            return res.status(409).json({
                message: 'Email sudah terdaftar'
            });
        }

        console.error('Register error:', error.message);
        return res.status(500).json({
            message: 'Terjadi kesalahan pada server'
        });
    }
};

// LOGIN
exports.login = async (req, res) => {
    try {
        const { email, password } = req.body;

        if (!email || !password) {
            return res.status(400).json({
                message: 'Email dan password wajib diisi'
            });
        }

        const result = await pool.query(
            'SELECT * FROM users WHERE email = $1',
            [email.trim().toLowerCase()]
        );

        if (result.rows.length === 0) {
            return res.status(401).json({
                message: 'Email atau password salah'
            });
        }

        const userData = result.rows[0];

        const passwordValid = await bcrypt.compare(
            password,
            userData.password_hash
        );

        if (!passwordValid) {
            return res.status(401).json({
                message: 'Email atau password salah'
            });
        }

        const user = {
            id: userData.id,
            nama: userData.nama,
            email: userData.email,
            role: userData.role
        };

        const tokens = generateTokens(user);

        await pool.query(
            'UPDATE users SET refresh_token_hash = $1 WHERE id = $2',
            [hashToken(tokens.refreshToken), user.id]
        );

        return res.status(200).json({
            message: 'Login berhasil',
            user,
            ...tokens
        });

    } catch (error) {
        console.error('Login error:', error.message);
        return res.status(500).json({
            message: 'Terjadi kesalahan pada server'
        });
    }
};

// REFRESH TOKEN
exports.refresh = async (req, res) => {
    try {
        const { refreshToken } = req.body;

        if (!refreshToken) {
            return res.status(401).json({
                message: 'Refresh token wajib dikirim'
            });
        }

        const decoded = jwt.verify(
            refreshToken,
            process.env.JWT_REFRESH_SECRET
        );

        const result = await pool.query(
            'SELECT id, nama, email, role, refresh_token_hash FROM users WHERE id = $1',
            [decoded.sub]
        );

        if (result.rows.length === 0) {
            return res.status(401).json({
                message: 'Pengguna tidak ditemukan'
            });
        }

        const userData = result.rows[0];

        if (
            !userData.refresh_token_hash ||
            hashToken(refreshToken) !== userData.refresh_token_hash
        ) {
            return res.status(401).json({
                message: 'Refresh token tidak valid'
            });
        }

        const user = {
            id: userData.id,
            nama: userData.nama,
            email: userData.email,
            role: userData.role
        };

        const tokens = generateTokens(user);

        await pool.query(
            'UPDATE users SET refresh_token_hash = $1 WHERE id = $2',
            [hashToken(tokens.refreshToken), user.id]
        );

        return res.status(200).json({
            message: 'Token berhasil diperbarui',
            ...tokens
        });

    } catch (error) {
        return res.status(401).json({
            message: 'Refresh token tidak valid atau kedaluwarsa'
        });
    }
};

// LOGOUT
exports.logout = async (req, res) => {
    try {
        const { userId } = req.body;

        if (!userId) {
            return res.status(400).json({
                message: 'User ID wajib dikirim'
            });
        }

        await pool.query(
            'UPDATE users SET refresh_token_hash = NULL WHERE id = $1',
            [userId]
        );

        return res.status(200).json({
            message: 'Logout berhasil'
        });

    } catch (error) {
        console.error('Logout error:', error.message);
        return res.status(500).json({
            message: 'Terjadi kesalahan pada server'
        });
    }
};
