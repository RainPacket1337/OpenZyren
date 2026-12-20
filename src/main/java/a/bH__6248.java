package a;

import tech.naven.b.b;

@b(
   b = "proxy",
   c = "Set client proxy",
   d = {"prox"}
)
public class bH__6248 extends bD__6244 {
   @Override
   public void a(String[] var1) {
      if (var1.length == 0) {
         if (ddq.e == null) {
            bU__6255.a("No proxy set.");
         } else {
            bU__6255.a("Current Proxy: " + ddq.e + ":" + ddq.f);
         }
      } else if (var1.length == 1) {
         if (var1[0].equals("cancel")) {
            ddq.e = null;
            ddq.f = 0;
            bU__6255.a("Proxy cancelled.");
         } else {
            try {
               String[] var2 = var1[0].split(":");
               ddq.e = var2[0];
               ddq.f = Integer.parseInt(var2[1]);
            } catch (Exception var3) {
               bU__6255.a("Invalid proxy.");
            }
         }
      }
   }

   @Override
   public String[] b(String[] var1) {
      return new String[0];
   }
}
