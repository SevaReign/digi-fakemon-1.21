package com.sevareign.digifakemon.block.entity;

import com.sevareign.digifakemon.DigiFakemon;
import com.sevareign.digifakemon.block.ModBlocks;
import com.sevareign.digifakemon.block.custom.FabricatorBlock;
import com.sevareign.digifakemon.block.entity.custom.FabricatorBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
    public static final BlockEntityType<FabricatorBlockEntity> FABRICATOR_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(DigiFakemon.MOD_ID, "fabricator_be"),
                    BlockEntityType.Builder.create(FabricatorBlockEntity::new, ModBlocks.FABRICATOR).build(null));


    public static void registerBlockEntities(){
        DigiFakemon.LOGGER.info("Registering Block Entities for" + DigiFakemon.MOD_ID);
    }
}
