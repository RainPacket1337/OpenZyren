package navenlib.a.b.a;
import navenlib.a.b.ImmutableArrayValue;
import navenlib.a.b.ImmutableBinaryValue;
import navenlib.a.b.ImmutableBooleanValue;
import navenlib.a.b.ImmutableExtensionValue;
import navenlib.a.b.ImmutableFloatValue;
import navenlib.a.b.ImmutableIntegerValue;
import navenlib.a.b.ImmutableMapValue;
import navenlib.a.b.ImmutableNilValue;
import navenlib.a.b.ImmutableNumberValue;
import navenlib.a.b.ImmutableStringValue;
import navenlib.a.b.ImmutableTimestampValue;
import navenlib.a.b.RawValue;

import navenlib.a.b.ImmutableRawValue;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

public abstract class AbstractImmutableRawValue extends AbstractImmutableValue implements ImmutableRawValue {
   protected final byte[] b;
   private volatile String c;
   private volatile CharacterCodingException d;
   private static final char[] e = "0123456789ABCDEF".toCharArray();

   public AbstractImmutableRawValue(byte[] paramByteArray) {
      this.b = paramByteArray;
   }

   public AbstractImmutableRawValue(String paramString) {
      this.c = paramString;
      this.b = paramString.getBytes(navenlib.a.a.MessagePack.b);
   }

   @Override
   public ImmutableRawValue asImmutableRawValue() {
      return this;
   }

   @Override
   public byte[] asByteArray() {
      return Arrays.copyOf(this.b, this.b.length);
   }

   @Override
   public ByteBuffer asByteBuffer() {
      return ByteBuffer.wrap(this.b).asReadOnlyBuffer();
   }

   @Override
   public String asString() {
      if (this.c == null) {
         this.W();
      }

      if (this.d != null) {
         throw new navenlib.a.a.MessageStringCodingException(this.d);
      } else {
         return this.c;
      }
   }

   @Override
   public String toJson() {
      StringBuilder localStringBuilder = new StringBuilder();
      b(localStringBuilder, this.toString());
      return localStringBuilder.toString();
   }

   private void W() {
      synchronized (this.b) {
         if (this.c == null) {
            try {
               CharsetDecoder localCharsetDecoder = navenlib.a.a.MessagePack.b.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
               this.c = localCharsetDecoder.decode(this.asByteBuffer()).toString();
            } catch (CharacterCodingException caughtCharacterCodingException) {
               try {
                  CharsetDecoder localCharsetDecoder2 = navenlib.a.a.MessagePack.b.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
                  this.c = localCharsetDecoder2.decode(this.asByteBuffer()).toString();
               } catch (CharacterCodingException caughtCharacterCodingException2) {
                  throw new navenlib.a.a.MessageStringCodingException(caughtCharacterCodingException2);
               }

               this.d = caughtCharacterCodingException;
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

   static void b(StringBuilder paramStringBuilder, String paramString) {
      paramStringBuilder.append("\"");

      for (int index = 0; index < paramString.length(); index++) {
         char localChar = paramString.charAt(index);
         if (localChar < ' ') {
            switch (localChar) {
               case '\b':
                  paramStringBuilder.append("\\b");
                  break;
               case '\t':
                  paramStringBuilder.append("\\t");
                  break;
               case '\n':
                  paramStringBuilder.append("\\n");
                  break;
               case '\u000b':
               default:
                  b(paramStringBuilder, localChar);
                  break;
               case '\f':
                  paramStringBuilder.append("\\f");
                  break;
               case '\r':
                  paramStringBuilder.append("\\r");
            }
         } else if (localChar <= 127) {
            switch (localChar) {
               case '"':
                  paramStringBuilder.append("\\\"");
                  break;
               case '\\':
                  paramStringBuilder.append("\\\\");
                  break;
               default:
                  paramStringBuilder.append(localChar);
            }
         } else if (localChar >= '\ud800' && localChar <= '\udfff') {
            b(paramStringBuilder, localChar);
         } else {
            paramStringBuilder.append(localChar);
         }
      }

      paramStringBuilder.append("\"");
   }

   private static void b(StringBuilder paramStringBuilder, int paramInt) {
      paramStringBuilder.append("\\u");
      paramStringBuilder.append(e[paramInt >> 12 & 15]);
      paramStringBuilder.append(e[paramInt >> 8 & 15]);
      paramStringBuilder.append(e[paramInt >> 4 & 15]);
      paramStringBuilder.append(e[paramInt & 15]);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableTimestampValue asImmutableTimestampValue() {
      return super.asImmutableTimestampValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableExtensionValue asExtensionValue() {
      return super.asExtensionValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableMapValue asImmutableMapValue() {
      return super.asImmutableMapValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableArrayValue asImmutableArrayValue() {
      return super.asImmutableArrayValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableStringValue asImmutableStringValue() {
      return super.asImmutableStringValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableBinaryValue asImmutableBinaryValue() {
      return super.asImmutableBinaryValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableFloatValue asImmutableFloatValue() {
      return super.asImmutableFloatValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableIntegerValue asImmutableIntegerValue() {
      return super.asImmutableIntegerValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableNumberValue asNumberValue() {
      return super.asNumberValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableBooleanValue asImmutableBooleanValue() {
      return super.asImmutableBooleanValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public ImmutableNilValue asImmutableNilValue() {
      return super.asImmutableNilValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isTimestampValue() {
      return super.isTimestampValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isExtensionValue() {
      return super.isExtensionValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isMapValue() {
      return super.isMapValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isArrayValue() {
      return super.isArrayValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isStringValue() {
      return super.isStringValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isBinaryValue() {
      return super.isBinaryValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isRawValue() {
      return super.isRawValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isFloatValue() {
      return super.isFloatValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isIntegerValue() {
      return super.isIntegerValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isNumberValue() {
      return super.isNumberValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isBooleanValue() {
      return super.isBooleanValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public boolean isNilValue() {
      return super.isNilValue();
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public RawValue asRawValue() {
      return this.asImmutableRawValue();
   }
}


