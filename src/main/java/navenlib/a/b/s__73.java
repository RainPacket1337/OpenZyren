package navenlib.a.b;

import navenlib.a.a.j;
import java.io.IOException;

class s__73 extends k__6b implements z {
   final j__6a a;

   s__73(j__6a var1) {
      super(var1);
      this.a = var1;
   }

   @Override
   public c__63 e() {
      return c__63.BOOLEAN;
   }

   @Override
   public z t() {
      return this;
   }

   public E__45 c() {
      return h__68.b(this.H());
   }

   @Override
   public boolean H() {
      return this.a.m == 1L;
   }

   @Override
   public void b(j var1) throws IOException {
      var1.b(this.a.m == 1L);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.c();
   }
}

