package a;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class StringValue extends Value {
   private final String defaultValue;
   private final Consumer<Value> changeListener;
   private String value;

   public StringValue(NamedComponent paramNamedComponent, String paramString, String paramString2, Consumer<Value> paramConsumer, Supplier<Boolean> paramSupplier) {
      super(paramNamedComponent, paramString, paramSupplier);
      this.changeListener = paramConsumer;
      this.defaultValue = paramString2;
   }

   @Override
   public ValueType getType() {
      return ValueType.STRING;
   }

   @Override
   public StringValue asString() {
      return this;
   }

   public void setValue(String paramString) {
      this.value = paramString;
      if (this.changeListener != null) {
         this.changeListener.accept(this);
      }
   }

   public String getDefaultValue() {
      return this.defaultValue;
   }

   public Consumer<Value> getChangeListener() {
      return this.changeListener;
   }

   public String getValue() {
      return this.value;
   }
}
