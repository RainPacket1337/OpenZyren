package navenlib.a.b.a;

import navenlib.a.b.Value;
import java.util.AbstractSet;
import java.util.Iterator;

class MapKeySet extends AbstractSet<Value> {
   private Value[] b;

   MapKeySet(Value[] paramValueArray) {
      this.b = paramValueArray;
   }

   @Override
   public int size() {
      return this.b.length / 2;
   }

   @Override
   public Iterator<Value> iterator() {
      return new MapKeyIterator(this.b, 0);
   }
}


