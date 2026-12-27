package io.github.alejosorio2003.minemodsextras;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RecordingLimitsTest {
	private static final int SIX_SECONDS = 22050 * 2 * 6;
	private static final int THIRTY_SECONDS = 22050 * 2 * 30;

	@Test
	void discChallengesRecordThirtySeconds() {
		assertEquals(THIRTY_SECONDS, RecordingLimits.recordingBytes("sound:minecraft:music_disc.cat"));
	}

	@Test
	void otherChallengesKeepSoundMimicsSixSeconds() {
		assertEquals(SIX_SECONDS, RecordingLimits.recordingBytes("sound:minecraft:weather.rain"));
		assertEquals(SIX_SECONDS, RecordingLimits.recordingBytes("walk"));
		assertEquals(SIX_SECONDS, RecordingLimits.recordingBytes(null));
	}

	@Test
	void serverAcceptsLongClipsOnlyForDiscs() {
		assertEquals(THIRTY_SECONDS + 4096, RecordingLimits.maxClipBytes("sound:minecraft:music_disc.pigstep"));
		assertEquals(SIX_SECONDS + 4096, RecordingLimits.maxClipBytes("mine:minecraft:stone"));
	}

	@Test
	void absoluteLimitCoversTheLongestClip() {
		assertEquals(THIRTY_SECONDS + 4096, RecordingLimits.ABSOLUTE_MAX_CLIP_BYTES);
		assertTrue(RecordingLimits.LARGE_PACKET_BYTES > RecordingLimits.ABSOLUTE_MAX_CLIP_BYTES + 2048);
	}

	@Test
	void targetSoundLengthFollowsTheSameRule() {
		assertEquals(30, RecordingLimits.targetSeconds("minecraft:music_disc.cat"));
		assertEquals(10, RecordingLimits.targetSeconds("minecraft:entity.generic.explode"));
	}

	@Test
	void recognisesDiscChallengeKeys() {
		assertTrue(RecordingLimits.isDiscChallenge("sound:minecraft:music_disc.cat"));
		assertFalse(RecordingLimits.isDiscChallenge("use:minecraft:jukebox"));
		assertFalse(RecordingLimits.isDiscChallenge("music_disc.cat"));
	}
}
