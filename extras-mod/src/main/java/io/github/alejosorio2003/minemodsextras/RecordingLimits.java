package io.github.alejosorio2003.minemodsextras;

/** Limites de duracion: los discos graban 30 s; el resto, los 6 s originales de Sound Mimic. */
public final class RecordingLimits {
	private static final int RATE = 22050;
	private static final int BYTES_PER_SECOND = RATE * 2;
	/** Margen que Sound Mimic suma a la grabacion para validar un clip (268696 - 264600). */
	private static final int CLIP_MARGIN = 4096;

	public static final int NORMAL_SECONDS = 6;
	public static final int DISC_SECONDS = 30;
	public static final int NORMAL_BYTES = BYTES_PER_SECOND * NORMAL_SECONDS;
	public static final int DISC_BYTES = BYTES_PER_SECOND * DISC_SECONDS;
	public static final int ABSOLUTE_MAX_CLIP_BYTES = DISC_BYTES + CLIP_MARGIN;
	/** Tope del paquete que reparte las grabaciones; Fabric API lo divide si pasa de 1 MiB. */
	public static final int LARGE_PACKET_BYTES = 2 * 1024 * 1024;

	private static final String SOUND_PREFIX = "sound:";

	private RecordingLimits() {
	}

	public static boolean isDiscChallenge(String challengeKey) {
		return challengeKey != null && challengeKey.startsWith(SOUND_PREFIX)
				&& SoundRules.isMusicDisc(challengeKey.substring(SOUND_PREFIX.length()));
	}

	public static int recordingBytes(String challengeKey) {
		return isDiscChallenge(challengeKey) ? DISC_BYTES : NORMAL_BYTES;
	}

	public static int maxClipBytes(String challengeKey) {
		return recordingBytes(challengeKey) + CLIP_MARGIN;
	}

	public static int targetSeconds(String soundEvent) {
		return soundEvent != null && SoundRules.isMusicDisc(soundEvent) ? DISC_SECONDS : 10;
	}
}
