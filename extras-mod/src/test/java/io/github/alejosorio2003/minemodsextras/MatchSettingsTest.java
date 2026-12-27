package io.github.alejosorio2003.minemodsextras;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MatchSettingsTest {
	private static final ExtrasConfig LOCAL = new ExtrasConfig(true, 40.0F, true, true);

	@Test
	void serverValuesWinWhileConnected() {
		MatchSettings server = new MatchSettings(false, 10.0F);
		assertEquals(server, MatchSettings.resolve(LOCAL, server));
	}

	@Test
	void localValuesApplyWithoutServerRules() {
		assertEquals(new MatchSettings(true, 40.0F), MatchSettings.resolve(LOCAL, null));
	}

	@Test
	void takenFromConfig() {
		assertEquals(new MatchSettings(false, 25.0F), MatchSettings.of(new ExtrasConfig(false, 25.0F, false, false)));
	}

	@Test
	void serverThresholdIsClampedToPercentRange() {
		assertEquals(100.0F, new MatchSettings(true, 500.0F).passThreshold());
		assertEquals(0.0F, new MatchSettings(true, Float.NaN).passThreshold());
	}
}
