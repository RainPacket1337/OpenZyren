package navenlib.a.b.a;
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

import navenlib.a.b.ImmutableArrayValue;
import navenlib.a.b.ValueType;
import navenlib.a.b.Value;
import navenlib.a.b.ArrayValue;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ImmutableArrayValueImpl extends AbstractImmutableValue implements ImmutableArrayValue {
   private static final ImmutableArrayValueImpl b = new ImmutableArrayValueImpl(new Value[0]);
   private final Value[] c;

   public static ImmutableArrayValue a() {
      return b;
   }

   public ImmutableArrayValueImpl(Value[] paramValueArray) {
      this.c = paramValueArray;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.ARRAY;
   }

   public ImmutableArrayValue H() {
      return this;
   }

   @Override
   public ImmutableArrayValue asImmutableArrayValue() {
      return this;
   }

   @Override
   public int size() {
      return this.c.length;
   }

   @Override
   public Value get(int paramInt) {
      return this.c[paramInt];
   }

   @Override
   public Value getOrNilValue(int paramInt) {
      return (Value)(paramInt < this.c.length && paramInt >= 0 ? this.c[paramInt] : ImmutableNilValueImpl.b());
   }

   @Override
   public Iterator<Value> iterator() {
      return new ArrayValueIterator(this.c);
   }

   @Override
   public List<Value> list() {
      return new ArrayValueList(this.c);
   }

   @Override
   public void writeTo(navenlib.a.a.MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packArrayHeader(this.c.length);

      for (int index = 0; index < this.c.length; index++) {
         this.c[index].writeTo(paramMessagePacker);
      }
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (!(paramObject instanceof Value localValue)) {
         return false;
      } else if (localValue instanceof ImmutableArrayValueImpl localImmutableArrayValueImpl) {
         return Arrays.equals(this.c, localImmutableArrayValueImpl.c);
      } else if (!localValue.isArrayValue()) {
         return false;
      } else {
         ArrayValue localArrayValue = localValue.asArrayValue();
         if (this.size() != localArrayValue.size()) {
            return false;
         } else {
            Iterator localIterator = localArrayValue.iterator();

            for (int index = 0; index < this.c.length; index++) {
               if (!localIterator.hasNext() || !this.c[index].equals(localIterator.next())) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   @Override
   public int hashCode() {
      int localInt = 1;

      for (int index = 0; index < this.c.length; index++) {
         Value localValue = this.c[index];
         localInt = 31 * localInt + localValue.hashCode();
      }

      return localInt;
   }

   @Override
   public String toJson() {
      if (this.c.length == 0) {
         return "[]";
      } else {
         StringBuilder localStringBuilder = new StringBuilder();
         localStringBuilder.append("[");
         localStringBuilder.append(this.c[0].toJson());

         for (int index = 1; index < this.c.length; index++) {
            localStringBuilder.append(",");
            localStringBuilder.append(this.c[index].toJson());
         }

         localStringBuilder.append("]");
         return localStringBuilder.toString();
      }
   }

   @Override
   public String toString() {
      if (this.c.length == 0) {
         return "[]";
      } else {
         StringBuilder localStringBuilder = new StringBuilder();
         localStringBuilder.append("[");
         b(localStringBuilder, this.c[0]);

         for (int index = 1; index < this.c.length; index++) {
            localStringBuilder.append(",");
            b(localStringBuilder, this.c[index]);
         }

         localStringBuilder.append("]");
         return localStringBuilder.toString();
      }
   }

   private static void b(StringBuilder paramStringBuilder, Value paramValue) {
      if (paramValue.isRawValue()) {
         paramStringBuilder.append(paramValue.toJson());
      } else {
         paramStringBuilder.append(paramValue.toString());
      }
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
   public ArrayValue asArrayValue() {
      return this.asImmutableArrayValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.H();
   }
}


