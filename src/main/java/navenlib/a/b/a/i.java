package navenlib.a.b.a;
import navenlib.a.b.B;
import navenlib.a.b.C__43;
import navenlib.a.b.D__44;
import navenlib.a.b.E__45;
import navenlib.a.b.F__46;
import navenlib.a.b.H__48;
import navenlib.a.b.I__49;
import navenlib.a.b.J__4a;
import navenlib.a.b.L__4c;
import navenlib.a.b.M__4d;
import navenlib.a.b.N__4e;
import navenlib.a.b.O__4f;
import navenlib.a.b.S__53;

import navenlib.a.b.G__47;
import navenlib.a.b.K__4b;
import navenlib.a.b.c__63;
import navenlib.a.b.g__67;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

public class i extends b implements G__47 {
   private final double b;

   public i(double var1) {
      this.b = var1;
   }

   @Override
   public c__63 e() {
      return c__63.FLOAT;
   }

   public i a() {
      return this;
   }

   @Override
   public K__4b u() {
      return this;
   }

   @Override
   public G__47 N() {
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
      return (long)this.b;
   }

   @Override
   public BigInteger ao() {
      return new BigDecimal(this.b).toBigInteger();
   }

   @Override
   public float ap() {
      return (float)this.b;
   }

   @Override
   public double aq() {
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
         return !var2.k() ? false : this.b == var2.w().aq();
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      long var1 = Double.doubleToLongBits(this.b);
      return (int)(var1 ^ var1 >>> 32);
   }

   @Override
   public String E() {
      return !Double.isNaN(this.b) && !Double.isInfinite(this.b) ? Double.toString(this.b) : "null";
   }

   @Override
   public String toString() {
      return Double.toString(this.b);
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
   public H__48 M() {
      return super.M();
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
   public B w() {
      return this.N();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.a();
   }
}


