package navenlib.a.b;

import navenlib.a.a.MessageFormat;
import navenlib.a.a.MessagePacker;
import navenlib.a.b.a.ImmutableBigIntegerValueImpl;
import java.io.IOException;
import java.math.BigInteger;

class VariableIntegerAccessor extends VariableNumberAccessor implements IntegerValue {
   final Variable d;

   VariableIntegerAccessor(Variable paramVariable) {
      super(paramVariable);
      this.d = paramVariable;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.INTEGER;
   }

   @Override
   public IntegerValue asIntegerValue() {
      return this;
   }

   public ImmutableIntegerValue M() {
      return this.d.valueType == VariableValueType.BIG_INTEGER ? ValueFactory.b((BigInteger)this.d.objectValue) : ValueFactory.b(this.d.longValue);
   }

   @Override
   public boolean isInByteRange() {
      return this.d.valueType == VariableValueType.BIG_INTEGER ? false : -128L <= this.d.longValue && this.d.longValue <= 127L;
   }

   @Override
   public boolean isInShortRange() {
      return this.d.valueType == VariableValueType.BIG_INTEGER ? false : -32768L <= this.d.longValue && this.d.longValue <= 32767L;
   }

   @Override
   public boolean isInIntRange() {
      return this.d.valueType == VariableValueType.BIG_INTEGER ? false : -2147483648L <= this.d.longValue && this.d.longValue <= 2147483647L;
   }

   @Override
   public boolean isInLongRange() {
      return this.d.valueType != VariableValueType.BIG_INTEGER;
   }

   @Override
   public MessageFormat getMostSuccinctMessageFormat() {
      return ImmutableBigIntegerValueImpl.b(this);
   }

   @Override
   public byte asByte() {
      if (!this.isInByteRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.d.longValue);
      } else {
         return (byte)((int)this.d.longValue);
      }
   }

   @Override
   public short asShort() {
      if (!this.isInByteRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.d.longValue);
      } else {
         return (short)((int)this.d.longValue);
      }
   }

   @Override
   public int asInt() {
      if (!this.isInIntRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.d.longValue);
      } else {
         return (int)this.d.longValue;
      }
   }

   @Override
   public long asLong() {
      if (!this.isInLongRange()) {
         throw new navenlib.a.a.MessageIntegerOverflowException(this.d.longValue);
      } else {
         return this.d.longValue;
      }
   }

   @Override
   public BigInteger asBigInteger() {
      return this.d.valueType == VariableValueType.BIG_INTEGER ? (BigInteger)this.d.objectValue : BigInteger.valueOf(this.d.longValue);
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      if (this.d.valueType == VariableValueType.BIG_INTEGER) {
         paramMessagePacker.packBigInteger((BigInteger)this.d.objectValue);
      } else {
         paramMessagePacker.packLong(this.d.longValue);
      }
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.M();
   }
}

