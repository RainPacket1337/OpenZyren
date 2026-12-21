package navenlib.a.b;

import navenlib.a.b.a.ImmutableBinaryValueImpl;
import navenlib.a.b.a.ImmutableStringValueImpl;
import navenlib.a.b.a.ImmutableArrayValueImpl;
import navenlib.a.b.a.ImmutableBigIntegerValueImpl;
import navenlib.a.b.a.ImmutableBooleanValueImpl;
import navenlib.a.b.a.ImmutableDoubleValueImpl;
import navenlib.a.b.a.ImmutableExtensionValueImpl;
import navenlib.a.b.a.ImmutableLongValueImpl;
import navenlib.a.b.a.ImmutableMapValueImpl;
import navenlib.a.b.a.ImmutableNilValueImpl;
import navenlib.a.b.a.ImmutableTimestampValueImpl;
import java.math.BigInteger;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;

public final class ValueFactory {
   private ValueFactory() {
   }

   public static ImmutableNilValue b() {
      return ImmutableNilValueImpl.b();
   }

   public static ImmutableBooleanValue b(boolean paramBoolean) {
      return paramBoolean ? ImmutableBooleanValueImpl.b : ImmutableBooleanValueImpl.c;
   }

   public static ImmutableIntegerValue b(byte paramByte) {
      return new ImmutableLongValueImpl((long)paramByte);
   }

   public static ImmutableIntegerValue b(short paramShort) {
      return new ImmutableLongValueImpl((long)paramShort);
   }

   public static ImmutableIntegerValue b(int paramInt) {
      return new ImmutableLongValueImpl((long)paramInt);
   }

   public static ImmutableIntegerValue b(long paramLong) {
      return new ImmutableLongValueImpl(paramLong);
   }

   public static ImmutableIntegerValue b(BigInteger paramBigInteger) {
      return new ImmutableBigIntegerValueImpl(paramBigInteger);
   }

   public static ImmutableFloatValue b(float paramFloat) {
      return new ImmutableDoubleValueImpl((double)paramFloat);
   }

   public static ImmutableFloatValue b(double paramDouble) {
      return new ImmutableDoubleValueImpl(paramDouble);
   }

   public static ImmutableBinaryValue b(byte[] paramByteArray) {
      return b(paramByteArray, false);
   }

   public static ImmutableBinaryValue b(byte[] paramByteArray, boolean paramBoolean) {
      return paramBoolean ? new ImmutableBinaryValueImpl(paramByteArray) : new ImmutableBinaryValueImpl(Arrays.copyOf(paramByteArray, paramByteArray.length));
   }

   public static ImmutableBinaryValue b(byte[] paramByteArray, int paramInt, int paramInt2) {
      return b(paramByteArray, paramInt, paramInt2, false);
   }

   public static ImmutableBinaryValue b(byte[] paramByteArray, int paramInt, int paramInt2, boolean paramBoolean) {
      return paramBoolean && paramInt == 0 && paramInt2 == paramByteArray.length ? new ImmutableBinaryValueImpl(paramByteArray) : new ImmutableBinaryValueImpl(Arrays.copyOfRange(paramByteArray, paramInt, paramInt2));
   }

   public static ImmutableStringValue b(String paramString) {
      return new ImmutableStringValueImpl(paramString);
   }

   public static ImmutableStringValue c(byte[] paramByteArray) {
      return new ImmutableStringValueImpl(paramByteArray);
   }

   public static ImmutableStringValue c(byte[] paramByteArray, boolean paramBoolean) {
      return paramBoolean ? new ImmutableStringValueImpl(paramByteArray) : new ImmutableStringValueImpl(Arrays.copyOf(paramByteArray, paramByteArray.length));
   }

   public static ImmutableStringValue c(byte[] paramByteArray, int paramInt, int paramInt2) {
      return c(paramByteArray, paramInt, paramInt2, false);
   }

