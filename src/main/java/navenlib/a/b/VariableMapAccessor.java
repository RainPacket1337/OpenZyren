package navenlib.a.b;

import navenlib.a.a.MessagePacker;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

class VariableMapAccessor extends VariableValueAccessor implements MapValue {
   final Variable a;

   VariableMapAccessor(Variable paramVariable) {
      super(paramVariable);
      this.a = paramVariable;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.MAP;
   }

   @Override
   public MapValue asMapValue() {
      return this;
   }

   public ImmutableMapValue J() {
      return ValueFactory.c(this.getKeyValueArray());
   }

   @Override
   public int size() {
      return this.getKeyValueArray().length / 2;
   }

   @Override
   public Set<Value> keySet() {
      return this.J().keySet();
   }

   @Override
   public Set<Entry<Value, Value>> entrySet() {
      return this.J().entrySet();
   }

   @Override
   public Collection<Value> values() {
      return this.J().values();
   }

   @Override
   public Value[] getKeyValueArray() {
      return (Value[])this.a.objectValue;
   }

   @Override
   public Map<Value, Value> map() {
      return this.J().map();
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      this.J().writeTo(paramMessagePacker);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.J();
   }
}

