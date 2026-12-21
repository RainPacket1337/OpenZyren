package a;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ClientFileLogger {
   private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
   private static final BufferedWriter b;
   private static final BufferedWriter c;

   public static void a(String paramString) {
      try {
         b.write("[%s] %s\n".formatted(dateFormat.format(new Date()), paramString));
         b.flush();
      } catch (IOException caughtIOException) {
         throw new RuntimeException(caughtIOException);
      }
   }

   public static void b(String paramString) {
      try {
         c.write("[%s] %s\n".formatted(dateFormat.format(new Date()), paramString));
         c.flush();
      } catch (IOException caughtIOException) {
         throw new RuntimeException(caughtIOException);
      }
   }

   public static void a() {
      try {
         b.close();
         c.close();
      } catch (IOException caughtIOException) {
         throw new RuntimeException(caughtIOException);
      }
   }

   static {
      try {
         b = new BufferedWriter(new FileWriter(new File(ConfigManager.d, "antibots.log")));
         c = new BufferedWriter(new FileWriter(new File(ConfigManager.d, "playerinfo.log")));
      } catch (IOException caughtIOException) {
         throw new RuntimeException(caughtIOException);
      }
   }
}
