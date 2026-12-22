package com.tz.statpatterns.mixin;

import ae2.api.crafting.IPatternDetails;
import ae2.crafting.CraftingCalculation;
import com.tz.statpatterns.crafting.StatPatternsDetails;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Keep mixed recipe alternatives in the request-sized local planner as well. */
@Mixin(value = CraftingCalculation.class, remap = false)
public abstract class CraftingCalculationMixin {
    @Inject(method = "hasFixedFlow", at = @At("HEAD"), cancellable = true)
    private void statpatterns$variableFlow(IPatternDetails pattern, CallbackInfoReturnable<Boolean> cir) {
        if (pattern instanceof StatPatternsDetails) cir.setReturnValue(false);
    }
}
