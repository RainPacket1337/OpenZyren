package navenlib.a.a.b;

import java.util.ArrayList;
import java.util.List;

public class d implements o {
   private final List<k> b;
   private final int c;
   private k d;

   public d() {
      this(8192);
   }

   public d(int var1) {
      this.c = var1;
      this.b = new ArrayList<>();
   }

   public int b() {
      int var1 = 0;

      for (k var3 : this.b) {
         var1 += var3.c();
      }

      return var1;
   }

   public byte[] c() {
      byte[] var1 = new byte[this.b()];
      int var2 = 0;

      for (k var4 : this.b) {
         var4.b(0, var1, var2, var4.c());
         var2 += var4.c();
      }

      return var1;
   }

   public k d() {
      if (this.b.size() == 1) {
         return this.b.get(0);
      } else {
         return this.b.isEmpty() ? k.b(0) : k.b(this.c());
      }
   }

   public List<k> e() {
      return new ArrayList<>(this.b);
   }

   public void f() {
      this.b.clear();
   }

   @Override
   public k b(int var1) {
      if (this.d != null && this.d.c() > var1) {
         return this.d;
      } else {
         int var2 = Math.max(this.c, var1);
         k var3 = k.b(var2);
         this.d = var3;
         return var3;
      }
   }

   @Override
   public void c(int var1) {
      this.b.add(this.d.b(0, var1));
      if (this.d.c() - var1 > this.c / 4) {
         this.d = this.d.b(var1, this.d.c() - var1);
      } else {
         this.d = null;
      }
   }

   @Override
   public void b(byte[] var1, int var2, int var3) {
      k var4 = k.b(var3);
      var4.c(0, var1, var2, var3);
      this.b.add(var4);
   }

   @Override
   public void c(byte[] var1, int var2, int var3) {
      k var4 = k.b(var1, var2, var3);
      this.b.add(var4);
   }

   @Override
   public void close() {
   }

   @Override
   public void flush() {
   }
}


