package a;

import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import tech.naven.c.a.b;

class cM__634d {
   final Module a;
   final String b;

   cM__634d(bE__6245 var1, Module var2, String var3) {
      this.a = var2;
      this.b = var3;
   }

   @b
   public void a(O__4f var1) {
      if (var1.e()) {
         this.a.b(var1.c());
         Key var2 = Type.KEYSYM.getOrCreate(var1.c());
         String var3 = var2.getDisplayName().getString().toUpperCase();
         bU__6255.a("Bound " + this.b + " to " + var3 + ".");
         NavenClient.b().c().b(this);
         NavenClient.b().j().d();
      }
   }
}
