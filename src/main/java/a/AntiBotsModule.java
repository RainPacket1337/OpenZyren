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
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AntiBots",
   d = ModuleCategory.COMBAT,
   c = "Prevents bots from attacking you"
)
public class AntiBotsModule extends Module {
   private static final Map<UUID, String> m = new ConcurrentHashMap<>();
   private static final Map<Integer, String> o = new ConcurrentHashMap<>();
   private static final Map<UUID, Long> p = new ConcurrentHashMap<>();
   private static final Set<Integer> q = new HashSet<>();
   private static final Map<UUID, Long> r = new ConcurrentHashMap<>();
   private final cm__636d s = cI__6349.a(this, "Respawn Time").a(2500.0F).d(100.0F).b(0.0F).c(10000.0F).a().d();

   public static boolean a(Entity var0) {
      AntiBotsModule var1 = (AntiBotsModule)NavenClient.b().h().a(AntiBotsModule.class);
      if (var1.s.p() < 1.0F) {
         return false;
      } else {
         return !r.containsKey(var0.getUUID()) ? false : (float)(System.currentTimeMillis() - r.get(var0.getUUID())) < var1.s.p();
      }
   }

   public static boolean b(Entity var0) {
      return q.contains(var0.getId());
   }

   @b
   public void a(V__56 var1) {
      if (var1.c() == n__6e.RECEIVE && b.level != null) {
         if (var1.e() instanceof ClientboundPlayerInfoUpdatePacket) {
            ClientboundPlayerInfoUpdatePacket var2 = (ClientboundPlayerInfoUpdatePacket)var1.e();
            if (var2.actions().contains(Action.ADD_PLAYER)) {
               for (Entry var4 : var2.entries()) {
                  GameProfile var5 = var4.profile();
                  UUID var6 = var5.id();
                  r.put(var6, System.currentTimeMillis());
               }
            }
         } else if (var1.e() instanceof ClientboundAnimatePacket) {
            ClientboundAnimatePacket var7 = (ClientboundAnimatePacket)var1.e();
            Entity var8 = b.level.getEntity(var7.getId());
            if (var8 != null && var7.getAction() == 0 && r.containsKey(var8.getUUID())) {
               r.remove(var8.getUUID());
            }
         }
      }
   }

   @b
   public void a(df__6466 var1) {
      m.clear();
      o.clear();
      q.clear();
      p.clear();
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         for (java.util.Map.Entry var3 : p.entrySet()) {
            if (System.currentTimeMillis() - (Long)var3.getValue() > 500L) {
               bU__6255.a("Fake Staff Detected! (" + m.get(var3.getKey()) + ")");
               p.remove(var3.getKey());
            }
         }
      }
   }

   @b
   public void b(V__56 var1) {
      if (var1.c() == n__6e.RECEIVE) {
         if (var1.e() instanceof ClientboundPlayerInfoUpdatePacket) {
            ClientboundPlayerInfoUpdatePacket var3 = (ClientboundPlayerInfoUpdatePacket)var1.e();
            if (var3.actions().contains(Action.ADD_PLAYER)) {
               for (Entry var5 : var3.entries()) {
                  if (var5.displayName() != null && var5.displayName().getSiblings().isEmpty() && var5.gameMode() == GameType.SURVIVAL) {
                     UUID var6 = var5.profile().id();
                     p.put(var6, System.currentTimeMillis());
                     m.put(var6, var5.displayName().getString());
                  }
               }
            }
         } else if (var1.e() instanceof ClientboundAddEntityPacket var2) {
            if (var2.getType() == EntityType.PLAYER && p.containsKey(var2.getUUID())) {
               String var8 = m.get(var2.getUUID());
               bU__6255.a("Bot Detected! (" + var8 + ")");
               o.put(var2.getId(), var8);
               p.remove(var2.getUUID());
               q.add(var2.getId());
            }
         } else if (var1.e() instanceof ClientboundRemoveEntitiesPacket) {
            ClientboundRemoveEntitiesPacket var9 = (ClientboundRemoveEntitiesPacket)var1.e();
            IntListIterator var10 = var9.getEntityIds().iterator();

            while (var10.hasNext()) {
               Integer var11 = var10.next();
               if (q.contains(var11)) {
                  String var12 = o.get(var11);
                  bU__6255.a("Bot Removed! (" + var12 + ")");
                  q.remove(var11);
               }
            }
         }
      }
   }
}
