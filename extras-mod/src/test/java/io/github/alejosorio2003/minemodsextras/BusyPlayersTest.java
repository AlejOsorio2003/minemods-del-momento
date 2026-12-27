package io.github.alejosorio2003.minemodsextras;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;
import org.junit.jupiter.api.Test;

class BusyPlayersTest {
	@Test
	void marksAndClearsPlayers() {
		BusyPlayers b = new BusyPlayers();
		UUID a = UUID.randomUUID();
		UUID other = UUID.randomUUID();
		b.set(a, true);
		assertTrue(b.isBusy(a));
		assertFalse(b.isBusy(other));
		b.set(a, false);
		assertFalse(b.isBusy(a));
	}

	@Test
	void removeClearsOnDisconnect() {
		BusyPlayers b = new BusyPlayers();
		UUID a = UUID.randomUUID();
		b.set(a, true);
		b.remove(a);
		assertFalse(b.isBusy(a));
	}
}
