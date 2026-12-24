package com.amjad.demonslayer.mixin;

import com.amjad.demonslayer.client.animation.ProceduralAnimator;
import com.amjad.demonslayer.transformation.TransformationManager;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void amjadDsApplyCharacterAnimation(
            AbstractClientPlayerEntity player,
            float yaw,
            float tickDelta,
            MatrixStack matrices,
            VertexConsumerProvider vertexConsumers,
            int light,
            CallbackInfo ci
    ) {
        String charId = TransformationManager.getClientCharacterId(player.getUuid());
        if (charId != null && !charId.isEmpty()) {
            boolean tf = TransformationManager.isClientTransformed(player.getUuid());
            ProceduralAnimator.applyCharacterPose(
                player,
                ((PlayerEntityRenderer) (Object) this).getModel(),
                charId,
                tf,
                tickDelta
            );
        }
    }
}
