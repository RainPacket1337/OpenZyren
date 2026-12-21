package navenlib.a.b;

import navenlib.a.a.MessagePack;
import navenlib.a.a.MessagePacker;
import java.io.IOException;
import java.math.BigInteger;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class Variable implements Value {
   private final VariableNilAccessor b = new VariableNilAccessor(this);
   private final VariableBooleanAccessor c = new VariableBooleanAccessor(this);
   private final VariableIntegerAccessor d = new VariableIntegerAccessor(this);
   private final VariableFloatAccessor e = new VariableFloatAccessor(this);
   private final VariableBinaryAccessor f = new VariableBinaryAccessor(this);
   private final VariableStringAccessor g = new VariableStringAccessor(this);
   private final VariableArrayAccessor h = new VariableArrayAccessor(this);
   private final VariableMapAccessor i = new VariableMapAccessor(this);
   private final VariableExtensionAccessor j = new VariableExtensionAccessor(this);
   private final VariableTimestampAccessor k = new VariableTimestampAccessor(this);
   VariableValueType valueType;
   long longValue;
   double doubleValue;
   Object objectValue;
   private VariableValueAccessor accessor;
   private static final BigInteger q = BigInteger.valueOf(Long.MIN_VALUE);
   private static final BigInteger r = BigInteger.valueOf(Long.MAX_VALUE);
   private static final long s = -128L;
   private static final long t = 127L;
   private static final long u = -32768L;
   private static final long v = 32767L;
   private static final long w = -2147483648L;
   private static final long x = 2147483647L;

   public Variable() {
      this.b();
   }

   public Variable b() {
      this.valueType = VariableValueType.NULL;
      this.accessor = this.b;
      return this;
   }

   public Variable b(boolean paramBoolean) {
      this.valueType = VariableValueType.BOOLEAN;
      this.accessor = this.c;
      this.longValue = paramBoolean ? 1L : 0L;
      return this;
   }

   public Variable b(long paramLong) {
      this.valueType = VariableValueType.LONG;
      this.accessor = this.d;
      this.longValue = paramLong;
      return this;
   }

   public Variable b(BigInteger paramBigInteger) {
      if (0 <= paramBigInteger.compareTo(q) && paramBigInteger.compareTo(r) <= 0) {
         this.valueType = VariableValueType.LONG;
         this.accessor = this.d;
         this.longValue = paramBigInteger.longValue();
      } else {
         this.valueType = VariableValueType.BIG_INTEGER;
         this.accessor = this.d;
         this.objectValue = paramBigInteger;
      }

      return this;
   }

   public Variable b(double paramDouble) {
      this.valueType = VariableValueType.DOUBLE;
      this.accessor = this.e;
      this.doubleValue = paramDouble;
      this.longValue = (long)paramDouble;
      return this;
   }

   public Variable b(float paramFloat) {
      this.valueType = VariableValueType.DOUBLE;
      this.accessor = this.e;
      this.longValue = (long)paramFloat;
      return this;
   }

   public Variable b(byte[] paramByteArray) {
      this.valueType = VariableValueType.BYTE_ARRAY;
      this.accessor = this.f;
      this.objectValue = paramByteArray;
      return this;
   }

   public Variable b(String paramString) {
      return this.c(paramString.getBytes(navenlib.a.a.MessagePack.b));
   }

   public Variable c(byte[] paramByteArray) {
      this.valueType = VariableValueType.RAW_STRING;
      this.accessor = this.g;
      this.objectValue = paramByteArray;
      return this;
   }

   public Variable b(List<Value> paramList) {
      this.valueType = VariableValueType.LIST;
      this.accessor = this.h;
      this.objectValue = paramList.toArray(new Value[paramList.size()]);
      return this;
   }

   public Variable b(Value[] paramValueArray) {
      this.valueType = VariableValueType.LIST;
      this.accessor = this.h;
      this.objectValue = paramValueArray;
      return this;
   }

   public Variable b(Map<Value, Value> paramMap) {
      this.valueType = VariableValueType.MAP;
      this.accessor = this.i;
      Value[] localValueArray = new Value[paramMap.size() * 2];
      Iterator localIterator = paramMap.entrySet().iterator();

      for (int index = 0; localIterator.hasNext(); index++) {
         Entry localEntry = (Entry)localIterator.next();
         localValueArray[index] = (Value)localEntry.getKey();
         localValueArray[index] = (Value)localEntry.getValue();
         index++;
      }

      this.objectValue = localValueArray;
      return this;
   }

   public Variable c(Value[] paramValueArray) {
      this.valueType = VariableValueType.MAP;
      this.accessor = this.i;
      this.objectValue = paramValueArray;
      return this;
   }

   public Variable b(byte paramByte, byte[] paramByteArray) {
      this.valueType = VariableValueType.EXTENSION;
      this.accessor = this.j;
      this.objectValue = ValueFactory.b(paramByte, paramByteArray);
      return this;
   }

   public Variable b(Instant paramInstant) {
      this.valueType = VariableValueType.TIMESTAMP;
      this.accessor = this.k;
      this.objectValue = ValueFactory.b(paramInstant);
      return this;
   }

   @Override
   public ImmutableValue immutableValue() {
      return this.accessor.immutableValue();
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      this.accessor.writeTo(paramMessagePacker);
   }

   @Override
   public int hashCode() {
      return this.immutableValue().hashCode();
   }

   @Override
   public boolean equals(Object paramObject) {
      return this.immutableValue().equals(paramObject);
   }

   @Override
   public String toJson() {
      return this.immutableValue().toJson();
   }

   @Override
   public String toString() {
      return this.immutableValue().toString();
   }

   @Override
   public ValueType getValueType() {
      return this.valueType.b();
   }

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
      return this.valueType == VariableValueType.TIMESTAMP;
   }

   @Override
   public NilValue asNilValue() {
      if (!this.isNilValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (NilValue)this.accessor;
      }
   }

   @Override
   public BooleanValue asBooleanValue() {
      if (!this.isBooleanValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (BooleanValue)this.accessor;
      }
   }

   @Override
   public NumberValue asNumberValue() {
      if (!this.isNumberValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (NumberValue)this.accessor;
      }
   }

   @Override
   public IntegerValue asIntegerValue() {
      if (!this.isIntegerValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (IntegerValue)this.accessor;
      }
   }

   @Override
   public FloatValue asFloatValue() {
      if (!this.isFloatValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (FloatValue)this.accessor;
      }
   }

   @Override
   public RawValue asRawValue() {
      if (!this.isRawValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (RawValue)this.accessor;
      }
   }

   @Override
   public BinaryValue asBinaryValue() {
      if (!this.isBinaryValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (BinaryValue)this.accessor;
      }
   }

   @Override
   public StringValue asStringValue() {
      if (!this.isStringValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (StringValue)this.accessor;
      }
   }

   @Override
   public ArrayValue asArrayValue() {
      if (!this.isArrayValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (ArrayValue)this.accessor;
      }
   }

   @Override
   public MapValue asMapValue() {
      if (!this.isMapValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (MapValue)this.accessor;
      }
   }

   @Override
   public ExtensionValue asExtensionValue() {
      if (!this.isExtensionValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (ExtensionValue)this.accessor;
      }
   }

   @Override
   public TimestampValue asTimestampValue() {
      if (!this.isTimestampValue()) {
         throw new navenlib.a.a.MessageTypeCastException();
      } else {
         return (TimestampValue)this.accessor;
      }
   }
}



