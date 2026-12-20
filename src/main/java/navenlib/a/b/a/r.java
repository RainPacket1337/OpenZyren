package navenlib.a.b.a;

import navenlib.a.b.g__67;
import java.util.AbstractCollection;
import java.util.Iterator;

class r extends AbstractCollection<g__67> {
   private g__67[] b;

   r(g__67[] var1) {
      this.b = var1;
   }

   @Override
   public int size() {
      return this.b.length / 2;
   }

   @Override
   public Iterator<g__67> iterator() {
      return new p(this.b, 1);
   }
}


