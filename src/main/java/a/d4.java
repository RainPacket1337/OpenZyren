package a;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;

public final class d4 {
   public static final d4 b = new d4();
   private final List<Integer> c = new ArrayList<>();

   private d4() {
   }

   public void b() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player == null) {
         this.c.clear();
      } else {
         this.c.add(var1.player.tickCount);
      }
   }

   public boolean b(int var1) {
      return this.c() >= var1;
   }

   public int c() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player == null) {
         this.c.clear();
         return 0;
      } else {
         int var2 = var1.player.tickCount;
         this.c.removeIf(var1x -> var2 < var1x || var2 - var1x > 20);
         return this.c.size();
      }
   }

   public void d() {
      this.c.clear();
   }
}
