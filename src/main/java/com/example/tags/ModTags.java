package com.example.tags;

import com.example.FrozenDimension;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

// Definē paplašinājuma bloku un priekšmetu tagus.
public class ModTags {

    // Definē bloku kategoriju tagus.
    public static class Blocks {
        public static final TagKey<Block> NEEDS_CRYONITE_TOOL = createTag("needs_cryonite_tool");
        public static final TagKey<Block> INCORRECT_FOR_CRYONITE_TOOL = createTag("incorrect_for_cryonite_tool");
        public static final TagKey<Block> CRYONITE_MINEABLE = createTag("cryonite_mineable");
        public static final TagKey<Block> ICEBLOOM_LOGS = createTag("icebloom_logs");
        public static final TagKey<Block> WILLOW_LOGS = createTag("willow_logs");
        public static final TagKey<Block> ORES = createTag("frozen_ores");

        // Izveido bloka taga identifikatoru.
        public static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, name));

        }
    }

    // Definē priekšmetu kategoriju tagus.
    public static class Items {
        public static final TagKey<Item> CRYONITE_REPAIR = createTag("cryonite_repair");
        public static final TagKey<Item> ICEBLOOM_LOGS = createTag("icebloom_logs");
        public static final TagKey<Item> WILLOW_LOGS = createTag("willow_logs");

        // Izveido priekšmeta taga identifikatoru.
        public static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FrozenDimension.MOD_ID, name));
        }
    }
}
