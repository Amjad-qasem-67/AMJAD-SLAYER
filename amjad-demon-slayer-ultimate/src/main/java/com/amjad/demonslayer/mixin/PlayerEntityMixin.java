package com.amjad.demonslayer.mixin;

import com.amjad.demonslayer.progression.ProgressionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    @Inject(method = "writeCustomDataToTag", at = @At("TAIL"))
    private void amjadDsWriteProgression(CompoundTag tag, CallbackInfo ci) {
        if ((Object) this instanceof ServerPlayerEntity) {
            ServerPlayerEntity sp = (ServerPlayerEntity) (Object) this;
            tag.put("AmjadDsProgression", ProgressionManager.getData(sp).toTag());
        }
    }

    @Inject(method = "readCustomDataFromTag", at = @At("TAIL"))
    private void amjadDsReadProgression(CompoundTag tag, CallbackInfo ci) {
        if ((Object) this instanceof ServerPlayerEntity && tag.contains("AmjadDsProgression")) {
            ServerPlayerEntity sp = (ServerPlayerEntity) (Object) this;
            ProgressionManager.getData(sp).fromTag(tag.getCompound("AmjadDsProgression"));
        }
    }
}
