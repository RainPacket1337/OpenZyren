package a;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.game.ClientboundSetHealthPacket;
import net.minecraft.network.protocol.game.ClientboundSetScorePacket;
import tech.naven.c.a.Subscribe;

public class ScoreboardHealthTracker {
   private static int b = 0;
   public static final Map<String, AtomicInteger> c = new HashMap<>();

   @Subscribe(0)
   public void onPacket(PacketEvent paramPacketEvent) {
      if (paramPacketEvent.getPhase() == EventPhase.RECEIVE) {
         if (paramPacketEvent.getPacket() instanceof ClientboundPingPacket) {
            b++;
         }

         if (paramPacketEvent.getPacket() instanceof ClientboundSetScorePacket localClientboundSetScorePacket
            && Minecraft.getInstance().level != null
            && ("belowHealth".equals(localClientboundSetScorePacket.objectiveName()) || "health".equals(localClientboundSetScorePacket.objectiveName()))
            && !localClientboundSetScorePacket.owner().equals(Minecraft.getInstance().player.getGameProfile().name())) {
            if (!c.containsKey(localClientboundSetScorePacket.owner())) {
               AtomicInteger localAtomicInteger = new AtomicInteger();
               c.put(localClientboundSetScorePacket.owner(), localAtomicInteger);
            }

            c.get(localClientboundSetScorePacket.owner()).set(localClientboundSetScorePacket.score());
         }

         if (paramPacketEvent.getPacket() instanceof ClientboundSetHealthPacket localClientboundSetHealthPacket && localClientboundSetHealthPacket.getHealth() > 20.0F) {
            paramPacketEvent.setCancelled(true);
         }
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      if (Minecraft.getInstance().level != null) {
         for (AbstractClientPlayer localAbstractClientPlayer : Minecraft.getInstance().level.players()) {
            if (localAbstractClientPlayer != Minecraft.getInstance().player && c.containsKey(localAbstractClientPlayer.getName().getString())) {
               localAbstractClientPlayer.setHealth((float)Math.max(1, c.get(localAbstractClientPlayer.getName().getString()).get()));
            }
         }
      }
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      b = 0;
   }

   public static int a() {
      return b;
   }
}
