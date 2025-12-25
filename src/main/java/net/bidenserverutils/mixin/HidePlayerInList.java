package net.bidenserverutils.mixin;

import net.bidenserverutils.helper.HiddenPlayerHelper;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(PlayerListS2CPacket.Entry.class)
public class HidePlayerInList {
    @ModifyConstant(method = "<init>(Lnet/minecraft/server/network/ServerPlayerEntity;)V", constant = @Constant(intValue = 1, ordinal = 0))
    private static int styledPlayerList$hideRealPlayer(int constant, ServerPlayerEntity player) {
        return HiddenPlayerHelper.isHidden(player.getName().getString()) ? 0 : 1;
    }
}