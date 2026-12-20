package navenlib.a.b.a;
import navenlib.a.b.C__43;
import navenlib.a.b.D__44;
import navenlib.a.b.E__45;
import navenlib.a.b.F__46;
import navenlib.a.b.G__47;
import navenlib.a.b.H__48;
import navenlib.a.b.I__49;
import navenlib.a.b.J__4a;
import navenlib.a.b.K__4b;
import navenlib.a.b.M__4d;
import navenlib.a.b.N__4e;
import navenlib.a.b.T__54;

import navenlib.a.b.L__4c;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

public abstract class c extends b implements L__4c {
   protected final byte[] b;
   private volatile String c;
   private volatile CharacterCodingException d;
   private static final char[] e = "0123456789ABCDEF".toCharArray();

   public c(byte[] var1) {
      this.b = var1;
   }

   public c(String var1) {
      this.c = var1;
      this.b = var1.getBytes(navenlib.a.a.f.b);
   }

   @Override
   public L__4c Q() {
      return this;
   }

   @Override
   public byte[] ar() {
      return Arrays.copyOf(this.b, this.b.length);
   }

   @Override
   public ByteBuffer as() {
      return ByteBuffer.wrap(this.b).asReadOnlyBuffer();
   }

   @Override
   public String at() {
      if (this.c == null) {
         this.W();
      }

      if (this.d != null) {
         throw new navenlib.a.a.t(this.d);
      } else {
         return this.c;
      }
   }

   @Override
   public String E() {
      StringBuilder var1 = new StringBuilder();
      b(var1, this.toString());
      return var1.toString();
   }

   private void W() {
      synchronized (this.b) {
         if (this.c == null) {
            try {
               CharsetDecoder var2 = navenlib.a.a.f.b.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
               this.c = var2.decode(this.as()).toString();
            } catch (CharacterCodingException var6) {
               try {
                  CharsetDecoder var3 = navenlib.a.a.f.b.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
                  this.c = var3.decode(this.as()).toString();
               } catch (CharacterCodingException var5) {
                  throw new navenlib.a.a.t(var5);
               }

               this.d = var6;
            }
         }
      }
   }

   @Override
   public String toString() {
      if (this.c == null) {
         this.W();
      }

      return this.c;
   }

   static void b(StringBuilder var0, String var1) {
      var0.append("\"");

      for (int var2 = 0; var2 < var1.length(); var2++) {
         char var3 = var1.charAt(var2);
         if (var3 < ' ') {
            switch (var3) {
               case '\b':
                  var0.append("\\b");
                  break;
               case '\t':
                  var0.append("\\t");
                  break;
               case '\n':
                  var0.append("\\n");
                  break;
               case '\u000b':
               default:
                  b(var0, var3);
                  break;
               case '\f':
                  var0.append("\\f");
                  break;
               case '\r':
                  var0.append("\\r");
            }
         } else if (var3 <= 127) {
            switch (var3) {
               case '"':
                  var0.append("\\\"");
                  break;
               case '\\':
                  var0.append("\\\\");
                  break;
               default:
                  var0.append(var3);
            }
         } else if (var3 >= '\ud800' && var3 <= '\udfff') {
            b(var0, var3);
         } else {
            var0.append(var3);
         }
      }

      var0.append("\"");
   }

   private static void b(StringBuilder var0, int var1) {
      var0.append("\\u");
      var0.append(e[var1 >> 12 & 15]);
      var0.append(e[var1 >> 8 & 15]);
      var0.append(e[var1 >> 4 & 15]);
      var0.append(e[var1 & 15]);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public N__4e T() {
      return super.T();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public F__46 C() {
      return super.C();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public I__49 P() {
      return super.P();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public C__43 O() {
      return super.O();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public M__4d S() {
      return super.S();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public D__44 R() {
      return super.R();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public G__47 N() {
      return super.N();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public H__48 M() {
      return super.M();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public K__4b u() {
      return super.u();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public E__45 L() {
      return super.L();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public J__4a K() {
      return super.K();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean r() {
      return super.r();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean q() {
      return super.q();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean p() {
      return super.p();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean o() {
      return super.o();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean n() {
      return super.n();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean m() {
      return super.m();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean l() {
      return super.l();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean k() {
      return super.k();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean j() {
      return super.j();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean i() {
      return super.i();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean h() {
      return super.h();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean g() {
      return super.g();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public T__54 x() {
      return this.Q();
   }
}


