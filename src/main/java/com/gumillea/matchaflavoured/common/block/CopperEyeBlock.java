package com.gumillea.matchaflavoured.common.block;

import com.gumillea.matchaflavoured.core.data.tags.MFBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.TargetBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

import static net.minecraft.world.level.block.Blocks.LANTERN;

public class CopperEyeBlock extends TargetBlock {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;

    public CopperEyeBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getNearestLookingDirection().getOpposite());
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    public void onProjectileHit(Level level, BlockState state, BlockHitResult result, Projectile projectile) {
        super.onProjectileHit(level, state, result, projectile);

        boolean lantern = false;
        BlockPos pos = result.getBlockPos();
        Direction facing = state.getValue(FACING);
        RandomSource random = level.getRandom();

        for(int i = 0; i < 10; ++i) {
            level.addParticle(ParticleTypes.TRIAL_SPAWNER_DETECTED_PLAYER, (double)pos.getX() + random.nextDouble(), (double)pos.getY() + (double)0.5F, (double)pos.getZ() + random.nextDouble(), 0, 0.05, 0);
        }

        if (level.isClientSide) return;

        List<BlockPos> targets = getTargetPos(pos, facing);
        List<BlockPos> matched = new ArrayList<>();

        for (BlockPos targetPos : targets) {
            BlockState targetState = level.getBlockState(targetPos);
            if (targetState.is(MFBlockTags.MANIPULABLE_WITH_COPPER_EYE)) matched.add(targetPos);
            if (targetState.is(LANTERN)) lantern = true;
        }

        if (!matched.isEmpty()) {
            for (BlockPos targetPos : matched) {
                level.destroyBlock(targetPos, false);
            }

            if (facing == Direction.DOWN && lantern) {
                double x = pos.getX() + 0.5;
                double y = pos.getY() - 1.0;
                double z = pos.getZ() + 0.5;

                SmallFireball fireball = EntityType.SMALL_FIREBALL.create(level);
                if (fireball != null) {
                    level.playSound(null, x, y, z, SoundEvents.BLAZE_BURN, SoundSource.BLOCKS, 1F, 1.0F);
                    fireball.setPos(x, y, z);
                    fireball.setDeltaMovement(new Vec3(0, -0.5, 0));
                    level.addFreshEntity(fireball);
                }
            }

            return;
        }

        if (facing == Direction.UP || facing == Direction.DOWN) return;

        BlockState sourceState = null;
        for (BlockPos aroundPos : BlockPos.betweenClosed(pos.offset(-1, -1, -1), pos.offset(1, 1, 1))) {
            if (aroundPos.equals(pos)) continue;

            BlockState aroundState = level.getBlockState(aroundPos);
            if (aroundState.is(MFBlockTags.MANIPULABLE_WITH_COPPER_EYE)) {
                sourceState = aroundState;
                break;
            }
        }

        if (sourceState != null) {
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.PISTON_EXTEND, SoundSource.BLOCKS, 2F, 1.0F);
            for (BlockPos targetPos : targets) {
                BlockState targetState = level.getBlockState(targetPos);
                if (targetState.isAir() || targetState.is(BlockTags.REPLACEABLE)) {
                    level.setBlock(targetPos, sourceState, Block.UPDATE_ALL);
                }
            }
        }
    }

    private List<BlockPos> getTargetPos(BlockPos origin, Direction facing) {
        List<BlockPos> pos = new ArrayList<>();
        int offset = (facing == Direction.UP || facing == Direction.DOWN) ? 2 : 1;
        BlockPos center = origin.relative(facing, offset);

        if (facing == Direction.UP || facing == Direction.DOWN) {
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    for (int z = -1; z <= 1; z++ ) {
                        pos.add(center.offset(x, y, z));
                    }
                }
            }
        } else {
            for (int depth = 0; depth < 2; depth++) {
                for (int lateral = -1; lateral <= 1; lateral++) {
                    BlockPos targetPos;
                    switch (facing) {
                        case NORTH -> targetPos = center.offset(lateral, 0, -depth);
                        case SOUTH -> targetPos = center.offset(lateral, 0, depth);
                        case WEST -> targetPos = center.offset(-depth, 0, lateral);
                        case EAST -> targetPos = center.offset(depth, 0, lateral);
                        default -> targetPos = center;
                    }
                    pos.add(targetPos);
                }
            }
        }
        return pos;
    }
}
