package a;

public final class RotationTurnCalculator {
   private RotationTurnCalculator() {
   }

   public static double b(double paramDouble, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3) {
      return b(paramDouble, paramBoolean, paramBoolean2, paramBoolean3, false);
   }

   public static double b(double paramDouble, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
      return b(paramDouble, paramBoolean, paramBoolean2, paramBoolean3, paramBoolean4, false);
   }

   public static double b(double paramDouble, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5) {
      return b(paramDouble, paramBoolean, paramBoolean2, paramBoolean3, paramBoolean4, paramBoolean5, false);
   }

   public static double b(double paramDouble, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5, boolean paramBoolean6) {
      if (paramBoolean && (paramBoolean2 || paramBoolean3 || paramBoolean4 || paramBoolean5 || paramBoolean6)) {
         double localDouble = b(paramBoolean2, paramBoolean3, paramBoolean4, paramBoolean5, paramBoolean6);
         double localDouble2 = paramDouble * localDouble;
         if (!Double.isNaN(paramDouble) && paramDouble != Double.POSITIVE_INFINITY) {
            return Double.isFinite(localDouble2) ? localDouble2 : 1.0E150;
         } else {
            return 1.0E150;
         }
      } else {
         return paramDouble;
      }
   }

   public static double b(double paramDouble, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, double paramDouble2, boolean paramBoolean4, double paramDouble3) {
      if (!paramBoolean) {
         return paramDouble;
      } else {
         double localDouble;
         if (paramBoolean4) {
            localDouble = c(paramDouble3);
         } else if (paramBoolean3) {
            localDouble = b(paramDouble2);
         } else {
            localDouble = 1.0;
         }

         double localDouble2 = paramDouble * localDouble;
         if (!Double.isNaN(paramDouble) && paramDouble != Double.POSITIVE_INFINITY) {
            return Double.isFinite(localDouble2) ? localDouble2 : 1.0E150;
         } else {
            return 1.0E150;
         }
      }
   }

   public static double b(double paramDouble, boolean paramBoolean, boolean paramBoolean2) {
      return c(paramDouble, paramBoolean, paramBoolean2, false);
   }

   public static double c(double paramDouble, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3) {
      return c(paramDouble, paramBoolean, paramBoolean2, paramBoolean3, false);
   }

   public static double c(double paramDouble, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
      return c(paramDouble, paramBoolean, paramBoolean2, paramBoolean3, paramBoolean4, false);
   }

   public static double c(double paramDouble, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5) {
      return paramDouble * b(paramBoolean, paramBoolean2, paramBoolean3, paramBoolean4, paramBoolean5);
   }

   public static double b(double paramDouble, boolean paramBoolean) {
      return b(paramDouble, paramBoolean, false);
   }

   public static double b(double paramDouble, double paramDouble2, double paramDouble3, boolean paramBoolean, boolean paramBoolean2) {
      return b(paramDouble, paramDouble2, paramDouble3, paramBoolean, paramBoolean2, false);
   }

   public static double b(double paramDouble, double paramDouble2, double paramDouble3, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3) {
      return b(paramDouble, paramDouble2, paramDouble3, paramBoolean, paramBoolean2, paramBoolean3, false);
   }

   public static double b(double paramDouble, double paramDouble2, double paramDouble3, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
      return b(paramDouble, paramDouble2, paramDouble3, paramBoolean, paramBoolean2, paramBoolean3, paramBoolean4, false);
   }

   public static double b(double paramDouble, double paramDouble2, double paramDouble3, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5) {
      if (!paramBoolean && !paramBoolean2 && !paramBoolean3 && !paramBoolean4 && !paramBoolean5) {
         return Math.max(paramDouble2, Math.min(paramDouble, paramDouble3));
      } else {
         double localDouble = b(paramBoolean, paramBoolean2, paramBoolean3, paramBoolean4, paramBoolean5);
         double localDouble2 = (paramDouble3 - paramDouble2) * 0.5 * (localDouble - 1.0);
         return Math.max(paramDouble2 - localDouble2, Math.min(paramDouble, paramDouble3 + localDouble2));
      }
   }

   public static double b(double paramDouble, double paramDouble2, double paramDouble3, boolean paramBoolean, boolean paramBoolean2, double paramDouble4) {
      return Math.max(paramDouble2, Math.min(paramDouble, paramDouble3));
   }

