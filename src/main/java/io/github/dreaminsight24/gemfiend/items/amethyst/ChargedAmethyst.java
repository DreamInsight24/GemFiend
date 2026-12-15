package io.github.dreaminsight24.gemfiend.items.amethyst;

import net.minecraft.world.item.Item;

public class ChargedAmethyst extends Item {

    public ChargedAmethyst(Properties properties) {
        super(properties);
    }

    public static ChargedAmethyst create(Properties properties) {
        return new ChargedAmethyst(properties);
    }
}
