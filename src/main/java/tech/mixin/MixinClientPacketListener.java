package tech.mixin;

import a.NavenClient;
import a.by__6279;
import a.c2;
import a.da__6461;
import java.io.IOException;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPacketListener.class})
public class MixinClientPacketListener {
   @Redirect(
      method = {"handleMovePlayer"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/Connection;send(Lnet/minecraft/network/protocol/Packet;)V",
         ordinal = 1
      )
   )
   public void onSendPacket(Connection var1, Packet<?> var2) {
      da__6461 var3 = new da__6461(var2);
      NavenClient.b().c().a((c2)var3);
      var1.send(var3.a());
   }

   @Inject(
      method = {"handleLogin"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/telemetry/WorldSessionTelemetryManager;onPlayerInfoReceived(Lnet/minecraft/world/level/GameType;Z)V",
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void onLogin(ClientboundLoginPacket var1, CallbackInfo var2) {
      try {
         by__6279.a("http://127.0.0.1:23233/api/setHook?hook=0");
      } catch (IOException var4) {
      }
   }
}
