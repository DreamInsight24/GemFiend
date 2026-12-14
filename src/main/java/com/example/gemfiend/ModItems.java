package com.example.gemfiend;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;

/**
 * Every item GemFiend adds.
 *
 * <p>Minecraft 26.x has no {@code SwordItem}: a sword is a plain {@link Item} whose properties
 * were built by {@link Item.Properties#sword(ToolMaterial, float, float)}, so the whole weapon is
 * described by a {@link ToolMaterial} record plus the two sword numbers.</p>
 */
public final class ModItems {
	/** Things that repair an amethyst sword (and may be used in its recipe): amethyst shards. */
	public static final TagKey<Item> AMETHYST_TOOL_MATERIALS =
			TagKey.create(Registries.ITEM, GemFiend.id("amethyst_tool_materials"));

	/**
	 * Diamond stats with a golden sword's durability:
	 * <ul>
	 *   <li>durability 32 - same as {@link ToolMaterial#GOLD} (golden sword)</li>
	 *   <li>attack damage bonus 3.0 - same as {@link ToolMaterial#DIAMOND} (diamond sword)</li>
	 *   <li>enchantability 22 - same as gold, so this short-lived sword at least enchants well</li>
	 * </ul>
	 * The mining speed is copied from gold; swords ignore it.
	 */
	public static final ToolMaterial AMETHYST = new ToolMaterial(
			BlockTags.INCORRECT_FOR_GOLD_TOOL,
			32,
			12.0F,
			3.0F,
			22,
			AMETHYST_TOOL_MATERIALS);

	/**
	 * 1 (bare hand) + 3 (amethyst material) + 3 (sword bonus) = 7 attack damage,
	 * the exact number a diamond sword has; -2.4 attack speed is the vanilla sword value.
	 */
	public static final Item AMETHYST_SWORD = register("amethyst_sword",
			properties -> new Item(properties.sword(AMETHYST, 3.0F, -2.4F)));

	private ModItems() {
	}

	private static Item register(String name, Function<Item.Properties, Item> factory) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, GemFiend.id(name));
		// since 1.21.2 the item id has to be part of the properties as well
		Item item = factory.apply(new Item.Properties().setId(key));
		Registry.register(BuiltInRegistries.ITEM, key, item);
		return item;
	}

	/** Called from {@link GemFiend#onInitialize()} so the static fields above actually run. */
	public static void initialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
				.register(output -> output.insertAfter(Items.DIAMOND_SWORD, AMETHYST_SWORD));
	}
}
