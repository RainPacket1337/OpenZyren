package a;

public final class dS__6453 {
   private dS__6453() {
   }

   public static double b(double var0, boolean var2, boolean var3, boolean var4) {
      return b(var0, var2, var3, var4, false);
   }

   public static double b(double var0, boolean var2, boolean var3, boolean var4, boolean var5) {
      return b(var0, var2, var3, var4, var5, false);
   }

   public static double b(double var0, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return b(var0, var2, var3, var4, var5, var6, false);
   }

   public static double b(double var0, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      if (var2 && (var3 || var4 || var5 || var6 || var7)) {
         double var8 = b(var3, var4, var5, var6, var7);
         double var10 = var0 * var8;
         if (!Double.isNaN(var0) && var0 != Double.POSITIVE_INFINITY) {
            return Double.isFinite(var10) ? var10 : 1.0E150;
         } else {
            return 1.0E150;
         }
      } else {
         return var0;
      }
   }

   public static double b(double var0, boolean var2, boolean var3, boolean var4, double var5, boolean var7, double var8) {
      if (!var2) {
         return var0;
      } else {
         double var10;
         if (var7) {
            var10 = c(var8);
         } else if (var4) {
            var10 = b(var5);
         } else {
            var10 = 1.0;
         }

         double var12 = var0 * var10;
         if (!Double.isNaN(var0) && var0 != Double.POSITIVE_INFINITY) {
            return Double.isFinite(var12) ? var12 : 1.0E150;
         } else {
            return 1.0E150;
         }
      }
   }

   public static double b(double var0, boolean var2, boolean var3) {
      return c(var0, var2, var3, false);
   }

   public static double c(double var0, boolean var2, boolean var3, boolean var4) {
      return c(var0, var2, var3, var4, false);
   }

   public static double c(double var0, boolean var2, boolean var3, boolean var4, boolean var5) {
      return c(var0, var2, var3, var4, var5, false);
   }

   public static double c(double var0, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return var0 * b(var2, var3, var4, var5, var6);
   }

   public static double b(double var0, boolean var2) {
      return b(var0, var2, false);
   }

   public static double b(double var0, double var2, double var4, boolean var6, boolean var7) {
      return b(var0, var2, var4, var6, var7, false);
   }

   public static double b(double var0, double var2, double var4, boolean var6, boolean var7, boolean var8) {
      return b(var0, var2, var4, var6, var7, var8, false);
   }

   public static double b(double var0, double var2, double var4, boolean var6, boolean var7, boolean var8, boolean var9) {
      return b(var0, var2, var4, var6, var7, var8, var9, false);
   }

   public static double b(double var0, double var2, double var4, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      if (!var6 && !var7 && !var8 && !var9 && !var10) {
         return Math.max(var2, Math.min(var0, var4));
      } else {
         double var11 = b(var6, var7, var8, var9, var10);
         double var13 = (var4 - var2) * 0.5 * (var11 - 1.0);
         return Math.max(var2 - var13, Math.min(var0, var4 + var13));
      }
   }

   public static double b(double var0, double var2, double var4, boolean var6, boolean var7, double var8) {
      return Math.max(var2, Math.min(var0, var4));
   }

   public static double c(double var0, double var2, double var4, boolean var6, boolean var7, boolean var8) {
      return c(var0, var2, var4, var6, var7, var8, false);
   }

   public static double c(double var0, double var2, double var4, boolean var6, boolean var7, boolean var8, boolean var9) {
      return c(var0, var2, var4, var6, var7, var8, var9, false);
   }

   public static double c(double var0, double var2, double var4, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      if (!var6 && !var7 && !var8 && !var9 && !var10) {
         return Math.max(var2, Math.min(var0, var4));
      } else {
         double var11 = b(var6, var7, var8, var9, var10);
         double var13 = (var4 - var2) * 0.5 * (var11 - 1.0);
         return Math.max(var2 - var13, Math.min(var0, var4 + var13));
      }
   }

   public static double b(double var0, double var2, boolean var4) {
      return b(var0, var2, var4, false);
   }

   public static double b(double var0, double var2, boolean var4, boolean var5) {
      return b(var0, var2, var4, var5, false);
   }

   public static double b(double var0, double var2, boolean var4, boolean var5, boolean var6) {
      return b(var0, var2, var4, var5, var6, false);
   }

   public static double b(double var0, double var2, boolean var4, boolean var5, boolean var6, boolean var7) {
      return (var4 || var5 || var6 || var7) && !(var0 <= 1.0E-9) && !(var2 <= 0.0) ? var2 / var0 : 1.0;
   }

   public static float b(float var0, boolean var1) {
      return b(var0, var1, false);
   }

   public static float b(float var0, boolean var1, boolean var2) {
      return b(var0, var1, var2, false);
   }

