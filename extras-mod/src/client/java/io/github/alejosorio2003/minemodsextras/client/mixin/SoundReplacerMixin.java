package io.github.alejosorio2003.minemodsextras.client.mixin;

import dev.soundmimic.client.ClientConfig;
import dev.soundmimic.client.SoundReplacer;
import io.github.alejosorio2003.minemodsextras.MineModsExtras;
import io.github.alejosorio2003.minemodsextras.SoundRules;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = SoundReplacer.class, remap = false)
public abstract class SoundReplacerMixin {
	/** Sound Mimic descarta todo lo de la categoria RECORDS; aqui los discos pasan a poder grabarse. */
	@Inject(method = "lockable", at = @At("HEAD"), cancellable = true)
	private static void minemodsextras$allowDiscs(SoundInstance instance, String ev, CallbackInfoReturnable<Boolean> cir) {
		if (MineModsExtras.config().recordDiscs() && instance.getSource() == SoundSource.RECORDS && SoundRules.isMusicDisc(ev)) {
			cir.setReturnValue(!ClientConfig.isIgnored(ev));
		}
	}
}
