package io.github.alejosorio2003.minemodsextras;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MineModsExtras implements ModInitializer {
	public static final String MOD_ID = "minemodsextras";
	public static final Logger LOG = LoggerFactory.getLogger(MOD_ID);
	private static final BusyPlayers BUSY = new BusyPlayers();
	private static ExtrasConfig config;

	@Override
	public void onInitialize() {
		PayloadTypeRegistry.serverboundPlay().register(BusyPayload.TYPE, BusyPayload.CODEC);
		PayloadTypeRegistry.clientboundPlay().register(MatchRulesPayload.TYPE, MatchRulesPayload.CODEC);
		ServerPlayNetworking.registerGlobalReceiver(BusyPayload.TYPE,
				(payload, ctx) -> ctx.server().execute(() -> BUSY.set(ctx.player().getUUID(), payload.busy())));
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			BUSY.remove(handler.player.getUUID());
			// Quien hospeda impone su requireMatch y passThreshold a todos los que se conectan
			if (ServerPlayNetworking.canSend(handler.player, MatchRulesPayload.TYPE)) {
				ServerPlayNetworking.send(handler.player, new MatchRulesPayload(MatchSettings.of(config())));
			}
		});
		ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> BUSY.remove(handler.player.getUUID()));
		ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
			if (!(entity instanceof ServerPlayer player) || !config().invulnerableWhileBusy()) {
				return true;
			}
			// /kill y el vacio siguen funcionando para no dejar a nadie atrapado
			if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
				return true;
			}
			return !BUSY.isBusy(player.getUUID());
		});
		LOG.info("MineMods Extras listo: {}", config());
	}

	/** Se carga a demanda: Sound Mimic puede leer su config antes de que este mod se inicialice. */
	public static synchronized ExtrasConfig config() {
		if (config == null) {
			config = load(FabricLoader.getInstance().getConfigDir().resolve("minemods-extras.properties"));
		}
		return config;
	}

	private static ExtrasConfig load(Path file) {
		Properties p = new Properties();
		if (Files.exists(file)) {
			try (Reader r = Files.newBufferedReader(file)) {
				p.load(r);
			} catch (IOException | IllegalArgumentException e) {
				LOG.warn("No se pudo leer {}; uso valores por defecto", file, e);
				return ExtrasConfig.DEFAULTS;
			}
		}
		ExtrasConfig c = ExtrasConfig.parse(p);
		try {
			Files.createDirectories(file.getParent());
			try (Writer w = Files.newBufferedWriter(file)) {
				c.toProperties().store(w, """
						MineMods Extras
						passThreshold: % de parecido necesario para aprobar una grabacion (Sound Mimic trae 50)
						requireMatch=false: acepta cualquier grabacion que se oiga
						passThreshold y requireMatch los impone quien hospeda la partida a todos los jugadores
						invulnerableWhileBusy: sin dano mientras grabas o pintas
						recordDiscs: permite grabar los discos de musica""");
			}
		} catch (IOException e) {
			LOG.warn("No se pudo escribir {}", file, e);
		}
		return c;
	}
}
