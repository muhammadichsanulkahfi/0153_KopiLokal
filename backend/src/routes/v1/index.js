const router = require('express').Router();

router.use('/auth', require('./auth.routes'));
router.use('/kategori', require('./kategori.routes'));
router.use('/coffee', require('./coffee.routes'));
router.use('/pesanan', require('./pesanan.routes'));
router.use('/transaksi', require('./transaksi.routes'));

module.exports = router;
