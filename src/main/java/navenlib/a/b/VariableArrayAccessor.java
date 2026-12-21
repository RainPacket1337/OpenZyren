package navenlib.a.b;

import navenlib.a.a.MessagePacker;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

class VariableArrayAccessor extends VariableValueAccessor implements ArrayValue {
   final Variable a;

   VariableArrayAccessor(Variable paramVariable) {
      super(paramVariable);
      this.a = paramVariable;
   }

   @Override
   public ValueType getValueType() {
      return ValueType.ARRAY;
   }

   @Override
   public ArrayValue asArrayValue() {
      return this;
   }

   public ImmutableArrayValue a() {
      return ValueFactory.b(this.H());
   }

   @Override
   public int size() {
      return this.H().length;
   }

   @Override
   public Value get(int paramInt) {
      return this.H()[paramInt];
   }

   @Override
   public Value getOrNilValue(int paramInt) {
      Value[] localValueArray = this.H();
      return (Value)(localValueArray.length < paramInt && paramInt >= 0 ? ValueFactory.b() : localValueArray[paramInt]);
   }

   @Override
   public Iterator<Value> iterator() {
      return this.list().iterator();
   }

   @Override
   public List<Value> list() {
      return Arrays.asList(this.H());
   }

   public Value[] H() {
      return (Value[])this.a.objectValue;
   }

   @Override
   public void writeTo(MessagePacker paramMessagePacker) throws IOException {
      this.a().writeTo(paramMessagePacker);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableValue immutableValue() {
      return this.a();
   }
}

