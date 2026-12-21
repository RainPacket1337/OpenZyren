package navenlib.a.b.a;
import navenlib.a.b.ImmutableArrayValue;
import navenlib.a.b.ImmutableBinaryValue;
import navenlib.a.b.ImmutableBooleanValue;
import navenlib.a.b.ImmutableExtensionValue;
import navenlib.a.b.ImmutableFloatValue;
import navenlib.a.b.ImmutableIntegerValue;
import navenlib.a.b.ImmutableNilValue;
import navenlib.a.b.ImmutableNumberValue;
import navenlib.a.b.ImmutableRawValue;
import navenlib.a.b.ImmutableStringValue;
import navenlib.a.b.ImmutableTimestampValue;
import navenlib.a.b.ImmutableValue;

import navenlib.a.b.ImmutableMapValue;
import navenlib.a.b.MapValue;
import navenlib.a.b.ValueType;
import navenlib.a.b.Value;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class ImmutableMapValueImpl extends AbstractImmutableValue implements ImmutableMapValue {
   private static final ImmutableMapValueImpl b = new ImmutableMapValueImpl(new Value[0]);
   private final Value[] c;

   public static ImmutableMapValue J() {
      return b;
   }

   public ImmutableMapValueImpl(Value[] paramValueArray) {
      this.c = paramValueArray;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.MAP;
   }

   public ImmutableMapValue ak() {
      return this;
   }

   @Override
   public ImmutableMapValue asImmutableMapValue() {
      return this;
   }

   @Override
   public Value[] getKeyValueArray() {
      return Arrays.copyOf(this.c, this.c.length);
   }

   @Override
   public int size() {
      return this.c.length / 2;
   }

   @Override
   public Set<Value> keySet() {
      return new MapKeySet(this.c);
   }

   @Override
   public Set<Entry<Value, Value>> entrySet() {
      return new MapEntrySet(this.c);
   }

   @Override
   public Collection<Value> values() {
      return new MapValueCollection(this.c);
   }

   @Override
   public Map<Value, Value> map() {
      return new MapValueView(this.c);
   }

   @Override
   public void writeTo(navenlib.a.a.MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packMapHeader(this.c.length / 2);

      for (int index = 0; index < this.c.length; index++) {
         this.c[index].writeTo(paramMessagePacker);
      }
   }

   public boolean a(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof Value localValue) {
         if (!localValue.isMapValue()) {
            return false;
         } else {
            MapValue localMapValue = localValue.asMapValue();
            return this.map().equals(localMapValue.map());
         }
      } else {
         return false;
      }
   }

   public int al() {
      int localInt = 0;

      for (int index = 0; index < this.c.length; index += 2) {
         localInt += this.c[index].hashCode() ^ this.c[index + 1].hashCode();
      }

      return localInt;
   }

   @Override
   public String toJson() {
      if (this.c.length == 0) {
         return "{}";
      } else {
         StringBuilder localStringBuilder = new StringBuilder();
         localStringBuilder.append("{");
         b(localStringBuilder, this.c[0]);
         localStringBuilder.append(":");
         localStringBuilder.append(this.c[1].toJson());

         for (int index = 2; index < this.c.length; index += 2) {
            localStringBuilder.append(",");
            b(localStringBuilder, this.c[index]);
            localStringBuilder.append(":");
            localStringBuilder.append(this.c[index + 1].toJson());
         }

         localStringBuilder.append("}");
         return localStringBuilder.toString();
      }
   }

   private static void b(StringBuilder paramStringBuilder, Value paramValue) {
      if (paramValue.isRawValue()) {
         paramStringBuilder.append(paramValue.toJson());
      } else {
         ImmutableStringValueImpl.b(paramStringBuilder, paramValue.toString());
      }
   }

   public String am() {
      if (this.c.length == 0) {
         return "{}";
      } else {
         StringBuilder localStringBuilder = new StringBuilder();
         localStringBuilder.append("{");
         c(localStringBuilder, this.c[0]);
         localStringBuilder.append(":");
         c(localStringBuilder, this.c[1]);

         for (int index = 2; index < this.c.length; index += 2) {
            localStringBuilder.append(",");
            c(localStringBuilder, this.c[index]);
            localStringBuilder.append(":");
            c(localStringBuilder, this.c[index + 1]);
         }

         localStringBuilder.append("}");
         return localStringBuilder.toString();
      }
   }

   private static void c(StringBuilder paramStringBuilder, Value paramValue) {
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
   public ImmutableExtensionValue an() {
      return super.asExtensionValue();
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
   public ImmutableNumberValue ao() {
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
   public MapValue asMapValue() {
      return this.asImmutableMapValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.ak();
   }
}



