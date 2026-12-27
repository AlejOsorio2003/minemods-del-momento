package io.github.alejosorio2003.minemodsextras;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Lado servidor: jugadores que tienen abierta la pantalla de grabar o de pintar. */
public final class BusyPlayers {
	private final Set<UUID> busy = ConcurrentHashMap.newKeySet();

	public void set(UUID player, boolean isBusy) {
		if (isBusy) {
			busy.add(player);
		} else {
			busy.remove(player);
		}
	}

	public boolean isBusy(UUID player) {
		return busy.contains(player);
	}

	public void remove(UUID player) {
		busy.remove(player);
	}
}
