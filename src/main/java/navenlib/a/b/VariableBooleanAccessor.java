package navenlib.a.b;

import navenlib.a.a.MessagePacker;
import java.io.IOException;

class VariableBooleanAccessor extends VariableValueAccessor implements BooleanValue {
   final Variable a;

   VariableBooleanAccessor(Variable paramVariable) {
      super(paramVariable);
      this.a = paramVariable;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.BOOLEAN;
   }

   @Override
   public BooleanValue asBooleanValue() {
      return this;
   }

   public ImmutableBooleanValue c() {
      return ValueFactory.b(this.getBoolean());
   }

   @Override
   public boolean getBoolean() {
      return this.a.longValue == 1L;
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      paramMessagePacker.packBoolean(this.a.longValue == 1L);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.c();
   }
}

