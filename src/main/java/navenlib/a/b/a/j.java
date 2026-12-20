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
import navenlib.a.b.N__4e;
import navenlib.a.b.O__4f;

import navenlib.a.b.A;
import navenlib.a.b.F__46;
import navenlib.a.b.c__63;
import navenlib.a.b.g__67;
import java.io.IOException;
import java.util.Arrays;

public class j extends b implements F__46 {
   private final byte b;
   private final byte[] c;

   public j(byte var1, byte[] var2) {
      this.b = var1;
      this.c = var2;
   }

   @Override
   public c__63 e() {
      return c__63.EXTENSION;
   }

   public F__46 a() {
      return this;
   }

   public F__46 b() {
      return this;
   }

   @Override
   public byte I() {
      return this.b;
   }

   @Override
   public byte[] J() {
      return this.c;
   }

   @Override
   public void b(navenlib.a.a.j var1) throws IOException {
      var1.c(this.b, this.c.length);
      var1.b(this.c);
   }

   public boolean a(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof g__67 var2) {
         if (!var2.q()) {
            return false;
         } else {
            A var3 = var2.C();
            return this.b == var3.I() && Arrays.equals(this.c, var3.J());
         }
      } else {
         return false;
      }
   }

   public int c() {
      int var1 = 31 + this.b;

      for (byte var5 : this.c) {
         var1 = 31 * var1 + var5;
      }

      return var1;
   }

   @Override
   public String E() {
      StringBuilder var1 = new StringBuilder();
      var1.append('[');
      var1.append(Byte.toString(this.b));
      var1.append(",\"");

      for (byte var5 : this.c) {
         var1.append(Integer.toString(var5, 16));
      }

      var1.append("\"]");
      return var1.toString();
   }

   public String d() {
      StringBuilder var1 = new StringBuilder();
      var1.append('(');
      var1.append(Byte.toString(this.b));
      var1.append(",0x");

      for (byte var5 : this.c) {
         var1.append(Integer.toString(var5, 16));
      }

      var1.append(")");
      return var1.toString();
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
   public K__4b U() {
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
   public F__46 C() {
      return this.b();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.a();
   }
}



