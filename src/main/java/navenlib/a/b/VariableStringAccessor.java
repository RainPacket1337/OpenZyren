package navenlib.a.b;

import navenlib.a.a.MessagePacker;
import java.io.IOException;

class VariableStringAccessor extends VariableRawAccessor implements StringValue {
   final Variable d;

   VariableStringAccessor(Variable paramVariable) {
      super(paramVariable);
      this.d = paramVariable;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.STRING;
   }

   @Override
   public StringValue asStringValue() {
      return this;
   }

   public ImmutableStringValue M() {
      return ValueFactory.c((byte[])this.d.objectValue);
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      byte[] localByteArray = (byte[])this.d.objectValue;
      paramMessagePacker.packRawStringHeader(localByteArray.length);
      paramMessagePacker.writePayload(localByteArray);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.M();
   }
}

