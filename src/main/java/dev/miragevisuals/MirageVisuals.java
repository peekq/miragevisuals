package dev.miragevisuals;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common (any-environment) entrypoint for miragevisuals.
 *
 * <p>miragevisuals is a client-side utility mod; almost all logic lives in
 * {@code dev.miragevisuals.client}. This class only handles things that must initialize in both
 * client and server JVMs (currently none). It exists so {@code fabric.mod.json} can declare a
 * stable main entrypoint and so future features (e.g. shared protocol constants) have a home.</p>
 */
public final class MirageVisuals implements ModInitializer {
	public static final String MOD_ID = "miragevisuals";
	public static final String MOD_NAME = "miragevisuals";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

	@Override
	public void onInitialize() {
		LOGGER.info("[{}] common init — visual client scaffold online", MOD_NAME);
	}
}
