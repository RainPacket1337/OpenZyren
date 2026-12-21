package a;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

public class MathUtils {
   public static final double a = Math.PI;
   static final double b = Math.PI * 2;
   static final float c = (float) Math.PI;
   static final float d = (float) (Math.PI * 2);
   static final double e = Math.PI / 2;
   static final float f = (float) (Math.PI / 2);
   static final double g = Math.PI / 4;
   static final double h = 0.3183098861837907;
   public static final Random random = new Random();

   public static float a(float paramFloat) {
      if (paramFloat > 90.0F) {
         return 90.0F;
      } else {
         return paramFloat < -90.0F ? -90.0F : paramFloat;
      }
   }

   public static float a(float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
      return (paramFloat - paramFloat2) / (paramFloat3 - paramFloat2) * (paramFloat5 - paramFloat4) + paramFloat4;
   }

   public static double a(double paramDouble, double paramDouble2, double paramDouble3) {
      return paramDouble < paramDouble2 ? paramDouble2 : Math.min(paramDouble, paramDouble3);
   }

   public static int a(int paramInt, int paramInt2, int paramInt3) {
      return paramInt < paramInt2 ? paramInt2 : Math.min(paramInt, paramInt3);
   }

   public static <T extends Number> T a(T paramValue, T paramValue2, T paramValue3) {
      if (paramValue instanceof Integer) {
         if (paramValue.intValue() > paramValue3.intValue()) {
            paramValue = paramValue3;
         } else if (paramValue.intValue() < paramValue2.intValue()) {
            paramValue = paramValue2;
         }
      } else if (paramValue instanceof Float) {
         if (paramValue.floatValue() > paramValue3.floatValue()) {
            paramValue = paramValue3;
         } else if (paramValue.floatValue() < paramValue2.floatValue()) {
            paramValue = paramValue2;
         }
      } else if (paramValue instanceof Double) {
         if (paramValue.doubleValue() > paramValue3.doubleValue()) {
            paramValue = paramValue3;
         } else if (paramValue.doubleValue() < paramValue2.doubleValue()) {
            paramValue = paramValue2;
         }
      } else if (paramValue instanceof Long) {
         if (paramValue.longValue() > paramValue3.longValue()) {
            paramValue = paramValue3;
         } else if (paramValue.longValue() < paramValue2.longValue()) {
            paramValue = paramValue2;
         }
      } else if (paramValue instanceof Short) {
         if (paramValue.shortValue() > paramValue3.shortValue()) {
            paramValue = paramValue3;
         } else if (paramValue.shortValue() < paramValue2.shortValue()) {
            paramValue = paramValue2;
         }
      } else if (paramValue instanceof Byte) {
         if (paramValue.byteValue() > paramValue3.byteValue()) {
            paramValue = paramValue3;
         } else if (paramValue.byteValue() < paramValue2.byteValue()) {
            paramValue = paramValue2;
         }
      }

      return (T)paramValue;
   }

   public static double a(double paramDouble, double paramDouble2) {
      return paramDouble >= paramDouble2 ? paramDouble : random.nextDouble() * (paramDouble2 - paramDouble) + paramDouble;
   }

   public static int a(int paramInt, int paramInt2, Random paramRandom) {
      return paramInt2 - paramInt <= 0 ? paramInt : paramInt + paramRandom.nextInt(paramInt2 - paramInt);
   }

   public static int a(int paramInt, int paramInt2) {
      return paramInt2 - paramInt <= 0 ? paramInt : paramInt + new Random().nextInt(paramInt2 - paramInt);
   }

   public static float b(float paramFloat) {
      float localFloat = paramFloat % 360.0F;
      return localFloat < -180.0F ? localFloat + 360.0F : (localFloat > 180.0F ? localFloat - 360.0F : localFloat);
   }

   public static float a(float paramFloat, float paramFloat2, float paramFloat3) {
      return paramFloat2 + paramFloat * (paramFloat3 - paramFloat2);
   }

   public static double a(double paramDouble, double paramDouble2, float paramFloat) {
      return paramDouble2 + paramDouble * ((double)paramFloat - paramDouble2);
   }

   public static double a(float paramFloat, double paramDouble, double paramDouble2) {
      return paramDouble + (double)paramFloat * (paramDouble2 - paramDouble);
   }

   public static float b(float paramFloat, float paramFloat2, float paramFloat3) {
      return paramFloat2 + paramFloat * b(paramFloat3 - paramFloat2);
   }

   public static double a(double paramDouble, int paramInt) {
      if (paramInt < 0) {
         throw new IllegalArgumentException();
      } else {
         return new BigDecimal(paramDouble).setScale(paramInt, RoundingMode.HALF_UP).doubleValue();
      }
   }

   public static <T extends Number> int a(T paramValue) {
      if (!(paramValue instanceof Integer) && !(paramValue instanceof Long)) {
         String[] localStringArray = paramValue.toString().split("\\.");
         if (localStringArray.length == 2) {
            if (localStringArray[1].endsWith("0")) {
               localStringArray[1] = localStringArray[1].substring(0, localStringArray[1].length() - 1);
            }

            return localStringArray[1].length();
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   public static float c(float paramFloat, float paramFloat2, float paramFloat3) {
      return paramFloat < paramFloat2 ? paramFloat2 : Math.min(paramFloat, paramFloat3);
   }

   public static int b(int paramInt, int paramInt2, int paramInt3) {
      return paramInt < paramInt2 ? paramInt2 : Math.min(paramInt, paramInt3);
   }

   public static int a(int paramInt) {
      int localInt = paramInt - 1;
      localInt |= localInt >> 1;
      localInt |= localInt >> 2;
      localInt |= localInt >> 4;
      localInt |= localInt >> 8;
      localInt |= localInt >> 16;
      return localInt + 1;
   }

   public static float b(double paramDouble, double paramDouble2) {
      return (float)(Math.log(paramDouble2) / Math.log(paramDouble));
   }

   public static double b(double paramDouble, int paramInt) {
      if (paramInt < 0) {
         throw new IllegalArgumentException();
      } else {
         BigDecimal localBigDecimal = new BigDecimal(paramDouble);
         localBigDecimal = localBigDecimal.setScale(paramInt, RoundingMode.HALF_UP);
         return localBigDecimal.doubleValue();
      }
   }

   public static boolean a(float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6) {
      return paramFloat > paramFloat3 && paramFloat < paramFloat5 && paramFloat2 > paramFloat4 && paramFloat2 < paramFloat6;
   }

   public static float a(float paramFloat, float paramFloat2) {
      double localDouble = 3.141592653;
      double localDouble2 = 1.0 / Math.sqrt(2.0 * localDouble * (double)(paramFloat2 * paramFloat2));
      return (float)(localDouble2 * Math.exp((double)(-(paramFloat * paramFloat)) / (2.0 * (double)(paramFloat2 * paramFloat2))));
   }

   public static double c(double paramDouble, double paramDouble2) {
      double localDouble = a(1.0 - paramDouble * paramDouble);
      double localDouble2 = paramDouble2 + (Math.PI / 2);
      double localDouble3 = localDouble2 - (double)((int)(localDouble2 / (Math.PI * 2))) * (Math.PI * 2);
      if (localDouble3 < 0.0) {
         localDouble3 += Math.PI * 2;
      }

      return localDouble3 >= Math.PI ? -localDouble : localDouble;
   }

   public static double a(double paramDouble) {
      return Math.sqrt(paramDouble);
   }
}
