package com.tz.statpatterns.mixin;

import ae2.api.crafting.IPatternDetails;
import ae2.helpers.patternprovider.PatternProviderLogic;
import ae2.helpers.patternprovider.PseudoPatternDetails;
import com.tz.statpatterns.crafting.StatPatternsDetails;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PatternProviderLogic.class, remap = false)
public abstract class PatternProviderMixin {
    // Both the availability probe and dispatch check the installed base pattern here.
    // Dispatch itself must still receive the planned variant with the request's scaled inputs.
    @ModifyVariable(method = "acceptsPattern", at = @At("HEAD"), argsOnly = true)
    private IPatternDetails statpatterns$accept(IPatternDetails pattern) {
        return StatPatternsDetails.unplanned(pattern);
    }

    @Inject(method = "canMergePatternPush", at = @At("HEAD"), cancellable = true)
    private void statpatterns$single(IPatternDetails pattern, CallbackInfoReturnable<Boolean> cir) {
        if (PseudoPatternDetails.unwrap(pattern) instanceof StatPatternsDetails) cir.setReturnValue(false);
    }
}
