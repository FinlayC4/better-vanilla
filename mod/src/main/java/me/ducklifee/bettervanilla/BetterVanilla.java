package me.ducklifee.bettervanilla;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.LandPathTypeRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.pathfinder.PathType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import me.ducklifee.bettervanilla.mixin.RangedAttributeAccessor;

public class BetterVanilla implements ModInitializer {
	
	public static final String MOD_ID = "better-vanilla";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("BetterVanilla mod initialised.");

		((RangedAttributeAccessor) Attributes.ARMOR.value()).setMaxValue(40.0);

		DefaultItemComponentData.register();
		CoordinatesHud.register();

		makeLeavesBlocksPathfindable();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	private static void makeLeavesBlocksPathfindable() {
		// Make leaves blocks pathfindable for mobs since entities can now pass through them
		for (Block block : BuiltInRegistries.BLOCK) {
            if (block instanceof LeavesBlock) {
                LandPathTypeRegistry.register(block, PathType.WALKABLE, PathType.WALKABLE);
            }
        }
	}
}
