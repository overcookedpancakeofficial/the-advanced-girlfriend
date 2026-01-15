package net.jacob375;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.jacob375.entities.Ellie;
import net.jacob375.entities.Jenny;
import net.jacob375.entities.Luna;
import net.jacob375.entities.Manglelie;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.Heightmap.Types;

public class ModEntities {
        public static final EntityType<Jenny> JENNY = EntityType.Builder.of(Jenny::new, MobCategory.CREATURE)
                        .sized(0.6f, 1.95f).build(ResourceKey.create(BuiltInRegistries.ENTITY_TYPE.key(),
                                        Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "jenny")));

        public static final EntityType<Ellie> ELLIE = EntityType.Builder.of(Ellie::new, MobCategory.CREATURE)
                        .sized(0.7f, 2.27f).build(ResourceKey.create(BuiltInRegistries.ENTITY_TYPE.key(),
                                        Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "ellie")));

        public static final EntityType<Manglelie> MANGLELIE = EntityType.Builder
                        .of(Manglelie::new, MobCategory.CREATURE)
                        .sized(0.55f, 1.6f).build(ResourceKey.create(BuiltInRegistries.ENTITY_TYPE.key(),
                                        Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "manglelie")));

        public static final EntityType<Luna> LUNA = EntityType.Builder.of(Luna::new, MobCategory.CREATURE)
                        .sized(0.6f, 1.7f).build(ResourceKey.create(BuiltInRegistries.ENTITY_TYPE.key(),
                                        Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "luna")));

        private static void register() {
                Registry.register(BuiltInRegistries.ENTITY_TYPE,
                                Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "jenny"), JENNY);

                Registry.register(BuiltInRegistries.ENTITY_TYPE,
                                Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "ellie"), ELLIE);

                Registry.register(BuiltInRegistries.ENTITY_TYPE,
                                Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "manglelie"), MANGLELIE);

                Registry.register(BuiltInRegistries.ENTITY_TYPE,
                                Identifier.fromNamespaceAndPath(TheAdvancedGirlfriend.MOD_ID, "luna"), LUNA);

                FabricDefaultAttributeRegistry.register(JENNY, Jenny.createAttributes());
                FabricDefaultAttributeRegistry.register(ELLIE, Ellie.createAttributes());
                FabricDefaultAttributeRegistry.register(MANGLELIE, Manglelie.createAttributes());
                FabricDefaultAttributeRegistry.register(LUNA, Luna.createAttributes());
        }

        ////////////////////////////////////////////////////

        private static <T> void registerSpawns() {
                SpawnPlacements.register(ModEntities.JENNY, SpawnPlacementTypes.ON_GROUND,
                                Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);

                SpawnPlacements.register(ModEntities.ELLIE, SpawnPlacementTypes.ON_GROUND,
                                Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);

                SpawnPlacements.register(ModEntities.MANGLELIE, SpawnPlacementTypes.ON_GROUND,
                                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);

                SpawnPlacements.register(ModEntities.LUNA, SpawnPlacementTypes.ON_GROUND,
                                Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
        }

        private static void addToBiomes() {
                BiomeModifications.addSpawn(
                                BiomeSelectors.foundInOverworld(), // Spawns in all Overworld biomes
                                MobCategory.CREATURE, // Must match entity category
                                ModEntities.JENNY, // Your entity type
                                10, // weight (higher = more common)
                                1, // min group size
                                1 // max group size
                );

                BiomeModifications.addSpawn(
                                BiomeSelectors.foundInOverworld(), // Spawns in all Overworld biomes
                                MobCategory.CREATURE, // Must match entity category
                                ModEntities.ELLIE, // Your entity type
                                10, // weight (higher = more common)
                                1, // min group size
                                1 // max group size
                );

                BiomeModifications.addSpawn(
                                BiomeSelectors.foundInTheNether(), // Spawns in all Nether biomes
                                MobCategory.MONSTER, // Must match entity category
                                ModEntities.MANGLELIE, // Your entity type
                                10, // weight (higher = more common)
                                1, // min group size
                                1 // max group size
                );

                BiomeModifications.addSpawn(
                                BiomeSelectors.foundInOverworld(), // Spawns in all Overworld biomes
                                MobCategory.CREATURE, // Must match entity category
                                ModEntities.LUNA, // Your entity type
                                10, // weight (higher = more common)
                                1, // min group size
                                1 // max group size
                );
        }

        public ModEntities() {
                register();
                registerSpawns();
                addToBiomes();
        }
}