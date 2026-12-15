package io.github.dreaminsight24.gemfiend.blocks;

import java.util.function.Function;

import io.github.dreaminsight24.gemfiend.GemFiend;
import io.github.dreaminsight24.gemfiend.blocks.bench.GemBenchBlock;
import io.github.dreaminsight24.gemfiend.items.GemFiendItems;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class GemFiendBlocks {

    private GemFiendBlocks() {}

    public static final Block GEM_BENCH = register("gem_bench",
            properties -> new GemBenchBlock(properties
                    // 不完整方块：不遮挡相邻面，否则会按整块渲染
                    .noOcclusion()
                    .strength(3.5F)
                    .sound(SoundType.WOOD)));

    public static final Item GEM_BENCH_ITEM = GemFiendItems.register("gem_bench",
            properties -> new BlockItem(GEM_BENCH, properties.useBlockDescriptionPrefix()));

    public static <T extends Block> T register(String name, Function<BlockBehaviour.Properties, T> factory) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, GemFiend.id(name));
        // 1.21.2 起方块 id 也要写进 properties，否则注册时报 NPE: Block id not set
        T block = factory.apply(BlockBehaviour.Properties.of().setId(key));
        Registry.register(BuiltInRegistries.BLOCK, key, block);
        return block;
    }

    public static void initialize() {
    }
}
