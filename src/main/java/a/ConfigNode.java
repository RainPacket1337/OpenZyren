package a;

import java.util.ArrayList;
import java.util.List;

public abstract class ConfigNode {
   private final String a;
   private final List<ConfigNode> b = new ArrayList<>();

   protected ConfigNode(String paramString) {
      this.a = paramString;
   }

   public String b() {
      return this.a;
   }

   public List<ConfigNode> c() {
      return this.b;
   }

   public <T extends ConfigValue<?>> T a(T paramValue) {
      this.b.add(paramValue);
      return (T)paramValue;
   }

   public <C extends ConfigNode> C a(C paramValue) {
      this.b.add(paramValue);
      return (C)paramValue;
   }

   @SafeVarargs
   public final <C extends ConfigNode> C a(String paramString, C paramValue, C... paramValueArray) {
      return (C)paramValue;
   }

   public IntegerRangeConfigValue a(String paramString, IntRange paramIntRange, IntRange paramIntRange2, String paramString2) {
      return this.a(new IntegerRangeConfigValue(paramString, paramIntRange, paramIntRange2, paramString2));
   }

   public IntegerConfigValue a(String paramString, int paramInt, IntRange paramIntRange, String paramString2) {
      return this.a(new IntegerConfigValue(paramString, paramInt, paramIntRange, paramString2));
   }

   public FloatConfigValue a(String paramString, float paramFloat, FloatRange paramFloatRange) {
      return this.a(new FloatConfigValue(paramString, paramFloat, paramFloatRange));
   }

   public FloatRangeConfigValue a(String paramString, FloatRange paramFloatRange, FloatRange paramFloatRange2) {
      return this.a(new FloatRangeConfigValue(paramString, paramFloatRange, paramFloatRange2));
   }

   public BooleanConfigValue a(String paramString, boolean paramBoolean) {
      return this.a(new BooleanConfigValue(paramString, paramBoolean));
   }

   public <T extends Enum<T> & NamedEnum> EnumConfigValue<T> a(String paramString, T paramValue, T[] paramValueArray) {
      return this.a(new EnumConfigValue<>(paramString, (T)paramValue, (T[])paramValueArray));
   }
}
