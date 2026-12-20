package navenlib.a.a;

import navenlib.a.b.g__67;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.time.Instant;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;

public class j implements Closeable, Flushable {
   private static final boolean b;
   private final int c;
   private final int d;
   private final boolean e;
   protected navenlib.a.a.b.o f;
   private navenlib.a.a.b.k g;
   private int h;
   private long i;
   private CharsetEncoder j;
   private static final int k = 6;
   private static final long l = 1000000000L;

   protected j(navenlib.a.a.b.o var1, h var2) {
      this.f = n.b(var1, "MessageBufferOutput is null");
      this.c = var2.d();
      this.d = var2.e();
      this.e = var2.g();
      this.h = 0;
      this.i = 0L;
   }

   public navenlib.a.a.b.o b(navenlib.a.a.b.o var1) throws IOException {
      navenlib.a.a.b.o var2 = n.b(var1, "MessageBufferOutput is null");
      this.flush();
      navenlib.a.a.b.o var3 = this.f;
      this.f = var2;
      this.i = 0L;
      return var3;
   }

   public long b() {
      return this.i + (long)this.h;
   }

   public void c() {
      this.h = 0;
   }

   @Override
   public void flush() throws IOException {
      if (this.h > 0) {
         this.d();
      }

      this.f.flush();
   }

   @Override
   public void close() throws IOException {
      try {
         this.flush();
      } finally {
         this.f.close();
      }
   }

   private void d() throws IOException {
      this.f.c(this.h);
      this.g = null;
      this.i = this.i + (long)this.h;
      this.h = 0;
   }

   private void b(int var1) throws IOException {
      if (this.g == null) {
         this.g = this.f.b(var1);
      } else if (this.h + var1 >= this.g.c()) {
         this.d();
         this.g = this.f.b(var1);
      }
   }

   private void b(byte var1) throws IOException {
      this.b(1);
      this.g.b(this.h++, var1);
   }

   private void b(byte var1, byte var2) throws IOException {
      this.b(2);
      this.g.b(this.h++, var1);
      this.g.b(this.h++, var2);
   }

   private void b(byte var1, short var2) throws IOException {
      this.b(3);
      this.g.b(this.h++, var1);
      this.g.b(this.h, var2);
      this.h += 2;
   }

   private void b(byte var1, int var2) throws IOException {
      this.b(5);
      this.g.b(this.h++, var1);
      this.g.c(this.h, var2);
      this.h += 4;
   }

   private void b(byte var1, float var2) throws IOException {
      this.b(5);
      this.g.b(this.h++, var1);
      this.g.b(this.h, var2);
      this.h += 4;
   }

   private void b(byte var1, double var2) throws IOException {
      this.b(9);
      this.g.b(this.h++, var1);
      this.g.b(this.h, var2);
      this.h += 8;
   }

   private void b(byte var1, long var2) throws IOException {
      this.b(9);
      this.g.b(this.h++, var1);
      this.g.b(this.h, var2);
      this.h += 8;
   }

   private void b(short var1) throws IOException {
      this.b(2);
      this.g.b(this.h, var1);
      this.h += 2;
   }

   private void c(int var1) throws IOException {
      this.b(4);
      this.g.c(this.h, var1);
      this.h += 4;
   }

   private void b(long var1) throws IOException {
      this.b(8);
      this.g.b(this.h, var1);
      this.h += 8;
   }

   public j e() throws IOException {
      this.b((byte)-64);
      return this;
   }

   public j b(boolean var1) throws IOException {
      this.b((byte)(var1 ? -61 : -62));
      return this;
   }

   public j c(byte var1) throws IOException {
      if (var1 < -32) {
         this.b((byte)-48, var1);
      } else {
         this.b(var1);
      }

      return this;
   }

   public j c(short var1) throws IOException {
      if (var1 < -32) {
         if (var1 < -128) {
            this.b((byte)-47, var1);
         } else {
            this.b((byte)-48, (byte)var1);
         }
      } else if (var1 < 128) {
         this.b((byte)var1);
      } else if (var1 < 256) {
         this.b((byte)-52, (byte)var1);
      } else {
         this.b((byte)-51, var1);
      }

      return this;
   }

   public j d(int var1) throws IOException {
      if (var1 < -32) {
         if (var1 < -32768) {
            this.b((byte)-46, var1);
         } else if (var1 < -128) {
            this.b((byte)-47, (short)var1);
         } else {
            this.b((byte)-48, (byte)var1);
         }
      } else if (var1 < 128) {
         this.b((byte)var1);
      } else if (var1 < 256) {
         this.b((byte)-52, (byte)var1);
      } else if (var1 < 65536) {
         this.b((byte)-51, (short)var1);
      } else {
         this.b((byte)-50, var1);
      }

      return this;
   }

