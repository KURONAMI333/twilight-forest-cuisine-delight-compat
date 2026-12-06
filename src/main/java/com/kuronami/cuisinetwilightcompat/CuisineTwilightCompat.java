package com.kuronami.cuisinetwilightcompat;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import org.slf4j.Logger;

/**
 * Cuisine Delight &amp; Twilight Forest Compat
 *
 * Data-only addon: the Twilight Forest ingredient entries live under
 * {@code data/cuisine_twilight_compat/cuisinedelight_config/ingredient/twilightforest.json}
 * and the raw-to-cooked transforms under
 * {@code data/cuisine_twilight_compat/cuisinedelight_config/transform/twilightforest.json}.
 * Cuisine Delight (through l2core) merges {@code cuisinedelight_config} files
 * from every datapack namespace, so no runtime code is needed to register them.
 */
@Mod(CuisineTwilightCompat.MODID)
public final class CuisineTwilightCompat {

    public static final String MODID = "cuisine_twilight_compat";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CuisineTwilightCompat(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Cuisine Delight & Twilight Forest Compat loaded: ingredient entries are data-driven");
    }
}
