package net.genesis.gemsandcrystals.block.custom;

import net.genesis.gemsandcrystals.datagen.ModItemTagsProvider;
import net.genesis.gemsandcrystals.item.ModItems;
import net.genesis.gemsandcrystals.util.Modtags;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.concurrent.ThreadLocalRandom;

public class PolishingWheelBlock extends Block {
    public PolishingWheelBlock(Properties properties) {
        super(properties);
    }

    private static final VoxelShape SHAPE = Block.box(1, 0, 1, 14, 8, 14);

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if(itemStack.is(Modtags.CAN_BE_POLISHED) && !player.isCrouching()) {
            ItemStack shard_item = new ItemStack(itemStack.getItem(),1);
            ItemStack item = null;
            if(shard_item.is(ModItems.CITRINE_SHARD)) {
                item = new ItemStack(ModItems.POLISHED_CITRINE, 1);
            }
            else {
                return InteractionResult.FAIL;
            }

            itemStack.consume(1, player);
            player.addItem(item);
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS, 1.0f, ThreadLocalRandom.current().nextFloat(0.8f, 1.1f));
        } else if (itemStack.is(Modtags.CAN_BE_POLISHED) && player.isCrouching()) {
            int stackCount = itemStack.getCount();
            ItemStack shard_item = new ItemStack(itemStack.getItem(),stackCount);
            ItemStack item = null;
            if(shard_item.is(ModItems.CITRINE_SHARD)) {
                item = new ItemStack(ModItems.POLISHED_CITRINE, stackCount);
            }
            else {
                return InteractionResult.FAIL;
            }

            itemStack.consume(stackCount, player);
            player.addItem(item);
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS, 1.0f, ThreadLocalRandom.current().nextFloat(0.8f, 1.1f));
        }

        return InteractionResult.SUCCESS;
    }
}
