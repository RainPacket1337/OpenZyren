package a;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;

public final class KeyInputQueue {
   public static final KeyInputQueue b = new KeyInputQueue();
   private final List<Integer> c = new ArrayList<>();

   private KeyInputQueue() {
   }

   public void b() {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (localMinecraft.player == null) {
         this.c.clear();
      } else {
         this.c.add(localMinecraft.player.tickCount);
      }
   }

   public boolean b(int paramInt) {
      return this.c() >= paramInt;
   }

   public int c() {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (localMinecraft.player == null) {
         this.c.clear();
         return 0;
      } else {
         int localInt = localMinecraft.player.tickCount;
         this.c.removeIf(paramInteger -> localInt < paramInteger || localInt - paramInteger > 20);
         return this.c.size();
      }
   }

   public void d() {
      this.c.clear();
   }
}
