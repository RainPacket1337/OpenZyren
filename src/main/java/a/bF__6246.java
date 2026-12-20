package a;

import java.io.IOException;
import tech.naven.b.b;

@b(
   b = "config",
   c = "Open client config folder.",
   d = {"conf"}
)
public class bF__6246 extends bD__6244 {
   @Override
   public void a(String[] var1) {
      try {
         Runtime.getRuntime().exec("explorer " + dg__6467.d.getAbsolutePath());
      } catch (IOException var3) {
      }
   }

   @Override
   public String[] b(String[] var1) {
      return new String[0];
   }
}
