package tech.mixin;

import a.InventoryManagerModule;
import a.NavenClient;
import a.PacketEvent;
import a.PacketMonitor;
import a.HttpUtils;
import a.Event;
import a.EventPhase;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.SimpleChannelInboundHandler;
import java.io.IOException;
import java.net.InetSocketAddress;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.util.debugchart.LocalSampleLogger;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Connection.class})
public abstract class MixinConnection extends SimpleChannelInboundHandler<Packet<?>> {
   @Shadow
   @Final
   private static Logger LOGGER;

   @Shadow
   private static <T extends PacketListener> void genericsFtw(Packet<T> paramPacket, PacketListener paramPacketListener) {
   }

   @Shadow
   protected abstract void sendPacket(Packet<?> paramPacket, @Nullable ChannelFutureListener paramChannelFutureListener, boolean paramBoolean);

   @Inject(
      method = {"connectToServer"},
      at = {@At("HEAD")}
   )
   private static void injectHook(InetSocketAddress paramInetSocketAddress, boolean paramBoolean, LocalSampleLogger paramLocalSampleLogger, CallbackInfoReturnable<Connection> paramCallbackInfoReturnable) {
      try {
         HttpUtils.a("http://127.0.0.1:23233/api/setHook?hook=1");
      } catch (IOException caughtIOException) {
      }
   }

   @Inject(
      method = {"connect"},
      at = {@At("HEAD")}
   )
   private static void injectHook2(InetSocketAddress paramInetSocketAddress, boolean paramBoolean, Connection paramConnection, CallbackInfoReturnable<ChannelFuture> paramCallbackInfoReturnable) {
      try {
         HttpUtils.a("http://127.0.0.1:23233/api/setHook?hook=1");
      } catch (IOException caughtIOException) {
      }
   }

   @Redirect(
      method = {"channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/Connection;genericsFtw(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V"
      )
   )
   private void onGenericsFtw(Packet<?> paramPacket, PacketListener paramPacketListener) {
      PacketEvent localPacketEvent = new PacketEvent(EventPhase.RECEIVE, paramPacket);
      NavenClient.getInstance().getEventBus().post((Event)localPacketEvent);
      if (!localPacketEvent.isCancelled()) {
         genericsFtw(localPacketEvent.getPacket(), paramPacketListener);
      }
   }

   @Redirect(
      method = {"send(Lnet/minecraft/network/protocol/Packet;Lio/netty/channel/ChannelFutureListener;Z)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/Connection;sendPacket(Lnet/minecraft/network/protocol/Packet;Lio/netty/channel/ChannelFutureListener;Z)V"
      )
   )
   private void onSend(Connection paramConnection, Packet<?> paramPacket, ChannelFutureListener paramChannelFutureListener, boolean paramBoolean) {
      if (PacketMonitor.a.contains(paramPacket)) {
         PacketMonitor.a.remove(paramPacket);
         this.sendPacket(paramPacket, paramChannelFutureListener, paramBoolean);
      } else {
         PacketEvent localPacketEvent = new PacketEvent(EventPhase.SEND, paramPacket);
         NavenClient.getInstance().getEventBus().post((Event)localPacketEvent);
         if (!localPacketEvent.isCancelled()) {
            Packet localPacket = localPacketEvent.getPacket();
            this.sendPacket(localPacket, paramChannelFutureListener, paramBoolean);
            if (localPacket instanceof ServerboundContainerClickPacket localServerboundContainerClickPacket) {
               InventoryManagerModule.c(localServerboundContainerClickPacket.containerId());
            }
         }
      }
   }
}
