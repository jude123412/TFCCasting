package com.ljuangbminecraft.tfcchannelcasting.mixin;

import net.dries007.tfc.common.blockentities.CrucibleBlockEntity;
import net.dries007.tfc.common.capabilities.Capabilities;
import net.minecraft.core.Direction;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;

import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CrucibleBlockEntity.class)
public abstract class CrucibleBlockEntityMixin {

    @Inject(
            method = "getCapability",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private <T> void tfcchannelcasting$restrictFluidAccess(
            Capability<T> cap,
            @Nullable Direction side,
            CallbackInfoReturnable<LazyOptional<T>> cir
    ) {
        if (cap == Capabilities.FLUID && side != null) {
            cir.setReturnValue(LazyOptional.empty());
        }
    }
}