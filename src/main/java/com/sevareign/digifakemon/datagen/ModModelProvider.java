package com.sevareign.digifakemon.datagen;

import com.sevareign.digifakemon.block.ModBlocks;
import com.sevareign.digifakemon.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.FABRICATOR);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.EXTRACTOR);

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.REFINED_ALLOY_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.REFINED_AZURE_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.REFINED_CERULEAN_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.REFINED_ORCHID_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.REFINED_ALLOY_NEXIUM, Models.GENERATED);
        itemModelGenerator.register(ModItems.REFINED_FROST_NEXIUM, Models.GENERATED);
        itemModelGenerator.register(ModItems.REFINED_FAE_NEXIUM, Models.GENERATED);
        itemModelGenerator.register(ModItems.REFINED_HEX_NEXIUM, Models.GENERATED);
        itemModelGenerator.register(ModItems.EMPTY_EVOMODULE, Models.GENERATED);
        itemModelGenerator.register(ModItems.FAE_EVOMODULE, Models.GENERATED);
        itemModelGenerator.register(ModItems.FROST_EVOMODULE, Models.GENERATED);
        itemModelGenerator.register(ModItems.HEX_EVOMODULE, Models.GENERATED);
        itemModelGenerator.register(ModItems.FULGUR_EVOMODULE, Models.GENERATED);
        itemModelGenerator.register(ModItems.NEXIUM, Models.GENERATED);
        itemModelGenerator.register(ModItems.FAE_NEXIUM, Models.GENERATED);
        itemModelGenerator.register(ModItems.FROST_NEXIUM, Models.GENERATED);
        itemModelGenerator.register(ModItems.HEX_NEXIUM, Models.GENERATED);
        itemModelGenerator.register(ModItems.FLUX_NEXIUM, Models.GENERATED);
        itemModelGenerator.register(ModItems.EMPTY_X_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.FROST_X_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.FAE_X_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.FULGUR_X_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.ECLIPSE_X_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.EMPTY_NEXIUM_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.HEXCORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.FROSTCORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.FAECORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.FLUXCORE, Models.GENERATED);
    }
}
