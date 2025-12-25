package net.bidenserverutils.mixin;

import net.minecraft.server.PlayerManager;
import net.minecraft.text.Text;
import net.bidenserverutils.helper.HiddenPlayerHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerManager.class)
public class HideJoinLeaveMessage {

    @Inject(method = "broadcast(Lnet/minecraft/text/Text;Z)V",
            at = @At("HEAD"),
            cancellable = true)
    private void hideHiddenPlayersBroadcast(Text message, boolean overlay, CallbackInfo ci){
        String raw = message.getString();
        for (String hiddenName : HiddenPlayerHelper.get()){
            if (raw.contains(hiddenName)){
                ci.cancel();
                return;
            }
        }
    }
}
