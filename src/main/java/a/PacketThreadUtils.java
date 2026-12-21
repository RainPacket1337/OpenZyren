package a;

import io.netty.handler.codec.DecoderException;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.RunningOnDifferentThreadException;
import net.minecraft.util.thread.BlockableEventLoop;
import org.slf4j.Logger;

public class PacketThreadUtils {
   public static <T extends PacketListener> void a(Logger paramLogger, Packet<T> paramPacket, T paramValue, BlockableEventLoop<?> paramBlockableEventLoop) throws RunningOnDifferentThreadException {
      if (!paramBlockableEventLoop.isSameThread()) {
         paramBlockableEventLoop.executeIfPossible(() -> PacketThreadUtils.a(paramValue, paramPacket, paramBlockableEventLoop, paramLogger));
         throw RunningOnDifferentThreadException.RUNNING_ON_DIFFERENT_THREAD;
      }
   }

   public static byte[] a(FriendlyByteBuf paramFriendlyByteBuf, int paramInt) {
      int localInt = paramFriendlyByteBuf.readVarInt() - 1;
      if (localInt > paramInt) {
         throw new DecoderException("ByteArray with size " + localInt + " is bigger than allowed " + paramInt);
      } else {
         byte[] localByteArray = new byte[localInt];
         paramFriendlyByteBuf.readBytes(localByteArray);
         return localByteArray;
      }
   }

   private static void a(PacketListener paramPacketListener, Packet paramPacket, BlockableEventLoop paramBlockableEventLoop, Logger paramLogger) {
      if (paramPacketListener.isAcceptingMessages()) {
         try {
            IncomingPacketEvent localIncomingPacketEvent = new IncomingPacketEvent(paramPacket);
            if (paramBlockableEventLoop.isSameThread()) {
               NavenClient.getInstance().getEventBus().post((Event)localIncomingPacketEvent);
               if (localIncomingPacketEvent.isCancelled()) {
                  return;
               }
            }

            paramPacket.handle(paramPacketListener);
         } catch (Exception caughtException) {
            paramLogger.error("Failed to handle packet {}, suppressing error", paramPacket, caughtException);
         }
      } else {
         paramLogger.debug("Ignoring packet due to disconnection: {}", paramPacket);
      }
   }
}

