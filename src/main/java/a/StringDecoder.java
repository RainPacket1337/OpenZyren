package a;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public final class StringDecoder {
   private static final byte[] b = new byte[]{51, 122, 81, 44, 107, 25, 68, 14, 95, 33, 119, 57, 18, 104, 85, 10};

   public static String b(String paramString) {
      byte[] localByteArray = Base64.getDecoder().decode(paramString);

      for (int index = 0; index < localByteArray.length; index++) {
         localByteArray[index] ^= b[index % b.length];
      }

      return new String(localByteArray, StandardCharsets.UTF_8).intern();
   }
}
