package navenlib.a.b.a;
import navenlib.a.b.ExtensionValue;
import navenlib.a.b.FloatValue;
import navenlib.a.b.IntegerValue;
import navenlib.a.b.MapValue;
import navenlib.a.b.NilValue;
import navenlib.a.b.NumberValue;
import navenlib.a.b.RawValue;
import navenlib.a.b.StringValue;
import navenlib.a.b.TimestampValue;
import navenlib.a.b.ArrayValue;
import navenlib.a.b.BinaryValue;
import navenlib.a.b.BooleanValue;

import navenlib.a.a.MessageTypeCastException;
import navenlib.a.b.ImmutableArrayValue;
import navenlib.a.b.ImmutableBinaryValue;
import navenlib.a.b.ImmutableBooleanValue;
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

abstract class AbstractImmutableValue implements ImmutableValue {
   @Override
   public boolean isNilValue() {
      return this.getValueType().isNilType();
   }

   @Override
   public boolean isBooleanValue() {
      return this.getValueType().isBooleanType();
   }

   @Override
   public boolean isNumberValue() {
      return this.getValueType().isNumberType();
   }

   @Override
   public boolean isIntegerValue() {
      return this.getValueType().isIntegerType();
   }

   @Override
   public boolean isFloatValue() {
      return this.getValueType().isFloatType();
   }

   @Override
   public boolean isRawValue() {
      return this.getValueType().isRawType();
   }

   @Override
   public boolean isBinaryValue() {
      return this.getValueType().isBinaryType();
   }

   @Override
   public boolean isStringValue() {
      return this.getValueType().isStringType();
   }

   @Override
   public boolean isArrayValue() {
      return this.getValueType().isArrayType();
   }

   @Override
   public boolean isMapValue() {
      return this.getValueType().isMapType();
   }

   @Override
   public boolean isExtensionValue() {
      return this.getValueType().isExtensionType();
   }

   @Override
   public boolean isTimestampValue() {
      return false;
   }

   @Override
   public ImmutableNilValue asImmutableNilValue() {
      throw new MessageTypeCastException();
   }

   @Override
   public ImmutableBooleanValue asImmutableBooleanValue() {
      throw new MessageTypeCastException();
   }

   public ImmutableNumberValue asNumberValue() {
      throw new MessageTypeCastException();
   }

   @Override
   public ImmutableIntegerValue asImmutableIntegerValue() {
      throw new MessageTypeCastException();
   }

   @Override
   public ImmutableFloatValue asImmutableFloatValue() {
      throw new MessageTypeCastException();
   }

   @Override
   public ImmutableRawValue asImmutableRawValue() {
      throw new MessageTypeCastException();
   }

   @Override
   public ImmutableBinaryValue asImmutableBinaryValue() {
      throw new MessageTypeCastException();
   }

   @Override
   public ImmutableStringValue asImmutableStringValue() {
      throw new MessageTypeCastException();
   }

   @Override
   public ImmutableArrayValue asImmutableArrayValue() {
      throw new MessageTypeCastException();
   }

   @Override
   public ImmutableMapValue asImmutableMapValue() {
      throw new MessageTypeCastException();
   }

   public ImmutableExtensionValue asExtensionValue() {
      throw new MessageTypeCastException();
   }

   @Override
   public ImmutableTimestampValue asImmutableTimestampValue() {
      throw new MessageTypeCastException();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public TimestampValue asTimestampValue() {
      return this.asImmutableTimestampValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public MapValue asMapValue() {
      return this.asImmutableMapValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ArrayValue asArrayValue() {
      return this.asImmutableArrayValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public StringValue asStringValue() {
      return this.asImmutableStringValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public BinaryValue asBinaryValue() {
      return this.asImmutableBinaryValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public RawValue asRawValue() {
      return this.asImmutableRawValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public FloatValue asFloatValue() {
      return this.asImmutableFloatValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public IntegerValue asIntegerValue() {
      return this.asImmutableIntegerValue();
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
   public NilValue asNilValue() {
      return this.asImmutableNilValue();
   }
}


