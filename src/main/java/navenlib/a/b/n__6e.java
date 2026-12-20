package navenlib.a.b;

import navenlib.a.a.d;
import navenlib.a.a.j;
import navenlib.a.b.a.g;
import java.io.IOException;
import java.math.BigInteger;

class n__6e extends l__6c implements P__50 {
   final j__6a d;

   n__6e(j__6a var1) {
      super(var1);
      this.d = var1;
   }

   @Override
   public c__63 e() {
      return c__63.INTEGER;
   }

   @Override
   public P__50 v() {
      return this;
   }

   public H__48 M() {
      return this.d.l == d__64.BIG_INTEGER ? h__68.b((BigInteger)this.d.o) : h__68.b(this.d.m);
   }

   @Override
   public boolean U() {
      return this.d.l == d__64.BIG_INTEGER ? false : -128L <= this.d.m && this.d.m <= 127L;
   }

   @Override
   public boolean V() {
      return this.d.l == d__64.BIG_INTEGER ? false : -32768L <= this.d.m && this.d.m <= 32767L;
   }

   @Override
   public boolean W() {
      return this.d.l == d__64.BIG_INTEGER ? false : -2147483648L <= this.d.m && this.d.m <= 2147483647L;
   }

   @Override
   public boolean X() {
      return this.d.l != d__64.BIG_INTEGER;
   }

   @Override
   public d Y() {
      return g.b(this);
   }

   @Override
   public byte Z() {
      if (!this.U()) {
         throw new navenlib.a.a.v(this.d.m);
      } else {
         return (byte)((int)this.d.m);
      }
   }

   @Override
   public short aa() {
      if (!this.U()) {
         throw new navenlib.a.a.v(this.d.m);
      } else {
         return (short)((int)this.d.m);
      }
   }

   @Override
   public int ab() {
      if (!this.W()) {
         throw new navenlib.a.a.v(this.d.m);
      } else {
         return (int)this.d.m;
      }
   }

   @Override
   public long ac() {
      if (!this.X()) {
         throw new navenlib.a.a.v(this.d.m);
      } else {
         return this.d.m;
      }
   }

   @Override
   public BigInteger ad() {
      return this.d.l == d__64.BIG_INTEGER ? (BigInteger)this.d.o : BigInteger.valueOf(this.d.m);
   }

   @Override
   public void b(j var1) throws IOException {
      if (this.d.l == d__64.BIG_INTEGER) {
         var1.b((BigInteger)this.d.o);
      } else {
         var1.c(this.d.m);
      }
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.M();
   }
}

