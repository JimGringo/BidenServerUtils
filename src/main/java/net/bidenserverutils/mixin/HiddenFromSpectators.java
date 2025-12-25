package net.bidenserverutils.mixin;

import net.bidenserverutils.helper.HiddenPlayerHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(Entity.class)
public abstract class HiddenFromSpectators {

    @Shadow public abstract Text getName();

    @Inject(
            method = "isInvisibleTo",
            at = @At("HEAD"),
            cancellable = true
    )
    private void hideHiddenPlayersFromSpectators(PlayerEntity viewer, CallbackInfoReturnable<Boolean> cir){

        Entity self = (Entity) (Object) this;
        if (!viewer.isSpectator()){
            return;
        }
        if (!(self instanceof PlayerEntity targetPlayer)){
            return;
        }

        String targetName = targetPlayer.getName().getString();
        System.out.println(HiddenPlayerHelper.isHidden(targetName));
        if (HiddenPlayerHelper.isHidden(targetName)){
            System.out.println("Hit");
            cir.setReturnValue(true);
        }
    }
}
