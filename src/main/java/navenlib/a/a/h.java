package navenlib.a.a;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

public class h implements Cloneable {
   private int b = 512;
   private int c = 8192;
   private int d = 8192;
   private boolean e = true;

   public h() {
   }

   private h(h var1) {
      this.b = var1.b;
      this.c = var1.c;
      this.d = var1.d;
      this.e = var1.e;
   }

   public h b() {
      return new h(this);
   }

   @Override
   public int hashCode() {
      int var1 = this.b;
      var1 = 31 * var1 + this.c;
      var1 = 31 * var1 + this.d;
      return 31 * var1 + (this.e ? 1 : 0);
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof h var2 ? this.b == var2.b && this.c == var2.c && this.d == var2.d && this.e == var2.e : false;
   }

   public j b(navenlib.a.a.b.o var1) {
      return new j(var1, this);
   }

   public j b(OutputStream var1) {
      return this.b(new navenlib.a.a.b.p(var1, this.d));
   }

   public j b(WritableByteChannel var1) {
      return this.b(new navenlib.a.a.b.g(var1, this.d));
   }

   public k c() {
      return new k(this);
   }

   public h b(int var1) {
      h var2 = this.b();
      var2.b = var1;
      return var2;
   }

   public int d() {
      return this.b;
   }

   public h c(int var1) {
      h var2 = this.b();
      var2.c = var1;
      return var2;
   }

   public int e() {
      return this.c;
   }

   public h d(int var1) {
      h var2 = this.b();
      var2.d = var1;
      return var2;
   }

   public int f() {
      return this.d;
   }

   public h b(boolean var1) {
      h var2 = this.b();
      var2.e = var1;
      return var2;
   }

   public boolean g() {
      return this.e;
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public Object clone() throws CloneNotSupportedException {
      return this.b();
   }
}

