package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class jmb extends wdt {
   private static final Logger c = LogManager.getLogger(jmb.class);

   public jmb() {
      super("modules.cfg");
   }

   @Override
   public void a(BufferedReader var1) throws IOException {
      ModuleManager var2 = NavenClient.b().h();

      String var3;
      while ((var3 = var1.readLine()) != null) {
         String[] var4 = var3.split(":", 3);
         if (var4.length != 3) {
            c.error("Failed to read line {}!", var3);
         } else {
            String var5 = var4[0];
            int var6 = Integer.parseInt(var4[1]);
            boolean var7 = Boolean.parseBoolean(var4[2]);

            try {
               Module var8 = var2.a(var5);
               var8.b(var6);
               var8.a(var7);
            } catch (eb var9) {
               c.error("Failed to find module {}!", var5);
            }
         }
      }
   }

   @Override
   public void a(BufferedWriter var1) throws IOException {
      ModuleManager var2 = NavenClient.b().h();

      for (Module var4 : new ArrayList<>(var2.c())) {
         var1.write(String.format("%s:%d:%s\n", var4.b(), var4.o(), var4.m()));
      }
   }
}
