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

public class ImmutableBigIntegerValueImpl extends AbstractImmutableValue implements ImmutableIntegerValue {
   private final BigInteger b;
   private static final BigInteger c = BigInteger.valueOf(-128L);
   private static final BigInteger d = BigInteger.valueOf(127L);
   private static final BigInteger e = BigInteger.valueOf(-32768L);
   private static final BigInteger f = BigInteger.valueOf(32767L);
   private static final BigInteger g = BigInteger.valueOf(-2147483648L);
   private static final BigInteger h = BigInteger.valueOf(2147483647L);
   private static final BigInteger i = BigInteger.valueOf(Long.MIN_VALUE);
   private static final BigInteger j = BigInteger.valueOf(Long.MAX_VALUE);

   public static navenlib.a.a.MessageFormat b(IntegerValue paramIntegerValue) {
      if (paramIntegerValue.isInByteRange()) {
         return navenlib.a.a.MessageFormat.INT8;
      } else if (paramIntegerValue.isInShortRange()) {
         return navenlib.a.a.MessageFormat.INT16;
      } else if (paramIntegerValue.isInIntRange()) {
         return navenlib.a.a.MessageFormat.INT32;
      } else {
         return paramIntegerValue.isInLongRange() ? navenlib.a.a.MessageFormat.INT64 : navenlib.a.a.MessageFormat.UINT64;
      }
   }

   public ImmutableBigIntegerValueImpl(BigInteger paramBigInteger) {
      this.b = paramBigInteger;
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
      return this.b.byteValue();
   }

   @Override
   public short toShort() {
      return this.b.shortValue();
   }

   @Override
   public int toInt() {
      return this.b.intValue();
   }

   @Override
   public long toLong() {
      return this.b.longValue();
   }

   @Override
   public BigInteger toBigInteger() {
      return this.b;
   }

   @Override
   public float toFloat() {
      return this.b.floatValue();
   }

   @Override
   public double toDouble() {
      return this.b.doubleValue();
   }

   @Override
   public boolean isInByteRange() {
      return 0 <= this.b.compareTo(c) && this.b.compareTo(d) <= 0;
   }

   @Override
   public boolean isInShortRange() {
      return 0 <= this.b.compareTo(e) && this.b.compareTo(f) <= 0;
   }

   @Override
   public boolean isInIntRange() {
      return 0 <= this.b.compareTo(g) && this.b.compareTo(h) <= 0;
   }

   @Override
   public boolean isInLongRange() {
      return 0 <= this.b.compareTo(i) && this.b.compareTo(j) <= 0;
   }

   @Override
   public navenlib.a.a.MessageFormat getMostSuccinctMessageFormat() {
      return b(this);
   }

   @Override
   public byte asByte() {
      if (!this.isInByteRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.b);
      } else {
         return this.b.byteValue();
      }
   }

   @Override
   public short asShort() {
      if (!this.isInShortRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.b);
      } else {
         return this.b.shortValue();
      }
   }

   @Override
   public int asInt() {
      if (!this.isInIntRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.b);
      } else {
         return this.b.intValue();
      }
   }

   @Override
   public long asLong() {
      if (!this.isInLongRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.b);
      } else {
         return this.b.longValue();
      }
   }

   @Override
   public BigInteger asBigInteger() {
      return this.b;
   }

   @Override
   public void writeTo(navenlib.a.a.MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packBigInteger(this.b);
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
            return this.b.equals(localIntegerValue.toBigInteger());
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      if (g.compareTo(this.b) <= 0 && this.b.compareTo(h) <= 0) {
         return (int)this.b.longValue();
      } else if (i.compareTo(this.b) <= 0 && this.b.compareTo(j) <= 0) {
         long localLong = this.b.longValue();
         return (int)(localLong ^ localLong >>> 32);
      } else {
         return this.b.hashCode();
      }
   }

   @Override
   public String toJson() {
      return this.b.toString();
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


