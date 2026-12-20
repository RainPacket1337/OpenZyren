package a;

import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientChatEvent;
import tech.naven.c.a.b;

public class ds__6473 {
   @SubscribeEvent
   public void a(ClientChatEvent var1) {
      Q__51 var2 = new Q__51(var1.getMessage());
      NavenClient.b().c().a((c2)var2);
      if (var2.b()) {
         var1.setCanceled(true);
      }
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE && Minecraft.getInstance().player.tickCount <= 1) {
         NavenClient.b().c().a((c2)(new df__6466()));
      }
   }
}