   public static ImmutableStringValue c(byte[] paramByteArray, int paramInt, int paramInt2, boolean paramBoolean) {
      return paramBoolean && paramInt == 0 && paramInt2 == paramByteArray.length ? new ImmutableStringValueImpl(paramByteArray) : new ImmutableStringValueImpl(Arrays.copyOfRange(paramByteArray, paramInt, paramInt2));
   }

   public static ImmutableArrayValue b(List<? extends Value> paramList) {
      if (paramList.isEmpty()) {
         return ImmutableArrayValueImpl.a();
      } else {
         Value[] localValueArray = paramList.toArray(new Value[paramList.size()]);
         return new ImmutableArrayValueImpl(localValueArray);
      }
   }

   public static ImmutableArrayValue b(Value... paramValueArray) {
      return (ImmutableArrayValue)(paramValueArray.length == 0 ? ImmutableArrayValueImpl.a() : new ImmutableArrayValueImpl(Arrays.copyOf(paramValueArray, paramValueArray.length)));
   }

   public static ImmutableArrayValue b(Value[] paramValueArray, boolean paramBoolean) {
      if (paramValueArray.length == 0) {
         return ImmutableArrayValueImpl.a();
      } else {
         return paramBoolean ? new ImmutableArrayValueImpl(paramValueArray) : new ImmutableArrayValueImpl(Arrays.copyOf(paramValueArray, paramValueArray.length));
      }
   }

   public static ImmutableArrayValue c() {
      return ImmutableArrayValueImpl.a();
   }

   public static <K extends Value, V extends Value> ImmutableMapValue b(Map<K, V> paramMap) {
      Value[] localValueArray = new Value[paramMap.size() * 2];
      int localInt = 0;

      for (Entry localEntry : paramMap.entrySet()) {
         localValueArray[localInt] = (Value)localEntry.getKey();
         localInt++;
         localValueArray[localInt] = (Value)localEntry.getValue();
         localInt++;
      }

      return new ImmutableMapValueImpl(localValueArray);
   }

   public static ImmutableMapValue c(Value... paramValueArray) {
      return (ImmutableMapValue)(paramValueArray.length == 0 ? ImmutableMapValueImpl.J() : new ImmutableMapValueImpl(Arrays.copyOf(paramValueArray, paramValueArray.length)));
   }

   public static ImmutableMapValue c(Value[] paramValueArray, boolean paramBoolean) {
      if (paramValueArray.length == 0) {
         return ImmutableMapValueImpl.J();
      } else {
         return paramBoolean ? new ImmutableMapValueImpl(paramValueArray) : new ImmutableMapValueImpl(Arrays.copyOf(paramValueArray, paramValueArray.length));
      }
   }

   public static ImmutableMapValue d() {
      return ImmutableMapValueImpl.J();
   }

   @SafeVarargs
   public static MapValue b(Entry<? extends Value, ? extends Value>... paramEntryArray) {
      Value[] localValueArray = new Value[paramEntryArray.length * 2];

      for (int index = 0; index < paramEntryArray.length; index++) {
         localValueArray[index * 2] = (Value)paramEntryArray[index].getKey();
         localValueArray[index * 2 + 1] = (Value)paramEntryArray[index].getValue();
      }

      return c(localValueArray, true);
   }

   public static MapValueBuilder e() {
      return new MapValueBuilder();
   }

   public static Entry<Value, Value> b(Value paramValue, Value paramValue2) {
      return new SimpleEntry<>(paramValue, paramValue2);
   }

   public static ImmutableExtensionValue b(byte paramByte, byte[] paramByteArray) {
      return new ImmutableExtensionValueImpl(paramByte, paramByteArray);
   }

   public static ImmutableTimestampValue b(Instant paramInstant) {
      return new ImmutableTimestampValueImpl(paramInstant);
   }

   public static ImmutableTimestampValue c(long paramLong) {
      return b(Instant.ofEpochMilli(paramLong));
   }

   public static ImmutableTimestampValue b(long paramLong, int paramInt) {
      return b(Instant.ofEpochSecond(paramLong, (long)paramInt));
   }
}


