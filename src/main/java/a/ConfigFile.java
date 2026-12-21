package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;

public abstract class ConfigFile {
   private final String a;
   private final File b;

   public ConfigFile(String paramString) {
      this.a = paramString;
      this.b = new File(ConfigManager.d, paramString);
   }

   public abstract void a(BufferedReader paramBufferedReader) throws IOException;

   public abstract void a(BufferedWriter paramBufferedWriter) throws IOException;

   public String a() {
      return this.a;
   }

   public File b() {
      return this.b;
   }
}
