package a;

import com.mojang.authlib.GameProfile;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Entry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.GameType;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AntiBots",
   category = ModuleCategory.COMBAT,
   description = "Prevents bots from attacking you"
)
public class AntiBotsModule extends Module {
   private static final Map<UUID, String> m = new ConcurrentHashMap<>();
   private static final Map<Integer, String> o = new ConcurrentHashMap<>();
   private static final Map<UUID, Long> p = new ConcurrentHashMap<>();
   private static final Set<Integer> q = new HashSet<>();
   private static final Map<UUID, Long> r = new ConcurrentHashMap<>();
   private final FloatValue settingRespawnTime = ValueBuilder.create(this, "Respawn Time").defaultValue(2500.0F).increment(100.0F).minimum(0.0F).maximum(10000.0F).build().asFloat();

   public static boolean a(Entity paramEntity) {
      AntiBotsModule localAntiBotsModule = (AntiBotsModule)NavenClient.getInstance().getModuleManager().getModule(AntiBotsModule.class);
      if (localAntiBotsModule.settingRespawnTime.getValue() < 1.0F) {
         return false;
      } else {
         return !r.containsKey(paramEntity.getUUID()) ? false : (float)(System.currentTimeMillis() - r.get(paramEntity.getUUID())) < localAntiBotsModule.settingRespawnTime.getValue();
      }
   }

   public static boolean b(Entity paramEntity) {
      return q.contains(paramEntity.getId());
   }

   @Subscribe
   public void onPlayerTrackingPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPhase() == EventPhase.RECEIVE && minecraft.level != null) {
         if (paramMonitoredPacketEvent.getPacket() instanceof ClientboundPlayerInfoUpdatePacket) {
            ClientboundPlayerInfoUpdatePacket localClientboundPlayerInfoUpdatePacket = (ClientboundPlayerInfoUpdatePacket)paramMonitoredPacketEvent.getPacket();
            if (localClientboundPlayerInfoUpdatePacket.actions().contains(Action.ADD_PLAYER)) {
               for (Entry localEntry : localClientboundPlayerInfoUpdatePacket.entries()) {
                  GameProfile localGameProfile = localEntry.profile();
                  UUID localUUID = localGameProfile.id();
                  r.put(localUUID, System.currentTimeMillis());
               }
            }
         } else if (paramMonitoredPacketEvent.getPacket() instanceof ClientboundAnimatePacket) {
            ClientboundAnimatePacket localClientboundAnimatePacket = (ClientboundAnimatePacket)paramMonitoredPacketEvent.getPacket();
            Entity localEntity = minecraft.level.getEntity(localClientboundAnimatePacket.getId());
            if (localEntity != null && localClientboundAnimatePacket.getAction() == 0 && r.containsKey(localEntity.getUUID())) {
               r.remove(localEntity.getUUID());
            }
         }
      }
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      m.clear();
      o.clear();
      q.clear();
      p.clear();
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         for (java.util.Map.Entry localEntry : p.entrySet()) {
            if (System.currentTimeMillis() - (Long)localEntry.getValue() > 500L) {
               ChatMessages.a("Fake Staff Detected! (" + m.get(localEntry.getKey()) + ")");
               p.remove(localEntry.getKey());
            }
         }
      }
   }

   @Subscribe
   public void onPlayerInfoPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPhase() == EventPhase.RECEIVE) {
         if (paramMonitoredPacketEvent.getPacket() instanceof ClientboundPlayerInfoUpdatePacket) {
            ClientboundPlayerInfoUpdatePacket localClientboundPlayerInfoUpdatePacket = (ClientboundPlayerInfoUpdatePacket)paramMonitoredPacketEvent.getPacket();
            if (localClientboundPlayerInfoUpdatePacket.actions().contains(Action.ADD_PLAYER)) {
               for (Entry localEntry : localClientboundPlayerInfoUpdatePacket.entries()) {
                  if (localEntry.displayName() != null && localEntry.displayName().getSiblings().isEmpty() && localEntry.gameMode() == GameType.SURVIVAL) {
                     UUID localUUID = localEntry.profile().id();
                     p.put(localUUID, System.currentTimeMillis());
                     m.put(localUUID, localEntry.displayName().getString());
                  }
               }
            }
         } else if (paramMonitoredPacketEvent.getPacket() instanceof ClientboundAddEntityPacket localClientboundAddEntityPacket) {
            if (localClientboundAddEntityPacket.getType() == EntityType.PLAYER && p.containsKey(localClientboundAddEntityPacket.getUUID())) {
               String localString = m.get(localClientboundAddEntityPacket.getUUID());
               ChatMessages.a("Bot Detected! (" + localString + ")");
               o.put(localClientboundAddEntityPacket.getId(), localString);
               p.remove(localClientboundAddEntityPacket.getUUID());
               q.add(localClientboundAddEntityPacket.getId());
            }
         } else if (paramMonitoredPacketEvent.getPacket() instanceof ClientboundRemoveEntitiesPacket) {
            ClientboundRemoveEntitiesPacket localClientboundRemoveEntitiesPacket = (ClientboundRemoveEntitiesPacket)paramMonitoredPacketEvent.getPacket();
            IntListIterator localIntListIterator = localClientboundRemoveEntitiesPacket.getEntityIds().iterator();

            while (localIntListIterator.hasNext()) {
               Integer localInteger = localIntListIterator.next();
               if (q.contains(localInteger)) {
                  String localString2 = o.get(localInteger);
                  ChatMessages.a("Bot Removed! (" + localString2 + ")");
                  q.remove(localInteger);
               }
            }
         }
      }
   }
}
