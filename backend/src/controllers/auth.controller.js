const bcrypt = require('bcryptjs');
const jwt = require('jsonwebtoken');
const env = require('../config/env');
const db = require('../config/db');

// In-memory registered user cache for development when DB pool is idle
// Uses pre-hashed password for demo accounts (supports "bhoomi2026" from Android UI and "demo1234")
const DEMO_PASSWORD_HASH = bcrypt.hashSync("bhoomi2026", 10);

function normalizeLandholdingScale(scaleInput) {
  const s = (scaleInput || '').toLowerCase().trim();
  if (s.includes('marginal')) return 'Marginal (<1 ha)';
  if (s.includes('semi')) return 'Semi-medium (2-4 ha)';
  if (s.includes('small')) return 'Small (1-2 ha)';
  if (s.includes('large')) return 'Large (>10 ha)';
  if (s.includes('medium')) return 'Medium (4-10 ha)';
  return 'Small (1-2 ha)';
}

let users = [
  {
    id: "usr-demo-001",
    fullName: "Prajwal Gowda",
    phoneNumber: "9876543210",
    email: "prajwal@bhoomi.agri",
    passwordHash: DEMO_PASSWORD_HASH,
    geographicZone: "Southern Dry Zone",
    landholdingScale: "Small (1-2 ha)",
    state: "Karnataka",
    district: "Mandya",
    preferredLanguage: "kn"
  }
];

const register = async (req, res, next) => {
  try {
    const { fullName, phoneNumber, email, password, geographicZone, landholdingScale, state, district, preferredLanguage } = req.body;

    if (!fullName || !phoneNumber || !geographicZone || !landholdingScale) {
      return res.status(400).json({
        success: false,
        error: 'Mandatory fields missing: fullName, phoneNumber, geographicZone, and landholdingScale are required.'
      });
    }

    // Check duplicate account
    let existingUser = null;
    try {
      const dbCheck = await db.query('SELECT * FROM users WHERE phone_number = $1', [phoneNumber]);
      if (dbCheck && dbCheck.rows && dbCheck.rows.length > 0) {
        existingUser = dbCheck.rows[0];
      }
    } catch (_) {
      // Fallback to in-memory check
    }

    if (!existingUser) {
      existingUser = users.find(u => u.phoneNumber === phoneNumber);
    }

    if (existingUser) {
      return res.status(409).json({
        success: false,
        error: 'A cultivator account with this phone number already exists.'
      });
    }

    // Normalize landholdingScale to comply with DB check constraint
    const normalizedScale = normalizeLandholdingScale(landholdingScale);

    // Secure password hashing with bcrypt
    const rawPassword = password || 'bhoomi2026';
    const passwordHash = await bcrypt.hash(rawPassword, 10);
    const userId = `usr-${Date.now()}`;

    const newUser = {
      id: userId,
      fullName,
      phoneNumber,
      email: email || `${phoneNumber}@bhoomi.local`,
      passwordHash,
      geographicZone,
      landholdingScale: normalizedScale,
      state: state || 'Karnataka',
      district: district || 'Mandya',
      preferredLanguage: preferredLanguage || 'en'
    };

    // Attempt PostgreSQL persistence
    try {
      const insertRes = await db.query(
        `INSERT INTO users (full_name, phone_number, email, password_hash, geographic_zone, landholding_scale, state, district, preferred_language)
         VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9)
         RETURNING id`,
        [newUser.fullName, newUser.phoneNumber, newUser.email, newUser.passwordHash, newUser.geographicZone, newUser.landholdingScale, newUser.state, newUser.district, newUser.preferredLanguage]
      );
      if (insertRes && insertRes.rows && insertRes.rows[0]) {
        newUser.id = insertRes.rows[0].id;
      }
    } catch (dbErr) {
      console.error('PostgreSQL user insertion failed:', dbErr.message);
    }

    users.push(newUser);

    const token = jwt.sign(
      { id: newUser.id, phoneNumber: newUser.phoneNumber },
      env.JWT_SECRET,
      { expiresIn: '30d' }
    );

    const { passwordHash: _, ...safeUser } = newUser;

    res.status(201).json({
      success: true,
      message: 'Cultivator profile successfully registered in Bhoomi.',
      token,
      user: safeUser
    });
  } catch (err) {
    next(err);
  }
};

const login = async (req, res, next) => {
  try {
    const { phoneNumber, password } = req.body;

    if (!phoneNumber) {
      return res.status(400).json({
        success: false,
        error: 'Phone number is required.'
      });
    }

    let user = null;
    try {
      const dbRes = await db.query('SELECT * FROM users WHERE phone_number = $1', [phoneNumber]);
      if (dbRes && dbRes.rows && dbRes.rows.length > 0) {
        const row = dbRes.rows[0];
        user = {
          id: row.id,
          fullName: row.full_name,
          phoneNumber: row.phone_number,
          email: row.email,
          passwordHash: row.password_hash,
          geographicZone: row.geographic_zone,
          landholdingScale: row.landholding_scale,
          state: row.state,
          district: row.district,
          preferredLanguage: row.preferred_language
        };
      }
    } catch (_) {
      // DB offline; fallback to in-memory check
    }

    if (!user) {
      user = users.find(u => u.phoneNumber === phoneNumber);
    }

    if (!user) {
      return res.status(401).json({
        success: false,
        error: 'Invalid credentials. Cultivator account not found.'
      });
    }

    // Verify password if provided
    if (password && user.passwordHash) {
      const isDemoFallbackMatch =
        user.phoneNumber === "9876543210" &&
        (password === "bhoomi2026" || password === "demo1234");
      const isMatch = isDemoFallbackMatch || (await bcrypt.compare(password, user.passwordHash));
      if (!isMatch) {
        return res.status(401).json({
          success: false,
          error: 'Invalid credentials. Incorrect password.'
        });
      }
    }

    const token = jwt.sign(
      { id: user.id, phoneNumber: user.phoneNumber },
      env.JWT_SECRET,
      { expiresIn: '30d' }
    );

    const { passwordHash: _, ...safeUser } = user;

    res.json({
      success: true,
      message: 'Authentication successful.',
      token,
      user: safeUser
    });
  } catch (err) {
    next(err);
  }
};

const getProfile = async (req, res, next) => {
  try {
    const userId = req.user ? req.user.id : "usr-demo-001";
    let user = null;

    try {
      const dbRes = await db.query('SELECT * FROM users WHERE id = $1', [userId]);
      if (dbRes && dbRes.rows && dbRes.rows.length > 0) {
        const row = dbRes.rows[0];
        user = {
          id: row.id,
          fullName: row.full_name,
          phoneNumber: row.phone_number,
          email: row.email,
          geographicZone: row.geographic_zone,
          landholdingScale: row.landholding_scale,
          state: row.state,
          district: row.district,
          preferredLanguage: row.preferred_language
        };
      }
    } catch (_) {
      // Fallback
    }

    if (!user) {
      user = users.find(u => u.id === userId) || users[0];
    }

    const { passwordHash: _, ...safeUser } = user;
    res.json({
      success: true,
      user: safeUser
    });
  } catch (err) {
    next(err);
  }
};

module.exports = {
  register,
  login,
  getProfile
};
