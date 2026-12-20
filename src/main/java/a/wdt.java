package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;

public abstract class wdt {
   private final String a;
   private final File b;

   public wdt(String var1) {
      this.a = var1;
      this.b = new File(dg__6467.d, var1);
   }

   public abstract void a(BufferedReader var1) throws IOException;

   public abstract void a(BufferedWriter var1) throws IOException;

   public String a() {
      return this.a;
   }

   public File b() {
      return this.b;
   }
}