   public static double c(double paramDouble, double paramDouble2, double paramDouble3, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3) {
      return c(paramDouble, paramDouble2, paramDouble3, paramBoolean, paramBoolean2, paramBoolean3, false);
   }

   public static double c(double paramDouble, double paramDouble2, double paramDouble3, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
      return c(paramDouble, paramDouble2, paramDouble3, paramBoolean, paramBoolean2, paramBoolean3, paramBoolean4, false);
   }

   public static double c(double paramDouble, double paramDouble2, double paramDouble3, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5) {
      if (!paramBoolean && !paramBoolean2 && !paramBoolean3 && !paramBoolean4 && !paramBoolean5) {
         return Math.max(paramDouble2, Math.min(paramDouble, paramDouble3));
      } else {
         double localDouble = b(paramBoolean, paramBoolean2, paramBoolean3, paramBoolean4, paramBoolean5);
         double localDouble2 = (paramDouble3 - paramDouble2) * 0.5 * (localDouble - 1.0);
         return Math.max(paramDouble2 - localDouble2, Math.min(paramDouble, paramDouble3 + localDouble2));
      }
   }

   public static double b(double paramDouble, double paramDouble2, boolean paramBoolean) {
      return b(paramDouble, paramDouble2, paramBoolean, false);
   }

   public static double b(double paramDouble, double paramDouble2, boolean paramBoolean, boolean paramBoolean2) {
      return b(paramDouble, paramDouble2, paramBoolean, paramBoolean2, false);
   }

   public static double b(double paramDouble, double paramDouble2, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3) {
      return b(paramDouble, paramDouble2, paramBoolean, paramBoolean2, paramBoolean3, false);
   }

   public static double b(double paramDouble, double paramDouble2, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
      return (paramBoolean || paramBoolean2 || paramBoolean3 || paramBoolean4) && !(paramDouble <= 1.0E-9) && !(paramDouble2 <= 0.0) ? paramDouble2 / paramDouble : 1.0;
   }

   public static float b(float paramFloat, boolean paramBoolean) {
      return b(paramFloat, paramBoolean, false);
   }

   public static float b(float paramFloat, boolean paramBoolean, boolean paramBoolean2) {
      return b(paramFloat, paramBoolean, paramBoolean2, false);
   }

   public static float b(float paramFloat, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3) {
      return b(paramFloat, paramBoolean, paramBoolean2, paramBoolean3, false);
   }

   public static float b(float paramFloat, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
      return !paramBoolean && !paramBoolean2 && !paramBoolean3 && !paramBoolean4 ? paramFloat : 180.0F;
   }

   public static float c(float paramFloat, boolean paramBoolean) {
      return c(paramFloat, paramBoolean, false);
   }

   public static float c(float paramFloat, boolean paramBoolean, boolean paramBoolean2) {
      return c(paramFloat, paramBoolean, paramBoolean2, false);
   }

   public static float c(float paramFloat, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3) {
      return c(paramFloat, paramBoolean, paramBoolean2, paramBoolean3, false);
   }

   public static float c(float paramFloat, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
      return !paramBoolean && !paramBoolean2 && !paramBoolean3 && !paramBoolean4 ? paramFloat : 360.0F;
   }

   public static boolean b(double paramDouble, double paramDouble2) {
      return paramDouble <= paramDouble2 * paramDouble2;
   }

   public static int b(String paramString, int paramInt) {
      if (paramString.equals("Absolute Turn")) {
         return paramInt << 24 | 0xFF0000;
      } else if ("1 Tick Turn".equals(paramString)) {
         return paramInt << 24 | 0xFF0000;
      } else if ("Full Turn 42x".equals(paramString)) {
         return paramInt << 24 | 0xFF0000;
      } else if ("转头速度".equals(paramString)) {
         return paramInt << 24 | 0xFF00;
      } else if ("Bite Boost Ultra+".equals(paramString)) {
         return paramInt << 24 | 11534336 | 16384 | 0xFF;
      } else if ("Bite Boost Pro+".equals(paramString)) {
         return paramInt << 24 | 12713984 | 6144 | 91;
      } else if ("Bite Boost+".equals(paramString)) {
         return paramInt << 24 | 0xFF0000;
      } else if ("HvHBite Boost".equals(paramString)) {
         return paramInt << 24 | 11534336 | 16384 | 0xFF;
      } else {
         return "Bite Boost".equals(paramString) ? paramInt << 24 | 0xFF00 : paramInt << 24 | 3538944 | 25088 | 236;
      }
   }

