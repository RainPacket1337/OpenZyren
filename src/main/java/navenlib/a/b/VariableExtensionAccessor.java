package navenlib.a.b;

import navenlib.a.a.MessagePacker;
import java.io.IOException;

class VariableExtensionAccessor extends VariableValueAccessor implements ExtensionValue {
   final Variable a;

   VariableExtensionAccessor(Variable paramVariable) {
      super(paramVariable);
      this.a = paramVariable;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.EXTENSION;
   }

   @Override
   public ExtensionValue asExtensionValue() {
      return this;
   }

   public ImmutableExtensionValue a() {
      return (ImmutableExtensionValue)this.a.objectValue;
   }

   @Override
   public byte getType() {
      return ((ImmutableExtensionValue)this.a.objectValue).getType();
   }

   @Override
   public byte[] getData() {
      return ((ImmutableExtensionValue)this.a.objectValue).getData();
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      ((ImmutableExtensionValue)this.a.objectValue).writeTo(paramMessagePacker);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.a();
   }
}

