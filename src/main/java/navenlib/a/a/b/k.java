package navenlib.a.a.b;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import sun.misc.Unsafe;

public class k {
   static final boolean b;
   static final Unsafe c;
   static final int d = b();
   private static final Constructor<?> e;
   private static final Constructor<?> f;
   static final int g;
   private static final String h = "navenlib.a.a.b.m";
   private static final String i = "navenlib.a.a.b.l";
   private static final String j = "navenlib.a.a.b.k";
   protected final Object k;
   protected final long l;
   protected final int m;
   protected final ByteBuffer n;
   static final boolean o = !k.class.desiredAssertionStatus();

   private static int b() {
      String var0 = System.getProperty("java.specification.version", "");
      int var1 = var0.indexOf(46);
      if (var1 != -1) {
         try {
            int var2 = Integer.parseInt(var0.substring(0, var1));
            int var3 = Integer.parseInt(var0.substring(var1 + 1));
            return var2 > 1 ? var2 : var3;
         } catch (NumberFormatException var4) {
            var4.printStackTrace(System.err);
         }
      } else {
         try {
            return Integer.parseInt(var0);
         } catch (NumberFormatException var5) {
            var5.printStackTrace(System.err);
         }
      }

      return 6;
   }

   public static k b(int var0) {
      if (var0 < 0) {
         throw new IllegalArgumentException("size must not be negative");
      } else {
         return b(new byte[var0]);
      }
   }

   public static k b(byte[] var0) {
      return c(var0, 0, var0.length);
   }

   public static k b(byte[] var0, int var1, int var2) {
      return c(var0, var1, var2);
   }

   public static k b(ByteBuffer var0) {
      return c(var0);
   }

   private static k c(byte[] var0, int var1, int var2) {
      navenlib.a.a.n.b(var0);
      return e != null ? b(e, var0, var1, var2) : new k(var0, var1, var2);
   }

   private static k c(ByteBuffer var0) {
      navenlib.a.a.n.b(var0);
      return f != null ? b(f, var0) : new k(var0);
   }

   private static k b(Constructor<?> var0, Object... var1) {
      try {
         return (k)var0.newInstance(var1);
      } catch (InstantiationException var3) {
         throw new IllegalStateException(var3);
      } catch (IllegalAccessException var4) {
         throw new IllegalStateException(var4);
      } catch (InvocationTargetException var5) {
         if (var5.getCause() instanceof RuntimeException) {
            throw (RuntimeException)var5.getCause();
         } else if (var5.getCause() instanceof Error) {
            throw (Error)var5.getCause();
         } else {
            throw new IllegalStateException(var5.getCause());
         }
      }
   }

   public static void b(k var0) {
      if (!b && !var0.e()) {
         if (navenlib.a.a.b.h.c(var0.n)) {
            navenlib.a.a.b.h.b(var0.n);
         } else {
            c.freeMemory(var0.l);
         }
      }
   }

   k(byte[] var1, int var2, int var3) {
      this.k = var1;
      this.l = (long)(g + var2);
      this.m = var3;
      this.n = null;
   }

   k(ByteBuffer var1) {
      if (var1.hasArray()) {
         this.k = var1.array();
         this.l = (long)(g + var1.arrayOffset() + var1.position());
         this.m = var1.remaining();
         this.n = null;
      } else {
         throw new IllegalArgumentException("Only the array-backed ByteBuffer or DirectBuffer is supported");
      }
   }

   protected k(Object var1, long var2, int var4) {
      this.k = var1;
      this.l = var2;
      this.m = var4;
      this.n = null;
   }

   public int c() {
      return this.m;
   }

   public k b(int var1, int var2) {
      if (var1 == 0 && var2 == this.c()) {
         return this;
      } else {
         navenlib.a.a.n.b(var1 + var2 <= this.c());
         return new k(this.k, this.l + (long)var1, var2);
      }
   }

   public byte c(int var1) {
      return c.getByte(this.k, this.l + (long)var1);
   }

   public boolean d(int var1) {
      return c.getBoolean(this.k, this.l + (long)var1);
   }

   public short e(int var1) {
      short var2 = c.getShort(this.k, this.l + (long)var1);
      return Short.reverseBytes(var2);
   }

   public int f(int var1) {
      int var2 = c.getInt(this.k, this.l + (long)var1);
      return Integer.reverseBytes(var2);
   }

   public float g(int var1) {
      return Float.intBitsToFloat(this.f(var1));
   }

   public long h(int var1) {
      long var2 = c.getLong(this.k, this.l + (long)var1);
      return Long.reverseBytes(var2);
   }

   public double i(int var1) {
      return Double.longBitsToDouble(this.h(var1));
   }

   public void b(int var1, byte[] var2, int var3, int var4) {
      c.copyMemory(this.k, this.l + (long)var1, var2, (long)(g + var3), (long)var4);
   }

   public void b(int var1, int var2, ByteBuffer var3) {
      if (var3.remaining() < var2) {
         throw new BufferOverflowException();
      } else {
         ByteBuffer var4 = this.d(var1, var2);
         var3.put(var4);
      }
   }

   public void b(int var1, byte var2) {
      c.putByte(this.k, this.l + (long)var1, var2);
   }

