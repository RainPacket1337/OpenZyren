package navenlib.a.b.a;

import navenlib.a.b.g__67;
import java.util.AbstractMap;
import java.util.Set;
import java.util.Map.Entry;

class t extends AbstractMap<g__67, g__67> {
   private final g__67[] b;

   public t(g__67[] var1) {
      this.b = var1;
   }

   @Override
   public Set<Entry<g__67, g__67>> entrySet() {
      return new u(this.b);
   }
}


