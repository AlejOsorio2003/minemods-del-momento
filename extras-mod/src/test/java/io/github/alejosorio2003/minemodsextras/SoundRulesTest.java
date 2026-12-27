package io.github.alejosorio2003.minemodsextras;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SoundRulesTest {
	@Test
	void weatherSoundsAreForcedRecordable() {
		assertTrue(SoundRules.forceRecordable("minecraft:weather.rain"));
		assertTrue(SoundRules.forceRecordable("minecraft:weather.rain.above"));
	}

	@Test
	void explosionIsForcedRecordable() {
		assertTrue(SoundRules.forceRecordable("minecraft:entity.generic.explode"));
	}

	@Test
	void otherSpammySoundsAreNotForced() {
		assertFalse(SoundRules.forceRecordable("minecraft:entity.player.hurt"));
		assertFalse(SoundRules.forceRecordable("minecraft:entity.experience_orb.pickup"));
	}

	@Test
	void musicDiscsAreRecognised() {
		assertTrue(SoundRules.isMusicDisc("minecraft:music_disc.cat"));
		assertTrue(SoundRules.isMusicDisc("music_disc.pigstep"));
	}

	@Test
	void backgroundMusicIsNotADisc() {
		assertFalse(SoundRules.isMusicDisc("minecraft:music.game"));
		assertFalse(SoundRules.isMusicDisc("minecraft:block.note_block.harp"));
	}

	@Test
	void userPatternsMatchByWildcardOrExactPath() {
		assertTrue(SoundRules.matchesAny(Set.of("weather.*"), "minecraft:weather.rain"));
		assertTrue(SoundRules.matchesAny(List.of("entity.generic.explode"), "minecraft:entity.generic.explode"));
		assertTrue(SoundRules.matchesAny(List.of("minecraft:music_disc.cat"), "minecraft:music_disc.cat"));
	}

	@Test
	void userPatternsDoNotMatchOtherSounds() {
		assertFalse(SoundRules.matchesAny(Set.of("weather.*"), "minecraft:entity.generic.explode"));
		assertFalse(SoundRules.matchesAny(Set.of(), "minecraft:weather.rain"));
	}
}
