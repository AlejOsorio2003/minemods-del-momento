package io.github.alejosorio2003.minemodsextras;

/** Cuanto se tiene que parecer una grabacion al sonido original. */
public record MatchSettings(boolean requireMatch, float passThreshold) {
	public MatchSettings {
		passThreshold = Float.isFinite(passThreshold) ? Math.max(0.0F, Math.min(100.0F, passThreshold)) : 0.0F;
	}

	public static MatchSettings of(ExtrasConfig config) {
		return new MatchSettings(config.requireMatch(), config.passThreshold());
	}

	/** Las reglas del servidor mandan mientras se esta conectado; si no hay, las locales. */
	public static MatchSettings resolve(ExtrasConfig local, MatchSettings server) {
		return server != null ? server : of(local);
	}
}
