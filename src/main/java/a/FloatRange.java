package a;

public final class FloatRange {
   public final float minimum;
   public final float maximum;

   public FloatRange(float paramFloat, float paramFloat2) {
      this.minimum = paramFloat;
      this.maximum = paramFloat2;
   }

   public boolean a(float paramFloat) {
      return paramFloat >= this.minimum && paramFloat <= this.maximum;
   }
}
