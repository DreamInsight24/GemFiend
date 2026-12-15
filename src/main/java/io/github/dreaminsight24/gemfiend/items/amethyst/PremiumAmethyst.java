package io.github.dreaminsight24.gemfiend.items.amethyst;

import io.github.dreaminsight24.gemfiend.GemFiend;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class PremiumAmethyst extends Item {

    public static final TagKey<Item> TOOL_MATERIALS =
            TagKey.create(Registries.ITEM, GemFiend.id("premium_amethyst_tool_materials"));

    public static final ToolMaterial MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_GOLD_TOOL, 250, 6.0F, 2.0F, 32, TOOL_MATERIALS);

    public PremiumAmethyst(Properties properties) {
        super(properties);
    }

    public static PremiumAmethyst create(Properties properties) {
        return new PremiumAmethyst(properties);
    }
}
