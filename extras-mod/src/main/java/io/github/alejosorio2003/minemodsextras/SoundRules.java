package io.github.alejosorio2003.minemodsextras;

import java.util.Collection;
import java.util.List;

/** Reglas puras (sin clases de Minecraft) sobre que sonidos se pueden grabar. */
public final class SoundRules {
	/** Sonidos que Sound Mimic ignora por "spam" y que este pack quiere poder grabar. */
	public static final List<String> FORCED = List.of("weather.*", "entity.generic.explode");

	private static final String DISC_PREFIX = "music_disc.";

	private SoundRules() {
	}

	public static boolean forceRecordable(String event) {
		return matchesAny(FORCED, event);
	}

	public static boolean isMusicDisc(String event) {
		return path(event).startsWith(DISC_PREFIX);
	}

	/** Mismo formato que el {@code ignoredSounds} de Sound Mimic: exacto o prefijo terminado en '*'. */
	public static boolean matchesAny(Collection<String> patterns, String event) {
		String path = path(event);
		for (String pattern : patterns) {
			if (pattern.endsWith("*")) {
				String prefix = pattern.substring(0, pattern.length() - 1);
				if (event.startsWith(prefix) || path.startsWith(prefix)) {
					return true;
				}
			} else if (pattern.equals(event) || pattern.equals(path)) {
				return true;
			}
		}
		return false;
	}

	private static String path(String event) {
		return event.substring(event.indexOf(':') + 1);
	}
}
