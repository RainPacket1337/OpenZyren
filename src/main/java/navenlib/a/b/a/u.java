package navenlib.a.b.a;

import navenlib.a.b.g__67;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;

class u extends AbstractSet<Entry<g__67, g__67>> {
   private final g__67[] b;

   u(g__67[] var1) {
      this.b = var1;
   }

   @Override
   public int size() {
      return this.b.length / 2;
   }

   @Override
   public Iterator<Entry<g__67, g__67>> iterator() {
      return new q(this.b);
   }
}


