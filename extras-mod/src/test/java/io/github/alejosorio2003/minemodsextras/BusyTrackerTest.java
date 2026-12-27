package io.github.alejosorio2003.minemodsextras;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class BusyTrackerTest {
	@Test
	void reportsOnlyChanges() {
		BusyTracker t = new BusyTracker();
		assertNull(t.update(false));
		assertEquals(Boolean.TRUE, t.update(true));
		assertNull(t.update(true));
		assertEquals(Boolean.FALSE, t.update(false));
	}

	@Test
	void resetForgetsBusyState() {
		BusyTracker t = new BusyTracker();
		t.update(true);
		t.reset();
		assertEquals(Boolean.TRUE, t.update(true));
	}

	@Test
	void recognisesRecordingAndPaintingScreens() {
		assertEquals(true, BusyTracker.isBusyScreen("dev.soundmimic.client.gui.ChallengeScreen"));
		assertEquals(true, BusyTracker.isBusyScreen("com.paintedvoid.client.PaintScreen"));
		assertEquals(false, BusyTracker.isBusyScreen("net.minecraft.client.gui.screens.inventory.InventoryScreen"));
		assertEquals(false, BusyTracker.isBusyScreen(null));
	}
}
