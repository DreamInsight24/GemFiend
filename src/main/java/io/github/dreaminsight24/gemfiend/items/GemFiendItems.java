package io.github.dreaminsight24.gemfiend.items;

import java.util.function.Function;

import io.github.dreaminsight24.gemfiend.GemFiend;
import io.github.dreaminsight24.gemfiend.items.amethyst.AmethystSword;

import io.github.dreaminsight24.gemfiend.items.amethyst.ChargedAmethyst;
import io.github.dreaminsight24.gemfiend.items.amethyst.PremiumAmethyst;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public final class GemFiendItems {

    private GemFiendItems() {}

    public static final Item AMETHYST_SWORD = register("amethyst_sword", AmethystSword::create);
    public static final Item PREMIUM_AMETHYST = register("premium_amethyst", PremiumAmethyst::create);
    public static final Item CHARGED_AMETHYST = register("charged_amethyst", ChargedAmethyst::create);

    public static <T extends Item> T register(String name, Function<Item.Properties, T> factory) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, GemFiend.id(name));
        // 1.21.2 起物品 id 必须写进 properties，否则注册时报 NPE: Item id not set
        T item = factory.apply(new Item.Properties().setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    public static void initialize() {
    }
}