   public static int c(String paramString, int paramInt) {
      return "Bite Boost Ultra+".equals(paramString) ? paramInt << 24 | 0xFF0000 : 0;
   }

   public static boolean b(String paramString) {
      return "Aim Range".equals(paramString);
   }

   public static double b(double paramDouble, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, double paramDouble2) {
      if (paramBoolean && (paramBoolean2 || paramBoolean3)) {
         double localDouble = paramBoolean3 ? b(paramDouble2) : 1.0;
         double localDouble2 = paramDouble * localDouble;
         if (!Double.isNaN(paramDouble) && paramDouble != Double.POSITIVE_INFINITY) {
            return Double.isFinite(localDouble2) ? localDouble2 : 1.0E150;
         } else {
            return 1.0E150;
         }
      } else {
         return paramDouble;
      }
   }

   public static double b(double paramDouble, boolean paramBoolean, boolean paramBoolean2, double paramDouble2) {
      if (!paramBoolean && !paramBoolean2) {
         return paramDouble;
      } else {
         double localDouble = paramBoolean2 ? b(paramDouble2) : 1.0;
         return paramDouble * localDouble;
      }
   }

   public static double b(double paramDouble, boolean paramBoolean, boolean paramBoolean2, double paramDouble2, boolean paramBoolean3, double paramDouble3) {
      double localDouble;
      if (paramBoolean3) {
         localDouble = c(paramDouble3);
      } else if (paramBoolean2) {
         localDouble = b(paramDouble2);
      } else {
         localDouble = 1.0;
      }

      return paramDouble * localDouble;
   }

   public static double c(double paramDouble, double paramDouble2, double paramDouble3, boolean paramBoolean, boolean paramBoolean2, double paramDouble4) {
      if (!paramBoolean && !paramBoolean2) {
         return Math.max(paramDouble2, Math.min(paramDouble, paramDouble3));
      } else {
         double localDouble = paramBoolean2 ? b(paramDouble4) : 1.0;
         double localDouble2 = (paramDouble3 - paramDouble2) * 0.5 * (localDouble - 1.0);
         return Math.max(paramDouble2 - localDouble2, Math.min(paramDouble, paramDouble3 + localDouble2));
      }
   }

   public static double b(double paramDouble, double paramDouble2, double paramDouble3, boolean paramBoolean, boolean paramBoolean2, double paramDouble4, boolean paramBoolean3, double paramDouble5) {
      double localDouble;
      if (paramBoolean3) {
         localDouble = c(paramDouble5);
      } else {
         if (!paramBoolean2) {
            return Math.max(paramDouble2, Math.min(paramDouble, paramDouble3));
         }

         localDouble = b(paramDouble4);
      }

      double localDouble2 = (paramDouble3 - paramDouble2) * 0.5 * (localDouble - 1.0);
      return Math.max(paramDouble2 - localDouble2, Math.min(paramDouble, paramDouble3 + localDouble2));
   }

   public static int d(String paramString, int paramInt) {
      if ("Bite Boost+ Multiplier".equals(paramString)) {
         return paramInt << 24 | 0xFF0000;
      } else {
         return "Bite Boost Multiplier".equals(paramString) ? paramInt << 24 | 11534336 | 16384 | 0xFF : paramInt << 24 | 3538944 | 25088 | 236;
      }
   }

   private static double b(double paramDouble) {
      double localDouble = (double)Math.round(paramDouble * 100.0) / 100.0;
      return Math.max(1.0, Math.min(1.5, localDouble));
   }

   private static double c(double paramDouble) {
      return Math.max(1000000.0, Math.min(9999999.0, paramDouble));
   }

   private static double b(boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5) {
      if (paramBoolean5) {
         return 10000.0;
      } else if (paramBoolean4) {
         return 100.0;
      } else if (paramBoolean3) {
         return 3.0;
      } else {
         return paramBoolean2 ? 1.29 : 1.0;
      }
   }
}
