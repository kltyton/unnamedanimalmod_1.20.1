package teamdraco.unnamedanimalmod.mixin;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.animal.Bucketable;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Implements;
import org.spongepowered.asm.mixin.Interface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import teamdraco.unnamedanimalmod.common.entity.PacmanFrogEntity;
import teamdraco.unnamedanimalmod.common.entity.TomatoFrogEntity;
import teamdraco.unnamedanimalmod.init.UAMEntities;
import teamdraco.unnamedanimalmod.tadpole.ITadpole;

import java.util.Optional;

@Mixin(Tadpole.class)
@Implements(@Interface(iface = ITadpole.class, prefix = "custom$"))
public abstract class TadpoleMixin extends AbstractFish {
    @Unique
    private static final EntityDataAccessor<String> FATHER_TADPOLE = SynchedEntityData.defineId(Tadpole.class, EntityDataSerializers.STRING);

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(FATHER_TADPOLE, "Frog");
    }
    public TadpoleMixin(EntityType<? extends AbstractFish> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }
    @Inject(method = "ageUp(I)V", at = @At("HEAD"), cancellable = true)
    public void ageUp(int p_27505_, CallbackInfo ci) {
        System.out.println(entityData.get(FATHER_TADPOLE));
    }
    @Inject(method = "ageUp()V", at = @At("HEAD"), cancellable = true)
    public void ageUp(CallbackInfo ci) {
        ci.cancel();
        Level $$1 = this.level();
        if ($$1 instanceof ServerLevel serverlevel) {
            if (entityData.get(FATHER_TADPOLE).equals("TomatoFrog")) {
                TomatoFrogEntity frog = UAMEntities.TOMATO_FROG.get().create(this.level());
                if (frog != null) {
                    frog.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
                    frog.finalizeSpawn(serverlevel, this.level().getCurrentDifficultyAt(frog.blockPosition()), MobSpawnType.CONVERSION, null, null);
                    frog.setNoAi(this.isNoAi());
                    if (this.hasCustomName()) {
                        frog.setCustomName(this.getCustomName());
                        frog.setCustomNameVisible(this.isCustomNameVisible());
                    }
                    frog.setPersistenceRequired();
                    this.playSound(SoundEvents.TADPOLE_GROW_UP, 0.15F, 1.0F);
                    serverlevel.addFreshEntityWithPassengers(frog);
                    this.discard();
                }
            } else if (entityData.get(FATHER_TADPOLE).equals("PacmanFrog")) {
                PacmanFrogEntity frog = UAMEntities.PACMAN_FROG.get().create(this.level());
                if (frog != null) {
                    frog.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
                    frog.finalizeSpawn(serverlevel, this.level().getCurrentDifficultyAt(frog.blockPosition()), MobSpawnType.CONVERSION, null, null);
                    frog.setNoAi(this.isNoAi());
                    if (this.hasCustomName()) {
                        frog.setCustomName(this.getCustomName());
                        frog.setCustomNameVisible(this.isCustomNameVisible());
                    }
                    frog.setPersistenceRequired();
                    this.playSound(SoundEvents.TADPOLE_GROW_UP, 0.15F, 1.0F);
                    serverlevel.addFreshEntityWithPassengers(frog);
                    this.discard();
                }
            } else {
                Frog frog = EntityType.FROG.create(this.level());
                if (frog != null) {
                    frog.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
                    frog.finalizeSpawn(serverlevel, this.level().getCurrentDifficultyAt(frog.blockPosition()), MobSpawnType.CONVERSION, null, null);
                    frog.setNoAi(this.isNoAi());
                    if (this.hasCustomName()) {
                        frog.setCustomName(this.getCustomName());
                        frog.setCustomNameVisible(this.isCustomNameVisible());
                    }
                    frog.setPersistenceRequired();
                    this.playSound(SoundEvents.TADPOLE_GROW_UP, 0.15F, 1.0F);
                    serverlevel.addFreshEntityWithPassengers(frog);
                    this.discard();
                }
            }
        }
    }
    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    public void addAdditionalSaveData(CompoundTag pCompound, CallbackInfo ci) {
        pCompound.putString("Father", entityData.get(FATHER_TADPOLE));
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    public void readAdditionalSaveData(CompoundTag pCompound, CallbackInfo ci) {
        entityData.set(FATHER_TADPOLE, pCompound.getString("Father"));
    }
    @Inject(method = "saveToBucketTag", at = @At("TAIL"))
    public void saveToBucketTag(ItemStack pStack, CallbackInfo ci) {
        Bucketable.saveDefaultDataToBucketTag(this, pStack);
        CompoundTag compoundtag = pStack.getOrCreateTag();
        compoundtag.putString("Father", entityData.get(FATHER_TADPOLE));
    }
    @Inject(method = "loadFromBucketTag", at = @At("TAIL"))
    public void loadFromBucketTag(CompoundTag pTag, CallbackInfo ci) {
        Bucketable.loadDefaultDataFromBucketTag(this, pTag);
        if (pTag.contains("Father")) {
            entityData.set(FATHER_TADPOLE, pTag.getString("Father"));
        }
    }
    public void custom$setTadpole(String tadpole) {
        entityData.set(FATHER_TADPOLE, tadpole);
    }
}
