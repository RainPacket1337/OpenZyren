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

public class dg__6467 {
   public static final Logger a = LogManager.getLogger(dg__6467.class);
   private static final String b = "/naven/defaults/";
   private static final String c = "657568864-v17";
   public static final File d;
   public static Object e = new BigInteger("ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff", 16);
   private final List<wdt> f = new ArrayList<>();

   public dg__6467() {
      if (!d.exists() && d.mkdir()) {
         a.info("Created client folder!");
      }

      this.f.add(new gcv());
      this.f.add(new jmb());
      this.f.add(new pwo());
      this.f.add(new jei());
      this.f.add(new ddq());
      this.f.add(new dme());
   }

   public void a() {
      boolean var1 = this.b();

      for (wdt var3 : this.f) {
         File var4 = var3.b();

         try {
            if (var1) {
               this.a(var3);
            }

            if (!var4.exists() && !this.b(var3) && var4.createNewFile()) {
               a.info("Created file " + var4.getName() + "!");
               this.c(var3);
            }

            BufferedReader var5 = new BufferedReader(new InputStreamReader(Files.newInputStream(var4.toPath()), StandardCharsets.UTF_8));
            var3.a(var5);
            var5.close();
         } catch (IOException var6) {
            a.error("Failed to load file " + var4.getName() + "!", var6);
            this.c(var3);
         }
      }

      if (var1) {
         this.c();
      }
   }

   private boolean b() {
      File var1 = new File(d, "defaults.version");
      if (!var1.exists()) {
         return true;
      } else {
         try {
            String var2 = new String(Files.readAllBytes(var1.toPath()), StandardCharsets.UTF_8).trim();
            return !"657568864-v17".equals(var2);
         } catch (IOException var3) {
            return true;
         }
      }
   }

   private void c() {
      try {
         Files.write(new File(d, "defaults.version").toPath(), "657568864-v17".getBytes(StandardCharsets.UTF_8));
      } catch (IOException var2) {
         a.error("Failed to write defaults marker!", var2);
      }
   }

   private boolean a(wdt var1) {
      String var2 = "/naven/defaults/" + var1.a();

      try {
         boolean var3;
         try (InputStream var4 = dg__6467.class.getResourceAsStream(var2)) {
            if (var4 == null) {
               return false;
            }

            Files.copy(var4, var1.b().toPath(), StandardCopyOption.REPLACE_EXISTING);
            a.info("Applied bundled default " + var1.a() + "!");
            boolean var5 = true;
            var3 = var5;
         }

         return var3;
      } catch (IOException var9) {
         a.error("Failed to apply default " + var1.a() + "!", var9);
         return false;
      }
   }

   public void d() {
      for (wdt var2 : this.f) {
         this.c(var2);
      }

      a.info("Saved all files!");
   }

   private boolean b(wdt var1) {
      String var2 = "/naven/defaults/" + var1.a();

      try {
         boolean var3;
         try (InputStream var4 = dg__6467.class.getResourceAsStream(var2)) {
            if (var4 == null) {
               return false;
            }

            Files.copy(var4, var1.b().toPath());
            a.info("Restored default file " + var1.a() + " from resources!");
            boolean var5 = true;
            var3 = var5;
         }

         return var3;
      } catch (IOException var9) {
         a.error("Failed to restore default file " + var1.a() + "!", var9);
         return false;
      }
   }

   private void c(wdt var1) {
      File var2 = var1.b();

      try {
         if (!var2.exists() && var2.createNewFile()) {
            a.info("Created file " + var2.getName() + "!");
         }

         BufferedWriter var3 = new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(var2.toPath()), StandardCharsets.UTF_8));
         var1.a(var3);
         var3.flush();
         var3.close();
      } catch (IOException var4) {
         throw new RuntimeException(var4);
      }
   }

   static {
      List var0 = new SystemInfo().getHardware().getDiskStores();
      d = new File(
         System.getenv("APPDATA")
            + "\\"
            + DigestUtils.md5Hex((var0.isEmpty() ? "NO_DISK_FOUND" : ((HWDiskStore)var0.get(0)).getSerial()).getBytes(StandardCharsets.UTF_8))
      );
   }
}
