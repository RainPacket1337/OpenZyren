package navenlib.a.b;

import navenlib.a.a.j;
import java.io.IOException;

class p__70 extends o__6f implements y {
   final j__6a d;

   p__70(j__6a var1) {
      super(var1);
      this.d = var1;
   }

   @Override
   public c__63 e() {
      return c__63.BINARY;
   }

   @Override
   public y y() {
      return this;
   }

   public D__44 M() {
      return h__68.b(this.ar());
   }

   @Override
   public void b(j var1) throws IOException {
      byte[] var2 = (byte[])this.d.o;
      var1.h(var2.length);
      var1.b(var2);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.M();
   }
}

