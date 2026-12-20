package navenlib.a.b.a;
import navenlib.a.b.C__43;
import navenlib.a.b.D__44;
import navenlib.a.b.E__45;
import navenlib.a.b.F__46;
import navenlib.a.b.G__47;
import navenlib.a.b.H__48;
import navenlib.a.b.J__4a;
import navenlib.a.b.K__4b;
import navenlib.a.b.L__4c;
import navenlib.a.b.M__4d;
import navenlib.a.b.N__4e;
import navenlib.a.b.O__4f;

import navenlib.a.b.I__49;
import navenlib.a.b.Q__51;
import navenlib.a.b.c__63;
import navenlib.a.b.g__67;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class l extends b implements I__49 {
   private static final l b = new l(new g__67[0]);
   private final g__67[] c;

   public static I__49 J() {
      return b;
   }

   public l(g__67[] var1) {
      this.c = var1;
   }

   @Override
   public c__63 e() {
      return c__63.MAP;
   }

   public I__49 ak() {
      return this;
   }

   @Override
   public I__49 P() {
      return this;
   }

   @Override
   public g__67[] aj() {
      return Arrays.copyOf(this.c, this.c.length);
   }

   @Override
   public int ae() {
      return this.c.length / 2;
   }

   @Override
   public Set<g__67> af() {
      return new v(this.c);
   }

   @Override
   public Set<Entry<g__67, g__67>> ag() {
      return new u(this.c);
   }

   @Override
   public Collection<g__67> ah() {
      return new r(this.c);
   }

   @Override
   public Map<g__67, g__67> ai() {
      return new t(this.c);
   }

   @Override
   public void b(navenlib.a.a.j var1) throws IOException {
      var1.g(this.c.length / 2);

      for (int var2 = 0; var2 < this.c.length; var2++) {
         this.c[var2].b(var1);
      }
   }

   public boolean a(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof g__67 var2) {
         if (!var2.p()) {
            return false;
         } else {
            Q__51 var3 = var2.B();
            return this.ai().equals(var3.ai());
         }
      } else {
         return false;
      }
   }

   public int al() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.c.length; var2 += 2) {
         var1 += this.c[var2].hashCode() ^ this.c[var2 + 1].hashCode();
      }

      return var1;
   }

   @Override
   public String E() {
      if (this.c.length == 0) {
         return "{}";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("{");
         b(var1, this.c[0]);
         var1.append(":");
         var1.append(this.c[1].E());

         for (int var2 = 2; var2 < this.c.length; var2 += 2) {
            var1.append(",");
            b(var1, this.c[var2]);
            var1.append(":");
            var1.append(this.c[var2 + 1].E());
         }

         var1.append("}");
         return var1.toString();
      }
   }

   private static void b(StringBuilder var0, g__67 var1) {
      if (var1.l()) {
         var0.append(var1.E());
      } else {
         e.b(var0, var1.toString());
      }
   }

   public String am() {
      if (this.c.length == 0) {
         return "{}";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("{");
         c(var1, this.c[0]);
         var1.append(":");
         c(var1, this.c[1]);

         for (int var2 = 2; var2 < this.c.length; var2 += 2) {
            var1.append(",");
            c(var1, this.c[var2]);
            var1.append(":");
            c(var1, this.c[var2 + 1]);
         }

         var1.append("}");
         return var1.toString();
      }
   }

   private static void c(StringBuilder var0, g__67 var1) {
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
   public F__46 an() {
      return super.C();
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
   public K__4b ao() {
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
   public Q__51 B() {
      return this.P();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public O__4f f() {
      return this.ak();
   }
}



