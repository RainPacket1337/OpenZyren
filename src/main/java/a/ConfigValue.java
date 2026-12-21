package a;

public abstract class ConfigValue<T> extends ConfigNode {
   protected T c;

   protected ConfigValue(String paramString, T paramValue) {
      super(paramString);
      this.c = (T)paramValue;
   }

   public T a() {
      return this.c;
   }

   public void a(T paramValue) {
      this.c = (T)paramValue;
   }
}
