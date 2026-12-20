package a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class dj__646a {
   public static final dj__646a a = new dj__646a();
   private final List<du__6475<?>> b = new ArrayList<>();

   private dj__646a() {
   }

   public synchronized <T> void a(du__6475<T> var1) {
      this.b.removeIf(candidate -> dj__646a.a(var1, candidate));
      this.b.add(var1);
      this.b.sort(Comparator.comparingInt(dj__646a::b));
   }

   public synchronized void a(Object var1) {
      this.b.removeIf(candidate -> dj__646a.a(var1, candidate));
   }

   public void a(ch__6368 var1) {
      ArrayList var2;
      synchronized (this) {
         var2 = new ArrayList<>(this.b);
      }

      for (du__6475 var4 : (Iterable<du__6475>)var2) {
         if (var4.b.isInstance(var1)) {
            try {
               var4.d.accept(var1);
            } catch (Throwable var6) {
            }
         }
      }
   }

   private static boolean a(Object var0, du__6475 var1) {
      return var1.a == var0;
   }

   private static int b(du__6475 var0) {
      return var0.c;
   }

   private static boolean a(du__6475 var0, du__6475 var1) {
      return var1.a == var0.a && var1.b == var0.b;
   }
}


