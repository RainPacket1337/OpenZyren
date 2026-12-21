package navenlib.a.b.a;

import navenlib.a.b.Value;
import java.util.Iterator;
import java.util.NoSuchElementException;

class ArrayValueIterator implements Iterator<Value> {
   private final Value[] b;
   private int c;

   public ArrayValueIterator(Value[] paramValueArray) {
      this.b = paramValueArray;
      this.c = 0;
   }

   @Override
   public boolean hasNext() {
      return this.c != this.b.length;
   }

   public Value b() {
      int localInt = this.c;
      if (localInt >= this.b.length) {
         throw new NoSuchElementException();
      } else {
         this.c = localInt + 1;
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

