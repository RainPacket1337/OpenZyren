package tech.mixin;

import a.NavenClient;
import a.IncomingPacketEvent;
import a.Event;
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
   private static <T extends PacketListener> void onEnsureRunningOnSameThread(Packet<T> paramPacket, T paramValue, PacketProcessor paramPacketProcessor, CallbackInfo paramCallbackInfo) throws RunningOnDifferentThreadException {
      if (!paramPacketProcessor.isSameThread()) {
         paramPacketProcessor.scheduleIfPossible(() -> {
            if (paramValue.isAcceptingMessages()) {
               try {
                  IncomingPacketEvent localIncomingPacketEvent = new IncomingPacketEvent((Packet<net.minecraft.network.protocol.game.ClientGamePacketListener>)(Packet<?>)paramPacket);
                  NavenClient.getInstance().getEventBus().post((Event)localIncomingPacketEvent);
                  if (!localIncomingPacketEvent.isCancelled()) {
                     paramPacket.handle(paramValue);
                  }
               } catch (Exception caughtException) {
                  LOGGER.error("Failed to handle packet {}, suppressing error", paramPacket, caughtException);
               }
            } else {
               LOGGER.debug("Ignoring packet due to disconnection: {}", paramPacket);
            }
         });
         throw RunningOnDifferentThreadException.RUNNING_ON_DIFFERENT_THREAD;
      }
   }
}

