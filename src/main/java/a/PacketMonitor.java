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
import tech.naven.c.a.Subscribe;

public class PacketMonitor {
   public static Set<Packet<?>> a = new HashSet<>();
   private static final MillisTimer timer = new MillisTimer();
   private static final Notification c = new Notification(NotificationLevel.WARNING, "Server lagging!", 2000L);
   private static long d = 0L;
   public static final Logger logger = LogManager.getLogger("PacketUtil");

   public static boolean a() {
      return timer.a(500.0);
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         if (a()) {
            NavenClient.getInstance().getNotificationManager().a(c);
            c.setCreatedAt(System.currentTimeMillis());
            c.setLevel(NotificationLevel.WARNING);
            d = Math.round(timer.d());
            c.setMessage("Server lagging. Aura disabled! (" + d + "ms)");
         } else {
            c.setLevel(NotificationLevel.SUCCESS);
            c.setMessage("Server currently online! (" + d + "ms)");
         }
      }
   }

   public static void a(Packet<?> paramPacket) {
      logger.info("Sending: " + paramPacket.getClass().getName());
      if (paramPacket instanceof ServerboundCustomPayloadPacket localServerboundCustomPayloadPacket) {
         ResourceLocation localResourceLocation = localServerboundCustomPayloadPacket.payload().type().id();
         logger.info("RE custompayload, {}", localResourceLocation);
         if (localResourceLocation.toString().equals("heypixelmod:s2cevent")) {
            logger.info("RE custompayload s2cevent, payload={}", localServerboundCustomPayloadPacket.payload().getClass().getName());
         }
      }

      a.add(paramPacket);
      Minecraft.getInstance().getConnection().send(paramPacket);
   }

   @Subscribe(4)
   public void onPacket(PacketEvent paramPacketEvent) {
      if (paramPacketEvent.getPacket() instanceof ClientboundPingPacket
         || paramPacketEvent.getPacket() instanceof ClientboundMoveEntityPacket
         || paramPacketEvent.getPacket() instanceof ClientboundSetTimePacket
         || paramPacketEvent.getPacket() instanceof ClientboundSetPlayerTeamPacket) {
         timer.a();
      }

      if (!paramPacketEvent.isCancelled()) {
         Packet localPacket = paramPacketEvent.getPacket();
         MonitoredPacketEvent localMonitoredPacketEvent = new MonitoredPacketEvent(paramPacketEvent.getPhase(), localPacket);
         NavenClient.getInstance().getEventBus().post((Event)localMonitoredPacketEvent);
         if (localMonitoredPacketEvent.isCancelled()) {
            paramPacketEvent.setCancelled(true);
         }

         paramPacketEvent.setPacket(localMonitoredPacketEvent.getPacket());
      }
   }
}
