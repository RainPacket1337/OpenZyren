package navenlib.a.b.a;

import navenlib.a.b.Value;
import java.util.AbstractList;

class ArrayValueList extends AbstractList<Value> {
   private final Value[] b;

   public ArrayValueList(Value[] paramValueArray) {
      this.b = paramValueArray;
   }

   public Value b(int paramInt) {
      return this.b[paramInt];
   }

   @Override
   public int size() {
      return this.b.length;
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public Value get(int paramInt) {
      return this.b(paramInt);
   }
}

