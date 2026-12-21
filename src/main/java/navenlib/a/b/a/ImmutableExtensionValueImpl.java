package navenlib.a.b.a;
import navenlib.a.b.ImmutableArrayValue;
import navenlib.a.b.ImmutableBinaryValue;
import navenlib.a.b.ImmutableBooleanValue;
import navenlib.a.b.ImmutableFloatValue;
import navenlib.a.b.ImmutableIntegerValue;
import navenlib.a.b.ImmutableMapValue;
import navenlib.a.b.ImmutableNilValue;
import navenlib.a.b.ImmutableNumberValue;
import navenlib.a.b.ImmutableRawValue;
import navenlib.a.b.ImmutableStringValue;
import navenlib.a.b.ImmutableTimestampValue;
import navenlib.a.b.ImmutableValue;

import navenlib.a.b.ExtensionValue;
import navenlib.a.b.ImmutableExtensionValue;
import navenlib.a.b.ValueType;
import navenlib.a.b.Value;
import java.io.IOException;
import java.util.Arrays;

public class ImmutableExtensionValueImpl extends AbstractImmutableValue implements ImmutableExtensionValue {
   private final byte b;
   private final byte[] c;

   public ImmutableExtensionValueImpl(byte paramByte, byte[] paramByteArray) {
      this.b = paramByte;
      this.c = paramByteArray;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.EXTENSION;
   }

   public ImmutableExtensionValue a() {
      return this;
   }

   public ImmutableExtensionValue b() {
      return this;
   }

   @Override
   public byte getType() {
      return this.b;
   }

   @Override
   public byte[] getData() {
      return this.c;
   }

   @Override
   public void writeTo(navenlib.a.a.MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packExtensionTypeHeader(this.b, this.c.length);
      paramMessagePacker.writePayload(this.c);
   }

   public boolean a(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof Value localValue) {
         if (!localValue.isExtensionValue()) {
            return false;
         } else {
            ExtensionValue localExtensionValue = localValue.asExtensionValue();
            return this.b == localExtensionValue.getType() && Arrays.equals(this.c, localExtensionValue.getData());
         }
      } else {
         return false;
      }
   }

   public int c() {
      int localInt = 31 + this.b;

      for (byte localByte : this.c) {
         localInt = 31 * localInt + localByte;
      }

      return localInt;
   }

   @Override
   public String toJson() {
      StringBuilder localStringBuilder = new StringBuilder();
      localStringBuilder.append('[');
      localStringBuilder.append(Byte.toString(this.b));
      localStringBuilder.append(",\"");

      for (byte localByte : this.c) {
         localStringBuilder.append(Integer.toString(localByte, 16));
      }

      localStringBuilder.append("\"]");
      return localStringBuilder.toString();
   }

   public String d() {
      StringBuilder localStringBuilder = new StringBuilder();
      localStringBuilder.append('(');
      localStringBuilder.append(Byte.toString(this.b));
      localStringBuilder.append(",0x");

      for (byte localByte : this.c) {
         localStringBuilder.append(Integer.toString(localByte, 16));
      }

      localStringBuilder.append(")");
      return localStringBuilder.toString();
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
   public ImmutableIntegerValue asImmutableIntegerValue() {
      return super.asImmutableIntegerValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   public ImmutableNumberValue U() {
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
   public ImmutableExtensionValue asExtensionValue() {
      return this.b();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.a();
   }
}



