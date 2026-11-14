const express = require('express');
const router = express.Router();
const notificationsController = require('../controllers/notifications.controller');

router.get('/', notificationsController.getNotifications);
router.patch('/:id/read', notificationsController.markAsRead);

module.exports = router;
