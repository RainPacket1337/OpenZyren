package tech.mixin;

import a.InventoryManagerModule;
import a.NavenClient;
import a.Y__59;
import a.bk__626b;
import a.by__6279;
import a.c2;
import a.n__6e;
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
   private static <T extends PacketListener> void genericsFtw(Packet<T> var0, PacketListener var1) {
   }

   @Shadow
   protected abstract void sendPacket(Packet<?> var1, @Nullable ChannelFutureListener var2, boolean var3);

   @Inject(
      method = {"connectToServer"},
      at = {@At("HEAD")}
   )
   private static void injectHook(InetSocketAddress var0, boolean var1, LocalSampleLogger var2, CallbackInfoReturnable<Connection> var3) {
      try {
         by__6279.a("http://127.0.0.1:23233/api/setHook?hook=1");
      } catch (IOException var5) {
      }
   }

   @Inject(
      method = {"connect"},
      at = {@At("HEAD")}
   )
   private static void injectHook2(InetSocketAddress var0, boolean var1, Connection var2, CallbackInfoReturnable<ChannelFuture> var3) {
      try {
         by__6279.a("http://127.0.0.1:23233/api/setHook?hook=1");
      } catch (IOException var5) {
      }
   }

   @Redirect(
      method = {"channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/Connection;genericsFtw(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V"
      )
   )
   private void onGenericsFtw(Packet<?> var1, PacketListener var2) {
      Y__59 var3 = new Y__59(n__6e.RECEIVE, var1);
      NavenClient.b().c().a((c2)var3);
      if (!var3.b()) {
         genericsFtw(var3.e(), var2);
      }
   }

   @Redirect(
      method = {"send(Lnet/minecraft/network/protocol/Packet;Lio/netty/channel/ChannelFutureListener;Z)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/Connection;sendPacket(Lnet/minecraft/network/protocol/Packet;Lio/netty/channel/ChannelFutureListener;Z)V"
      )
   )
   private void onSend(Connection var1, Packet<?> var2, ChannelFutureListener var3, boolean var4) {
      if (bk__626b.a.contains(var2)) {
         bk__626b.a.remove(var2);
         this.sendPacket(var2, var3, var4);
      } else {
         Y__59 var5 = new Y__59(n__6e.SEND, var2);
         NavenClient.b().c().a((c2)var5);
         if (!var5.b()) {
            Packet var6 = var5.e();
            this.sendPacket(var6, var3, var4);
            if (var6 instanceof ServerboundContainerClickPacket var7) {
               InventoryManagerModule.c(var7.containerId());
            }
         }
      }
   }
}
