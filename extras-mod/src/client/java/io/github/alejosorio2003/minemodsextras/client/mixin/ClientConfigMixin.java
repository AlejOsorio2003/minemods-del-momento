package io.github.alejosorio2003.minemodsextras.client.mixin;

import dev.soundmimic.client.ClientConfig;
import io.github.alejosorio2003.minemodsextras.ExtrasConfig;
import io.github.alejosorio2003.minemodsextras.MineModsExtras;
import io.github.alejosorio2003.minemodsextras.SoundRules;
import java.nio.file.Path;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ClientConfig.class, remap = false)
public abstract class ClientConfigMixin {
	/** Lluvia y explosiones dejan de estar en la lista "spam", salvo que el jugador las ignore a mano. */
	@Inject(method = "isIgnored", at = @At("HEAD"), cancellable = true)
	private static void minemodsextras$allowForcedSounds(String ev, CallbackInfoReturnable<Boolean> cir) {
		if (SoundRules.forceRecordable(ev)) {
			cir.setReturnValue(SoundRules.matchesAny(ClientConfig.ignoredSounds, ev));
		}
	}

	/** Aplica el umbral de parecido del pack despues de que Sound Mimic lea su propio archivo. */
	@Inject(method = "load", at = @At("TAIL"))
	private static void minemodsextras$applyThreshold(Path configDir, CallbackInfo ci) {
		ExtrasConfig c = MineModsExtras.config();
		ClientConfig.requireMatch = c.requireMatch();
		ClientConfig.passThreshold = c.passThreshold();
	}
}
