package navenlib.a.b.a;
import navenlib.a.b.ImmutableValue;
import navenlib.a.b.StringValue;

import navenlib.a.b.ImmutableStringValue;
import navenlib.a.b.ValueType;
import navenlib.a.b.Value;
import java.io.IOException;
import java.util.Arrays;

public class ImmutableStringValueImpl extends AbstractImmutableRawValue implements ImmutableStringValue {
   public ImmutableStringValueImpl(byte[] paramByteArray) {
      super(paramByteArray);
   }

   public ImmutableStringValueImpl(String paramString) {
      super(paramString);
   }

   @Override
   public ValueType getValueType() {
      return ValueType.STRING;
   }

   public ImmutableStringValue au() {
      return this;
   }

   @Override
   public ImmutableStringValue asImmutableStringValue() {
      return this;
   }

   @Override
   public void writeTo(navenlib.a.a.MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packRawStringHeader(this.b.length);
      paramMessagePacker.writePayload(this.b);
   }

   @Override
   public boolean equals(Object paramObject) {
      if (this == paramObject) {
         return true;
      } else if (paramObject instanceof Value localValue) {
         if (!localValue.isStringValue()) {
            return false;
         } else {
            return localValue instanceof ImmutableStringValueImpl localImmutableStringValueImpl ? Arrays.equals(this.b, localImmutableStringValueImpl.b) : Arrays.equals(this.b, localValue.asStringValue().asByteArray());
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
   public StringValue asStringValue() {
      return this.asImmutableStringValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.au();
   }
}


