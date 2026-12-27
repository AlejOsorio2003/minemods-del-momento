package io.github.alejosorio2003.minemodsextras.client;

import io.github.alejosorio2003.minemodsextras.RecordingLimits;

/** Limite de la grabacion en curso; lo lee el hilo de captura del microfono. */
public final class RecordingLimitClient {
	private static volatile int currentBytes = RecordingLimits.NORMAL_BYTES;

	private RecordingLimitClient() {
	}

	public static void setChallenge(String challengeKey) {
		currentBytes = RecordingLimits.recordingBytes(challengeKey);
	}

	public static int currentBytes() {
		return currentBytes;
	}
}
