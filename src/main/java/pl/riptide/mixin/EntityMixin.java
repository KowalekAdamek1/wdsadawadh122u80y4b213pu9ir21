package pl.riptide.mixin;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    // Tylko Twoja postac po stronie klienta i tylko z tridentem w rece
    @Inject(method = "isInWaterOrRain", at = @At("HEAD"), cancellable = true)
    private void riptide$fakeRain(CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof LocalPlayer player && player.isHolding(Items.TRIDENT)) {
            cir.setReturnValue(true);
        }
    }
}
