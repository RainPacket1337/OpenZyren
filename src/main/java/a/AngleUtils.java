package a;

public class AngleUtils {
   public static float a(float paramFloat) {
      paramFloat %= 360.0F;
      if (paramFloat >= 180.0F) {
         paramFloat -= 360.0F;
      }

      if (paramFloat < -180.0F) {
         paramFloat += 360.0F;
      }

      return paramFloat;
   }

   public static double a(double paramDouble) {
      paramDouble %= 360.0;
      if (paramDouble >= 180.0) {
         paramDouble -= 360.0;
      }

      if (paramDouble < -180.0) {
         paramDouble += 360.0;
      }

      return paramDouble;
   }

   public static int a(int paramInt) {
      paramInt %= 360;
      if (paramInt >= 180) {
         paramInt -= 360;
      }

      if (paramInt < -180) {
         paramInt += 360;
      }

      return paramInt;
   }

   public static int a(int paramInt, int paramInt2, int paramInt3) {
      if (paramInt < paramInt2) {
         return paramInt2;
      } else {
         return paramInt > paramInt3 ? paramInt3 : paramInt;
      }
   }

   public static float a(float paramFloat, float paramFloat2, float paramFloat3) {
      if (paramFloat < paramFloat2) {
         return paramFloat2;
      } else {
         return paramFloat > paramFloat3 ? paramFloat3 : paramFloat;
      }
   }

   public static double a(double paramDouble, double paramDouble2, double paramDouble3) {
      if (paramDouble < paramDouble2) {
         return paramDouble2;
      } else {
         return paramDouble > paramDouble3 ? paramDouble3 : paramDouble;
      }
   }
}