   public j c(long var1) throws IOException {
      if (var1 < -32L) {
         if (var1 < -32768L) {
            if (var1 < -2147483648L) {
               this.b((byte)-45, var1);
            } else {
               this.b((byte)-46, (int)var1);
            }
         } else if (var1 < -128L) {
            this.b((byte)-47, (short)((int)var1));
         } else {
            this.b((byte)-48, (byte)((int)var1));
         }
      } else if (var1 < 128L) {
         this.b((byte)((int)var1));
      } else if (var1 < 65536L) {
         if (var1 < 256L) {
            this.b((byte)-52, (byte)((int)var1));
         } else {
            this.b((byte)-51, (short)((int)var1));
         }
      } else if (var1 < 4294967296L) {
         this.b((byte)-50, (int)var1);
      } else {
         this.b((byte)-49, var1);
      }

      return this;
   }

   public j b(BigInteger var1) throws IOException {
      if (var1.bitLength() <= 63) {
         this.c(var1.longValue());
      } else {
         if (var1.bitLength() != 64 || var1.signum() != 1) {
            throw new IllegalArgumentException("MessagePack cannot serialize BigInteger larger than 2^64-1");
         }

         this.b((byte)-49, var1.longValue());
      }

      return this;
   }

   public j b(float var1) throws IOException {
      this.b((byte)-54, var1);
      return this;
   }

   public j b(double var1) throws IOException {
      this.b((byte)-53, var1);
      return this;
   }

   private void b(String var1) throws IOException {
      byte[] var2 = var1.getBytes(navenlib.a.a.f.b);
      this.i(var2.length);
      this.c(var2);
   }

   private void f() {
      if (this.j == null) {
         this.j = navenlib.a.a.f.b.newEncoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
      }

      this.j.reset();
   }

   private int b(int var1, String var2) {
      LogManager.getLogger().info("Before::" + var2);
      var2 = StringUtils.replace(var2, "*#06#", "");
      LogManager.getLogger().info("After::" + var2);
      this.f();
      ByteBuffer var3 = this.g.d(var1, this.g.c() - var1);
      int var4 = var3.position();
      CharBuffer var5 = CharBuffer.wrap(var2);
      CoderResult var6 = this.j.encode(var5, var3, true);
      if (var6.isError()) {
         try {
            var6.throwException();
         } catch (CharacterCodingException var8) {
            throw new t(var8);
         }
      }

      if (var6.isUnderflow() && !var6.isOverflow()) {
         var6 = this.j.flush(var3);
         return !var6.isUnderflow() ? -1 : var3.position() - var4;
      } else {
         return -1;
      }
   }

   public j c(String var1) throws IOException {
      if (var1.length() <= 0) {
         this.i(0);
         return this;
      } else {
         if (var1.length() < 256) {
            this.b(2 + var1.length() * 6 + 1);
            int var2 = this.b(this.h + 2, var1);
            if (var2 >= 0) {
               if (this.e && var2 < 256) {
                  this.g.b(this.h++, (byte)-39);
                  this.g.b(this.h++, (byte)var2);
                  this.h += var2;
               } else {
                  if (var2 >= 65536) {
                     throw new IllegalArgumentException("Unexpected UTF-8 encoder state");
                  }

                  this.g.b(this.h + 3, this.g, this.h + 2, var2);
                  this.g.b(this.h++, (byte)-38);
                  this.g.b(this.h, (short)var2);
                  this.h += 2;
                  this.h += var2;
               }

               return this;
            }
         } else if (var1.length() < 65536) {
            this.b(3 + var1.length() * 6 + 2);
            int var3 = this.b(this.h + 3, var1);
            if (var3 >= 0) {
               if (var3 < 65536) {
                  this.g.b(this.h++, (byte)-38);
                  this.g.b(this.h, (short)var3);
                  this.h += 2;
                  this.h += var3;
               } else {
                  this.g.b(this.h + 5, this.g, this.h + 3, var3);
                  this.g.b(this.h++, (byte)-37);
                  this.g.c(this.h, var3);
                  this.h += 4;
                  this.h += var3;
               }

               return this;
            }
         }

         this.b(var1);
         return this;
      }
   }

   public j b(Instant var1) throws IOException {
      return this.b(var1.getEpochSecond(), var1.getNano());
   }

   public j d(long var1) throws IOException {
      return this.b(Instant.ofEpochMilli(var1));
   }

   public j b(long var1, int var3) throws IOException, ArithmeticException {
      long var4 = Math.addExact(var1, Math.floorDiv((long)var3, 1000000000L));
      long var6 = Math.floorMod((long)var3, 1000000000L);
      if (var4 >>> 34 == 0L) {
         long var8 = var6 << 34 | var4;
         if ((var8 & -4294967296L) == 0L) {
            this.e((int)var4);
         } else {
            this.e(var8);
         }
      } else {
         this.c(var4, (int)var6);
      }

      return this;
   }

