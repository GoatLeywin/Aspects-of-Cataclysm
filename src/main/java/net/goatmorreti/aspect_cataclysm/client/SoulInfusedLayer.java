package net.goatmorreti.aspect_cataclysm.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.goatmorreti.aspect_cataclysm.registry.ModEffects;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.FastColor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class SoulInfusedLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {

    public SoulInfusedLayer(RenderLayerParent<T, M> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity instanceof Player player)) return;

        if (player.hasEffect(ModEffects.SOUL_INFUSED)) {
            VertexConsumer glintBuffer = bufferSource.getBuffer(RenderType.lightning());

            if (this.getParentModel() instanceof PlayerModel<?> playerModel) {
                // Bright blue glint
                float red = 0.3f;
                float green = 0.5f;
                float blue = 1.0f;
                float alpha = 0.65f;
                int glintColor = FastColor.ARGB32.colorFromFloat(alpha, red, green, blue);
                playerModel.leftArm.render(poseStack, glintBuffer, packedLight, OverlayTexture.NO_OVERLAY, glintColor);
                playerModel.rightArm.render(poseStack, glintBuffer, packedLight, OverlayTexture.NO_OVERLAY, glintColor);
            }

        }
    }
}

