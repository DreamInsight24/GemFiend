package io.github.dreaminsight24.gemfiend.items.amethyst;

import net.minecraft.world.item.Item;

public class AmethystSword extends Item {


    public static final float ATTACK_DAMAGE = 3.0F;
    public static final float ATTACK_SPEED = -2.0F;

    public AmethystSword(Properties properties) {
        super(properties);
    }

    public static AmethystSword create(Properties properties) {
        return new AmethystSword(properties.sword(PremiumAmethyst.MATERIAL, ATTACK_DAMAGE, ATTACK_SPEED));
    }
}
