package navenlib.a.b;

import navenlib.a.a.MessagePack;
import navenlib.a.a.MessageStringCodingException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

abstract class VariableRawAccessor extends VariableValueAccessor implements RawValue {
   final Variable a;

   VariableRawAccessor(Variable paramVariable) {
      super(paramVariable);
      this.a = paramVariable;
   }

   @Override
   public RawValue asRawValue() {
      return this;
   }

   @Override
   public byte[] asByteArray() {
      return (byte[])this.a.objectValue;
   }

   @Override
   public ByteBuffer asByteBuffer() {
      return ByteBuffer.wrap(this.asByteArray());
   }

   @Override
   public String asString() {
      byte[] localByteArray = (byte[])this.a.objectValue;

      try {
         CharsetDecoder localCharsetDecoder = MessagePack.b.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
         return localCharsetDecoder.decode(ByteBuffer.wrap(localByteArray)).toString();
      } catch (CharacterCodingException caughtCharacterCodingException) {
         throw new MessageStringCodingException(caughtCharacterCodingException);
      }
   }

   @Override
   public String L() {
      byte[] localByteArray = (byte[])this.a.objectValue;

      try {
         CharsetDecoder localCharsetDecoder = MessagePack.b.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
         return localCharsetDecoder.decode(ByteBuffer.wrap(localByteArray)).toString();
      } catch (CharacterCodingException caughtCharacterCodingException) {
         throw new MessageStringCodingException(caughtCharacterCodingException);
      }
   }
}


