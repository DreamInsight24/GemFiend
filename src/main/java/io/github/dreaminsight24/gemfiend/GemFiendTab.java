package io.github.dreaminsight24.gemfiend;

import io.github.dreaminsight24.gemfiend.blocks.GemFiendBlocks;
import io.github.dreaminsight24.gemfiend.items.GemFiendItems;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

/**
 * 创造模式里 GemFiend 的专属页签（gemfiend:main）。
 */
public final class GemFiendTab {

    private GemFiendTab() {}

    public static final ResourceKey<CreativeModeTab> GEMFIEND_TAB =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, GemFiend.id("main"));

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, GEMFIEND_TAB,
                FabricCreativeModeTab.builder()
                        .title(Component.translatable("itemGroup.gemfiend.main"))
                        .icon(() -> new ItemStack(GemFiendItems.PREMIUM_AMETHYST))
                        .displayItems((parameters, output) -> {
                            // 模组物品
                            output.accept(GemFiendItems.AMETHYST_SWORD);
                            output.accept(GemFiendItems.PREMIUM_AMETHYST);
                            output.accept(GemFiendBlocks.GEM_BENCH_ITEM);
                        })
                        .build());
    }
}
