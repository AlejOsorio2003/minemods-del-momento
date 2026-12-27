package io.github.alejosorio2003.minemodsextras;

import java.util.Properties;

/** Configuracion del pack: config/minemods-extras.properties. */
public record ExtrasConfig(boolean requireMatch, float passThreshold, boolean invulnerableWhileBusy, boolean recordDiscs) {
	public static final ExtrasConfig DEFAULTS = new ExtrasConfig(true, 25.0F, true, true);

	public static ExtrasConfig parse(Properties p) {
		return new ExtrasConfig(
				bool(p, "requireMatch", DEFAULTS.requireMatch),
				percent(p, "passThreshold", DEFAULTS.passThreshold),
				bool(p, "invulnerableWhileBusy", DEFAULTS.invulnerableWhileBusy),
				bool(p, "recordDiscs", DEFAULTS.recordDiscs));
	}

	public Properties toProperties() {
		Properties p = new Properties();
		p.setProperty("requireMatch", Boolean.toString(requireMatch));
		p.setProperty("passThreshold", Float.toString(passThreshold));
		p.setProperty("invulnerableWhileBusy", Boolean.toString(invulnerableWhileBusy));
		p.setProperty("recordDiscs", Boolean.toString(recordDiscs));
		return p;
	}

	private static boolean bool(Properties p, String key, boolean def) {
		String v = p.getProperty(key);
		if (v == null) {
			return def;
		}
		v = v.trim();
		if (v.equalsIgnoreCase("true")) {
			return true;
		}
		return v.equalsIgnoreCase("false") ? false : def;
	}

	private static float percent(Properties p, String key, float def) {
		String v = p.getProperty(key);
		if (v == null) {
			return def;
		}
		try {
			float f = Float.parseFloat(v.trim());
			return Float.isFinite(f) ? Math.max(0.0F, Math.min(100.0F, f)) : def;
		} catch (NumberFormatException e) {
			return def;
		}
	}
}
