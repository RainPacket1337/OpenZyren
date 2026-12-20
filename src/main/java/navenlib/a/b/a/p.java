package navenlib.a.b.a;

import navenlib.a.b.g__67;
import java.util.Iterator;
import java.util.NoSuchElementException;

class p implements Iterator<g__67> {
   private g__67[] b;
   private int c;

   public p(g__67[] var1, int var2) {
      this.b = var1;
      this.c = var2;
   }

   @Override
   public boolean hasNext() {
      return this.c < this.b.length;
   }

   public g__67 b() {
      int var1 = this.c;
      if (var1 >= this.b.length) {
         throw new NoSuchElementException();
      } else {
         this.c = var1 + 2;
         return this.b[var1];
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public g__67 next() {
      return this.b();
   }
}

