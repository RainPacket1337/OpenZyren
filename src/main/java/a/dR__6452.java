package a;

import java.util.ArrayList;
import java.util.List;

public class dR__6452 {
   private final List<ci__6369> a = new ArrayList<>();

   public void a(ci__6369 var1) {
      this.a.add(var1);
   }

   public List<ci__6369> a(NamedComponent var1) {
      ArrayList var2 = new ArrayList();

      for (ci__6369 var4 : this.a) {
         if (var4.h() == var1) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public ci__6369 a(NamedComponent var1, String var2) {
      for (ci__6369 var4 : this.a) {
         if (var4.h() == var1 && var4.i().equals(var2)) {
            return var4;
         }
      }

      throw new ea();
   }

   public List<ci__6369> a() {
      return this.a;
   }
}
