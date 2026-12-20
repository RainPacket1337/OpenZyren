package navenlib.a.b.a;
import navenlib.a.b.D__44;
import navenlib.a.b.E__45;
import navenlib.a.b.F__46;
import navenlib.a.b.G__47;
import navenlib.a.b.H__48;
import navenlib.a.b.I__49;
import navenlib.a.b.J__4a;
import navenlib.a.b.K__4b;
import navenlib.a.b.L__4c;
import navenlib.a.b.M__4d;
import navenlib.a.b.N__4e;
import navenlib.a.b.O__4f;

import navenlib.a.b.C__43;
import navenlib.a.b.c__63;
import navenlib.a.b.g__67;
import navenlib.a.b.x;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class f extends b implements C__43 {
   private static final f b = new f(new g__67[0]);
   private final g__67[] c;

   public static C__43 a() {
      return b;
   }

   public f(g__67[] var1) {
      this.c = var1;
   }

   @Override
   public c__63 e() {
      return c__63.ARRAY;
   }

   public C__43 H() {
      return this;
   }

   @Override
   public C__43 O() {
      return this;
   }

   @Override
   public int F() {
      return this.c.length;
   }

   @Override
   public g__67 b(int var1) {
      return this.c[var1];
   }

   @Override
   public g__67 c(int var1) {
      return (g__67)(var1 < this.c.length && var1 >= 0 ? this.c[var1] : m.b());
   }

   @Override
   public Iterator<g__67> iterator() {
      return new o(this.c);
   }

   @Override
   public List<g__67> G() {
      return new s(this.c);
   }

   @Override
   public void b(navenlib.a.a.j var1) throws IOException {
      var1.f(this.c.length);

      for (int var2 = 0; var2 < this.c.length; var2++) {
         this.c[var2].b(var1);
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof g__67 var2)) {
         return false;
      } else if (var2 instanceof f var3) {
         return Arrays.equals(this.c, var3.c);
      } else if (!var2.o()) {
         return false;
      } else {
         x var4 = var2.A();
         if (this.F() != var4.F()) {
            return false;
         } else {
            Iterator var5 = var4.iterator();

            for (int var6 = 0; var6 < this.c.length; var6++) {
               if (!var5.hasNext() || !this.c[var6].equals(var5.next())) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   @Override
   public int hashCode() {
      int var1 = 1;

      for (int var2 = 0; var2 < this.c.length; var2++) {
         g__67 var3 = this.c[var2];
         var1 = 31 * var1 + var3.hashCode();
      }

      return var1;
   }

   @Override
   public String E() {
      if (this.c.length == 0) {
         return "[]";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("[");
         var1.append(this.c[0].E());

         for (int var2 = 1; var2 < this.c.length; var2++) {
            var1.append(",");
            var1.append(this.c[var2].E());
         }

         var1.append("]");
         return var1.toString();
      }
   }

   @Override
   public String toString() {
      if (this.c.length == 0) {
         return "[]";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("[");
         b(var1, this.c[0]);

         for (int var2 = 1; var2 < this.c.length; var2++) {
            var1.append(",");
            b(var1, this.c[var2]);
         }

         var1.append("]");
         return var1.toString();
      }
   }

   private static void b(StringBuilder var0, g__67 var1) {
      if (var1.l()) {
         var0.append(var1.E());
      } else {
         var0.append(var1.toString());
      }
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
   public x A() {
      return this.O();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.H();
   }
}


