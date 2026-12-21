package navenlib.a.b.a;
import navenlib.a.b.ImmutableArrayValue;
import navenlib.a.b.ImmutableBinaryValue;
import navenlib.a.b.ImmutableExtensionValue;
import navenlib.a.b.ImmutableFloatValue;
import navenlib.a.b.ImmutableIntegerValue;
import navenlib.a.b.ImmutableMapValue;
import navenlib.a.b.ImmutableNilValue;
import navenlib.a.b.ImmutableNumberValue;
import navenlib.a.b.ImmutableRawValue;
import navenlib.a.b.ImmutableStringValue;
import navenlib.a.b.ImmutableTimestampValue;
import navenlib.a.b.ImmutableValue;
import navenlib.a.b.BooleanValue;

import navenlib.a.b.ImmutableBooleanValue;
import navenlib.a.b.ValueType;
import navenlib.a.b.Value;
import java.io.IOException;

public class ImmutableBooleanValueImpl extends AbstractImmutableValue implements ImmutableBooleanValue {
   public static final ImmutableBooleanValue b = new ImmutableBooleanValueImpl(true);
   public static final ImmutableBooleanValue c = new ImmutableBooleanValueImpl(false);
   private final boolean d;

   private ImmutableBooleanValueImpl(boolean paramBoolean) {
      this.d = paramBoolean;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.BOOLEAN;
   }

   @Override
   public ImmutableBooleanValue asImmutableBooleanValue() {
      return this;
   }

   public ImmutableBooleanValue c() {
      return this;
   }

   @Override
   public boolean getBoolean() {
      return this.d;
   }

   @Override
   public void writeTo(navenlib.a.a.MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packBoolean(this.d);
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof Value localValue) {
         return !localValue.isBooleanValue() ? false : this.d == localValue.asBooleanValue().getBoolean();
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.d ? 1231 : 1237;
   }

   @Override
   public String toJson() {
      return Boolean.toString(this.d);
   }

   @Override
   public String toString() {
      return this.toJson();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableTimestampValue asImmutableTimestampValue() {
      return super.asImmutableTimestampValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableExtensionValue asExtensionValue() {
      return super.asExtensionValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableMapValue asImmutableMapValue() {
      return super.asImmutableMapValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableArrayValue asImmutableArrayValue() {
      return super.asImmutableArrayValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableStringValue asImmutableStringValue() {
      return super.asImmutableStringValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableBinaryValue asImmutableBinaryValue() {
      return super.asImmutableBinaryValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableRawValue asImmutableRawValue() {
      return super.asImmutableRawValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableFloatValue asImmutableFloatValue() {
      return super.asImmutableFloatValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableIntegerValue asImmutableIntegerValue() {
      return super.asImmutableIntegerValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableNumberValue asNumberValue() {
      return super.asNumberValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableNilValue asImmutableNilValue() {
      return super.asImmutableNilValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isTimestampValue() {
      return super.isTimestampValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isExtensionValue() {
      return super.isExtensionValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isMapValue() {
      return super.isMapValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isArrayValue() {
      return super.isArrayValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isStringValue() {
      return super.isStringValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isBinaryValue() {
      return super.isBinaryValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isRawValue() {
      return super.isRawValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isFloatValue() {
      return super.isFloatValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isIntegerValue() {
      return super.isIntegerValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isNumberValue() {
      return super.isNumberValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isBooleanValue() {
      return super.isBooleanValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isNilValue() {
      return super.isNilValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public BooleanValue asBooleanValue() {
      return this.asImmutableBooleanValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.c();
   }
}