   public static float b(float var0, boolean var1, boolean var2, boolean var3) {
      return b(var0, var1, var2, var3, false);
   }

   public static float b(float var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return !var1 && !var2 && !var3 && !var4 ? var0 : 180.0F;
   }

   public static float c(float var0, boolean var1) {
      return c(var0, var1, false);
   }

   public static float c(float var0, boolean var1, boolean var2) {
      return c(var0, var1, var2, false);
   }

   public static float c(float var0, boolean var1, boolean var2, boolean var3) {
      return c(var0, var1, var2, var3, false);
   }

   public static float c(float var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return !var1 && !var2 && !var3 && !var4 ? var0 : 360.0F;
   }

   public static boolean b(double var0, double var2) {
      return var0 <= var2 * var2;
   }

   public static int b(String var0, int var1) {
      if (var0.equals("Absolute Turn")) {
         return var1 << 24 | 0xFF0000;
      } else if ("1 Tick Turn".equals(var0)) {
         return var1 << 24 | 0xFF0000;
      } else if ("Full Turn 42x".equals(var0)) {
         return var1 << 24 | 0xFF0000;
      } else if ("转头速度".equals(var0)) {
         return var1 << 24 | 0xFF00;
      } else if ("Bite Boost Ultra+".equals(var0)) {
         return var1 << 24 | 11534336 | 16384 | 0xFF;
      } else if ("Bite Boost Pro+".equals(var0)) {
         return var1 << 24 | 12713984 | 6144 | 91;
      } else if ("Bite Boost+".equals(var0)) {
         return var1 << 24 | 0xFF0000;
      } else if ("HvHBite Boost".equals(var0)) {
         return var1 << 24 | 11534336 | 16384 | 0xFF;
      } else {
         return "Bite Boost".equals(var0) ? var1 << 24 | 0xFF00 : var1 << 24 | 3538944 | 25088 | 236;
      }
   }

   public static int c(String var0, int var1) {
      return "Bite Boost Ultra+".equals(var0) ? var1 << 24 | 0xFF0000 : 0;
   }

   public static boolean b(String var0) {
      return "Aim Range".equals(var0);
   }

   public static double b(double var0, boolean var2, boolean var3, boolean var4, double var5) {
      if (var2 && (var3 || var4)) {
         double var7 = var4 ? b(var5) : 1.0;
         double var9 = var0 * var7;
         if (!Double.isNaN(var0) && var0 != Double.POSITIVE_INFINITY) {
            return Double.isFinite(var9) ? var9 : 1.0E150;
         } else {
            return 1.0E150;
         }
      } else {
         return var0;
      }
   }

   public static double b(double var0, boolean var2, boolean var3, double var4) {
      if (!var2 && !var3) {
         return var0;
      } else {
         double var6 = var3 ? b(var4) : 1.0;
         return var0 * var6;
      }
   }

   public static double b(double var0, boolean var2, boolean var3, double var4, boolean var6, double var7) {
      double var9;
      if (var6) {
         var9 = c(var7);
      } else if (var3) {
         var9 = b(var4);
      } else {
         var9 = 1.0;
      }

      return var0 * var9;
   }

   public static double c(double var0, double var2, double var4, boolean var6, boolean var7, double var8) {
      if (!var6 && !var7) {
         return Math.max(var2, Math.min(var0, var4));
      } else {
         double var10 = var7 ? b(var8) : 1.0;
         double var12 = (var4 - var2) * 0.5 * (var10 - 1.0);
         return Math.max(var2 - var12, Math.min(var0, var4 + var12));
      }
   }

   public static double b(double var0, double var2, double var4, boolean var6, boolean var7, double var8, boolean var10, double var11) {
      double var13;
      if (var10) {
         var13 = c(var11);
      } else {
         if (!var7) {
            return Math.max(var2, Math.min(var0, var4));
         }

         var13 = b(var8);
      }

      double var15 = (var4 - var2) * 0.5 * (var13 - 1.0);
      return Math.max(var2 - var15, Math.min(var0, var4 + var15));
   }

   public static int d(String var0, int var1) {
      if ("Bite Boost+ Multiplier".equals(var0)) {
         return var1 << 24 | 0xFF0000;
      } else {
         return "Bite Boost Multiplier".equals(var0) ? var1 << 24 | 11534336 | 16384 | 0xFF : var1 << 24 | 3538944 | 25088 | 236;
      }
   }

   private static double b(double var0) {
      double var2 = (double)Math.round(var0 * 100.0) / 100.0;
      return Math.max(1.0, Math.min(1.5, var2));
   }

   private static double c(double var0) {
      return Math.max(1000000.0, Math.min(9999999.0, var0));
   }

   private static double b(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      if (var4) {
         return 10000.0;
      } else if (var3) {
         return 100.0;
      } else if (var2) {
         return 3.0;
      } else {
         return var1 ? 1.29 : 1.0;
      }
   }
}
