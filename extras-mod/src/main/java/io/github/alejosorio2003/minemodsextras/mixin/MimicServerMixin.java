package io.github.alejosorio2003.minemodsextras.mixin;

import dev.soundmimic.net.UploadChunkPayload;
import dev.soundmimic.server.MimicServer;
import io.github.alejosorio2003.minemodsextras.RecordingLimits;
import java.util.UUID;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** El servidor acepta subidas de hasta 30 s, pero solo para retos de discos. */
@Mixin(value = MimicServer.class, remap = false)
public abstract class MimicServerMixin {
	@Unique
	private static final ThreadLocal<String> minemodsextras$key = new ThreadLocal<>();

	@Inject(method = "receive", at = @At("HEAD"))
	private static void minemodsextras$rememberKey(UUID player, String owner, UploadChunkPayload chunk,
			CallbackInfoReturnable<?> cir) {
		minemodsextras$key.set(chunk.key());
	}

	@ModifyConstant(method = "receive", constant = @Constant(intValue = 268696))
	private static int minemodsextras$clipLimit(int original) {
		return RecordingLimits.maxClipBytes(minemodsextras$key.get());
	}
}
