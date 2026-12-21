package navenlib.a.b.a;

import navenlib.a.b.Value;
import java.util.Iterator;
import java.util.NoSuchElementException;

class MapKeyIterator implements Iterator<Value> {
   private Value[] b;
   private int c;

   public MapKeyIterator(Value[] paramValueArray, int paramInt) {
      this.b = paramValueArray;
      this.c = paramInt;
   }

   @Override
   public boolean hasNext() {
      return this.c < this.b.length;
   }

   public Value b() {
      int localInt = this.c;
      if (localInt >= this.b.length) {
         throw new NoSuchElementException();
      } else {
         this.c = localInt + 2;
         return this.b[localInt];
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public Value next() {
      return this.b();
   }
}

