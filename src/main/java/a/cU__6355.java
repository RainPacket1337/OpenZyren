package a;

import io.netty.handler.codec.DecoderException;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.RunningOnDifferentThreadException;
import net.minecraft.util.thread.BlockableEventLoop;
import org.slf4j.Logger;

public class cU__6355 {
   public static <T extends PacketListener> void a(Logger var0, Packet<T> var1, T var2, BlockableEventLoop<?> var3) throws RunningOnDifferentThreadException {
      if (!var3.isSameThread()) {
         var3.executeIfPossible(() -> cU__6355.a(var2, var1, var3, var0));
         throw RunningOnDifferentThreadException.RUNNING_ON_DIFFERENT_THREAD;
      }
   }

   public static byte[] a(FriendlyByteBuf var0, int var1) {
      int var2 = var0.readVarInt() - 1;
      if (var2 > var1) {
         throw new DecoderException("ByteArray with size " + var2 + " is bigger than allowed " + var1);
      } else {
         byte[] var3 = new byte[var2];
         var0.readBytes(var3);
         return var3;
      }
   }

   private static void a(PacketListener var0, Packet var1, BlockableEventLoop var2, Logger var3) {
      if (var0.isAcceptingMessages()) {
         try {
            R__52 var4 = new R__52(var1);
            if (var2.isSameThread()) {
               NavenClient.b().c().a((c2)var4);
               if (var4.b()) {
                  return;
               }
            }

            var1.handle(var0);
         } catch (Exception var5) {
            var3.error("Failed to handle packet {}, suppressing error", var1, var5);
         }
      } else {
         var3.debug("Ignoring packet due to disconnection: {}", var1);
      }
   }
}

