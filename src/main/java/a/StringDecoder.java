package a;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public final class StringDecoder {
   private static final byte[] b = new byte[]{51, 122, 81, 44, 107, 25, 68, 14, 95, 33, 119, 57, 18, 104, 85, 10};

   public static String b(String var0) {
      byte[] var1 = Base64.getDecoder().decode(var0);

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] ^= b[var2 % b.length];
      }

      return new String(var1, StandardCharsets.UTF_8).intern();
   }
}
