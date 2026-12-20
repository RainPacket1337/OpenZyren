package a;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.game.ClientboundSetHealthPacket;
import net.minecraft.network.protocol.game.ClientboundSetScorePacket;
import tech.naven.c.a.b;

public class bT__6254 {
   private static int b = 0;
   public static final Map<String, AtomicInteger> c = new HashMap<>();

   @b(0)
   public void a(Y__59 var1) {
      if (var1.c() == n__6e.RECEIVE) {
         if (var1.e() instanceof ClientboundPingPacket) {
            b++;
         }

         if (var1.e() instanceof ClientboundSetScorePacket var2
            && Minecraft.getInstance().level != null
            && ("belowHealth".equals(var2.objectiveName()) || "health".equals(var2.objectiveName()))
            && !var2.owner().equals(Minecraft.getInstance().player.getGameProfile().name())) {
            if (!c.containsKey(var2.owner())) {
               AtomicInteger var5 = new AtomicInteger();
               c.put(var2.owner(), var5);
            }

            c.get(var2.owner()).set(var2.score());
         }

         if (var1.e() instanceof ClientboundSetHealthPacket var4 && var4.getHealth() > 20.0F) {
            var1.a(true);
         }
      }
   }

   @b
   public void a(dz__647a var1) {
      if (Minecraft.getInstance().level != null) {
         for (AbstractClientPlayer var3 : Minecraft.getInstance().level.players()) {
            if (var3 != Minecraft.getInstance().player && c.containsKey(var3.getName().getString())) {
               var3.setHealth((float)Math.max(1, c.get(var3.getName().getString()).get()));
            }
         }
      }
   }

   @b
   public void a(df__6466 var1) {
      b = 0;
   }

   public static int a() {
      return b;
   }
}
