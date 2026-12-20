package navenlib.a.a;

import navenlib.a.b.O__4f;
import navenlib.a.b.g__67;
import navenlib.a.b.h__68;
import navenlib.a.b.j__6a;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.time.Instant;

public class l implements Closeable {
   private static final navenlib.a.a.b.k b = navenlib.a.a.b.k.b(new byte[0]);
   private final boolean c;
   private final boolean d;
   private final CodingErrorAction e;
   private final CodingErrorAction f;
   private final int g;
   private final int h;
   private navenlib.a.a.b.n i;
   private navenlib.a.a.b.k j = b;
   private int k;
   private long l;
   private final navenlib.a.a.b.k m = navenlib.a.a.b.k.b(8);
   private int n;
   private StringBuilder o;
   private CharsetDecoder p;
   private CharBuffer q;
   private static final String r = "";
   static final boolean s = !l.class.desiredAssertionStatus();

   protected l(navenlib.a.a.b.n var1, i var2) {
      this.i = navenlib.a.a.n.b(var1, "MessageBufferInput is null");
      this.c = var2.c();
      this.d = var2.d();
      this.e = var2.e();
      this.f = var2.f();
      this.g = var2.g();
      this.h = var2.h();
   }

   public navenlib.a.a.b.n b(navenlib.a.a.b.n var1) throws IOException {
      navenlib.a.a.b.n var2 = navenlib.a.a.n.b(var1, "MessageBufferInput is null");
      navenlib.a.a.b.n var3 = this.i;
      this.i = var2;
      this.j = b;
      this.k = 0;
      this.l = 0L;
      return var3;
   }

   public long b() {
      return this.l + (long)this.k;
   }

   private navenlib.a.a.b.k c() throws IOException {
      navenlib.a.a.b.k var1 = this.i.b();
      if (var1 == null) {
         throw new r();
      } else if (!s && this.j == null) {
         throw new AssertionError();
      } else {
         this.l = this.l + (long)this.j.c();
         return var1;
      }
   }

   private void d() throws IOException {
      this.j = this.c();
      this.k = 0;
   }

   private navenlib.a.a.b.k b(int var1) throws IOException {
      int var2 = this.j.c() - this.k;
      if (var2 >= var1) {
         this.n = this.k;
         this.k += var1;
         return this.j;
      } else {
         int var3 = 0;
         if (var2 > 0) {
            this.m.b(0, this.j, this.k, var2);
            var1 -= var2;
            var3 += var2;
         }

         while (true) {
            this.d();
            int var4 = this.j.c();
            if (var4 >= var1) {
               this.m.b(var3, this.j, 0, var1);
               this.k = var1;
               this.n = 0;
               return this.m;
            }

            this.m.b(var3, this.j, 0, var4);
            var1 -= var4;
            var3 += var4;
         }
      }
   }

   private static int b(byte var0) {
      return Integer.numberOfLeadingZeros(~(var0 & 0xFF) << 24);
   }

   public boolean e() throws IOException {
      return this.f();
   }

   private boolean f() throws IOException {
      while (this.j.c() <= this.k) {
         navenlib.a.a.b.k var1 = this.i.b();
         if (var1 == null) {
            return false;
         }

         this.l = this.l + (long)this.j.c();
         this.j = var1;
         this.k = 0;
      }

      return true;
   }

   public d g() throws IOException {
      if (!this.f()) {
         throw new r();
      } else {
         byte var1 = this.j.c(this.k);
         return navenlib.a.a.d.b(var1);
      }
   }

   private byte h() throws IOException {
      if (this.j.c() > this.k) {
         byte var2 = this.j.c(this.k);
         this.k++;
         return var2;
      } else {
         this.d();
         if (this.j.c() > 0) {
            byte var1 = this.j.c(0);
            this.k = 1;
            return var1;
         } else {
            return this.h();
         }
      }
   }

   private short i() throws IOException {
      navenlib.a.a.b.k var1 = this.b(2);
      return var1.e(this.n);
   }

   private int j() throws IOException {
      navenlib.a.a.b.k var1 = this.b(4);
      return var1.f(this.n);
   }

