package tech.mixin;

import a.NavenClient;
import a.R__52;
import a.c2;
import net.minecraft.network.PacketListener;
import net.minecraft.network.PacketProcessor;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketUtils;
import net.minecraft.server.RunningOnDifferentThreadException;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PacketUtils.class})
public class MixinPacketThreadUtils {
   @Shadow
   @Final
   private static Logger LOGGER;

   @Inject(
      method = {"ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static <T extends PacketListener> void onEnsureRunningOnSameThread(Packet<T> var0, T var1, PacketProcessor var2, CallbackInfo var3) throws RunningOnDifferentThreadException {
      if (!var2.isSameThread()) {
         var2.scheduleIfPossible(() -> {
            if (var1.isAcceptingMessages()) {
               try {
                  R__52 var2x = new R__52((Packet<net.minecraft.network.protocol.game.ClientGamePacketListener>)(Packet<?>)var0);
                  NavenClient.b().c().a((c2)var2x);
                  if (!var2x.b()) {
                     var0.handle(var1);
                  }
               } catch (Exception var3x) {
                  LOGGER.error("Failed to handle packet {}, suppressing error", var0, var3x);
               }
            } else {
               LOGGER.debug("Ignoring packet due to disconnection: {}", var0);
            }
         });
         throw RunningOnDifferentThreadException.RUNNING_ON_DIFFERENT_THREAD;
      }
   }
}

