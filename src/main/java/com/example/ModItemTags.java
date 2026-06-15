package com.example;

import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModItemTags {
    public static final TagKey<Item> ELYTRA_REPAIRABLE = TagKey.of(RegistryKeys.ITEM, Identifier.ofVanilla("elytra_repairable"));
    public static final TagKey<Item> ADVANCED_ELYTRA_REPAIRABLE = TagKey.of(RegistryKeys.ITEM, Identifier.of("advanced_elytra_repairable"));

    private ModItemTags() {
    }
}
