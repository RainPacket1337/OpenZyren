package a;

import java.awt.FontFormatException;
import java.io.IOException;

public class FontRegistry {
   public static FontRenderer a;
   public static FontRenderer b;
   public static FontRenderer c;
   public static FontRenderer d;
   public static FontRenderer e;
   public static FontRenderer f;

   public static void a() throws IOException, FontFormatException {
      a = new FontRenderer("opensans", 32, 0, 255, 512);
      b = new FontRenderer("googlesans-regular", 32, 0, 255, 512);
      c = new FontRenderer("harmony", 32, 0, 65535, 16384);
      d = new FontRenderer("icon", 32, 59648, 59652, 512);
      e = new FontRenderer("axiforma_regular", 32, 0, 255, 512);
      f = new FontRenderer("axiforma_bold", 32, 0, 255, 512);
   }
}
