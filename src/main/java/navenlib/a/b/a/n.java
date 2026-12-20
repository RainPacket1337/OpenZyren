package navenlib.a.b.a;
import navenlib.a.b.C__43;
import navenlib.a.b.D__44;
import navenlib.a.b.E__45;
import navenlib.a.b.G__47;
import navenlib.a.b.H__48;
import navenlib.a.b.I__49;
import navenlib.a.b.J__4a;
import navenlib.a.b.K__4b;
import navenlib.a.b.L__4c;
import navenlib.a.b.M__4d;
import navenlib.a.b.O__4f;

import navenlib.a.b.A;
import navenlib.a.b.F__46;
import navenlib.a.b.N__4e;
import navenlib.a.b.c__63;
import navenlib.a.b.f__66;
import navenlib.a.b.g__67;
import java.io.IOException;
import java.time.Instant;
import java.util.Arrays;

public class n extends b implements F__46, N__4e {
   private final Instant b;
   private byte[] c;

   public n(Instant var1) {
      this.b = var1;
   }

   @Override
   public boolean r() {
      return true;
   }

   @Override
   public byte I() {
      return -1;
   }

   @Override
   public c__63 e() {
      return c__63.EXTENSION;
   }

   public N__4e f() {
      return this;
   }

   @Override
   public F__46 C() {
      return this;
   }

   @Override
   public N__4e T() {
      return this;
   }

   @Override
   public byte[] J() {
      if (this.c == null) {
         long var1 = this.a();
         int var3 = this.b();
         byte[] var4;
         if (var1 >>> 34 == 0L) {
            long var5 = (long)var3 << 34 | var1;
            if ((var5 & -4294967296L) == 0L) {
               var4 = new byte[4];
               navenlib.a.a.b.k.b(var4).c(0, (int)var1);
            } else {
               var4 = new byte[8];
               navenlib.a.a.b.k.b(var4).b(0, var5);
            }
         } else {
            var4 = new byte[12];
            navenlib.a.a.b.k var7 = navenlib.a.a.b.k.b(var4);
            var7.c(0, var3);
            var7.b(4, var1);
         }

         this.c = var4;
      }

      return this.c;
   }

   @Override
   public long a() {
      return this.b.getEpochSecond();
   }

   @Override
   public int b() {
      return this.b.getNano();
   }

   @Override
   public long c() {
      return this.b.toEpochMilli();
   }

   @Override
   public Instant d() {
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
         if (!var2.q()) {
            return false;
         } else {
            A var3 = var2.C();
            return var3 instanceof f__66 var4 ? this.b.equals(var4.d()) : -1 == var3.I() && Arrays.equals(this.J(), var3.J());
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = -1;
      var1 *= 31;
      return this.b.hashCode();
   }

   @Override
   public String E() {
      return "\"" + this.d().toString() + "\"";
   }

   @Override
   public String toString() {
      return this.d().toString();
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
   public H__48 M() {
      return super.M();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public K__4b u() {
      return super.u();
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
   public f__66 D() {
      return this.T();
   }
}


