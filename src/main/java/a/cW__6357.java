package a;

import java.util.ArrayList;
import java.util.List;

public class cW__6357 {
   private static final List<cW__6357> a = new ArrayList<>();
   private int b = 0;

   public static void a() {
      for (cW__6357 var1 : a) {
         var1.b++;
      }
   }

   public cW__6357() {
      a.add(this);
   }

   public boolean a(int var1) {
      return this.b >= var1;
   }

   public boolean a(float var1) {
      return (float)this.b >= var1;
   }

   public void b() {
      this.b = 0;
   }
}
