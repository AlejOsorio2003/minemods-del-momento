package io.github.alejosorio2003.minemodsextras;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Properties;
import org.junit.jupiter.api.Test;

class ExtrasConfigTest {
	private static Properties props(String... kv) {
		Properties p = new Properties();
		for (int i = 0; i < kv.length; i += 2) {
			p.setProperty(kv[i], kv[i + 1]);
		}
		return p;
	}

	@Test
	void defaultsReduceTheThresholdAndKeepInvulnerability() {
		ExtrasConfig c = ExtrasConfig.parse(new Properties());
		assertTrue(c.requireMatch());
		assertEquals(25.0F, c.passThreshold());
		assertTrue(c.invulnerableWhileBusy());
		assertTrue(c.recordDiscs());
	}

	@Test
	void readsCustomValues() {
		ExtrasConfig c = ExtrasConfig.parse(props("requireMatch", "false", "passThreshold", "10",
				"invulnerableWhileBusy", "false", "recordDiscs", "false"));
		assertFalse(c.requireMatch());
		assertEquals(10.0F, c.passThreshold());
		assertFalse(c.invulnerableWhileBusy());
		assertFalse(c.recordDiscs());
	}

	@Test
	void clampsThresholdToPercentRange() {
		assertEquals(100.0F, ExtrasConfig.parse(props("passThreshold", "250")).passThreshold());
		assertEquals(0.0F, ExtrasConfig.parse(props("passThreshold", "-5")).passThreshold());
	}

	@Test
	void invalidValuesFallBackToDefaults() {
		ExtrasConfig c = ExtrasConfig.parse(props("passThreshold", "mucho", "requireMatch", "quizas"));
		assertEquals(25.0F, c.passThreshold());
		assertTrue(c.requireMatch());
	}

	@Test
	void writesEveryKeyBack() {
		Properties out = ExtrasConfig.parse(props("passThreshold", "40")).toProperties();
		assertEquals("40.0", out.getProperty("passThreshold"));
		assertEquals("true", out.getProperty("requireMatch"));
		assertEquals("true", out.getProperty("invulnerableWhileBusy"));
		assertEquals("true", out.getProperty("recordDiscs"));
	}
}
