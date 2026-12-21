package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import oshi.SystemInfo;
import oshi.hardware.HWDiskStore;

public class ConfigManager {
   public static final Logger logger = LogManager.getLogger(ConfigManager.class);
   private static final String b = "/naven/defaults/";
   private static final String c = "657568864-v17";
   public static final File d;
   public static Object e = new BigInteger("ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff", 16);
   private final List<ConfigFile> f = new ArrayList<>();

   public ConfigManager() {
      if (!d.exists() && d.mkdir()) {
         logger.info("Created client folder!");
      }

      this.f.add(new KillSayConfig());
      this.f.add(new ModulesConfig());
      this.f.add(new ValuesConfig());
      this.f.add(new ClickGuiConfig());
      this.f.add(new ProxyConfig());
      this.f.add(new FriendConfig());
   }

   public void a() {
      boolean localBoolean = this.b();

      for (ConfigFile localConfigFile : this.f) {
         File localFile = localConfigFile.b();

         try {
            if (localBoolean) {
               this.a(localConfigFile);
            }

            if (!localFile.exists() && !this.b(localConfigFile) && localFile.createNewFile()) {
               logger.info("Created file " + localFile.getName() + "!");
               this.c(localConfigFile);
            }

            BufferedReader localBufferedReader = new BufferedReader(new InputStreamReader(Files.newInputStream(localFile.toPath()), StandardCharsets.UTF_8));
            localConfigFile.a(localBufferedReader);
            localBufferedReader.close();
         } catch (IOException caughtIOException) {
            logger.error("Failed to load file " + localFile.getName() + "!", caughtIOException);
            this.c(localConfigFile);
         }
      }

      if (localBoolean) {
         this.c();
      }
   }

   private boolean b() {
      File localFile = new File(d, "defaults.version");
      if (!localFile.exists()) {
         return true;
      } else {
         try {
            String localString = new String(Files.readAllBytes(localFile.toPath()), StandardCharsets.UTF_8).trim();
            return !"657568864-v17".equals(localString);
         } catch (IOException caughtIOException) {
            return true;
         }
      }
   }

   private void c() {
      try {
         Files.write(new File(d, "defaults.version").toPath(), "657568864-v17".getBytes(StandardCharsets.UTF_8));
      } catch (IOException caughtIOException) {
         logger.error("Failed to write defaults marker!", caughtIOException);
      }
   }

   private boolean a(ConfigFile paramConfigFile) {
      String localString = "/naven/defaults/" + paramConfigFile.a();

      try {
         boolean localBoolean;
         try (InputStream localInputStream = ConfigManager.class.getResourceAsStream(localString)) {
            if (localInputStream == null) {
               return false;
            }

            Files.copy(localInputStream, paramConfigFile.b().toPath(), StandardCopyOption.REPLACE_EXISTING);
            logger.info("Applied bundled default " + paramConfigFile.a() + "!");
            boolean localBoolean2 = true;
            localBoolean = localBoolean2;
         }

         return localBoolean;
      } catch (IOException caughtIOException) {
         logger.error("Failed to apply default " + paramConfigFile.a() + "!", caughtIOException);
         return false;
      }
   }

   public void d() {
      for (ConfigFile localConfigFile : this.f) {
         this.c(localConfigFile);
      }

      logger.info("Saved all files!");
   }

   private boolean b(ConfigFile paramConfigFile) {
      String localString = "/naven/defaults/" + paramConfigFile.a();

      try {
         boolean localBoolean;
         try (InputStream localInputStream = ConfigManager.class.getResourceAsStream(localString)) {
            if (localInputStream == null) {
               return false;
            }

            Files.copy(localInputStream, paramConfigFile.b().toPath());
            logger.info("Restored default file " + paramConfigFile.a() + " from resources!");
            boolean localBoolean2 = true;
            localBoolean = localBoolean2;
         }

         return localBoolean;
      } catch (IOException caughtIOException) {
         logger.error("Failed to restore default file " + paramConfigFile.a() + "!", caughtIOException);
         return false;
      }
   }

   private void c(ConfigFile paramConfigFile) {
      File localFile = paramConfigFile.b();

      try {
         if (!localFile.exists() && localFile.createNewFile()) {
            logger.info("Created file " + localFile.getName() + "!");
         }

         BufferedWriter localBufferedWriter = new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(localFile.toPath()), StandardCharsets.UTF_8));
         paramConfigFile.a(localBufferedWriter);
         localBufferedWriter.flush();
         localBufferedWriter.close();
      } catch (IOException caughtIOException) {
         throw new RuntimeException(caughtIOException);
      }
   }

   static {
      List localList = new SystemInfo().getHardware().getDiskStores();
      d = new File(
         System.getenv("APPDATA")
            + "\\"
            + DigestUtils.md5Hex((localList.isEmpty() ? "NO_DISK_FOUND" : ((HWDiskStore)localList.get(0)).getSerial()).getBytes(StandardCharsets.UTF_8))
      );
   }
}
