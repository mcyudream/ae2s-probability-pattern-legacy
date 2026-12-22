package com.tz.statpatterns.mixin;

import ae2.api.crafting.IPatternDetails;
import ae2.crafting.graph.GraphBuilder;
import com.tz.statpatterns.crafting.StatPatternsDetails;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Request-sized patterns need a local planning unit, not a fixed-ratio graph edge. */
@Mixin(value = GraphBuilder.class, remap = false)
public abstract class GraphBuilderMixin {
    @Inject(method = "isNativePattern", at = @At("HEAD"), cancellable = true)
    private void statpatterns$useLocalPlanner(IPatternDetails pattern, CallbackInfoReturnable<Boolean> cir) {
        if (pattern instanceof StatPatternsDetails) cir.setReturnValue(false);
    }
}
