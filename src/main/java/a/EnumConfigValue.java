package a;

public final class EnumConfigValue<T extends Enum<T> & NamedEnum> extends ConfigValue<T> {
   private final T[] d;

   public EnumConfigValue(String paramString, T paramValue, T[] paramValueArray) {
      super(paramString, (T)paramValue);
      this.d = (T[])paramValueArray;
   }

   public T e() {
      return this.a();
   }
}
