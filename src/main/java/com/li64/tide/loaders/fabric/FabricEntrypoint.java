//? if fabric {
package com.li64.tide.loaders.fabric;

import com.li64.tide.Tide;
import com.li64.tide.client.gui.TideMenuTypes;
import com.li64.tide.data.TideCriteriaTriggers;
import com.li64.tide.data.TideData;
import com.li64.tide.data.TideRecipeSerializers;
import com.li64.tide.network.TideMessages;
import com.li64.tide.registries.*;
import com.li64.tide.registries.entities.TideSpawnConfigs;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.registry.FuelValueEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.levelgen.Heightmap;

/*? if >=1.21*/import com.li64.tide.data.item.TideDataComponents;


public class FabricEntrypoint implements ModInitializer {
    @Override
    public void onInitialize() {
        Tide.initialize();
        TideMessages.init(Tide.NETWORK);
        FabricEventHandler.init();

        TideRegistries.init();
        TideItems.init();
        TideBlocks.init();
        TideBlockEntities.init();
        TideEntityTypes.init();
        TideMenuTypes.init();
        TideSoundEvents.init();
        TideParticleTypes.init();
        TideLootFunctions.init();
        TideCriteriaTriggers.init();
        TideRecipeSerializers.init();
        TideArmorMaterials.init();
        /*? if >=1.21*/TideDataComponents.init();

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Tide.resource("tide"),
                TideItems.getCreativeTab(FabricCreativeModeTab.builder()).build());

        TideEntityAttributes.REGISTRY.forEach(FabricEntrypoint::registerAttributes);

        FuelValueEvents.BUILD.register((builder, context) -> {
            builder.add(TideItems.WOODEN_CRATE, 300);
            builder.add(TideItems.ANGLING_TABLE, 300);
            builder.add(TideItems.FISH_DISPLAY, 300);
            builder.add(TideItems.FISHY_NOTE, 200);
            builder.add(TideFish.INFERNO_GUPPY, 3200);
        });

        TideData.onRegisterReloadListeners((id, listener) ->
                ResourceLoader.get(PackType.SERVER_DATA).registerReloadListener(id, listener));

        TideSpawnConfigs.onRegisterSpawnConfigs(config -> {
            BiomeModifications.addSpawn(
                    BiomeSelectors.tag(config.biomes()),
                    config.mobCategory(), config.entityType(),
                    config.weight(), config.minGroup(), config.maxGroup()
            );
            SpawnPlacements.register(
                    config.entityType(),
                    config.placementType(),
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    config.spawnPredicate()
            );
        });
    }

    public static <T extends LivingEntity> void registerAttributes(TideEntityAttributes.Registration<T> reg) {
        FabricDefaultAttributeRegistry.register(reg.entityType(), reg.attributes());
    }
}
//?}