package a;

import java.awt.Color;

public enum ColorUtils {
   BLACK(-16711423),
   BLUE(-12028161),
   DARKBLUE(-12621684),
   GREEN(-9830551),
   DARKGREEN(-9320847),
   WHITE(-65794),
   AQUA(-7820064),
   DARKAQUA(-12621684),
   GREY(-9868951),
   DARKGREY(-14342875),
   RED(-65536),
   DARKRED(-8388608),
   ORANGE(-29696),
   DARKORANGE(-2263808),
   YELLOW(-256),
   DARKYELLOW(-2702025),
   MAGENTA(-18751),
   DARKMAGENTA(-2252579);

   public int c;

   private ColorUtils(int paramInt) {
      this.c = paramInt;
   }

   public static int a(Color paramColor) {
      return a(paramColor.getRed(), paramColor.getGreen(), paramColor.getBlue(), paramColor.getAlpha());
   }

   public static int a(int paramInt) {
      return a(paramInt, paramInt, paramInt, 255);
   }

   public static int a(int paramInt, int paramInt2) {
      return a(paramInt, paramInt, paramInt, paramInt2);
   }

   public static int a(int paramInt, int paramInt2, int paramInt3) {
      return a(paramInt, paramInt2, paramInt3, 255);
   }

   public static int a(int paramInt, int paramInt2, int paramInt3, int paramInt4) {
      int localInt = 0;
      localInt |= paramInt4 << 24;
      localInt |= paramInt << 16;
      localInt |= paramInt2 << 8;
      return localInt | paramInt3;
   }
}
