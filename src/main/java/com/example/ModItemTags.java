package com.example;

import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModItemTags {
    public static final TagKey<Item> FEATHERY_ELYTRA_REPAIRABLE = TagKey.of(RegistryKeys.ITEM, Identifier.of("feathery_elytra_repairable"));
    public static final TagKey<Item> ADVANCED_FEATHERY_ELYTRA_REPAIRABLE = TagKey.of(RegistryKeys.ITEM, Identifier.of("advanced_feathery_elytra_repairable"));
    public static final TagKey<Item> ECHOING_GROVE_ELYTRA_REPAIRABLE = TagKey.of(RegistryKeys.ITEM, Identifier.of("echoing_grove_elytra_repairable"));
    public static final TagKey<Item> PYRE_WEAVER_ELYTRA_REPAIRABLE = TagKey.of(RegistryKeys.ITEM, Identifier.of("pyre_weaver_elytra_repairable"));

    private ModItemTags() {
    }
}
