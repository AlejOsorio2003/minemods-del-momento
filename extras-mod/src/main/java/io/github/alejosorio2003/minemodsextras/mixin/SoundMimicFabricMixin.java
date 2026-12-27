package io.github.alejosorio2003.minemodsextras.mixin;

import dev.soundmimic.fabric.SoundMimicFabric;
import dev.soundmimic.net.VoicePayload;
import io.github.alejosorio2003.minemodsextras.RecordingLimits;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Las grabaciones de 30 s pasan de 1 MiB: se registra VoicePayload como paquete grande (Fabric lo divide). */
@Mixin(value = SoundMimicFabric.class, remap = false)
public abstract class SoundMimicFabricMixin {
	@SuppressWarnings({"rawtypes", "unchecked"})
	@Redirect(method = "onInitialize", at = @At(value = "INVOKE",
			target = "Lnet/fabricmc/fabric/api/networking/v1/PayloadTypeRegistry;register(Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload$Type;Lnet/minecraft/network/codec/StreamCodec;)Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload$TypeAndCodec;"))
	private CustomPacketPayload.TypeAndCodec minemodsextras$registerVoiceAsLarge(PayloadTypeRegistry registry,
			CustomPacketPayload.Type type, StreamCodec codec) {
		if (type == VoicePayload.TYPE) {
			return registry.registerLarge(type, codec, RecordingLimits.LARGE_PACKET_BYTES);
		}
		return registry.register(type, codec);
	}
}
