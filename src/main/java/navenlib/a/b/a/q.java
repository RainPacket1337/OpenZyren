package navenlib.a.b.a;

import navenlib.a.b.g__67;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;

class q implements Iterator<Entry<g__67, g__67>> {
   private final g__67[] b;
   private int c;

   q(g__67[] var1) {
      this.b = var1;
      this.c = 0;
   }

   @Override
   public boolean hasNext() {
      return this.c < this.b.length;
   }

   public Entry<g__67, g__67> b() {
      if (this.c >= this.b.length) {
         throw new NoSuchElementException();
      } else {
         g__67 var1 = this.b[this.c];
         g__67 var2 = this.b[this.c + 1];
         SimpleImmutableEntry var3 = new SimpleImmutableEntry<>(var1, var2);
         this.c += 2;
         return var3;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public Entry<g__67, g__67> next() {
      return this.b();
   }
}

