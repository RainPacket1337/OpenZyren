package a;

import java.util.Random;

public final class IntegerRangeConfigValue extends ConfigValue<IntRange> {
   private final IntRange d;

   public IntegerRangeConfigValue(String paramString, IntRange paramIntRange, IntRange paramIntRange2, String paramString2) {
      super(paramString, paramIntRange);
      this.d = paramIntRange2;
   }

   public int e() {
      return this.a().minimum;
   }

   public int f() {
      return this.a().maximum;
   }

   public int a(Random paramRandom) {
      return this.a().a(paramRandom);
   }
}
