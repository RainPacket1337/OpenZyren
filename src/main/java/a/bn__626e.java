package a;

import java.util.ArrayList;
import java.util.List;

public abstract class bn__626e {
   private final String a;
   private final List<bn__626e> b = new ArrayList<>();

   protected bn__626e(String var1) {
      this.a = var1;
   }

   public String b() {
      return this.a;
   }

   public List<bn__626e> c() {
      return this.b;
   }

   public <T extends bo__626f<?>> T a(T var1) {
      this.b.add(var1);
      return (T)var1;
   }

   public <C extends bn__626e> C a(C var1) {
      this.b.add(var1);
      return (C)var1;
   }

   @SafeVarargs
   public final <C extends bn__626e> C a(String var1, C var2, C... var3) {
      return (C)var2;
   }

   public bu__6275 a(String var1, dh__6468 var2, dh__6468 var3, String var4) {
      return this.a(new bu__6275(var1, var2, var3, var4));
   }

   public bs__6273 a(String var1, int var2, dh__6468 var3, String var4) {
      return this.a(new bs__6273(var1, var2, var3, var4));
   }

   public br__6272 a(String var1, float var2, cE__6345 var3) {
      return this.a(new br__6272(var1, var2, var3));
   }

   public bt__6274 a(String var1, cE__6345 var2, cE__6345 var3) {
      return this.a(new bt__6274(var1, var2, var3));
   }

   public bq__6271 a(String var1, boolean var2) {
      return this.a(new bq__6271(var1, var2));
   }

   public <T extends Enum<T> & dy__6479> bp__6270<T> a(String var1, T var2, T[] var3) {
      return this.a(new bp__6270<>(var1, (T)var2, (T[])var3));
   }
}
