package navenlib.a.b.a;

import navenlib.a.b.g__67;
import java.util.AbstractList;

class s extends AbstractList<g__67> {
   private final g__67[] b;

   public s(g__67[] var1) {
      this.b = var1;
   }

   public g__67 b(int var1) {
      return this.b[var1];
   }

   @Override
   public int size() {
      return this.b.length;
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public g__67 get(int var1) {
      return this.b(var1);
   }
}

