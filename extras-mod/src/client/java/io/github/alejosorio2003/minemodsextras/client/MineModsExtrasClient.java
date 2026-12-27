package io.github.alejosorio2003.minemodsextras.client;

import io.github.alejosorio2003.minemodsextras.BusyPayload;
import io.github.alejosorio2003.minemodsextras.BusyTracker;
import io.github.alejosorio2003.minemodsextras.MatchRulesPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class MineModsExtrasClient implements ClientModInitializer {
	private static final BusyTracker TRACKER = new BusyTracker();

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(MineModsExtrasClient::tick);
		ClientPlayConnectionEvents.JOIN.register((handler, sender, mc) -> TRACKER.reset());
		ClientPlayNetworking.registerGlobalReceiver(MatchRulesPayload.TYPE,
				(payload, ctx) -> ctx.client().execute(() -> MatchRulesClient.setServer(payload.settings())));
		ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> mc.execute(() -> {
			TRACKER.reset();
			MatchRulesClient.setServer(null);
		}));
	}

	private static void tick(Minecraft mc) {
		if (mc.player == null || !ClientPlayNetworking.canSend(BusyPayload.TYPE)) {
			return;
		}
		Screen screen = mc.gui.screen();
		Boolean changed = TRACKER.update(screen != null && BusyTracker.isBusyScreen(screen.getClass().getName()));
		if (changed != null) {
			ClientPlayNetworking.send(new BusyPayload(changed));
		}
	}
}
