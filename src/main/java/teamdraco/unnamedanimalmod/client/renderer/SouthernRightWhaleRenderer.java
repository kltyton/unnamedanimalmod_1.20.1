package teamdraco.unnamedanimalmod.client.renderer;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.Util;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import teamdraco.unnamedanimalmod.UAMModelLayers;
import teamdraco.unnamedanimalmod.UnnamedAnimalMod;
import teamdraco.unnamedanimalmod.client.model.SouthernRightWhaleModel;
import teamdraco.unnamedanimalmod.common.entity.PlatypusEntity;
import teamdraco.unnamedanimalmod.common.entity.SouthernRightWhaleEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.Map;

@OnlyIn(Dist.CLIENT)
public class SouthernRightWhaleRenderer extends MobRenderer<SouthernRightWhaleEntity, SouthernRightWhaleModel<SouthernRightWhaleEntity>> {
    public static final Map<Integer, ResourceLocation> TEXTURES = Util.make(Maps.newHashMap(), (hashMap) -> {
        hashMap.put(0, ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/southern_right_whale/southern_right_whale_1.png"));
        hashMap.put(1, ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/southern_right_whale/southern_right_whale_2.png"));
        hashMap.put(2, ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/southern_right_whale/southern_right_whale_3.png"));
        hashMap.put(3, ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/southern_right_whale/southern_right_whale_4.png"));
    });

    public SouthernRightWhaleRenderer(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new SouthernRightWhaleModel<>(renderManagerIn.bakeLayer(UAMModelLayers.SOUTHERN_RIGHT_WHALE)), 2.25F);
    }

    public ResourceLocation getTextureLocation(SouthernRightWhaleEntity entity) {
        return TEXTURES.getOrDefault(entity.getVariant(), TEXTURES.get(0));
    }
    @Override
    public void render(SouthernRightWhaleEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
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