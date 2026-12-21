package navenlib.a.b.a;
import navenlib.a.b.ImmutableValue;
import navenlib.a.b.BinaryValue;

import navenlib.a.b.ImmutableBinaryValue;
import navenlib.a.b.ValueType;
import navenlib.a.b.Value;
import java.io.IOException;
import java.util.Arrays;

public class ImmutableBinaryValueImpl extends AbstractImmutableRawValue implements ImmutableBinaryValue {
   public ImmutableBinaryValueImpl(byte[] paramByteArray) {
      super(paramByteArray);
   }

   @Override
   public ValueType getValueType() {
      return ValueType.BINARY;
   }

   public ImmutableBinaryValue au() {
      return this;
   }

   @Override
   public ImmutableBinaryValue asImmutableBinaryValue() {
      return this;
   }

   @Override
   public void writeTo(navenlib.a.a.MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packBinaryHeader(this.b.length);
      paramMessagePacker.writePayload(this.b);
   }

   @Override
   public boolean equals(Object paramObject) {
      if (this == paramObject) {
         return true;
      } else if (paramObject instanceof Value localValue) {
         if (!localValue.isBinaryValue()) {
            return false;
         } else {
            return localValue instanceof ImmutableBinaryValueImpl localImmutableBinaryValueImpl ? Arrays.equals(this.b, localImmutableBinaryValueImpl.b) : Arrays.equals(this.b, localValue.asBinaryValue().asByteArray());
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.b);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public BinaryValue asBinaryValue() {
      return this.asImmutableBinaryValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.au();
   }
}


