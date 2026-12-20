package a;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class gcv extends wdt {
   public gcv() {
      super("killsays.cfg");
   }

   @Override
   public void a(BufferedReader var1) throws IOException {
      while (var1.readLine() != null) {
      }
   }

   @Override
   public void a(BufferedWriter var1) throws IOException {
      for (String var5 : KillSayModule.m) {
         var1.write(var5 + "\n");
      }
   }
}
