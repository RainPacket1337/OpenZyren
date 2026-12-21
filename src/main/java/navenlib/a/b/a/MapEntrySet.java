package navenlib.a.b.a;

import navenlib.a.b.Value;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;

class MapEntrySet extends AbstractSet<Entry<Value, Value>> {
   private final Value[] b;

   MapEntrySet(Value[] paramValueArray) {
      this.b = paramValueArray;
   }

   @Override
   public int size() {
      return this.b.length / 2;
   }

   @Override
   public Iterator<Entry<Value, Value>> iterator() {
      return new MapEntryIterator(this.b);
   }
}


