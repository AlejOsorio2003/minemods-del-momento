package io.github.alejosorio2003.minemodsextras;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** Servidor a cliente: reglas de parecido de quien hospeda, impuestas a todos. */
public record MatchRulesPayload(MatchSettings settings) implements CustomPacketPayload {
	public static final Type<MatchRulesPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(MineModsExtras.MOD_ID, "match_rules"));
	public static final StreamCodec<FriendlyByteBuf, MatchRulesPayload> CODEC = StreamCodec.of(
			(buf, p) -> {
				buf.writeBoolean(p.settings.requireMatch());
				buf.writeFloat(p.settings.passThreshold());
			},
			buf -> new MatchRulesPayload(new MatchSettings(buf.readBoolean(), buf.readFloat())));

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
