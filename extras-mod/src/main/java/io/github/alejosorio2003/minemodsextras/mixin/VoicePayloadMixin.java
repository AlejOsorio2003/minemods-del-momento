package io.github.alejosorio2003.minemodsextras.mixin;

import dev.soundmimic.net.VoicePayload;
import io.github.alejosorio2003.minemodsextras.RecordingLimits;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/** Los clientes aceptan recibir grabaciones de hasta 30 s (lambda de lectura del CODEC). */
@Mixin(value = VoicePayload.class, remap = false)
public abstract class VoicePayloadMixin {
	@ModifyConstant(method = "lambda$static$1", constant = @Constant(intValue = 268696))
	private static int minemodsextras$receivedClipLimit(int original) {
		return RecordingLimits.ABSOLUTE_MAX_CLIP_BYTES;
	}
}
