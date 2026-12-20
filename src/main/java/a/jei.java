package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class jei extends wdt {
   public jei() {
      super("clickgui.cfg");
   }

   @Override
   public void a(BufferedReader var1) throws IOException {
      try {
         el.c = (float)Integer.parseInt(var1.readLine());
         el.d = (float)Integer.parseInt(var1.readLine());
         el.e = (float)Integer.parseInt(var1.readLine());
         el.f = (float)Integer.parseInt(var1.readLine());
      } catch (Exception var3) {
      }
   }

   @Override
   public void a(BufferedWriter var1) throws IOException {
      var1.write((int)el.c + "\n");
      var1.write((int)el.d + "\n");
      var1.write((int)el.e + "\n");
      var1.write((int)el.f + "\n");
   }
}
