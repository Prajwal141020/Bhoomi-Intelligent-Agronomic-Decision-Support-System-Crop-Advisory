// Bhoomi Automated Advisory & Notifications Controller

let notifications = [
  {
    id: "notif-001",
    userId: "usr-demo-001",
    title: "Cultivation Task Due: Basal NPK Placement",
    message: "Plot North Field is at Stage 3 (5 DAS). Recommended application: 100 kg DAP + 50 kg MOP / ha into the root puddle layer.",
    category: "Nutrient Schedule",
    isRead: false,
    actionRoute: "nutrient_schedule",
    createdAt: new Date(Date.now() - 3600000).toISOString()
  },
  {
    id: "notif-002",
    userId: "usr-demo-001",
    title: "Pathology Alert: Fungal Blast Vulnerability",
    message: "High relative humidity detected in Mandya district. Inspect rice leaf collars for spindle-shaped elliptical lesions.",
    category: "Pathology Alert",
    isRead: false,
    actionRoute: "pathology",
    createdAt: new Date(Date.now() - 86400000).toISOString()
  },
  {
    id: "notif-003",
    userId: "usr-demo-001",
    title: "Market Intelligence: Raichur APMC Price Benchmark",
    message: "Paddy MTU-1010 modal price indexed at ₹2,580/quintal. Wholesale arrivals up by 8% this week.",
    category: "Market Intelligence",
    isRead: true,
    actionRoute: "market_analysis",
    createdAt: new Date(Date.now() - 172800000).toISOString()
  }
];

const getNotifications = async (req, res, next) => {
  try {
    res.json({
      success: true,
      notifications
    });
  } catch (err) {
    next(err);
  }
};

const markAsRead = async (req, res, next) => {
  try {
    const { id } = req.params;
    const notif = notifications.find(n => n.id === id);
    if (notif) {
      notif.isRead = true;
    }
    res.json({
      success: true,
      message: 'Notification marked as read.',
      notification: notif
    });
  } catch (err) {
    next(err);
  }
};

module.exports = {
  getNotifications,
  markAsRead
};
