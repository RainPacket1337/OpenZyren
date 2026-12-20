package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class dme extends wdt {
   public dme() {
      super("friend.cfg");
   }

   @Override
   public void a(BufferedReader var1) throws IOException {
      String var2;
      while ((var2 = var1.readLine()) != null) {
         cG__6347.b(var2);
      }
   }

   @Override
   public void a(BufferedWriter var1) throws IOException {
      for (String var3 : cG__6347.a()) {
         var1.write(var3 + "\n");
      }
   }
}
