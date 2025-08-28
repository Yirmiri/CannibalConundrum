package net.clockwork.cannibal.level.block.custom;

import com.mojang.serialization.MapCodec;
import net.clockwork.cannibal.level.block.custom.base.BaseHorizontalBlock;
import net.clockwork.cannibal.level.block.custom.base.BaseWaterloggedBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class DecorationalBlock extends BaseHorizontalBlock {

    final VoxelShape voxelShape;

    public DecorationalBlock(Properties pProperties, VoxelShape voxelShape) {
        super(pProperties);
        this.voxelShape = voxelShape;
    }
    public static final MapCodec<DecorationalBlock> CODEC = simpleCodec(voxelShape -> new DecorationalBlock(voxelShape, Block.box(0,0,0,16,16,16)));

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return voxelShape;
    }


    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }
}
