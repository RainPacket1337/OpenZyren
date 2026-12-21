package a;

public final class FloatConfigValue extends ConfigValue<Float> {
   private final FloatRange d;

   public FloatConfigValue(String paramString, float paramFloat, FloatRange paramFloatRange) {
      super(paramString, paramFloat);
      this.d = paramFloatRange;
   }

   public float e() {
      return this.a();
   }
}
