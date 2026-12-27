package io.github.alejosorio2003.minemodsextras;

import java.util.Set;

/** Lado cliente: recuerda si el jugador esta grabando o pintando y avisa solo cuando cambia. */
public final class BusyTracker {
	public static final Set<String> BUSY_SCREENS = Set.of(
			"dev.soundmimic.client.gui.ChallengeScreen",
			"com.paintedvoid.client.PaintScreen");

	private boolean busy;

	public static boolean isBusyScreen(String className) {
		return className != null && BUSY_SCREENS.contains(className);
	}

	/** @return el nuevo estado si cambio, o {@code null} si sigue igual. */
	public Boolean update(boolean nowBusy) {
		if (nowBusy == busy) {
			return null;
		}
		busy = nowBusy;
		return nowBusy;
	}

	public void reset() {
		busy = false;
	}
}
