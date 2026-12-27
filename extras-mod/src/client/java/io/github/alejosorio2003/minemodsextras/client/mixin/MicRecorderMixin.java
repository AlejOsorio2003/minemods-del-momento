package io.github.alejosorio2003.minemodsextras.client.mixin;

import dev.soundmimic.client.audio.MicRecorder;
import io.github.alejosorio2003.minemodsextras.client.RecordingLimitClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/** El microfono graba hasta 30 s en retos de discos (6 s en el resto). */
@Mixin(value = MicRecorder.class, remap = false)
public abstract class MicRecorderMixin {
	@ModifyConstant(method = {"isFull", "append"}, constant = @Constant(intValue = 264600))
	private int minemodsextras$recordingLimit(int original) {
		return RecordingLimitClient.currentBytes();
	}
}
