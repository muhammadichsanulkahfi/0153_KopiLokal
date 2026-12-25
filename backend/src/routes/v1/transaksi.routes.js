const router = require('express').Router();
const c = require('../../controllers/transaksi.controller');
const { authenticateToken, requireAdmin } = require('../../middlewares/auth.middleware');

router.post('/', authenticateToken, c.create);
router.get('/me', authenticateToken, c.getMine);
router.patch('/:id/status', authenticateToken, requireAdmin, c.updateStatus);
module.exports = router;
