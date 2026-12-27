package io.github.alejosorio2003.minemodsextras.mixin;

import dev.soundmimic.server.MimicStorage;
import io.github.alejosorio2003.minemodsextras.RecordingLimits;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/** Al cargar el mundo, las grabaciones largas guardadas en disco no se descartan. */
@Mixin(value = MimicStorage.class, remap = false)
public abstract class MimicStorageMixin {
	@ModifyConstant(method = "readVoice", constant = @Constant(intValue = 268696))
	private static int minemodsextras$storedClipLimit(int original) {
		return RecordingLimits.ABSOLUTE_MAX_CLIP_BYTES;
	}
}
