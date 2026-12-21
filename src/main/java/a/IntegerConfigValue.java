package a;

public final class IntegerConfigValue extends ConfigValue<Integer> {
   private final IntRange d;

   public IntegerConfigValue(String paramString, int paramInt, IntRange paramIntRange, String paramString2) {
      super(paramString, paramInt);
      this.d = paramIntRange;
   }

   public int e() {
      return this.a();
   }
}
