package navenlib.a.b;

import java.math.BigDecimal;
import java.math.BigInteger;

abstract class VariableNumberAccessor extends VariableValueAccessor implements NumberValue {
   final Variable a;

   VariableNumberAccessor(Variable paramVariable) {
      super(paramVariable);
      this.a = paramVariable;
   }

   @Override
   public NumberValue asNumberValue() {
      return this;
   }

   @Override
   public byte toByte() {
      return this.a.valueType == VariableValueType.BIG_INTEGER ? ((BigInteger)this.a.objectValue).byteValue() : (byte)((int)this.a.longValue);
   }

   @Override
   public short toShort() {
      return this.a.valueType == VariableValueType.BIG_INTEGER ? ((BigInteger)this.a.objectValue).shortValue() : (short)((int)this.a.longValue);
   }

   @Override
   public int toInt() {
      return this.a.valueType == VariableValueType.BIG_INTEGER ? ((BigInteger)this.a.objectValue).intValue() : (int)this.a.longValue;
   }

   @Override
   public long toLong() {
      return this.a.valueType == VariableValueType.BIG_INTEGER ? ((BigInteger)this.a.objectValue).longValue() : this.a.longValue;
   }

   @Override
   public BigInteger toBigInteger() {
      if (this.a.valueType == VariableValueType.BIG_INTEGER) {
         return (BigInteger)this.a.objectValue;
      } else {
         return this.a.valueType == VariableValueType.DOUBLE ? new BigDecimal(this.a.doubleValue).toBigInteger() : BigInteger.valueOf(this.a.longValue);
      }
   }

   @Override
   public float toFloat() {
      if (this.a.valueType == VariableValueType.BIG_INTEGER) {
         return ((BigInteger)this.a.objectValue).floatValue();
      } else {
         return this.a.valueType == VariableValueType.DOUBLE ? (float)this.a.doubleValue : (float)this.a.longValue;
      }
   }

   @Override
   public double toDouble() {
      if (this.a.valueType == VariableValueType.BIG_INTEGER) {
         return ((BigInteger)this.a.objectValue).doubleValue();
      } else {
         return this.a.valueType == VariableValueType.DOUBLE ? this.a.doubleValue : (double)this.a.longValue;
      }
   }
}



