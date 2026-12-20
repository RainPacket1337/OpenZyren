package navenlib.a.a;

import navenlib.a.a.b.c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.CodingErrorAction;

public class i implements Cloneable {
   private boolean b = true;
   private boolean c = true;
   private CodingErrorAction d = CodingErrorAction.REPLACE;
   private CodingErrorAction e = CodingErrorAction.REPLACE;
   private int f = Integer.MAX_VALUE;
   private int g = 8192;
   private int h = 8192;

   public i() {
   }

   private i(i var1) {
      this.b = var1.b;
      this.c = var1.c;
      this.d = var1.d;
      this.e = var1.e;
      this.f = var1.f;
      this.g = var1.g;
   }

   public i b() {
      return new i(this);
   }

   @Override
   public int hashCode() {
      int var1 = this.b ? 1 : 0;
      var1 = 31 * var1 + (this.c ? 1 : 0);
      var1 = 31 * var1 + (this.d != null ? this.d.hashCode() : 0);
      var1 = 31 * var1 + (this.e != null ? this.e.hashCode() : 0);
      var1 = 31 * var1 + this.f;
      var1 = 31 * var1 + this.g;
      return 31 * var1 + this.h;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof i var2
         ? this.b == var2.b && this.c == var2.c && this.d == var2.d && this.e == var2.e && this.f == var2.f && this.h == var2.h && this.g == var2.g
         : false;
   }

   public l b(navenlib.a.a.b.n var1) {
      return new l(var1, this);
   }

   public l b(InputStream var1) {
      return this.b(new navenlib.a.a.b.j(var1, this.g));
   }

   public l b(ReadableByteChannel var1) {
      return this.b(new navenlib.a.a.b.f(var1, this.g));
   }

   public l b(byte[] var1) {
      return this.b(new c(var1));
   }

   public l b(byte[] var1, int var2, int var3) {
      return this.b(new c(var1, var2, var3));
   }

   public l b(ByteBuffer var1) {
      return this.b(new navenlib.a.a.b.e(var1));
   }

   public i b(boolean var1) {
      i var2 = this.b();
      var2.b = var1;
      return var2;
   }

   public boolean c() {
      return this.b;
   }

   public i c(boolean var1) {
      i var2 = this.b();
      var2.c = var1;
      return var2;
   }

   public boolean d() {
      return this.c;
   }

   public i b(CodingErrorAction var1) {
      i var2 = this.b();
      var2.d = var1;
      return var2;
   }

   public CodingErrorAction e() {
      return this.d;
   }

   public i c(CodingErrorAction var1) {
      i var2 = this.b();
      var2.e = var1;
      return var2;
   }

   public CodingErrorAction f() {
      return this.e;
   }

   public i b(int var1) {
      i var2 = this.b();
      var2.f = var1;
      return var2;
   }

   public int g() {
      return this.f;
   }

   public i c(int var1) {
      i var2 = this.b();
      var2.h = var1;
      return var2;
   }

   public int h() {
      return this.h;
   }

   public i d(int var1) {
      i var2 = this.b();
      var2.g = var1;
      return var2;
   }

   public int i() {
      return this.g;
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public Object clone() throws CloneNotSupportedException {
      return this.b();
   }
}

