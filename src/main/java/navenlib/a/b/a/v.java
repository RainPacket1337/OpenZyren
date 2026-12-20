package navenlib.a.b.a;

import navenlib.a.b.g__67;
import java.util.AbstractSet;
import java.util.Iterator;

class v extends AbstractSet<g__67> {
   private g__67[] b;

   v(g__67[] var1) {
      this.b = var1;
   }

   @Override
   public int size() {
      return this.b.length / 2;
   }

   @Override
   public Iterator<g__67> iterator() {
      return new p(this.b, 0);
   }
}


