package com.sevareign.digifakemon.block;

import com.sevareign.digifakemon.DigiFakemon;
import com.sevareign.digifakemon.block.custom.ExtractorBlock;
import com.sevareign.digifakemon.block.custom.FabricatorBlock;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block FABRICATOR = registerBlock("fabricator",
            new FabricatorBlock(AbstractBlock.Settings.create()));
    public static final Block EXTRACTOR = registerBlock("extractor",
            new ExtractorBlock(AbstractBlock.Settings.create().nonOpaque()));

    private static Block registerBlockWithoutBlockItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(DigiFakemon.MOD_ID, name), block);
    }

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(DigiFakemon.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(DigiFakemon.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        DigiFakemon.LOGGER.info("Registering Mod Blocks for " + DigiFakemon.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.add(ModBlocks.FABRICATOR);
            entries.add(ModBlocks.EXTRACTOR);
        });
    }
}