package com.example.gemfiend.items.amethyst;

import com.example.gemfiend.GemFiend;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class AmethystSword extends Item {


    public static final float ATTACK_DAMAGE = 3.0F;
    public static final float ATTACK_SPEED = -1.6F;

    public AmethystSword(Properties properties) {
        super(properties);
    }

    public static AmethystSword create(Properties properties) {
        return new AmethystSword(properties.sword(PremiumAmethyst.MATERIAL, ATTACK_DAMAGE, ATTACK_SPEED));
    }
}
