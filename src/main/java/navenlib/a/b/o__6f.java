package navenlib.a.b;

import navenlib.a.a.f;
import navenlib.a.a.t;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

abstract class o__6f extends k__6b implements T__54 {
   final j__6a a;

   o__6f(j__6a var1) {
      super(var1);
      this.a = var1;
   }

   @Override
   public T__54 x() {
      return this;
   }

   @Override
   public byte[] ar() {
      return (byte[])this.a.o;
   }

   @Override
   public ByteBuffer as() {
      return ByteBuffer.wrap(this.ar());
   }

   @Override
   public String at() {
      byte[] var1 = (byte[])this.a.o;

      try {
         CharsetDecoder var2 = f.b.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
         return var2.decode(ByteBuffer.wrap(var1)).toString();
      } catch (CharacterCodingException var3) {
         throw new t(var3);
      }
   }

   @Override
   public String L() {
      byte[] var1 = (byte[])this.a.o;

      try {
         CharsetDecoder var2 = f.b.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
         return var2.decode(ByteBuffer.wrap(var1)).toString();
      } catch (CharacterCodingException var3) {
         throw new t(var3);
      }
   }
}