   private long k() throws IOException {
      navenlib.a.a.b.k var1 = this.b(8);
      return var1.h(this.n);
   }

   private float l() throws IOException {
      navenlib.a.a.b.k var1 = this.b(4);
      return var1.g(this.n);
   }

   private double m() throws IOException {
      navenlib.a.a.b.k var1 = this.b(8);
      return var1.i(this.n);
   }

   public void n() throws IOException {
      this.c(1);
   }

   public void c(int var1) throws IOException {
      while (var1 > 0) {
         byte var2 = this.h();
         d var3 = navenlib.a.a.d.b(var2);
         switch (navenlib.a.a.m.b[var3.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            default:
               break;
            case 5:
               int var4 = var2 & 15;
               var1 += var4 * 2;
               break;
            case 6:
               int var5 = var2 & 15;
               var1 += var5;
               break;
            case 7:
               int var6 = var2 & 31;
               this.e(var6);
               break;
            case 8:
            case 9:
               this.e(1);
               break;
            case 10:
            case 11:
               this.e(2);
               break;
            case 12:
            case 13:
            case 14:
               this.e(4);
               break;
            case 15:
            case 16:
            case 17:
               this.e(8);
               break;
            case 18:
            case 19:
               this.e(this.H());
               break;
            case 20:
            case 21:
               this.e(this.I());
               break;
            case 22:
            case 23:
               this.e(this.J());
               break;
            case 24:
               this.e(2);
               break;
            case 25:
               this.e(3);
               break;
            case 26:
               this.e(5);
               break;
            case 27:
               this.e(9);
               break;
            case 28:
               this.e(17);
               break;
            case 29:
               this.e(this.H() + 1);
               break;
            case 30:
               this.e(this.I() + 1);
               break;
            case 31:
               int var7 = this.J();
               this.e(1);
               this.e(var7);
               break;
            case 32:
               var1 += this.I();
               break;
            case 33:
               var1 += this.J();
               break;
            case 34:
               var1 += this.I() * 2;
               break;
            case 35:
               var1 += this.J() * 2;
               break;
            case 36:
               throw new q("Encountered 0xC1 \"NEVER_USED\" byte");
         }

         var1--;
      }
   }

   private static o b(String var0, byte var1) {
      d var2 = navenlib.a.a.d.b(var1);
      if (var2 == navenlib.a.a.d.NEVER_USED) {
         return new q(String.format("Expected %s, but encountered 0xC1 \"NEVER_USED\" byte", var0));
      } else {
         String var3 = var2.b().name();
         String var4 = var3.substring(0, 1) + var3.substring(1).toLowerCase();
         return new u(String.format("Expected %s, but got %s (%02x)", var0, var4, var1));
      }
   }

   private static o b(String var0, int var1, int var2) {
      return new u(String.format("Expected extension type %s (%d), but got extension type %d", var0, var1, var2));
   }

   public O__4f o() throws IOException {
      d var1 = this.g();
      switch (navenlib.a.a.m.c[var1.b().ordinal()]) {
         case 1:
            this.h();
            return h__68.b();
         case 2:
            return h__68.b(this.r());
         case 3:
            if (var1 == navenlib.a.a.d.UINT64) {
               return h__68.b(this.w());
            }

            return h__68.b(this.v());
         case 4:
            return h__68.b(this.y());
         case 5:
            int var8 = this.F();
            if (var8 > this.g) {
               throw new s(String.format("cannot unpack a String of size larger than %,d: %,d", this.g, var8), (long)var8);
            }

            return h__68.c(this.f(var8), true);
         case 6:
            int var7 = this.G();
            return h__68.b(this.f(var7), true);
         case 7:
            int var2 = this.C();
            g__67[] var3 = new g__67[var2];

            for (int var9 = 0; var9 < var2; var9++) {
               var3[var9] = this.o();
            }

            return h__68.b(var3, true);
         case 8:
            int var4 = this.D();
            g__67[] var5 = new g__67[var4 * 2];

            for (int var10 = 0; var10 < var4 * 2; var10++) {
               var5[var10] = this.o();
               var5[var10] = this.o();
               var10++;
            }

            return h__68.c(var5, true);
         case 9:
            e var6 = this.E();
            switch (var6.b()) {
               case -1:
                  return h__68.b(this.b(var6));
               default:
                  return h__68.b(var6.b(), this.f(var6.d()));
            }
         default:
            throw new q("Unknown value type");
      }
   }

   public j__6a b(j__6a var1) throws IOException {
      d var2 = this.g();
      switch (navenlib.a.a.m.c[var2.b().ordinal()]) {
         case 1:
            this.h();
            var1.b();
            return var1;
         case 2:
            var1.b(this.r());
            return var1;
         case 3:
            switch (navenlib.a.a.m.b[var2.ordinal()]) {
               case 16:
                  var1.b(this.w());
                  return var1;
               default:
                  var1.b(this.v());
                  return var1;
            }
         case 4:
            var1.b(this.y());
            return var1;
         case 5:
            int var9 = this.F();
            if (var9 > this.g) {
               throw new s(String.format("cannot unpack a String of size larger than %,d: %,d", this.g, var9), (long)var9);
            }

            var1.c(this.f(var9));
            return var1;
         case 6:
            int var8 = this.G();
            var1.b(this.f(var8));
            return var1;
         case 7:
            int var3 = this.C();
            g__67[] var4 = new g__67[var3];

            for (int var10 = 0; var10 < var3; var10++) {
               var4[var10] = this.o();
            }

            var1.b(var4);
            return var1;
         case 8:
            int var5 = this.D();
            g__67[] var6 = new g__67[var5 * 2];

            for (int var11 = 0; var11 < var5 * 2; var11++) {
               var6[var11] = this.o();
               var6[var11] = this.o();
               var11++;
            }

            var1.c(var6);
            return var1;
         case 9:
            e var7 = this.E();
            switch (var7.b()) {
               case -1:
                  var1.b(this.b(var7));
                  break;
               default:
                  var1.b(var7.b(), this.f(var7.d()));
            }

            return var1;
         default:
            throw new p("Unknown value type");
      }
   }

   public void p() throws IOException {
      byte var1 = this.h();
      if (var1 != -64) {
         throw b("Nil", var1);
      }
   }

   public boolean q() throws IOException {
      if (!this.f()) {
         throw new r();
      } else {
         byte var1 = this.j.c(this.k);
         if (var1 == -64) {
            this.h();
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean r() throws IOException {
      byte var1 = this.h();
      if (var1 == -62) {
         return false;
      } else if (var1 == -61) {
         return true;
      } else {
         throw b("boolean", var1);
      }
   }

   public byte s() throws IOException {
      byte var1 = this.h();
      if (navenlib.a.a.g.b(var1)) {
         return var1;
      } else {
         switch (var1) {
            case -52:
               byte var2 = this.h();
               if (var2 < 0) {
                  throw e(var2);
               }

               return var2;
            case -51:
               short var3 = this.i();
               if (var3 >= 0 && var3 <= 127) {
                  return (byte)var3;
               }

               throw b(var3);
            case -50:
               int var4 = this.j();
               if (var4 >= 0 && var4 <= 127) {
                  return (byte)var4;
               }

               throw h(var4);
            case -49:
               long var5 = this.k();
               if (var5 >= 0L && var5 <= 127L) {
                  return (byte)((int)var5);
               }

               throw b(var5);
            case -48:
               return this.h();
            case -47:
               short var7 = this.i();
               if (var7 >= -128 && var7 <= 127) {
                  return (byte)var7;
               }

               throw c(var7);
            case -46:
               int var8 = this.j();
               if (var8 >= -128 && var8 <= 127) {
                  return (byte)var8;
               }

               throw i(var8);
            case -45:
               long var9 = this.k();
               if (var9 >= -128L && var9 <= 127L) {
                  return (byte)((int)var9);
               }

               throw c(var9);
            default:
               throw b("Integer", var1);
         }
      }
   }

   public short t() throws IOException {
      byte var1 = this.h();
      if (navenlib.a.a.g.b(var1)) {
         return (short)var1;
      } else {
         switch (var1) {
            case -52:
               byte var2 = this.h();
               return (short)(var2 & 255);
            case -51:
               short var3 = this.i();
               if (var3 < 0) {
                  throw b(var3);
               }

               return var3;
            case -50:
               int var4 = this.j();
               if (var4 >= 0 && var4 <= 32767) {
                  return (short)var4;
               }

               throw h(var4);
            case -49:
               long var5 = this.k();
               if (var5 >= 0L && var5 <= 32767L) {
                  return (short)((int)var5);
               }

               throw b(var5);
            case -48:
               byte var7 = this.h();
               return (short)var7;
            case -47:
               return this.i();
            case -46:
               int var8 = this.j();
               if (var8 >= -32768 && var8 <= 32767) {
                  return (short)var8;
               }

               throw i(var8);
            case -45:
               long var9 = this.k();
               if (var9 >= -32768L && var9 <= 32767L) {
                  return (short)((int)var9);
               }

               throw c(var9);
            default:
               throw b("Integer", var1);
         }
      }
   }

   public int u() throws IOException {
      byte var1 = this.h();
      if (navenlib.a.a.g.b(var1)) {
         return var1;
      } else {
         switch (var1) {
            case -52:
               byte var2 = this.h();
               return var2 & 0xFF;
            case -51:
               short var3 = this.i();
               return var3 & 65535;
            case -50:
               int var4 = this.j();
               if (var4 < 0) {
                  throw h(var4);
               }

               return var4;
            case -49:
               long var5 = this.k();
               if (var5 >= 0L && var5 <= 2147483647L) {
                  return (int)var5;
               }

               throw b(var5);
            case -48:
               return this.h();
            case -47:
               return this.i();
            case -46:
               return this.j();
            case -45:
               long var7 = this.k();
               if (var7 >= -2147483648L && var7 <= 2147483647L) {
                  return (int)var7;
               }

               throw c(var7);
            default:
               throw b("Integer", var1);
         }
      }
   }

   public long v() throws IOException {
      byte var1 = this.h();
      if (navenlib.a.a.g.b(var1)) {
         return (long)var1;
      } else {
         switch (var1) {
            case -52:
               byte var2 = this.h();
               return (long)(var2 & 255);
            case -51:
               short var3 = this.i();
               return (long)(var3 & '\uffff');
            case -50:
               int var4 = this.j();
               if (var4 < 0) {
                  return (long)(var4 & 2147483647) + 2147483648L;
               }

               return (long)var4;
            case -49:
               long var5 = this.k();
               if (var5 < 0L) {
                  throw b(var5);
               }

               return var5;
            case -48:
               byte var7 = this.h();
               return (long)var7;
            case -47:
               short var8 = this.i();
               return (long)var8;
            case -46:
               int var9 = this.j();
               return (long)var9;
            case -45:
               return this.k();
            default:
               throw b("Integer", var1);
         }
      }
   }

   public BigInteger w() throws IOException {
      byte var1 = this.h();
      if (navenlib.a.a.g.b(var1)) {
         return BigInteger.valueOf((long)var1);
      } else {
         switch (var1) {
            case -52:
               byte var2 = this.h();
               return BigInteger.valueOf((long)(var2 & 255));
            case -51:
               short var3 = this.i();
               return BigInteger.valueOf((long)(var3 & '\uffff'));
            case -50:
               int var4 = this.j();
               if (var4 < 0) {
                  return BigInteger.valueOf((long)(var4 & 2147483647) + 2147483648L);
               }

               return BigInteger.valueOf((long)var4);
            case -49:
               long var5 = this.k();
               if (var5 < 0L) {
                  return BigInteger.valueOf(var5 + Long.MAX_VALUE + 1L).setBit(63);
               }

               return BigInteger.valueOf(var5);
            case -48:
               byte var7 = this.h();
               return BigInteger.valueOf((long)var7);
            case -47:
               short var8 = this.i();
               return BigInteger.valueOf((long)var8);
            case -46:
               int var9 = this.j();
               return BigInteger.valueOf((long)var9);
            case -45:
               long var10 = this.k();
               return BigInteger.valueOf(var10);
            default:
               throw b("Integer", var1);
         }
      }
   }

   public float x() throws IOException {
      byte var1 = this.h();
      switch (var1) {
         case -54:
            return this.l();
         case -53:
            double var2 = this.m();
            return (float)var2;
         default:
            throw b("Float", var1);
      }
   }

   public double y() throws IOException {
      byte var1 = this.h();
      switch (var1) {
         case -54:
            float var2 = this.l();
            return (double)var2;
         case -53:
            return this.m();
         default:
            throw b("Float", var1);
      }
   }

   private void z() {
      if (this.p == null) {
         this.q = CharBuffer.allocate(this.h);
         this.p = navenlib.a.a.f.b.newDecoder().onMalformedInput(this.e).onUnmappableCharacter(this.f);
      } else {
         this.p.reset();
      }

      if (this.o == null) {
         this.o = new StringBuilder();
      } else {
         this.o.setLength(0);
      }
   }

   public String A() throws IOException {
      int var1 = this.F();
      if (var1 == 0) {
         return "";
      } else if (var1 > this.g) {
         throw new s(String.format("cannot unpack a String of size larger than %,d: %,d", this.g, var1), (long)var1);
      } else {
         this.z();
         if (this.j.c() - this.k >= var1) {
            return this.d(var1);
         } else {
            try {
               int var2 = var1;

               label69:
               while (var2 > 0) {
                  int var3 = this.j.c() - this.k;
                  if (var3 < var2) {
                     if (var3 == 0) {
                        this.d();
                        continue;
                     }

                     ByteBuffer var4 = this.j.d(this.k, var3);
                     int var5 = var4.position();
                     this.q.clear();
                     CoderResult var6 = this.p.decode(var4, this.q, false);
                     int var7 = var4.position() - var5;
                     this.k += var7;
                     var2 -= var7;
                     this.o.append((CharSequence)this.q.flip());
                     if (var6.isError()) {
                        this.b(var6);
                     }

                     if (!var6.isUnderflow() || var7 >= var3) {
                        continue;
                     }

                     int var8 = b(this.j.c(this.k));
                     ByteBuffer var9 = ByteBuffer.allocate(var8);
                     this.j.b(this.k, this.j.c() - this.k, var9);

                     while (true) {
                        this.d();
                        int var10 = var9.remaining();
                        if (this.j.c() >= var10) {
                           this.j.b(0, var10, var9);
                           this.k = var10;
                           var9.position(0);
                           this.q.clear();
                           var6 = this.p.decode(var9, this.q, false);
                           if (var6.isError()) {
                              this.b(var6);
                           }

                           if (var6.isOverflow() || var6.isUnderflow() && var9.position() < var9.limit()) {
                              try {
                                 var6.throwException();
                                 throw new p("Unexpected UTF-8 multibyte sequence");
                              } catch (Exception var12) {
                                 throw new p("Unexpected UTF-8 multibyte sequence", var12);
                              }
                           }

                           var2 -= var9.limit();
                           this.o.append((CharSequence)this.q.flip());
                           continue label69;
                        }

                        this.j.b(0, this.j.c(), var9);
                        this.k = this.j.c();
                     }
                  }

                  this.o.append(this.d(var2));
                  break;
               }

               return this.o.toString();
            } catch (CharacterCodingException var13) {
               throw new t(var13);
            }
         }
      }
   }

   private void b(CoderResult var1) throws CharacterCodingException {
      if (var1.isMalformed() && this.e == CodingErrorAction.REPORT || var1.isUnmappable() && this.f == CodingErrorAction.REPORT) {
         var1.throwException();
      }
   }

   private String d(int var1) {
      if (this.e == CodingErrorAction.REPLACE && this.f == CodingErrorAction.REPLACE && this.j.e()) {
         String var6 = new String(this.j.g(), this.j.h() + this.k, var1, navenlib.a.a.f.b);
         this.k += var1;
         return var6;
      } else {
         ByteBuffer var2 = this.j.d(this.k, var1);

         CharBuffer var3;
         try {
            var3 = this.p.decode(var2);
         } catch (CharacterCodingException var5) {
            throw new t(var5);
         }

         this.k += var1;
         return var3.toString();
      }
   }

   public Instant B() throws IOException {
      e var1 = this.E();
      return this.b(var1);
   }

   public Instant b(e var1) throws IOException {
      if (var1.b() != -1) {
         throw b("Timestamp", -1, var1.b());
      } else {
         switch (var1.d()) {
            case 4:
               long var2 = (long)this.j() & 4294967295L;
               return Instant.ofEpochSecond(var2);
            case 8:
               long var9 = this.k();
               int var10 = (int)(var9 >>> 34);
               long var7 = var9 & 17179869183L;
               return Instant.ofEpochSecond(var7, (long)var10);
            case 12:
               long var4 = (long)this.j() & 4294967295L;
               long var6 = this.k();
               return Instant.ofEpochSecond(var6, var4);
            default:
               throw new p(String.format("Timestamp extension type (%d) expects 4, 8, or 12 bytes of payload but got %d bytes", (byte)-1, var1.d()));
         }
      }
   }

   public int C() throws IOException {
      byte var1 = this.h();
      if (navenlib.a.a.g.f(var1)) {
         return var1 & 15;
      } else {
         switch (var1) {
            case -36:
               return this.I();
            case -35:
               return this.J();
            default:
               throw b("Array", var1);
         }
      }
   }

   public int D() throws IOException {
      byte var1 = this.h();
      if (navenlib.a.a.g.g(var1)) {
         return var1 & 15;
      } else {
         switch (var1) {
            case -34:
               return this.I();
            case -33:
               return this.J();
            default:
               throw b("Map", var1);
         }
      }
   }

   public e E() throws IOException {
      byte var1 = this.h();
      switch (var1) {
         case -57:
            navenlib.a.a.b.k var12 = this.b(2);
            byte var14 = var12.c(this.n);
            int var16 = var14 & 255;
            byte var17 = var12.c(this.n + 1);
            return new e(var17, var16);
         case -56:
            navenlib.a.a.b.k var11 = this.b(3);
            short var13 = var11.e(this.n);
            int var15 = var13 & '\uffff';
            byte var5 = var11.c(this.n + 2);
            return new e(var5, var15);
         case -55:
            navenlib.a.a.b.k var10 = this.b(5);
            int var3 = var10.f(this.n);
            if (var3 < 0) {
               throw j(var3);
            }

            byte var4 = var10.c(this.n + 4);
            return new e(var4, var3);
         case -54:
         case -53:
         case -52:
         case -51:
         case -50:
         case -49:
         case -48:
         case -47:
         case -46:
         case -45:
         default:
            throw b("Ext", var1);
         case -44:
            byte var9 = this.h();
            return new e(var9, 1);
         case -43:
            byte var8 = this.h();
            return new e(var8, 2);
         case -42:
            byte var7 = this.h();
            return new e(var7, 4);
         case -41:
            byte var6 = this.h();
            return new e(var6, 8);
         case -40:
            byte var2 = this.h();
            return new e(var2, 16);
      }
   }

   private int c(byte var1) throws IOException {
      switch (var1) {
         case -39:
            return this.H();
         case -38:
            return this.I();
         case -37:
            return this.J();
         default:
            return -1;
      }
   }

   private int d(byte var1) throws IOException {
      switch (var1) {
         case -60:
            return this.H();
         case -59:
            return this.I();
         case -58:
            return this.J();
         default:
            return -1;
      }
   }

   public int F() throws IOException {
      byte var1 = this.h();
      if (navenlib.a.a.g.h(var1)) {
         return var1 & 31;
      } else {
         int var2 = this.c(var1);
         if (var2 >= 0) {
            return var2;
         } else {
            if (this.d) {
               var2 = this.d(var1);
               if (var2 >= 0) {
                  return var2;
               }
            }

            throw b("String", var1);
         }
      }
   }

   public int G() throws IOException {
      byte var1 = this.h();
      if (navenlib.a.a.g.h(var1)) {
         return var1 & 31;
      } else {
         int var2 = this.d(var1);
         if (var2 >= 0) {
            return var2;
         } else {
            if (this.c) {
               var2 = this.c(var1);
               if (var2 >= 0) {
                  return var2;
               }
            }

            throw b("Binary", var1);
         }
      }
   }

   private void e(int var1) throws IOException {
      if (var1 < 0) {
         throw new IllegalArgumentException("payload size must be >= 0: " + var1);
      } else {
         while (true) {
            int var2 = this.j.c() - this.k;
            if (var2 >= var1) {
               this.k += var1;
               return;
            }

            this.k += var2;
            var1 -= var2;
            this.d();
         }
      }
   }

   public void b(ByteBuffer var1) throws IOException {
      while (true) {
         int var2 = var1.remaining();
         int var3 = this.j.c() - this.k;
         if (var3 >= var2) {
            this.j.b(this.k, var2, var1);
            this.k += var2;
            return;
         }

         this.j.b(this.k, var3, var1);
         this.k += var3;
         this.d();
      }
   }

   public void b(navenlib.a.a.b.k var1, int var2, int var3) throws IOException {
      while (true) {
         int var4 = this.j.c() - this.k;
         if (var4 >= var3) {
            var1.b(var2, this.j, this.k, var3);
            this.k += var3;
            return;
         }

         var1.b(var2, this.j, this.k, var4);
         var2 += var4;
         var3 -= var4;
         this.k += var4;
         this.d();
      }
   }

   public void b(byte[] var1) throws IOException {
      this.b(var1, 0, var1.length);
   }

   public byte[] f(int var1) throws IOException {
      byte[] var2 = new byte[var1];
      this.b(var2);
      return var2;
   }

   public void b(byte[] var1, int var2, int var3) throws IOException {
      while (true) {
         int var4 = this.j.c() - this.k;
         if (var4 >= var3) {
            this.j.b(this.k, var1, var2, var3);
            this.k += var3;
            return;
         }

         this.j.b(this.k, var1, var2, var4);
         var2 += var4;
         var3 -= var4;
         this.k += var4;
         this.d();
      }
   }

   public navenlib.a.a.b.k g(int var1) throws IOException {
      int var2 = this.j.c() - this.k;
      if (var2 >= var1) {
         navenlib.a.a.b.k var4 = this.j.b(this.k, var1);
         this.k += var1;
         return var4;
      } else {
         navenlib.a.a.b.k var3 = navenlib.a.a.b.k.b(var1);
         this.b(var3, 0, var1);
         return var3;
      }
   }

   private int H() throws IOException {
      byte var1 = this.h();
      return var1 & 0xFF;
   }

   private int I() throws IOException {
      short var1 = this.i();
      return var1 & 65535;
   }

   private int J() throws IOException {
      int var1 = this.j();
      if (var1 < 0) {
         throw j(var1);
      } else {
         return var1;
      }
   }

   @Override
   public void close() throws IOException {
      this.l = this.l + (long)this.k;
      this.j = b;
      this.k = 0;
      this.i.close();
   }

   private static v e(byte var0) {
      BigInteger var1 = BigInteger.valueOf((long)(var0 & 255));
      return new v(var1);
   }

   private static v b(short var0) {
      BigInteger var1 = BigInteger.valueOf((long)(var0 & '\uffff'));
      return new v(var1);
   }

   private static v h(int var0) {
      BigInteger var1 = BigInteger.valueOf((long)(var0 & 2147483647) + 2147483648L);
      return new v(var1);
   }

   private static v b(long var0) {
      BigInteger var2 = BigInteger.valueOf(var0 + Long.MAX_VALUE + 1L).setBit(63);
      return new v(var2);
   }

   private static v c(short var0) {
      BigInteger var1 = BigInteger.valueOf((long)var0);
      return new v(var1);
   }

   private static v i(int var0) {
      BigInteger var1 = BigInteger.valueOf((long)var0);
      return new v(var1);
   }

   private static v c(long var0) {
      BigInteger var2 = BigInteger.valueOf(var0);
      return new v(var2);
   }

   private static s j(int var0) {
      long var1 = (long)(var0 & 2147483647) + 2147483648L;
      return new s(var1);
   }
}


