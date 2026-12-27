package io.github.alejosorio2003.minemodsextras.client.mixin;

import dev.soundmimic.client.Challenge;
import dev.soundmimic.client.gui.ChallengeScreen;
import io.github.alejosorio2003.minemodsextras.client.RecordingLimitClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Al abrir un reto se decide cuanto puede durar su grabacion. */
@Mixin(value = ChallengeScreen.class, remap = false)
public abstract class ChallengeScreenMixin {
	@Inject(method = "<init>", at = @At("TAIL"))
	private void minemodsextras$setLimit(Challenge challenge, CallbackInfo ci) {
		RecordingLimitClient.setChallenge(challenge.key());
	}
}
