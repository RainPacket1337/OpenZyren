package a;

public final class FloatRangeConfigValue extends ConfigValue<FloatRange> {
   private final FloatRange d;

   public FloatRangeConfigValue(String paramString, FloatRange paramFloatRange, FloatRange paramFloatRange2) {
      super(paramString, paramFloatRange);
      this.d = paramFloatRange2;
   }

   public float e() {
      return this.a().minimum;
   }

   public float f() {
      return this.a().maximum;
   }
}
