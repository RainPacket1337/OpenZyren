package navenlib.a.b.a;

import navenlib.a.b.Value;
import java.util.AbstractCollection;
import java.util.Iterator;

class MapValueCollection extends AbstractCollection<Value> {
   private Value[] b;

   MapValueCollection(Value[] paramValueArray) {
      this.b = paramValueArray;
   }

   @Override
   public int size() {
      return this.b.length / 2;
   }

   @Override
   public Iterator<Value> iterator() {
      return new MapKeyIterator(this.b, 1);
   }
}


