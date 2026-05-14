package dev.miragevisuals.client;

import dev.miragevisuals.MirageVisuals;
import net.fabricmc.api.ClientModInitializer;

/**
 * Client entrypoint for miragevisuals.
 *
 * <p>This is the root of the visual client. It is intentionally tiny right now (Step 1 scaffold):
 * later steps wire up the EventBus, ModuleManager, ConfigManager, CommandManager, ClickGUI and
 * HUD here. Do not put heavy work in {@link #onInitializeClient()} — Minecraft is still booting
 * when it runs.</p>
 */
public final class MirageVisualsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		MirageVisuals.LOGGER.info("[{}] client init — registering managers (stub, step 1)",
				MirageVisuals.MOD_NAME);
		// TODO step 2: EventBus.init(); ModuleManager.init(); ConfigManager.init(); CommandManager.init();
	}
}
