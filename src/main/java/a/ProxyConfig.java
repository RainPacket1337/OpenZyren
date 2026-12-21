package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ProxyConfig extends ConfigFile {
   private static final Logger logger = LogManager.getLogger(ProxyConfig.class);
   public static String e = null;
   public static int f = 0;

   public ProxyConfig() {
      super("proxy.cfg");
   }

   @Override
   public void a(BufferedReader paramBufferedReader) throws IOException {
      try {
         String localString = paramBufferedReader.readLine();
         if (localString != null && localString.length() > 8) {
            String[] localStringArray = localString.split(":", 2);
            e = localStringArray[0];
            f = Integer.parseInt(localStringArray[1]);
            logger.info("Proxy: {}:{}", e, f);
         }
      } catch (Exception caughtException) {
         logger.error("Failed to read proxy file!", caughtException);
      }
   }

   @Override
   public void a(BufferedWriter paramBufferedWriter) throws IOException {
      paramBufferedWriter.write(e + ":" + f);
   }
}
