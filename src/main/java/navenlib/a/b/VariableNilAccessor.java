package navenlib.a.b;

import navenlib.a.a.MessagePacker;
import java.io.IOException;

class VariableNilAccessor extends VariableValueAccessor implements NilValue {
   VariableNilAccessor(Variable paramVariable) {
      super(paramVariable);
   }

   @Override
   public ValueType getValueType() {
      return ValueType.NIL;
   }

   @Override
   public NilValue asNilValue() {
      return this;
   }

   public ImmutableNilValue b() {
      return ValueFactory.b();
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packNil();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.b();
   }
}

