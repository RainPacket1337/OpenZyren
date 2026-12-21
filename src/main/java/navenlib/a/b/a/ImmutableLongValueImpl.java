package navenlib.a.b.a;
import navenlib.a.b.ImmutableArrayValue;
import navenlib.a.b.ImmutableBinaryValue;
import navenlib.a.b.ImmutableBooleanValue;
import navenlib.a.b.ImmutableExtensionValue;
import navenlib.a.b.ImmutableFloatValue;
import navenlib.a.b.ImmutableMapValue;
import navenlib.a.b.ImmutableNilValue;
import navenlib.a.b.ImmutableRawValue;
import navenlib.a.b.ImmutableStringValue;
import navenlib.a.b.ImmutableTimestampValue;
import navenlib.a.b.ImmutableValue;
import navenlib.a.b.NumberValue;

import navenlib.a.b.ImmutableIntegerValue;
import navenlib.a.b.ImmutableNumberValue;
import navenlib.a.b.IntegerValue;
import navenlib.a.b.ValueType;
import navenlib.a.b.Value;
import java.io.IOException;
import java.math.BigInteger;

public class ImmutableLongValueImpl extends AbstractImmutableValue implements ImmutableIntegerValue {
   private final long b;
   private static final long c = -128L;
   private static final long d = 127L;
   private static final long e = -32768L;
   private static final long f = 32767L;
   private static final long g = -2147483648L;
   private static final long h = 2147483647L;

   public ImmutableLongValueImpl(long paramLong) {
      this.b = paramLong;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.INTEGER;
   }

   public ImmutableIntegerValue ar() {
      return this;
   }

   @Override
   public ImmutableNumberValue asNumberValue() {
      return this;
   }

   @Override
   public ImmutableIntegerValue asImmutableIntegerValue() {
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
      return this.b;
   }

   @Override
   public BigInteger toBigInteger() {
      return BigInteger.valueOf(this.b);
   }

   @Override
   public float toFloat() {
      return (float)this.b;
   }

   @Override
   public double toDouble() {
      return (double)this.b;
   }

   @Override
   public boolean isInByteRange() {
      return -128L <= this.b && this.b <= 127L;
   }

   @Override
   public boolean isInShortRange() {
      return -32768L <= this.b && this.b <= 32767L;
   }

   @Override
   public boolean isInIntRange() {
      return -2147483648L <= this.b && this.b <= 2147483647L;
   }

   @Override
   public boolean isInLongRange() {
      return true;
   }

   @Override
   public navenlib.a.a.MessageFormat getMostSuccinctMessageFormat() {
      return navenlib.a.b.a.ImmutableBigIntegerValueImpl.b(this);
   }

   @Override
   public byte asByte() {
      if (!this.isInByteRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.b);
      } else {
         return (byte)((int)this.b);
      }
   }

   @Override
   public short asShort() {
      if (!this.isInShortRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.b);
      } else {
         return (short)((int)this.b);
      }
   }

   @Override
   public int asInt() {
      if (!this.isInIntRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.b);
      } else {
         return (int)this.b;
      }
   }

   @Override
   public long asLong() {
      return this.b;
   }

   @Override
   public BigInteger asBigInteger() {
      return BigInteger.valueOf(this.b);
   }

   @Override
   public void writeTo(navenlib.a.a.MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packLong(this.b);
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof Value localValue) {
         if (!localValue.isIntegerValue()) {
            return false;
         } else {
            IntegerValue localIntegerValue = localValue.asIntegerValue();
            return !localIntegerValue.isInLongRange() ? false : this.b == localIntegerValue.toLong();
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return -2147483648L <= this.b && this.b <= 2147483647L ? (int)this.b : (int)(this.b ^ this.b >>> 32);
   }

   @Override
   public String toJson() {
      return Long.toString(this.b);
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
   public IntegerValue asIntegerValue() {
      return this.asImmutableIntegerValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.ar();
   }
}


