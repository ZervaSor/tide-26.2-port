package com.li64.tide.data.loot;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.loot.LootTable;

/*? if >=1.21*/import net.minecraft.core.registries.Registries;

public interface LootTableRef {
    //? if >=1.21 {
    default ResourceKey<LootTable> get() { return this.getKey(); }

    static LootTableRef createNew(Identifier id) {
        return of(ResourceKey.create(Registries.LOOT_TABLE, id));
    }

    static LootTableRef of(ResourceKey<LootTable> key) {
        return new KeyedLootTableRef(key);
    }
    //?} else {
    /*default Identifier get() { return this.getId(); }

    static LootTableRef createNew(Identifier id) {
        return new IdLootTableRef(id);
    }

    static LootTableRef of(Identifier id) {
        return createNew(id);
    }
    *///?}

    ResourceKey<LootTable> getKey();
    Identifier getId();
    LootTable getTable(MinecraftServer server);
}
