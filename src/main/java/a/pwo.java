package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class pwo extends wdt {
   private static final Logger c = LogManager.getLogger(pwo.class);

   public pwo() {
      super("values.cfg");
   }

   @Override
   public void a(BufferedReader var1) throws IOException {
      dR__6452 var2 = NavenClient.b().e();
      cY__6359 var3 = NavenClient.b().f();

      String var4;
      while ((var4 = var1.readLine()) != null) {
         try {
            String[] var5 = var4.split(":", 4);
            if (var5.length != 4) {
               c.error("Failed to read line {}!", var4);
            } else {
               String var6 = var5[0];
               String var7 = var5[1];
               String var8 = var5[2];
               String var9 = var5[3];
               NamedComponent var10 = var3.a(var7);
               switch (var6) {
                  case "B":
                     var2.a(var10, var8).c().b(Boolean.parseBoolean(var9));
                     break;
                  case "F":
                     var2.a(var10, var8).d().b(Float.parseFloat(var9));
                     break;
                  case "S":
                     var2.a(var10, var8).e().b(var9);
                     break;
                  case "M":
                     int var13 = Integer.parseInt(var9);
                     ck__636b var14 = var2.a(var10, var8).f();
                     if (var13 >= 0 && var13 < var14.l().length) {
                        var14.b(var13);
                        break;
                     }

                     c.error("Failed to read mode value {}!", var4);
                     break;
                  default:
                     c.error("Unknown value type of {}!", var7);
               }
            }
         } catch (Exception var15) {
            c.error("Failed to read value {}!", var4);
         }
      }
   }

   @Override
   public void a(BufferedWriter var1) throws IOException {
      dR__6452 var2 = NavenClient.b().e();

      for (ci__6369 var4 : var2.a()) {
         try {
            c__63 var5 = var4.b();
            switch (b3.a[var5.ordinal()]) {
               case 1:
                  var1.write(String.format("B:%s:%s:%s\n", var4.h().b(), var4.i(), var4.c().l()));
                  break;
               case 2:
                  var1.write(String.format("F:%s:%s:%s\n", var4.h().b(), var4.i(), var4.d().p()));
                  break;
               case 3:
                  var1.write(String.format("S:%s:%s:%s\n", var4.h().b(), var4.i(), var4.e().m()));
                  break;
               case 4:
                  var1.write(String.format("M:%s:%s:%s\n", var4.h().b(), var4.i(), var4.f().n()));
                  break;
               default:
                  c.error("Unknown value type of {}!", var4.h().b());
            }
         } catch (Exception var6) {
            c.error("Failed to save value {}!", var4.h().b());
         }
      }
   }
}
