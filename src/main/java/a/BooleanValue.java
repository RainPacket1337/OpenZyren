package a;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class BooleanValue extends Value {
   private final boolean defaultValue;
   private final Consumer<Value> changeListener;
   public boolean value;

   public BooleanValue(NamedComponent paramNamedComponent, String paramString, boolean paramBoolean, Consumer<Value> paramConsumer, Supplier<Boolean> paramSupplier) {
      super(paramNamedComponent, paramString, paramSupplier);
      this.changeListener = paramConsumer;
      this.value = this.defaultValue = paramBoolean;
   }

   @Override
   public ValueType getType() {
      return ValueType.BOOLEAN;
   }

   @Override
   public BooleanValue asBoolean() {
      return this;
   }

   public boolean getDefaultValue() {
      return this.defaultValue;
   }

   public boolean getValue() {
      return this.value;
   }

   public void setValue(boolean paramBoolean) {
      this.value = paramBoolean;
      if (this.changeListener != null) {
         this.changeListener.accept(this);
      }
   }
}
