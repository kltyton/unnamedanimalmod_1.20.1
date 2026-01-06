package teamdraco.unnamedanimalmod.client.renderer;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.Util;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import teamdraco.unnamedanimalmod.UAMModelLayers;
import teamdraco.unnamedanimalmod.UnnamedAnimalMod;
import teamdraco.unnamedanimalmod.client.model.MarineIguanaModel;
import teamdraco.unnamedanimalmod.client.renderer.layer.MarineIguanaGlowLayer;
import teamdraco.unnamedanimalmod.common.entity.MarineIguanaEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import teamdraco.unnamedanimalmod.common.entity.PlatypusEntity;

import java.util.Map;

public class MarineIguanaRenderer extends MobRenderer<MarineIguanaEntity, MarineIguanaModel<MarineIguanaEntity>> {
    public static final Map<Integer, ResourceLocation> TEXTURES = Util.make(Maps.newHashMap(), (hashMap) -> {
        hashMap.put(0, ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/marine_iguana/marine_iguana_1.png"));
        hashMap.put(1, ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/marine_iguana/marine_iguana_2.png"));
        hashMap.put(2, ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/marine_iguana/marine_iguana_3.png"));
        hashMap.put(3, ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/marine_iguana/marine_iguana_4.png"));
        hashMap.put(4, ResourceLocation.fromNamespaceAndPath(UnnamedAnimalMod.MOD_ID, "textures/entity/marine_iguana/marine_iguana_5.png"));
    });

    public MarineIguanaRenderer(EntityRendererProvider.Context manager) {
        super(manager, new MarineIguanaModel<>(manager.bakeLayer(UAMModelLayers.MARINE_IGUANA)), 0.4f);
        this.addLayer(new MarineIguanaGlowLayer<>(this));
    }

    @Override
    public ResourceLocation getTextureLocation(MarineIguanaEntity entity) {
        return TEXTURES.getOrDefault(entity.getVariant(), TEXTURES.get(0));
    }
    @Override
    public void render(MarineIguanaEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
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
