package com.example.gemfiend.blocks.bench;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class GemBenchBlock extends HorizontalDirectionalBlock {

    public static final MapCodec<GemBenchBlock> CODEC = simpleCodec(GemBenchBlock::new);

    private static final double[][] BOXES = {
            {0, 12, 2, 16, 13, 14}, // 桌面
            {1, 0, 3, 3, 12, 5},    // 桌腿 x4
            {13, 0, 3, 15, 12, 5},
            {1, 0, 11, 3, 12, 13},
            {13, 0, 11, 15, 12, 13}
    };

    // 模型按原版约定导出（正面=北面），所以朝向和 y 旋转直接对应：北 0°、东 90°、南 180°、西 270°
    // （和 blockstates/gem_bench.json 里的值保持一致）
    private static final VoxelShape SHAPE_NORTH = buildShape(0);
    private static final VoxelShape SHAPE_WEST = buildShape(90);
    private static final VoxelShape SHAPE_SOUTH = buildShape(180);
    private static final VoxelShape SHAPE_EAST = buildShape(270);

    public GemBenchBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected MapCodec<GemBenchBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shapeOf(state);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shapeOf(state);
    }

    private static VoxelShape shapeOf(BlockState state) {
        return switch (state.getValue(FACING)) {
            case NORTH -> SHAPE_NORTH;
            case EAST -> SHAPE_EAST;
            case WEST -> SHAPE_WEST;
            default -> SHAPE_SOUTH;
        };
    }

    private static VoxelShape buildShape(int rotation) {
        VoxelShape shape = Shapes.empty();
        for (double[] b : BOXES) {
            double x1;
            double z1;
            double x2;
            double z2;
            switch (rotation) {
                case 90 -> {
                    x1 = 16 - b[5];
                    z1 = b[0];
                    x2 = 16 - b[2];
                    z2 = b[3];
                }
                case 180 -> {
                    x1 = 16 - b[3];
                    z1 = 16 - b[5];
                    x2 = 16 - b[0];
                    z2 = 16 - b[2];
                }
                case 270 -> {
                    x1 = b[2];
                    z1 = 16 - b[3];
                    x2 = b[5];
                    z2 = 16 - b[0];
                }
                default -> {
                    x1 = b[0];
                    z1 = b[2];
                    x2 = b[3];
                    z2 = b[5];
                }
            }
            shape = Shapes.or(shape, Shapes.box(
                    x1 / 16.0, b[1] / 16.0, z1 / 16.0,
                    x2 / 16.0, b[4] / 16.0, z2 / 16.0));
        }
        return shape;
    }
}