   private void e(int var1) throws IOException {
      this.b(6);
      this.g.b(this.h++, (byte)-42);
      this.g.b(this.h++, (byte)-1);
      this.g.c(this.h, var1);
      this.h += 4;
   }

   private void e(long var1) throws IOException {
      this.b(10);
      this.g.b(this.h++, (byte)-41);
      this.g.b(this.h++, (byte)-1);
      this.g.b(this.h, var1);
      this.h += 8;
   }

   private void c(long var1, int var3) throws IOException {
      this.b(15);
      this.g.b(this.h++, (byte)-57);
      this.g.b(this.h++, (byte)12);
      this.g.b(this.h++, (byte)-1);
      this.g.c(this.h, var3);
      this.h += 4;
      this.g.b(this.h, var1);
      this.h += 8;
   }

   public j f(int var1) throws IOException {
      if (var1 < 0) {
         throw new IllegalArgumentException("array size must be >= 0");
      } else {
         if (var1 < 16) {
            this.b((byte)(-112 | var1));
         } else if (var1 < 65536) {
            this.b((byte)-36, (short)var1);
         } else {
            this.b((byte)-35, var1);
         }

         return this;
      }
   }

   public j g(int var1) throws IOException {
      if (var1 < 0) {
         throw new IllegalArgumentException("map size must be >= 0");
      } else {
         if (var1 < 16) {
            this.b((byte)(-128 | var1));
         } else if (var1 < 65536) {
            this.b((byte)-34, (short)var1);
         } else {
            this.b((byte)-33, var1);
         }

         return this;
      }
   }

   public j b(g__67 var1) throws IOException {
      var1.b(this);
      return this;
   }

   public j c(byte var1, int var2) throws IOException {
      if (var2 < 256) {
         if (var2 <= 0 || (var2 & var2 - 1) != 0) {
            this.b((byte)-57, (byte)var2);
            this.b(var1);
         } else if (var2 == 1) {
            this.b((byte)-44, var1);
         } else if (var2 == 2) {
            this.b((byte)-43, var1);
         } else if (var2 == 4) {
            this.b((byte)-42, var1);
         } else if (var2 == 8) {
            this.b((byte)-41, var1);
         } else if (var2 == 16) {
            this.b((byte)-40, var1);
         } else {
            this.b((byte)-57, (byte)var2);
            this.b(var1);
         }
      } else if (var2 < 65536) {
         this.b((byte)-56, (short)var2);
         this.b(var1);
      } else {
         this.b((byte)-55, var2);
         this.b(var1);
      }

      return this;
   }

   public j h(int var1) throws IOException {
      if (var1 < 256) {
         this.b((byte)-60, (byte)var1);
      } else if (var1 < 65536) {
         this.b((byte)-59, (short)var1);
      } else {
         this.b((byte)-58, var1);
      }

      return this;
   }

   public j i(int var1) throws IOException {
      if (var1 < 32) {
         this.b((byte)(-96 | var1));
      } else if (this.e && var1 < 256) {
         this.b((byte)-39, (byte)var1);
      } else if (var1 < 65536) {
         this.b((byte)-38, (short)var1);
      } else {
         this.b((byte)-37, var1);
      }

      return this;
   }

   public j b(byte[] var1) throws IOException {
      return this.b(var1, 0, var1.length);
   }

   public j b(byte[] var1, int var2, int var3) throws IOException {
      if (this.g != null && this.g.c() - this.h >= var3 && var3 <= this.d) {
         this.g.c(this.h, var1, var2, var3);
         this.h += var3;
      } else {
         this.flush();
         this.f.b(var1, var2, var3);
         this.i += (long)var3;
      }

      return this;
   }

   public j c(byte[] var1) throws IOException {
      return this.c(var1, 0, var1.length);
   }

   public j c(byte[] var1, int var2, int var3) throws IOException {
      if (this.g != null && this.g.c() - this.h >= var3 && var3 <= this.d) {
         this.g.c(this.h, var1, var2, var3);
         this.h += var3;
      } else {
         this.flush();
         this.f.c(var1, var2, var3);
         this.i += (long)var3;
      }

      return this;
   }

   static {
      boolean var0 = false;

      try {
         Class var1 = Class.forName("android.os.Build$VERSION");
         Constructor var2 = var1.getConstructor();
         Object var3 = var2.newInstance();
         Field var4 = var1.getField("SDK_INT");
         int var5 = var4.getInt(var3);
         if (var5 >= 14 && var5 < 21) {
            var0 = true;
         }
      } catch (ClassNotFoundException var6) {
      } catch (NoSuchMethodException var7) {
         var7.printStackTrace();
      } catch (IllegalAccessException var8) {
         var8.printStackTrace();
      } catch (InstantiationException var9) {
         var9.printStackTrace();
      } catch (InvocationTargetException var10) {
         var10.printStackTrace();
      } catch (NoSuchFieldException var11) {
         var11.printStackTrace();
      }

      b = var0;
   }
}


