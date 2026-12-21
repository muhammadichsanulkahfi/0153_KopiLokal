
const { Pool } = require('pg');
require('dotenv').config();

const pool = new Pool({
    connectionString: process.env.DATABASE_URL,
    ssl: process.env.DATABASE_SSL === 'true'
        ? { rejectUnauthorized: false }
        : false
});

pool.on('connect', () => {
    console.log('PostgreSQL berhasil terhubung!');
});

pool.on('error', (err) => {
    console.error('Database error:', err.message);
});

module.exports = pool;
