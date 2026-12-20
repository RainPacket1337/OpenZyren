package navenlib.a.b;

import navenlib.a.a.j;
import java.io.IOException;

class q__71 extends o__6f implements e__65 {
   final j__6a d;

   q__71(j__6a var1) {
      super(var1);
      this.d = var1;
   }

   @Override
   public c__63 e() {
      return c__63.STRING;
   }

   @Override
   public e__65 z() {
      return this;
   }

   public M__4d M() {
      return h__68.c((byte[])this.d.o);
   }

   @Override
   public void b(j var1) throws IOException {
      byte[] var2 = (byte[])this.d.o;
      var1.i(var2.length);
      var1.b(var2);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.M();
   }
}

