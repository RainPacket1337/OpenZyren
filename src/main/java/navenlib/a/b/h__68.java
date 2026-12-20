package navenlib.a.b;

import navenlib.a.b.a.d;
import navenlib.a.b.a.e;
import navenlib.a.b.a.f;
import navenlib.a.b.a.g;
import navenlib.a.b.a.h;
import navenlib.a.b.a.i;
import navenlib.a.b.a.j;
import navenlib.a.b.a.k;
import navenlib.a.b.a.l;
import navenlib.a.b.a.m;
import navenlib.a.b.a.n;
import java.math.BigInteger;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;

public final class h__68 {
   private h__68() {
   }

   public static J__4a b() {
      return m.b();
   }

   public static E__45 b(boolean var0) {
      return var0 ? h.b : h.c;
   }

   public static H__48 b(byte var0) {
      return new k((long)var0);
   }

   public static H__48 b(short var0) {
      return new k((long)var0);
   }

   public static H__48 b(int var0) {
      return new k((long)var0);
   }

   public static H__48 b(long var0) {
      return new k(var0);
   }

   public static H__48 b(BigInteger var0) {
      return new g(var0);
   }

   public static G__47 b(float var0) {
      return new i((double)var0);
   }

   public static G__47 b(double var0) {
      return new i(var0);
   }

   public static D__44 b(byte[] var0) {
      return b(var0, false);
   }

   public static D__44 b(byte[] var0, boolean var1) {
      return var1 ? new d(var0) : new d(Arrays.copyOf(var0, var0.length));
   }

   public static D__44 b(byte[] var0, int var1, int var2) {
      return b(var0, var1, var2, false);
   }

   public static D__44 b(byte[] var0, int var1, int var2, boolean var3) {
      return var3 && var1 == 0 && var2 == var0.length ? new d(var0) : new d(Arrays.copyOfRange(var0, var1, var2));
   }

   public static M__4d b(String var0) {
      return new e(var0);
   }

   public static M__4d c(byte[] var0) {
      return new e(var0);
   }

   public static M__4d c(byte[] var0, boolean var1) {
      return var1 ? new e(var0) : new e(Arrays.copyOf(var0, var0.length));
   }

   public static M__4d c(byte[] var0, int var1, int var2) {
      return c(var0, var1, var2, false);
   }

   public static M__4d c(byte[] var0, int var1, int var2, boolean var3) {
      return var3 && var1 == 0 && var2 == var0.length ? new e(var0) : new e(Arrays.copyOfRange(var0, var1, var2));
   }

   public static C__43 b(List<? extends g__67> var0) {
      if (var0.isEmpty()) {
         return f.a();
      } else {
         g__67[] var1 = var0.toArray(new g__67[var0.size()]);
         return new f(var1);
      }
   }

   public static C__43 b(g__67... var0) {
      return (C__43)(var0.length == 0 ? f.a() : new f(Arrays.copyOf(var0, var0.length)));
   }

   public static C__43 b(g__67[] var0, boolean var1) {
      if (var0.length == 0) {
         return f.a();
      } else {
         return var1 ? new f(var0) : new f(Arrays.copyOf(var0, var0.length));
      }
   }

   public static C__43 c() {
      return f.a();
   }

   public static <K extends g__67, V extends g__67> I__49 b(Map<K, V> var0) {
      g__67[] var1 = new g__67[var0.size() * 2];
      int var2 = 0;

      for (Entry var4 : var0.entrySet()) {
         var1[var2] = (g__67)var4.getKey();
         var2++;
         var1[var2] = (g__67)var4.getValue();
         var2++;
      }

      return new l(var1);
   }

   public static I__49 c(g__67... var0) {
      return (I__49)(var0.length == 0 ? l.J() : new l(Arrays.copyOf(var0, var0.length)));
   }

   public static I__49 c(g__67[] var0, boolean var1) {
      if (var0.length == 0) {
         return l.J();
      } else {
         return var1 ? new l(var0) : new l(Arrays.copyOf(var0, var0.length));
      }
   }

   public static I__49 d() {
      return l.J();
   }

   @SafeVarargs
   public static Q__51 b(Entry<? extends g__67, ? extends g__67>... var0) {
      g__67[] var1 = new g__67[var0.length * 2];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2 * 2] = (g__67)var0[var2].getKey();
         var1[var2 * 2 + 1] = (g__67)var0[var2].getValue();
      }

      return c(var1, true);
   }

   public static i__69 e() {
      return new i__69();
   }

   public static Entry<g__67, g__67> b(g__67 var0, g__67 var1) {
      return new SimpleEntry<>(var0, var1);
   }

   public static F__46 b(byte var0, byte[] var1) {
      return new j(var0, var1);
   }

   public static N__4e b(Instant var0) {
      return new n(var0);
   }

   public static N__4e c(long var0) {
      return b(Instant.ofEpochMilli(var0));
   }

   public static N__4e b(long var0, int var2) {
      return b(Instant.ofEpochSecond(var0, (long)var2));
   }
}


