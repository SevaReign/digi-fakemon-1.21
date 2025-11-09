package com.sevareign.digifakemon.item;

import com.sevareign.digifakemon.DigiFakemon;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item EMPTY_NEXIUM_CORE = registerItem( "empty_nexium_core", new Item(new Item.Settings()));
    public static final Item HEXCORE = registerItem( "hexcore", new Item(new Item.Settings()));
    public static final Item FLUXCORE = registerItem( "fluxcore", new Item(new Item.Settings()));
    public static final Item FROSTCORE = registerItem( "frostcore", new Item(new Item.Settings()));
    public static final Item FAECORE = registerItem( "faecore", new Item(new Item.Settings()));
    public static final Item REFINED_ALLOY_CORE = registerItem( "refined_alloy_core", new Item(new Item.Settings()));
    public static final Item REFINED_AZURE_CORE = registerItem( "refined_azure_core", new Item(new Item.Settings()));
    public static final Item REFINED_CERULEAN_CORE = registerItem( "refined_cerulean_core", new Item(new Item.Settings()));
    public static final Item REFINED_ORCHID_CORE = registerItem( "refined_orchid_core", new Item(new Item.Settings()));
    public static final Item NEXIUM = registerItem( "nexium", new Item(new Item.Settings()));
    public static final Item HEX_NEXIUM = registerItem( "hex_nexium", new Item(new Item.Settings()));
    public static final Item FROST_NEXIUM = registerItem( "frost_nexium", new Item(new Item.Settings()));
    public static final Item FLUX_NEXIUM = registerItem( "flux_nexium", new Item(new Item.Settings()));
    public static final Item FAE_NEXIUM = registerItem( "fae_nexium", new Item(new Item.Settings()));
    public static final Item REFINED_FAE_NEXIUM = registerItem( "refined_fae_nexium", new Item(new Item.Settings()));
    public static final Item REFINED_FROST_NEXIUM = registerItem( "refined_frost_nexium", new Item(new Item.Settings()));
    public static final Item REFINED_HEX_NEXIUM = registerItem( "refined_hex_nexium", new Item(new Item.Settings()));
    public static final Item REFINED_ALLOY_NEXIUM = registerItem( "refined_alloy_nexium", new Item(new Item.Settings()));
    public static final Item EMPTY_EVOMODULE = registerItem("empty_evomodule", new Item(new Item.Settings()));
    public static final Item HEX_EVOMODULE = registerItem("hex_evomodule", new Item(new Item.Settings()));
    public static final Item FULGUR_EVOMODULE = registerItem("fulgur_evomodule", new Item(new Item.Settings()));
    public static final Item FROST_EVOMODULE = registerItem("frost_evomodule", new Item(new Item.Settings()));
    public static final Item FAE_EVOMODULE = registerItem("fae_evomodule", new Item(new Item.Settings()));
    public static final Item ECLIPSE_X_CORE = registerItem( "eclipse_x_core", new Item(new Item.Settings()));
    public static final Item EMPTY_X_CORE = registerItem( "empty_x_core", new Item(new Item.Settings()));
    public static final Item FAE_X_CORE = registerItem( "fae_x_core", new Item(new Item.Settings()));
    public static final Item FROST_X_CORE = registerItem( "frost_x_core", new Item(new Item.Settings()));
    public static final Item FULGUR_X_CORE = registerItem( "fulgur_x_core", new Item(new Item.Settings()));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(DigiFakemon.MOD_ID, name), item);
    }

    public static void registerModItems() {
        DigiFakemon.LOGGER.info("registering Mod Items for " + DigiFakemon.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries ->{
            entries.add(EMPTY_NEXIUM_CORE);
            entries.add(HEXCORE);
            entries.add(FLUXCORE);
            entries.add(FROSTCORE);
            entries.add(FAECORE);
            entries.add(REFINED_ALLOY_CORE);
            entries.add(REFINED_AZURE_CORE);
            entries.add(REFINED_CERULEAN_CORE);
            entries.add(REFINED_ORCHID_CORE);
            entries.add(NEXIUM);
            entries.add(HEX_NEXIUM);
            entries.add(FROST_NEXIUM);
            entries.add(FLUX_NEXIUM);
            entries.add(FAE_NEXIUM);
            entries.add(REFINED_FAE_NEXIUM);
            entries.add(REFINED_FROST_NEXIUM);
            entries.add(REFINED_HEX_NEXIUM);
            entries.add(REFINED_ALLOY_NEXIUM);
            entries.add(EMPTY_EVOMODULE);
            entries.add(HEX_EVOMODULE);
            entries.add(FULGUR_EVOMODULE);
            entries.add(FROST_EVOMODULE);
            entries.add(FAE_EVOMODULE);
            entries.add(ECLIPSE_X_CORE);
            entries.add(EMPTY_X_CORE);
            entries.add(FAE_X_CORE);
            entries.add(FROST_X_CORE);
            entries.add(FULGUR_X_CORE);
        });
    }
}