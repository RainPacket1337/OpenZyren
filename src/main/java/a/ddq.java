package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ddq extends wdt {
   private static final Logger c = LogManager.getLogger(ddq.class);
   public static String e = null;
   public static int f = 0;

   public ddq() {
      super("proxy.cfg");
   }

   @Override
   public void a(BufferedReader var1) throws IOException {
      try {
         String var2 = var1.readLine();
         if (var2 != null && var2.length() > 8) {
            String[] var3 = var2.split(":", 2);
            e = var3[0];
            f = Integer.parseInt(var3[1]);
            c.info("Proxy: {}:{}", e, f);
         }
      } catch (Exception var4) {
         c.error("Failed to read proxy file!", var4);
      }
   }

   @Override
   public void a(BufferedWriter var1) throws IOException {
      var1.write(e + ":" + f);
   }
}