   public void b(int var1, boolean var2) {
      c.putBoolean(this.k, this.l + (long)var1, var2);
   }

   public void b(int var1, short var2) {
      var2 = Short.reverseBytes(var2);
      c.putShort(this.k, this.l + (long)var1, var2);
   }

   public void c(int var1, int var2) {
      var2 = Integer.reverseBytes(var2);
      c.putInt(this.k, this.l + (long)var1, var2);
   }

   public void b(int var1, float var2) {
      this.c(var1, Float.floatToRawIntBits(var2));
   }

   public void b(int var1, long var2) {
      var2 = Long.reverseBytes(var2);
      c.putLong(this.k, this.l + (long)var1, var2);
   }

   public void b(int var1, double var2) {
      this.b(var1, Double.doubleToRawLongBits(var2));
   }

   public void c(int var1, byte[] var2, int var3, int var4) {
      c.copyMemory(var2, (long)(g + var3), this.k, this.l + (long)var1, (long)var4);
   }

   public void b(int var1, ByteBuffer var2, int var3) {
      if (!o && var3 > var2.remaining()) {
         throw new AssertionError();
      } else if (!o && b) {
         throw new AssertionError();
      } else {
         if (var2.hasArray()) {
            byte[] var4 = var2.array();
            c.copyMemory(var4, (long)(g + var2.position()), this.k, this.l + (long)var1, (long)var3);
            var2.position(var2.position() + var3);
         } else if (this.e()) {
            var2.get((byte[])this.k, var1, var3);
         } else {
            for (int var5 = 0; var5 < var3; var5++) {
               c.putByte(this.k, this.l + (long)var1, var2.get());
            }
         }
      }
   }

   public void b(int var1, k var2, int var3, int var4) {
      c.copyMemory(var2.k, var2.l + (long)var3, this.k, this.l + (long)var1, (long)var4);
   }

   public ByteBuffer d(int var1, int var2) {
      if (this.e()) {
         return ByteBuffer.wrap((byte[])this.k, (int)(this.l - (long)g + (long)var1), var2);
      } else if (!o && b) {
         throw new AssertionError();
      } else {
         return navenlib.a.a.b.h.b(this.l, var1, var2, this.n);
      }
   }

   public ByteBuffer d() {
      return this.d(0, this.c());
   }

   public boolean e() {
      return this.k != null;
   }

   public byte[] f() {
      byte[] var1 = new byte[this.c()];
      c.copyMemory(this.k, this.l, var1, (long)g, (long)this.c());
      return var1;
   }

   public byte[] g() {
      return (byte[])this.k;
   }

   public int h() {
      return (int)this.l - g;
   }

   public void c(int var1, k var2, int var3, int var4) {
      c.copyMemory(this.k, this.l + (long)var1, var2.k, var2.l + (long)var3, (long)var4);
   }

   public String e(int var1, int var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = var1; var4 < var2; var4++) {
         if (var4 != var1) {
            var3.append(" ");
         }

         var3.append(String.format("%02x", this.c(var4)));
      }

      return var3.toString();
   }

   static {
      boolean var0 = false;
      Unsafe var1 = null;
      int var2 = 16;

      try {
         boolean var3 = false;

         try {
            var3 = Class.forName("sun.misc.Unsafe") != null;
         } catch (Exception var20) {
         }

         boolean var4 = System.getProperty("java.runtime.name", "").toLowerCase().contains("android");
         boolean var5 = System.getProperty("com.google.appengine.runtime.version") != null;
         var0 = Boolean.parseBoolean(System.getProperty("msgpack.universal-buffer", "false")) || var4 || var5 || d < 7 || !var3;
         if (!var0) {
            Field var6 = Unsafe.class.getDeclaredField("theUnsafe");
            var6.setAccessible(true);
            var1 = (Unsafe)var6.get(null);
            if (var1 == null) {
               throw new RuntimeException("Unsafe is unavailable");
            }

            var2 = var1.arrayBaseOffset(byte[].class);
            int var7 = var1.arrayIndexScale(byte[].class);
            if (var7 != 1) {
               throw new IllegalStateException("Byte array index scale must be 1, but is " + var7);
            }
         }
      } catch (Exception var21) {
         var21.printStackTrace(System.err);
         var0 = true;
      } finally {
         c = var1;
         g = var2;
         b = var0;
         String var9;
         if (b) {
            var9 = "navenlib.a.a.b.m";
         } else {
            boolean var10 = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
            var9 = var10 ? "navenlib.a.a.b.k" : "navenlib.a.a.b.l";
         }

         if ("navenlib.a.a.b.k".equals(var9)) {
            e = null;
            f = null;
         } else {
            try {
               Class var23 = Class.forName(var9);
               Constructor var11 = var23.getDeclaredConstructor(byte[].class, int.class, int.class);
               var11.setAccessible(true);
               e = var11;
               Constructor var12 = var23.getDeclaredConstructor(ByteBuffer.class);
               var12.setAccessible(true);
               f = var12;
            } catch (Exception var19) {
               var19.printStackTrace(System.err);
               throw new RuntimeException(var19);
            }
         }
      }
   }
}


