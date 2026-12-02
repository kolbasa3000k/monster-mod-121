package com.example;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.levelgen.Heightmap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
	public static final String MOD_ID = "modid";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final ResourceKey<EntityType<?>> MISTER_SLOZHNO_KEY = ResourceKey.create(
			Registries.ENTITY_TYPE,
			Identifier.fromNamespaceAndPath(MOD_ID, "mister_slozhno")
	);

	public static final EntityType<MisterSlozhno> MISTER_SLOZHNO = Registry.register(
			BuiltInRegistries.ENTITY_TYPE,
			MISTER_SLOZHNO_KEY,
			EntityType.Builder.of(MisterSlozhno::new, MobCategory.MONSTER)
					.sized(0.6f, 2.75f)
					.build(MISTER_SLOZHNO_KEY)
	);

	public static final ResourceKey<Item> MISTER_EGG_KEY = ResourceKey.create(
			Registries.ITEM,
			Identifier.fromNamespaceAndPath(MOD_ID, "mister_slozhno_spawn_egg")
	);

	public static final Item MISTER_SLOZHNO_EGG = Registry.register(
			BuiltInRegistries.ITEM,
			MISTER_EGG_KEY,
			new SpawnEggItem(new Item.Properties().setId(MISTER_EGG_KEY).spawnEgg(MISTER_SLOZHNO))
	);

	@Override
	public void onInitialize() {
		FabricDefaultAttributeRegistry.register(MISTER_SLOZHNO, MisterSlozhno.createMisterAttributes());

		SpawnPlacements.register(
				MISTER_SLOZHNO,
				SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				Monster::checkMonsterSpawnRules
		);

		BiomeModifications.addSpawn(
				BiomeSelectors.foundInOverworld(),
				MobCategory.MONSTER,
				MISTER_SLOZHNO,
				4,
				1,
				1
		);

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
			entries.accept(MISTER_SLOZHNO_EGG);
		});

		LOGGER.info("Mister Slozhno loaded!");
	}
}