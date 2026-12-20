package navenlib.a.b.a;
import navenlib.a.b.C__43;
import navenlib.a.b.D__44;
import navenlib.a.b.E__45;
import navenlib.a.b.F__46;
import navenlib.a.b.G__47;
import navenlib.a.b.I__49;
import navenlib.a.b.J__4a;
import navenlib.a.b.L__4c;
import navenlib.a.b.M__4d;
import navenlib.a.b.N__4e;
import navenlib.a.b.O__4f;
import navenlib.a.b.S__53;

import navenlib.a.b.H__48;
import navenlib.a.b.K__4b;
import navenlib.a.b.P__50;
import navenlib.a.b.c__63;
import navenlib.a.b.g__67;
import java.io.IOException;
import java.math.BigInteger;

public class g extends b implements H__48 {
   private final BigInteger b;
   private static final BigInteger c = BigInteger.valueOf(-128L);
   private static final BigInteger d = BigInteger.valueOf(127L);
   private static final BigInteger e = BigInteger.valueOf(-32768L);
   private static final BigInteger f = BigInteger.valueOf(32767L);
   private static final BigInteger g = BigInteger.valueOf(-2147483648L);
   private static final BigInteger h = BigInteger.valueOf(2147483647L);
   private static final BigInteger i = BigInteger.valueOf(Long.MIN_VALUE);
   private static final BigInteger j = BigInteger.valueOf(Long.MAX_VALUE);

   public static navenlib.a.a.d b(P__50 var0) {
      if (var0.U()) {
         return navenlib.a.a.d.INT8;
      } else if (var0.V()) {
         return navenlib.a.a.d.INT16;
      } else if (var0.W()) {
         return navenlib.a.a.d.INT32;
      } else {
         return var0.X() ? navenlib.a.a.d.INT64 : navenlib.a.a.d.UINT64;
      }
   }

   public g(BigInteger var1) {
      this.b = var1;
   }

   @Override
   public c__63 e() {
      return c__63.INTEGER;
   }

   public H__48 ar() {
      return this;
   }

   @Override
   public K__4b u() {
      return this;
   }

   @Override
   public H__48 M() {
      return this;
   }

   @Override
   public byte ak() {
      return this.b.byteValue();
   }

   @Override
   public short al() {
      return this.b.shortValue();
   }

   @Override
   public int am() {
      return this.b.intValue();
   }

   @Override
   public long an() {
      return this.b.longValue();
   }

   @Override
   public BigInteger ao() {
      return this.b;
   }

   @Override
   public float ap() {
      return this.b.floatValue();
   }

   @Override
   public double aq() {
      return this.b.doubleValue();
   }

   @Override
   public boolean U() {
      return 0 <= this.b.compareTo(c) && this.b.compareTo(d) <= 0;
   }

   @Override
   public boolean V() {
      return 0 <= this.b.compareTo(e) && this.b.compareTo(f) <= 0;
   }

   @Override
   public boolean W() {
      return 0 <= this.b.compareTo(g) && this.b.compareTo(h) <= 0;
   }

   @Override
   public boolean X() {
      return 0 <= this.b.compareTo(i) && this.b.compareTo(j) <= 0;
   }

   @Override
   public navenlib.a.a.d Y() {
      return b(this);
   }

   @Override
   public byte Z() {
      if (!this.U()) {
         throw new navenlib.a.a.v(this.b);
      } else {
         return this.b.byteValue();
      }
   }

   @Override
   public short aa() {
      if (!this.V()) {
         throw new navenlib.a.a.v(this.b);
      } else {
         return this.b.shortValue();
      }
   }

   @Override
   public int ab() {
      if (!this.W()) {
         throw new navenlib.a.a.v(this.b);
      } else {
         return this.b.intValue();
      }
   }

   @Override
   public long ac() {
      if (!this.X()) {
         throw new navenlib.a.a.v(this.b);
      } else {
         return this.b.longValue();
      }
   }

   @Override
   public BigInteger ad() {
      return this.b;
   }

   @Override
   public void b(navenlib.a.a.j var1) throws IOException {
      var1.b(this.b);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof g__67 var2) {
         if (!var2.j()) {
            return false;
         } else {
            P__50 var3 = var2.v();
            return this.b.equals(var3.ao());
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      if (g.compareTo(this.b) <= 0 && this.b.compareTo(h) <= 0) {
         return (int)this.b.longValue();
      } else if (i.compareTo(this.b) <= 0 && this.b.compareTo(j) <= 0) {
         long var1 = this.b.longValue();
         return (int)(var1 ^ var1 >>> 32);
      } else {
         return this.b.hashCode();
      }
   }

   @Override
   public String E() {
      return this.b.toString();
   }

   @Override
   public String toString() {
      return this.E();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public N__4e T() {
      return super.T();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public F__46 C() {
      return super.C();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public I__49 P() {
      return super.P();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public C__43 O() {
      return super.O();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public M__4d S() {
      return super.S();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public D__44 R() {
      return super.R();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public L__4c Q() {
      return super.Q();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public G__47 N() {
      return super.N();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public E__45 L() {
      return super.L();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public J__4a K() {
      return super.K();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean r() {
      return super.r();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean q() {
      return super.q();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean p() {
      return super.p();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean o() {
      return super.o();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean n() {
      return super.n();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean m() {
      return super.m();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean l() {
      return super.l();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean k() {
      return super.k();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean j() {
      return super.j();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean i() {
      return super.i();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean h() {
      return super.h();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean g() {
      return super.g();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public P__50 v() {
      return this.M();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.ar();
   }
}


