package io.github.alejosorio2003.minemodsextras.client;

import dev.soundmimic.client.ClientConfig;
import io.github.alejosorio2003.minemodsextras.MatchSettings;
import io.github.alejosorio2003.minemodsextras.MineModsExtras;

/** Aplica a Sound Mimic las reglas de parecido: las del servidor si hay, si no las locales. */
public final class MatchRulesClient {
	private static volatile MatchSettings server;

	private MatchRulesClient() {
	}

	public static void setServer(MatchSettings settings) {
		server = settings;
		apply();
	}

	public static void apply() {
		MatchSettings s = MatchSettings.resolve(MineModsExtras.config(), server);
		ClientConfig.requireMatch = s.requireMatch();
		ClientConfig.passThreshold = s.passThreshold();
	}
}
