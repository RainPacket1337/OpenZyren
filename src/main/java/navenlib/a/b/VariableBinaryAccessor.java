package navenlib.a.b;

import navenlib.a.a.MessagePacker;
import java.io.IOException;

class VariableBinaryAccessor extends VariableRawAccessor implements BinaryValue {
   final Variable d;

   VariableBinaryAccessor(Variable paramVariable) {
      super(paramVariable);
      this.d = paramVariable;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.BINARY;
   }

   @Override
   public BinaryValue asBinaryValue() {
      return this;
   }

   public ImmutableBinaryValue M() {
      return ValueFactory.b(this.asByteArray());
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      byte[] localByteArray = (byte[])this.d.objectValue;
      paramMessagePacker.packBinaryHeader(localByteArray.length);
      paramMessagePacker.writePayload(localByteArray);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.M();
   }
}

