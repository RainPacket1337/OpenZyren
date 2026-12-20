package a;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tech.naven.c.a.b;

public class bk__626b {
   public static Set<Packet<?>> a = new HashSet<>();
   private static final c_ b = new c_();
   private static final dE__6445 c = new dE__6445(f__66.WARNING, "Server lagging!", 2000L);
   private static long d = 0L;
   public static final Logger e = LogManager.getLogger("PacketUtil");

   public static boolean a() {
      return b.a(500.0);
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         if (a()) {
            NavenClient.b().k().a(c);
            c.b(System.currentTimeMillis());
            c.a(f__66.WARNING);
            d = Math.round(b.d());
            c.a("Server lagging. Aura disabled! (" + d + "ms)");
         } else {
            c.a(f__66.SUCCESS);
            c.a("Server currently online! (" + d + "ms)");
         }
      }
   }

   public static void a(Packet<?> var0) {
      e.info("Sending: " + var0.getClass().getName());
      if (var0 instanceof ServerboundCustomPayloadPacket var1) {
         ResourceLocation var2 = var1.payload().type().id();
         e.info("RE custompayload, {}", var2);
         if (var2.toString().equals("heypixelmod:s2cevent")) {
            e.info("RE custompayload s2cevent, payload={}", var1.payload().getClass().getName());
         }
      }

      a.add(var0);
      Minecraft.getInstance().getConnection().send(var0);
   }

   @b(4)
   public void a(Y__59 var1) {
      if (var1.e() instanceof ClientboundPingPacket
         || var1.e() instanceof ClientboundMoveEntityPacket
         || var1.e() instanceof ClientboundSetTimePacket
         || var1.e() instanceof ClientboundSetPlayerTeamPacket) {
         b.a();
      }

      if (!var1.b()) {
         Packet var2 = var1.e();
         V__56 var3 = new V__56(var1.c(), var2);
         NavenClient.b().c().a((c2)var3);
         if (var3.b()) {
            var1.a(true);
         }

         var1.a(var3.e());
      }
   }
}
