package navenlib.a.a.b;

import java.nio.ByteBuffer;

public class l extends k {
   l(byte[] var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   l(ByteBuffer var1) {
      super(var1);
   }

   private l(Object var1, long var2, int var4) {
      super(var1, var2, var4);
   }

   public l a(int var1, int var2) {
      if (var1 == 0 && var2 == this.c()) {
         return this;
      } else {
         navenlib.a.a.n.b(var1 + var2 <= this.c());
         return new l(this.k, this.l + (long)var1, var2);
      }
   }

   @Override
   public short e(int var1) {
      return c.getShort(this.k, this.l + (long)var1);
   }

   @Override
   public int f(int var1) {
      return c.getInt(this.k, this.l + (long)var1);
   }

   @Override
   public long h(int var1) {
      return c.getLong(this.k, this.l + (long)var1);
   }

   @Override
   public float g(int var1) {
      return c.getFloat(this.k, this.l + (long)var1);
   }

   @Override
   public double i(int var1) {
      return c.getDouble(this.k, this.l + (long)var1);
   }

   @Override
   public void b(int var1, short var2) {
      c.putShort(this.k, this.l + (long)var1, var2);
   }

   @Override
   public void c(int var1, int var2) {
      c.putInt(this.k, this.l + (long)var1, var2);
   }

   @Override
   public void b(int var1, long var2) {
      c.putLong(this.k, this.l + (long)var1, var2);
   }

   @Override
   public void b(int var1, double var2) {
      c.putDouble(this.k, this.l + (long)var1, var2);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public k b(int var1, int var2) {
      return this.a(var1, var2);
   }
}

