package net.goatmorreti.aspect_cataclysm.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.goatmorreti.aspect_cataclysm.registry.ModEffects;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.player.AbstractClientPlayer;

public class PhantomFormLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    public PhantomFormLayer(LivingEntityRenderer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> entityRenderer) {
        super(entityRenderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, AbstractClientPlayer player, float limbSwing,
                       float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {

        if (player.hasEffect(ModEffects.PHANTOM_FORM.get())) {
            VertexConsumer vertexConsumer = bufferSource.getBuffer(CustomRenderLayers.PHANTOM_FORM);
            int fullBright = 0xF000F0; // max brightness in packed light format

            // Render the player model with the custom translucent bluish-green RenderType
            this.getParentModel().renderToBuffer(poseStack, vertexConsumer, fullBright, LivingEntityRenderer.getOverlayCoords(player, 0.0F),
                    0.3f, 1.0f, 0.8f, 0.3f);

        }
    }
}
