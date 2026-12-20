package a;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "ServerNameSpoof",
   c = "Spoof the server name",
   d = ModuleCategory.RENDER
)
public class ServerNameSpoofModule extends Module {
   public static final String m = "布吉岛";
   private static final String o = "§d§l吉吉岛";
   private static final String p = "吉吉岛";

   @Override
   public void e() {
      dB__6442.b("布吉岛", "吉吉岛", "§d§l吉吉岛");
   }

   @Override
   public void f() {
      dB__6442.b(null, null, null);
   }

   @b
   public void a(dk__646b var1) {
      String var2 = var1.a().getString();
      if (var2.contains("布吉岛")) {
         MutableComponent var3 = Component.literal("§d§l吉吉岛");
         var3.setStyle(var1.a().getStyle());
         var1.a(var3);
      }
   }

   @b
   public void a(cL__634c var1) {
      String var2 = var1.b().getString();
      if (var2.contains("布吉岛")) {
         if (var1.a() == n__6e.HEADER) {
            var1.a(Component.literal("§d§l吉吉岛"));
         } else if (var1.a() == n__6e.FOOTER) {
            var1.a(Component.literal(""));
         }
      }
   }
}
