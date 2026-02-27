package net.antaner.simplelife.item;

import net.antaner.simplelife.SimpleLife;
import net.antaner.simplelife.item.custom.ChiselItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModItems {

    public static final Item PINK_GARNET = registerItem("pink_garnet", Item::new);
    public static final Item RAW_PINK_GARNET = registerItem("raw_pink_garnet", Item::new);

    public static final Item CHISEL = registerItem("chisel", ChiselItem::new, settings -> settings.maxDamage(32));

    private static Item registerItem(String name, Function<Item.Settings, Item> factory) {
        return registerItem(name, factory, settings -> {});
    }

    private static Item registerItem(String name, Function<Item.Settings, Item> factory, Consumer<Item.Settings> settingsModifier) {
        Identifier id = Identifier.of(SimpleLife.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);

        Item.Settings settings = new Item.Settings().registryKey(key);
        settingsModifier.accept(settings);

        Item item = factory.apply(settings);

        return Registry.register(Registries.ITEM, key, item);
    }

    public static void registerModItems(){
        SimpleLife.LOGGER.info("Registering Mod Items");

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(PINK_GARNET);
            entries.add(RAW_PINK_GARNET);
        });
    }

}
