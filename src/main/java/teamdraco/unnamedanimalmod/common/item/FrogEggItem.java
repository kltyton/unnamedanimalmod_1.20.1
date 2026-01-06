package teamdraco.unnamedanimalmod.common.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import teamdraco.unnamedanimalmod.init.UAMEntities;
import teamdraco.unnamedanimalmod.tadpole.ITadpole;

import java.util.function.Supplier;

public class FrogEggItem extends Item {
    private final Supplier<EntityType<?>> entityTypeSupplier;
    private String entityTypeName;

    public FrogEggItem(Supplier<EntityType<?>> entityType, Properties builder) {
        super(builder);
        this.entityTypeSupplier = entityType;
        this.entityTypeName = "Frog"; // 默认值
    }

    // 提供一个方法来获取实体类型名称，在实际使用时调用
    private String getEntityTypeName() {
        try {
            if (entityTypeSupplier != null && entityTypeSupplier.get() != null) {
                EntityType<?> type = entityTypeSupplier.get();
                if (type == UAMEntities.TOMATO_FROG.get()) {
                    return "TomatoFrog";
                } else if (type == UAMEntities.PACMAN_FROG.get()) {
                    return "PacmanFrog";
                }
            }
        } catch (Exception e) {
            // 在运行时捕获所有异常
            return "Frog";
        }
        return "Frog";
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        InteractionHand hand = context.getHand();
        Level world = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction direction = context.getClickedFace();
        ItemStack itemstack = player.getItemInHand(hand);
        Tadpole frog =  EntityType.TADPOLE.create(world);
        BlockState blockstate = world.getBlockState(pos);
        entityTypeName = getEntityTypeName();
        if (!world.isClientSide && frog != null) {
            ((ITadpole) frog).setTadpole(entityTypeName);
            BlockPos blockpos1;
            if (blockstate.getCollisionShape(world, pos).isEmpty()) {
                blockpos1 = pos;
            } else {
                blockpos1 = pos.relative(direction);
            }
            frog.setPos(blockpos1.getX() + 0.5F, blockpos1.getY() + 0.5F, blockpos1.getZ() + 0.5F);
            world.addFreshEntity(frog);
            world.playSound(player, player.blockPosition(), SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.NEUTRAL, 1.0F, 1.0F);
        }

        player.awardStat(Stats.ITEM_USED.get(this));
        if (!player.getAbilities().instabuild) {
            itemstack.shrink(1);
        }

        return InteractionResult.SUCCESS;
    }
}