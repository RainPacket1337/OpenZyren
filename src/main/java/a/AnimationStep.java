package a;

public class AnimationStep {
   public static int a;

   public static float a(float paramFloat, float paramFloat2, float paramFloat3) {
      float localFloat = (float)a * (paramFloat3 / 1000.0F);
      if (paramFloat < paramFloat2) {
         if (paramFloat + localFloat < paramFloat2) {
            paramFloat += localFloat;
         } else {
            paramFloat = paramFloat2;
         }
      } else if (paramFloat - localFloat > paramFloat2) {
         paramFloat -= localFloat;
      } else {
         paramFloat = paramFloat2;
      }

      return paramFloat;
   }
}
