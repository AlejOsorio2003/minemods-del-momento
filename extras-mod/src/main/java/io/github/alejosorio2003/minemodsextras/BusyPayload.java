package io.github.alejosorio2003.minemodsextras;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** Cliente a servidor: el jugador abrio o cerro la pantalla de grabar o de pintar. */
public record BusyPayload(boolean busy) implements CustomPacketPayload {
	public static final Type<BusyPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(MineModsExtras.MOD_ID, "busy"));
	public static final StreamCodec<FriendlyByteBuf, BusyPayload> CODEC = StreamCodec.of(
			(buf, p) -> buf.writeBoolean(p.busy), buf -> new BusyPayload(buf.readBoolean()));

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
