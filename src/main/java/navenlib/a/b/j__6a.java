package navenlib.a.b;

import navenlib.a.a.f;
import navenlib.a.a.j;
import java.io.IOException;
import java.math.BigInteger;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class j__6a implements g__67 {
   private final v b = new v(this);
   private final s__73 c = new s__73(this);
   private final n__6e d = new n__6e(this);
   private final m__6d e = new m__6d(this);
   private final p__70 f = new p__70(this);
   private final q__71 g = new q__71(this);
   private final r__72 h = new r__72(this);
   private final u i = new u(this);
   private final t__74 j = new t__74(this);
   private final w k = new w(this);
   d__64 l;
   long m;
   double n;
   Object o;
   private k__6b p;
   private static final BigInteger q = BigInteger.valueOf(Long.MIN_VALUE);
   private static final BigInteger r = BigInteger.valueOf(Long.MAX_VALUE);
   private static final long s = -128L;
   private static final long t = 127L;
   private static final long u = -32768L;
   private static final long v = 32767L;
   private static final long w = -2147483648L;
   private static final long x = 2147483647L;

   public j__6a() {
      this.b();
   }

   public j__6a b() {
      this.l = d__64.NULL;
      this.p = this.b;
      return this;
   }

   public j__6a b(boolean var1) {
      this.l = d__64.BOOLEAN;
      this.p = this.c;
      this.m = var1 ? 1L : 0L;
      return this;
   }

   public j__6a b(long var1) {
      this.l = d__64.LONG;
      this.p = this.d;
      this.m = var1;
      return this;
   }

   public j__6a b(BigInteger var1) {
      if (0 <= var1.compareTo(q) && var1.compareTo(r) <= 0) {
         this.l = d__64.LONG;
         this.p = this.d;
         this.m = var1.longValue();
      } else {
         this.l = d__64.BIG_INTEGER;
         this.p = this.d;
         this.o = var1;
      }

      return this;
   }

   public j__6a b(double var1) {
      this.l = d__64.DOUBLE;
      this.p = this.e;
      this.n = var1;
      this.m = (long)var1;
      return this;
   }

   public j__6a b(float var1) {
      this.l = d__64.DOUBLE;
      this.p = this.e;
      this.m = (long)var1;
      return this;
   }

   public j__6a b(byte[] var1) {
      this.l = d__64.BYTE_ARRAY;
      this.p = this.f;
      this.o = var1;
      return this;
   }

   public j__6a b(String var1) {
      return this.c(var1.getBytes(navenlib.a.a.f.b));
   }

   public j__6a c(byte[] var1) {
      this.l = d__64.RAW_STRING;
      this.p = this.g;
      this.o = var1;
      return this;
   }

   public j__6a b(List<g__67> var1) {
      this.l = d__64.LIST;
      this.p = this.h;
      this.o = var1.toArray(new g__67[var1.size()]);
      return this;
   }

   public j__6a b(g__67[] var1) {
      this.l = d__64.LIST;
      this.p = this.h;
      this.o = var1;
      return this;
   }

   public j__6a b(Map<g__67, g__67> var1) {
      this.l = d__64.MAP;
      this.p = this.i;
      g__67[] var2 = new g__67[var1.size() * 2];
      Iterator var3 = var1.entrySet().iterator();

      for (int var4 = 0; var3.hasNext(); var4++) {
         Entry var5 = (Entry)var3.next();
         var2[var4] = (g__67)var5.getKey();
         var2[var4] = (g__67)var5.getValue();
         var4++;
      }

      this.o = var2;
      return this;
   }

   public j__6a c(g__67[] var1) {
      this.l = d__64.MAP;
      this.p = this.i;
      this.o = var1;
      return this;
   }

   public j__6a b(byte var1, byte[] var2) {
      this.l = d__64.EXTENSION;
      this.p = this.j;
      this.o = h__68.b(var1, var2);
      return this;
   }

   public j__6a b(Instant var1) {
      this.l = d__64.TIMESTAMP;
      this.p = this.k;
      this.o = h__68.b(var1);
      return this;
   }

   @Override
   public O__4f f() {
      return this.p.f();
   }

   @Override
   public void b(j var1) throws IOException {
      this.p.b(var1);
   }

   @Override
   public int hashCode() {
      return this.f().hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return this.f().equals(var1);
   }

   @Override
   public String E() {
      return this.f().E();
   }

   @Override
   public String toString() {
      return this.f().toString();
   }

   @Override
   public c__63 e() {
      return this.l.b();
   }

   @Override
   public boolean g() {
      return this.e().b();
   }

   @Override
   public boolean h() {
      return this.e().c();
   }

   @Override
   public boolean i() {
      return this.e().d();
   }

   @Override
   public boolean j() {
      return this.e().e();
   }

   @Override
   public boolean k() {
      return this.e().f();
   }

   @Override
   public boolean l() {
      return this.e().g();
   }

   @Override
   public boolean m() {
      return this.e().i();
   }

   @Override
   public boolean n() {
      return this.e().h();
   }

   @Override
   public boolean o() {
      return this.e().j();
   }

   @Override
   public boolean p() {
      return this.e().k();
   }

   @Override
   public boolean q() {
      return this.e().l();
   }

   @Override
   public boolean r() {
      return this.l == d__64.TIMESTAMP;
   }

   @Override
   public R__52 s() {
      if (!this.g()) {
         throw new navenlib.a.a.w();
      } else {
         return (R__52)this.p;
      }
   }

   @Override
   public z t() {
      if (!this.h()) {
         throw new navenlib.a.a.w();
      } else {
         return (z)this.p;
      }
   }

   @Override
   public S__53 u() {
      if (!this.i()) {
         throw new navenlib.a.a.w();
      } else {
         return (S__53)this.p;
      }
   }

   @Override
   public P__50 v() {
      if (!this.j()) {
         throw new navenlib.a.a.w();
      } else {
         return (P__50)this.p;
      }
   }

   @Override
   public B w() {
      if (!this.k()) {
         throw new navenlib.a.a.w();
      } else {
         return (B)this.p;
      }
   }

   @Override
   public T__54 x() {
      if (!this.l()) {
         throw new navenlib.a.a.w();
      } else {
         return (T__54)this.p;
      }
   }

   @Override
   public y y() {
      if (!this.m()) {
         throw new navenlib.a.a.w();
      } else {
         return (y)this.p;
      }
   }

   @Override
   public e__65 z() {
      if (!this.n()) {
         throw new navenlib.a.a.w();
      } else {
         return (e__65)this.p;
      }
   }

   @Override
   public x A() {
      if (!this.o()) {
         throw new navenlib.a.a.w();
      } else {
         return (x)this.p;
      }
   }

   @Override
   public Q__51 B() {
      if (!this.p()) {
         throw new navenlib.a.a.w();
      } else {
         return (Q__51)this.p;
      }
   }

   @Override
   public A C() {
      if (!this.q()) {
         throw new navenlib.a.a.w();
      } else {
         return (A)this.p;
      }
   }

   @Override
   public f__66 D() {
      if (!this.r()) {
         throw new navenlib.a.a.w();
      } else {
         return (f__66)this.p;
      }
   }
}



