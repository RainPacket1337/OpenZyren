package a;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class FloatValue extends Value {
   private final float defaultValue;
   private final float minimum;
   private final float maximum;
   private final float increment;
   private final Consumer<Value> changeListener;
   private float value;

   public FloatValue(NamedComponent paramNamedComponent, String paramString, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, Consumer<Value> paramConsumer, Supplier<Boolean> paramSupplier) {
      super(paramNamedComponent, paramString, paramSupplier);
      this.changeListener = paramConsumer;
      this.value = this.defaultValue = paramFloat;
      this.minimum = paramFloat2;
      this.maximum = paramFloat3;
      this.increment = paramFloat4;
   }

   @Override
   public ValueType getType() {
      return ValueType.FLOAT;
   }

   @Override
   public FloatValue asFloat() {
      return this;
   }

   public void setValue(float paramFloat) {
      this.value = MathUtils.c(paramFloat, this.minimum, this.maximum);
      if (this.changeListener != null) {
         this.changeListener.accept(this);
      }
   }

   public float getDefaultValue() {
      return this.defaultValue;
   }

   public float getMinimum() {
      return this.minimum;
   }

   public float getMaximum() {
      return this.maximum;
   }

   public float getIncrement() {
      return this.increment;
   }

   public Consumer<Value> getChangeListener() {
      return this.changeListener;
   }

   public float getValue() {
      return this.value;
   }
}
