package a;

import java.util.ArrayList;
import java.util.List;

public class TickCounter {
   private static final List<TickCounter> a = new ArrayList<>();
   private int b = 0;

   public static void a() {
      for (TickCounter localTickCounter : a) {
         localTickCounter.b++;
      }
   }

   public TickCounter() {
      a.add(this);
   }

   public boolean a(int paramInt) {
      return this.b >= paramInt;
   }

   public boolean a(float paramFloat) {
      return (float)this.b >= paramFloat;
   }

   public void b() {
      this.b = 0;
   }
}
