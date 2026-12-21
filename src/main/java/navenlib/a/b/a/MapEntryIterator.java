package navenlib.a.b.a;

import navenlib.a.b.Value;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;

class MapEntryIterator implements Iterator<Entry<Value, Value>> {
   private final Value[] b;
   private int c;

   MapEntryIterator(Value[] paramValueArray) {
      this.b = paramValueArray;
      this.c = 0;
   }

   @Override
   public boolean hasNext() {
      return this.c < this.b.length;
   }

   public Entry<Value, Value> b() {
      if (this.c >= this.b.length) {
         throw new NoSuchElementException();
      } else {
         Value localValue = this.b[this.c];
         Value localValue2 = this.b[this.c + 1];
         SimpleImmutableEntry localSimpleImmutableEntry = new SimpleImmutableEntry<>(localValue, localValue2);
         this.c += 2;
         return localSimpleImmutableEntry;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public Entry<Value, Value> next() {
      return this.b();
   }
}

