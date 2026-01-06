package teamdraco.unnamedanimalmod.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import teamdraco.unnamedanimalmod.UAMModelLayers;
import teamdraco.unnamedanimalmod.UnnamedAnimalMod;
import teamdraco.unnamedanimalmod.client.model.GreaterPrairieChickenModel;
import teamdraco.unnamedanimalmod.common.entity.GreaterPrairieChickenEntity;
import net.minecraft.client.renderer.entity.MobRenderer;

public class GreaterPrairieChickenRenderer extends MobRenderer<GreaterPrairieChickenEntity, GreaterPrairieChickenModel<GreaterPrairieChickenEntity>> {
    private static final ResourceLocation ADULT = ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/greater_prairie_chicken/adult.png");
    private static final ResourceLocation CHILD = ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/greater_prairie_chicken/child.png");

    public GreaterPrairieChickenRenderer(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new GreaterPrairieChickenModel<>(renderManagerIn.bakeLayer(UAMModelLayers.GREATER_PRAIRIE_CHICKEN)), 0.45F);
    }

    public ResourceLocation getTextureLocation(GreaterPrairieChickenEntity entity) {
        return entity.isBaby() ? CHILD : ADULT;
    }

    protected float getBob(GreaterPrairieChickenEntity livingBase, float partialTicks) {
        float f = Mth.lerp(partialTicks, livingBase.oFlap, livingBase.wingRotation);
        float f1 = Mth.lerp(partialTicks, livingBase.oFlapSpeed, livingBase.destPos);
        return (Mth.sin(f) + 1.0F) * f1;
    }
    @Override
    public void render(GreaterPrairieChickenEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        pPoseStack.pushPose();          // 保存现场
        // 如果是幼崽，整体缩到 0.5（= 小一半）
        if (pEntity.isBaby()) {
            float scale = 0.5F;
            pPoseStack.scale(scale, scale, scale);
        }
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);

        pPoseStack.popPose();
    }
}