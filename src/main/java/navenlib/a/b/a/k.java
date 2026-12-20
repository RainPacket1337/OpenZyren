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

public class k extends b implements H__48 {
   private final long b;
   private static final long c = -128L;
   private static final long d = 127L;
   private static final long e = -32768L;
   private static final long f = 32767L;
   private static final long g = -2147483648L;
   private static final long h = 2147483647L;

   public k(long var1) {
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
      return (byte)((int)this.b);
   }

   @Override
   public short al() {
      return (short)((int)this.b);
   }

   @Override
   public int am() {
      return (int)this.b;
   }

   @Override
   public long an() {
      return this.b;
   }

   @Override
   public BigInteger ao() {
      return BigInteger.valueOf(this.b);
   }

   @Override
   public float ap() {
      return (float)this.b;
   }

   @Override
   public double aq() {
      return (double)this.b;
   }

   @Override
   public boolean U() {
      return -128L <= this.b && this.b <= 127L;
   }

   @Override
   public boolean V() {
      return -32768L <= this.b && this.b <= 32767L;
   }

   @Override
   public boolean W() {
      return -2147483648L <= this.b && this.b <= 2147483647L;
   }

   @Override
   public boolean X() {
      return true;
   }

   @Override
   public navenlib.a.a.d Y() {
      return navenlib.a.b.a.g.b(this);
   }

   @Override
   public byte Z() {
      if (!this.U()) {
         throw new navenlib.a.a.v(this.b);
      } else {
         return (byte)((int)this.b);
      }
   }

   @Override
   public short aa() {
      if (!this.V()) {
         throw new navenlib.a.a.v(this.b);
      } else {
         return (short)((int)this.b);
      }
   }

   @Override
   public int ab() {
      if (!this.W()) {
         throw new navenlib.a.a.v(this.b);
      } else {
         return (int)this.b;
      }
   }

   @Override
   public long ac() {
      return this.b;
   }

   @Override
   public BigInteger ad() {
      return BigInteger.valueOf(this.b);
   }

   @Override
   public void b(navenlib.a.a.j var1) throws IOException {
      var1.c(this.b);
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
            return !var3.X() ? false : this.b == var3.an();
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return -2147483648L <= this.b && this.b <= 2147483647L ? (int)this.b : (int)(this.b ^ this.b >>> 32);
   }

   @Override
   public String E() {
      return Long.toString(this.b);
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


