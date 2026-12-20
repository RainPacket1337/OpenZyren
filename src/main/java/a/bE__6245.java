package a;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import tech.naven.b.b;

@b(
   b = "bind",
   c = "Bind a command to a key",
   d = {"b"}
)
public class bE__6245 extends bD__6244 {
   @Override
   public void a(String[] var1) {
      if (var1.length == 1) {
         String var2 = var1[0];

         try {
            Module var3 = NavenClient.b().h().a(var2);
            if (var3 != null) {
               bU__6255.a("Press a key to bind " + var2 + " to.");
               NavenClient.b().c().a(new cM__634d(this, var3, var2));
            } else {
               bU__6255.a("Invalid module.");
            }
         } catch (eb var7) {
            bU__6255.a("Invalid module.");
         }
      } else if (var1.length == 2) {
         String var8 = var1[0];
         String var9 = var1[1];

         try {
            Module var4 = NavenClient.b().h().a(var8);
            if (var4 != null) {
               if (var9.equalsIgnoreCase("none")) {
                  var4.b(InputConstants.UNKNOWN.getValue());
                  bU__6255.a("Unbound " + var8 + ".");
                  NavenClient.b().j().d();
               } else {
                  Key var5 = InputConstants.getKey("key.keyboard." + var9.toLowerCase());
                  if (var5 != InputConstants.UNKNOWN) {
                     var4.b(var5.getValue());
                     bU__6255.a("Bound " + var8 + " to " + var9.toUpperCase() + ".");
                     NavenClient.b().j().d();
                  } else {
                     bU__6255.a("Invalid key.");
                  }
               }
            } else {
               bU__6255.a("Invalid module.");
            }
         } catch (eb var6) {
            bU__6255.a("Invalid module.");
         }
      } else {
         bU__6255.a("Usage: .bind <module> [key]");
      }
   }

   @Override
   public String[] b(String[] var1) {
      return NavenClient.b().h().c().stream().map(Module::b).filter(value -> bE__6245.a(var1, value)).toArray(bE__6245::a);
   }

   private static String[] a(int var0) {
      return new String[var0];
   }

   private static boolean a(String[] var0, String var1) {
      return var1.toLowerCase().startsWith(var0.length == 0 ? "" : var0[0].toLowerCase());
   }
}

