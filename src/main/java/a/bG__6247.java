package a;

import tech.naven.b.b;

@b(
   b = "toggle",
   c = "Toggle a module",
   d = {"t"}
)
public class bG__6247 extends bD__6244 {
   @Override
   public void a(String[] var1) {
      if (var1.length == 1) {
         String var2 = var1[0];

         try {
            Module var3 = NavenClient.b().h().a(var2);
            if (var3 != null) {
               var3.g();
            } else {
               bU__6255.a("Invalid module.");
            }
         } catch (eb var4) {
            bU__6255.a("Invalid module.");
         }
      }
   }

   @Override
   public String[] b(String[] var1) {
      return NavenClient.b().h().c().stream().map(Module::b).filter(value -> bG__6247.a(var1, value)).toArray(bG__6247::a);
   }

   private static String[] a(int var0) {
      return new String[var0];
   }

   private static boolean a(String[] var0, String var1) {
      return var1.toLowerCase().startsWith(var0.length == 0 ? "" : var0[0].toLowerCase());
   }
}

