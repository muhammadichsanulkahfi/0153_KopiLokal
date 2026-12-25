const router = require('express').Router();
const c = require('../../controllers/kategori.controller');
const { authenticateToken, requireAdmin } = require('../../middlewares/auth.middleware');

router.get('/', c.getAll);
router.post('/', authenticateToken, requireAdmin, c.create);
router.put('/:id', authenticateToken, requireAdmin, c.update);
router.delete('/:id', authenticateToken, requireAdmin, c.remove);
module.exports = router;
