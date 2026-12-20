package navenlib.a.a.b;

import java.nio.ByteBuffer;

public class m extends k {
   private final ByteBuffer a;

   m(byte[] var1, int var2, int var3) {
      super(var1, var2, var3);
      this.a = ByteBuffer.wrap(var1, var2, var3).slice();
   }

   m(ByteBuffer var1) {
      super(var1);
      this.a = var1.slice();
   }

   private m(Object var1, long var2, int var4, ByteBuffer var5) {
      super(var1, var2, var4);
      this.a = var5;
   }

   public m a(int var1, int var2) {
      if (var1 == 0 && var2 == this.c()) {
         return this;
      } else {
         navenlib.a.a.n.b(var1 + var2 <= this.c());

         m var3;
         try {
            this.a.position(var1);
            this.a.limit(var1 + var2);
            var3 = new m(this.k, this.l + (long)var1, var2, this.a.slice());
         } finally {
            this.a();
         }

         return var3;
      }
   }

   private void a() {
      this.a.position(0);
      this.a.limit(this.m);
   }

   @Override
   public byte c(int var1) {
      return this.a.get(var1);
   }

   @Override
   public boolean d(int var1) {
      return this.a.get(var1) != 0;
   }

   @Override
   public short e(int var1) {
      return this.a.getShort(var1);
   }

   @Override
   public int f(int var1) {
      return this.a.getInt(var1);
   }

   @Override
   public float g(int var1) {
      return this.a.getFloat(var1);
   }

   @Override
   public long h(int var1) {
      return this.a.getLong(var1);
   }

   @Override
   public double i(int var1) {
      return this.a.getDouble(var1);
   }

   @Override
   public void b(int var1, int var2, ByteBuffer var3) {
      try {
         this.a.position(var1);
         this.a.limit(var1 + var2);
         var3.put(this.a);
      } finally {
         this.a();
      }
   }

   @Override
   public void b(int var1, byte var2) {
      this.a.put(var1, var2);
   }

   @Override
   public void b(int var1, boolean var2) {
      this.a.put(var1, (byte)(var2 ? 1 : 0));
   }

   @Override
   public void b(int var1, short var2) {
      this.a.putShort(var1, var2);
   }

   @Override
   public void c(int var1, int var2) {
      this.a.putInt(var1, var2);
   }

   @Override
   public void b(int var1, float var2) {
      this.a.putFloat(var1, var2);
   }

   @Override
   public void b(int var1, long var2) {
      this.a.putLong(var1, var2);
   }

   @Override
   public void b(int var1, double var2) {
      this.a.putDouble(var1, var2);
   }

   @Override
   public ByteBuffer d(int var1, int var2) {
      ByteBuffer var3;
      try {
         this.a.position(var1);
         this.a.limit(var1 + var2);
         var3 = this.a.slice();
      } finally {
         this.a();
      }

      return var3;
   }

   @Override
   public ByteBuffer d() {
      return this.d(0, this.m);
   }

   @Override
   public void b(int var1, byte[] var2, int var3, int var4) {
      try {
         this.a.position(var1);
         this.a.get(var2, var3, var4);
      } finally {
         this.a();
      }
   }

   @Override
   public void b(int var1, ByteBuffer var2, int var3) {
      assert var3 <= var2.remaining();

      if (var2.hasArray()) {
         this.c(var1, var2.array(), var2.position() + var2.arrayOffset(), var3);
         var2.position(var2.position() + var3);
      } else {
         int var4 = var2.limit();

         try {
            var2.limit(var2.position() + var3);
            this.a.position(var1);
            this.a.put(var2);
         } finally {
            var2.limit(var4);
         }
      }
   }

   @Override
   public void c(int var1, byte[] var2, int var3, int var4) {
      try {
         this.a.position(var1);
         this.a.put(var2, var3, var4);
      } finally {
         this.a();
      }
   }

   @Override
   public void c(int var1, k var2, int var3, int var4) {
      try {
         this.a.position(var1);
         var2.b(var3, this.a, var4);
      } finally {
         this.a();
      }
   }

   @Override
   public void b(int var1, k var2, int var3, int var4) {
      this.b(var1, var2.d(var3, var4), var4);
   }

   @Override
   public byte[] f() {
      byte[] var1 = new byte[this.c()];
      this.b(0, var1, 0, var1.length);
      return var1;
   }

   @Override
   public boolean e() {
      return !this.a.isDirect();
   }

   @Override
   public byte[] g() {
      return this.e() ? this.a.array() : null;
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public k b(int var1, int var2) {
      return this.a(var1, var2);
   }
}

