package navenlib.a.b;

import navenlib.a.a.MessagePacker;
import java.io.IOException;

class VariableFloatAccessor extends VariableNumberAccessor implements FloatValue {
   final Variable d;

   VariableFloatAccessor(Variable paramVariable) {
      super(paramVariable);
      this.d = paramVariable;
   }

   @Override
   public FloatValue asFloatValue() {
      return this;
   }

   public ImmutableFloatValue b() {
      return ValueFactory.b(this.d.doubleValue);
   }

   @Override
   public ValueType getValueType() {
      return ValueType.FLOAT;
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packDouble(this.d.doubleValue);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.b();
   }
}

