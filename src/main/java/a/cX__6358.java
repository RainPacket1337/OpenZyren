package a;

import java.util.HashMap;
import java.util.Map;
import tech.naven.c.a.b;

public class cX__6358 {
   public static final String a = ".";
   public final Map<String, bD__6244> b = new HashMap<>();

   public cX__6358() {
      try {
         this.a();
      } catch (Exception var2) {
         throw new RuntimeException(var2);
      }

      NavenClient.b().c().a(this);
   }

   private void a() {
      this.a(new bE__6245());
      this.a(new bG__6247());
      this.a(new bF__6246());
      this.a(new bI__6249());
      this.a(new bH__6248());
   }

   private void a(bD__6244 var1) {
      var1.a();
      this.b.put(var1.b().toLowerCase(), var1);

      for (String var5 : var1.d()) {
         this.b.put(var5.toLowerCase(), var1);
      }
   }

   @b
   public void a(Q__51 var1) {
      if (var1.c().startsWith(".")) {
         var1.a(true);
         String var2 = var1.c().substring(".".length());
         String[] var3 = var2.split(" ");
         if (var3.length < 1) {
            bU__6255.a("Invalid command.");
            return;
         }

         String var4 = var3[0].toLowerCase();
         bD__6244 var5 = this.b.get(var4);
         if (var5 == null) {
            bU__6255.a("Invalid command.");
            return;
         }

         String[] var6 = new String[var3.length - 1];
         System.arraycopy(var3, 1, var6, 0, var6.length);
         var5.a(var6);
      }
   }
}
