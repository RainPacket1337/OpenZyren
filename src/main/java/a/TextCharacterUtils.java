package a;

public class TextCharacterUtils {
   public static boolean a(String paramString) {
      if (paramString != null && !paramString.isEmpty()) {
         for (char localChar : paramString.toCharArray()) {
            if (localChar > 19968) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
