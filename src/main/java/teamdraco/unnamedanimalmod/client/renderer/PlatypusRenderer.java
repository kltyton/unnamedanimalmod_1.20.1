package teamdraco.unnamedanimalmod.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import teamdraco.unnamedanimalmod.UAMModelLayers;
import teamdraco.unnamedanimalmod.UnnamedAnimalMod;
import teamdraco.unnamedanimalmod.client.model.PlatypusModel;
import teamdraco.unnamedanimalmod.common.entity.PlatypusEntity;
import net.minecraft.client.renderer.entity.MobRenderer;

public class PlatypusRenderer extends MobRenderer<PlatypusEntity, PlatypusModel<PlatypusEntity>> {
    protected static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/platypus/platypus.png");
    protected static final ResourceLocation AGENT_P = ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/platypus/agent_p.png");
    protected static final ResourceLocation PERRY = ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/platypus/perry.png");

    public PlatypusRenderer(EntityRendererProvider.Context manager) {
        super(manager, new PlatypusModel<>(manager.bakeLayer(UAMModelLayers.PLATYPUS)), 0.3f);
    }

    @Override
    public ResourceLocation getTextureLocation(PlatypusEntity entity) {
        if (entity.getName().getString().equals("Agent P")) {
            return AGENT_P;
        }
        else if (entity.getName().getString().equals("Perry") || entity.getName().getString().equals("Perry the Platypus")) {
            return PERRY;
        }
        else {
            return TEXTURE;
        }
    }
    @Override
    public void render(PlatypusEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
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
