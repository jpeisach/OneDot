package com.github.jpeisach.onedot.mixin;

import com.mojang.realmsclient.client.RealmsClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(RealmsClient.class)
public class RealmsClientMixin {
    @ModifyArg(method = "Lcom/mojang/realmsclient/client/RealmsClient;execute(Lcom/mojang/realmsclient/client/Request;Z)Ljava/lang/String;", at = @At(value = "INVOKE", target = "Lcom/mojang/realmsclient/client/Request;cookie(Ljava/lang/String;Ljava/lang/String;)V"), index = 1)
    private String injectedVersion(String name) {
        // Realms will reject if it has a "1.26.x", so we actually need to disable it here.
        // Let's count: 1.26.2
        // ------------ 0
        // ------------- 1
        // -------------- 2
        // So just all the characters after index 2.
        return name.substring(2);
    }
}
