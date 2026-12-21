package a;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ValueBuilder {
   private final NamedComponent owner;
   private final String name;
   private ValueType type;
   private Consumer<Value> changeListener;
   private Supplier<Boolean> visibility;
   private boolean defaultBoolean;
   private float defaultFloat;
   private float minimum;
   private float maximum;
   private float increment;
   private String[] modes;
   private int defaultMode;
   private String defaultString;

   private ValueBuilder(NamedComponent paramNamedComponent, String paramString) {
      this.owner = paramNamedComponent;
      this.name = paramString;
   }

   public static ValueBuilder create(NamedComponent paramNamedComponent, String paramString) {
      return new ValueBuilder(paramNamedComponent, paramString);
   }

   public ValueBuilder type(ValueType paramValueType) {
      this.type = paramValueType;
      return this;
   }

   public ValueBuilder defaultValue(boolean paramBoolean) {
      if (this.type == null) {
         this.type(ValueType.BOOLEAN);
      }

      if (this.type != ValueType.BOOLEAN) {
         throw new IllegalStateException("Value type is not boolean");
      } else {
         this.defaultBoolean = paramBoolean;
         return this;
      }
   }

   public ValueBuilder defaultValue(float paramFloat) {
      if (this.type == null) {
         this.type(ValueType.FLOAT);
      }

      if (this.type != ValueType.FLOAT) {
         throw new IllegalStateException("Value type is not float");
      } else {
         this.defaultFloat = paramFloat;
         return this;
      }
   }

   public ValueBuilder minimum(float paramFloat) {
      if (this.type == null) {
         this.type(ValueType.FLOAT);
      }

      if (this.type != ValueType.FLOAT) {
         throw new IllegalStateException("Value type is not float");
      } else {
         this.minimum = paramFloat;
         return this;
      }
   }

   public ValueBuilder maximum(float paramFloat) {
      if (this.type == null) {
         this.type(ValueType.FLOAT);
      }

      if (this.type != ValueType.FLOAT) {
         throw new IllegalStateException("Value type is not float");
      } else {
         this.maximum = paramFloat;
         return this;
      }
   }

   public ValueBuilder increment(float paramFloat) {
      if (this.type == null) {
         this.type(ValueType.FLOAT);
      }

      if (this.type != ValueType.FLOAT) {
         throw new IllegalStateException("Value type is not float");
      } else {
         this.increment = paramFloat;
         return this;
      }
   }

   public ValueBuilder modes(String... paramStringArray) {
      if (this.type == null) {
         this.type(ValueType.MODE);
      }

      if (this.type != ValueType.MODE) {
         throw new IllegalStateException("Value type is not mode");
      } else {
         this.modes = paramStringArray;
         return this;
      }
   }

   public ValueBuilder defaultValue(int paramInt) {
      if (this.type == null) {
         this.type(ValueType.MODE);
      }

      if (this.type != ValueType.MODE) {
         throw new IllegalStateException("Value type is not mode");
      } else {
         this.defaultMode = paramInt;
         return this;
      }
   }

   public ValueBuilder defaultValue(String paramString) {
      if (this.type == null) {
         this.type(ValueType.STRING);
      }

      if (this.type != ValueType.STRING) {
         throw new IllegalStateException("Value type is not string");
      } else {
         this.defaultString = paramString;
         return this;
      }
   }

   public ValueBuilder onChange(Consumer<Value> paramConsumer) {
      this.changeListener = paramConsumer;
      return this;
   }

   public ValueBuilder visibleWhen(Supplier<Boolean> paramSupplier) {
      this.visibility = paramSupplier;
      return this;
   }

   public Value build() {
      if (this.type == null) {
         throw new IllegalStateException("Value type is not set");
      } else {
         switch (ValueBuilderSwitchTable.a[this.type.ordinal()]) {
            case 1:
               return new BooleanValue(this.owner, this.name, this.defaultBoolean, this.changeListener, this.visibility);
            case 2:
               return new FloatValue(this.owner, this.name, this.defaultFloat, this.minimum, this.maximum, this.increment, this.changeListener, this.visibility);
            case 3:
               if (this.modes == null) {
                  throw new IllegalStateException("Modes are not set");
               }

               return new ModeValue(this.owner, this.name, this.modes, this.defaultMode, this.changeListener, this.visibility);
            case 4:
               if (this.defaultString == null) {
                  throw new IllegalStateException("Default string value is not set");
               }

               return new StringValue(this.owner, this.name, this.defaultString, this.changeListener, this.visibility);
            default:
               throw new IllegalStateException("Unknown value type");
         }
      }
   }
}
