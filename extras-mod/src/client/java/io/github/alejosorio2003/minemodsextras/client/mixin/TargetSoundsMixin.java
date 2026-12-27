package io.github.alejosorio2003.minemodsextras.client.mixin;

import dev.soundmimic.client.audio.TargetSounds;
import io.github.alejosorio2003.minemodsextras.RecordingLimits;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** El sonido de referencia de un disco se carga 30 s (no 10) para escucharlo y comparar. */
@Mixin(value = TargetSounds.class, remap = false)
public abstract class TargetSoundsMixin {
	@Unique
	private static final ThreadLocal<String> minemodsextras$event = new ThreadLocal<>();

	@Inject(method = "load", at = @At("HEAD"))
	private static void minemodsextras$rememberEvent(Identifier soundEvent, long seed, CallbackInfoReturnable<?> cir) {
		minemodsextras$event.set(soundEvent != null ? soundEvent.toString() : null);
	}

	@ModifyConstant(method = "load", constant = @Constant(intValue = 10))
	private static int minemodsextras$targetSeconds(int original) {
		return RecordingLimits.targetSeconds(minemodsextras$event.get());
	}
}
