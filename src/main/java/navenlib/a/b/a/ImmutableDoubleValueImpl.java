package navenlib.a.b.a;
import navenlib.a.b.FloatValue;
import navenlib.a.b.ImmutableArrayValue;
import navenlib.a.b.ImmutableBinaryValue;
import navenlib.a.b.ImmutableBooleanValue;
import navenlib.a.b.ImmutableExtensionValue;
import navenlib.a.b.ImmutableIntegerValue;
import navenlib.a.b.ImmutableMapValue;
import navenlib.a.b.ImmutableNilValue;
import navenlib.a.b.ImmutableRawValue;
import navenlib.a.b.ImmutableStringValue;
import navenlib.a.b.ImmutableTimestampValue;
import navenlib.a.b.ImmutableValue;
import navenlib.a.b.NumberValue;

import navenlib.a.b.ImmutableFloatValue;
import navenlib.a.b.ImmutableNumberValue;
import navenlib.a.b.ValueType;
import navenlib.a.b.Value;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

public class ImmutableDoubleValueImpl extends AbstractImmutableValue implements ImmutableFloatValue {
   private final double b;

   public ImmutableDoubleValueImpl(double paramDouble) {
      this.b = paramDouble;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.FLOAT;
   }

   public ImmutableDoubleValueImpl a() {
      return this;
   }

   @Override
   public ImmutableNumberValue asNumberValue() {
      return this;
   }

   @Override
   public ImmutableFloatValue asImmutableFloatValue() {
      return this;
   }

   @Override
   public byte toByte() {
      return (byte)((int)this.b);
   }

   @Override
   public short toShort() {
      return (short)((int)this.b);
   }

   @Override
   public int toInt() {
      return (int)this.b;
   }

   @Override
   public long toLong() {
      return (long)this.b;
   }

   @Override
   public BigInteger toBigInteger() {
      return new BigDecimal(this.b).toBigInteger();
   }

   @Override
   public float toFloat() {
      return (float)this.b;
   }

   @Override
   public double toDouble() {
      return this.b;
   }

   @Override
   public void writeTo(navenlib.a.a.MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packDouble(this.b);
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof Value localValue) {
         return !localValue.isFloatValue() ? false : this.b == localValue.asFloatValue().toDouble();
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      long localLong = Double.doubleToLongBits(this.b);
      return (int)(localLong ^ localLong >>> 32);
   }

   @Override
   public String toJson() {
      return !Double.isNaN(this.b) && !Double.isInfinite(this.b) ? Double.toString(this.b) : "null";
   }

   @Override
   public String toString() {
      return Double.toString(this.b);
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
   public ImmutableIntegerValue asImmutableIntegerValue() {
      return super.asImmutableIntegerValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableBooleanValue asImmutableBooleanValue() {
      return super.asImmutableBooleanValue();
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
   public FloatValue asFloatValue() {
      return this.asImmutableFloatValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.a();
   }
}


