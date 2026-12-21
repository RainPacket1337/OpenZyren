package navenlib.a.a;

import navenlib.a.b.ImmutableValue;
import navenlib.a.b.Value;
import navenlib.a.b.ValueFactory;
import navenlib.a.b.Variable;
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

public class MessageUnpacker implements Closeable {
   private static final navenlib.a.a.b.MessageBuffer b = navenlib.a.a.b.MessageBuffer.b(new byte[0]);
   private final boolean c;
   private final boolean d;
   private final CodingErrorAction e;
   private final CodingErrorAction f;
   private final int g;
   private final int h;
   private navenlib.a.a.b.MessageBufferInput input;
   private navenlib.a.a.b.MessageBuffer buffer = b;
   private int position;
   private long totalReadBytes;
   private final navenlib.a.a.b.MessageBuffer m = navenlib.a.a.b.MessageBuffer.b(8);
   private int n;
   private StringBuilder o;
   private CharsetDecoder p;
   private CharBuffer q;
   private static final String r = "";
   static final boolean s = !MessageUnpacker.class.desiredAssertionStatus();

   protected MessageUnpacker(navenlib.a.a.b.MessageBufferInput paramMessageBufferInput, UnpackerConfig paramUnpackerConfig) {
      this.input = navenlib.a.a.Preconditions.b(paramMessageBufferInput, "MessageBufferInput is null");
      this.c = paramUnpackerConfig.c();
      this.d = paramUnpackerConfig.d();
      this.e = paramUnpackerConfig.e();
      this.f = paramUnpackerConfig.f();
      this.g = paramUnpackerConfig.g();
      this.h = paramUnpackerConfig.h();
   }

   public navenlib.a.a.b.MessageBufferInput reset(navenlib.a.a.b.MessageBufferInput paramMessageBufferInput) throws IOException {
      navenlib.a.a.b.MessageBufferInput localMessageBufferInput = navenlib.a.a.Preconditions.b(paramMessageBufferInput, "MessageBufferInput is null");
      navenlib.a.a.b.MessageBufferInput localMessageBufferInput2 = this.input;
      this.input = localMessageBufferInput;
      this.buffer = b;
      this.position = 0;
      this.totalReadBytes = 0L;
      return localMessageBufferInput2;
   }

   public long getTotalReadBytes() {
      return this.totalReadBytes + (long)this.position;
   }

   private navenlib.a.a.b.MessageBuffer c() throws IOException {
      navenlib.a.a.b.MessageBuffer localMessageBuffer = this.input.b();
      if (localMessageBuffer == null) {
         throw new MessageInsufficientBufferException();
      } else if (!s && this.buffer == null) {
         throw new AssertionError();
      } else {
         this.totalReadBytes = this.totalReadBytes + (long)this.buffer.c();
         return localMessageBuffer;
      }
   }

   private void d() throws IOException {
      this.buffer = this.c();
      this.position = 0;
   }

   private navenlib.a.a.b.MessageBuffer b(int paramInt) throws IOException {
      int localInt = this.buffer.c() - this.position;
      if (localInt >= paramInt) {
         this.n = this.position;
         this.position += paramInt;
         return this.buffer;
      } else {
         int localInt2 = 0;
         if (localInt > 0) {
            this.m.b(0, this.buffer, this.position, localInt);
            paramInt -= localInt;
            localInt2 += localInt;
         }

         while (true) {
            this.d();
            int localInt3 = this.buffer.c();
            if (localInt3 >= paramInt) {
               this.m.b(localInt2, this.buffer, 0, paramInt);
               this.position = paramInt;
               this.n = 0;
               return this.m;
            }

            this.m.b(localInt2, this.buffer, 0, localInt3);
            paramInt -= localInt3;
            localInt2 += localInt3;
         }
      }
   }

   private static int b(byte paramByte) {
      return Integer.numberOfLeadingZeros(~(paramByte & 0xFF) << 24);
   }

   public boolean hasNext() throws IOException {
      return this.f();
   }

   private boolean f() throws IOException {
      while (this.buffer.c() <= this.position) {
         navenlib.a.a.b.MessageBuffer localMessageBuffer = this.input.b();
         if (localMessageBuffer == null) {
            return false;
         }

         this.totalReadBytes = this.totalReadBytes + (long)this.buffer.c();
         this.buffer = localMessageBuffer;
         this.position = 0;
      }

      return true;
   }

   public MessageFormat getNextFormat() throws IOException {
      if (!this.f()) {
         throw new MessageInsufficientBufferException();
      } else {
         byte localByte = this.buffer.c(this.position);
         return navenlib.a.a.MessageFormat.valueOfCode(localByte);
      }
   }

   private byte h() throws IOException {
      if (this.buffer.c() > this.position) {
         byte localByte = this.buffer.c(this.position);
         this.position++;
         return localByte;
      } else {
         this.d();
         if (this.buffer.c() > 0) {
            byte localByte2 = this.buffer.c(0);
            this.position = 1;
            return localByte2;
         } else {
            return this.h();
         }
      }
   }

   private short i() throws IOException {
      navenlib.a.a.b.MessageBuffer localMessageBuffer = this.b(2);
      return localMessageBuffer.e(this.n);
   }

   private int j() throws IOException {
      navenlib.a.a.b.MessageBuffer localMessageBuffer = this.b(4);
      return localMessageBuffer.f(this.n);
   }

   private long k() throws IOException {
      navenlib.a.a.b.MessageBuffer localMessageBuffer = this.b(8);
      return localMessageBuffer.h(this.n);
   }

   private float l() throws IOException {
      navenlib.a.a.b.MessageBuffer localMessageBuffer = this.b(4);
      return localMessageBuffer.g(this.n);
   }

   private double m() throws IOException {
      navenlib.a.a.b.MessageBuffer localMessageBuffer = this.b(8);
      return localMessageBuffer.i(this.n);
   }

   public void skipValue() throws IOException {
      this.skipValue(1);
   }

   public void skipValue(int paramInt) throws IOException {
      while (paramInt > 0) {
         byte localByte = this.h();
         MessageFormat localMessageFormat = navenlib.a.a.MessageFormat.valueOfCode(localByte);
         switch (navenlib.a.a.UnpackerSwitchTable.b[localMessageFormat.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            default:
               break;
            case 5:
               int localInt = localByte & 15;
               paramInt += localInt * 2;
               break;
            case 6:
               int localInt2 = localByte & 15;
               paramInt += localInt2;
               break;
            case 7:
               int localInt3 = localByte & 31;
               this.e(localInt3);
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
               int localInt4 = this.J();
               this.e(1);
               this.e(localInt4);
               break;
            case 32:
               paramInt += this.I();
               break;
            case 33:
               paramInt += this.J();
               break;
            case 34:
               paramInt += this.I() * 2;
               break;
            case 35:
               paramInt += this.J() * 2;
               break;
            case 36:
               throw new MessageNeverUsedFormatException("Encountered 0xC1 \"NEVER_USED\" byte");
         }

         paramInt--;
      }
   }

   private static MessagePackException b(String paramString, byte paramByte) {
      MessageFormat localMessageFormat = navenlib.a.a.MessageFormat.valueOfCode(paramByte);
      if (localMessageFormat == navenlib.a.a.MessageFormat.NEVER_USED) {
         return new MessageNeverUsedFormatException(String.format("Expected %s, but encountered 0xC1 \"NEVER_USED\" byte", paramString));
      } else {
         String localString = localMessageFormat.getValueType().name();
         String localString2 = localString.substring(0, 1) + localString.substring(1).toLowerCase();
         return new MessageTypeException(String.format("Expected %s, but got %s (%02x)", paramString, localString2, paramByte));
      }
   }

   private static MessagePackException b(String paramString, int paramInt, int paramInt2) {
      return new MessageTypeException(String.format("Expected extension type %s (%d), but got extension type %d", paramString, paramInt, paramInt2));
   }

   public ImmutableValue unpackValue() throws IOException {
      MessageFormat localMessageFormat = this.getNextFormat();
      switch (navenlib.a.a.UnpackerSwitchTable.c[localMessageFormat.getValueType().ordinal()]) {
         case 1:
            this.h();
            return ValueFactory.b();
         case 2:
            return ValueFactory.b(this.unpackBoolean());
         case 3:
            if (localMessageFormat == navenlib.a.a.MessageFormat.UINT64) {
               return ValueFactory.b(this.unpackBigInteger());
            }

            return ValueFactory.b(this.unpackLong());
         case 4:
            return ValueFactory.b(this.unpackDouble());
         case 5:
            int localInt = this.unpackRawStringHeader();
            if (localInt > this.g) {
               throw new MessageSizeException(String.format("cannot unpack a String of size larger than %,d: %,d", this.g, localInt), (long)localInt);
            }

            return ValueFactory.c(this.readPayload(localInt), true);
         case 6:
            int localInt2 = this.unpackBinaryHeader();
            return ValueFactory.b(this.readPayload(localInt2), true);
         case 7:
            int localInt3 = this.unpackArrayHeader();
            Value[] localValueArray = new Value[localInt3];

            for (int index = 0; index < localInt3; index++) {
               localValueArray[index] = this.unpackValue();
            }

            return ValueFactory.b(localValueArray, true);
         case 8:
            int localInt4 = this.unpackMapHeader();
            Value[] localValueArray2 = new Value[localInt4 * 2];

            for (int index2 = 0; index2 < localInt4 * 2; index2++) {
               localValueArray2[index2] = this.unpackValue();
               localValueArray2[index2] = this.unpackValue();
               index2++;
            }

            return ValueFactory.c(localValueArray2, true);
         case 9:
            ExtensionTypeHeader localExtensionTypeHeader = this.unpackExtensionTypeHeader();
            switch (localExtensionTypeHeader.getType()) {
               case -1:
                  return ValueFactory.b(this.unpackTimestamp(localExtensionTypeHeader));
               default:
                  return ValueFactory.b(localExtensionTypeHeader.getType(), this.readPayload(localExtensionTypeHeader.getLength()));
            }
         default:
            throw new MessageNeverUsedFormatException("Unknown value type");
      }
   }

   public Variable unpackValue(Variable paramVariable) throws IOException {
      MessageFormat localMessageFormat = this.getNextFormat();
      switch (navenlib.a.a.UnpackerSwitchTable.c[localMessageFormat.getValueType().ordinal()]) {
         case 1:
            this.h();
            paramVariable.b();
            return paramVariable;
         case 2:
            paramVariable.b(this.unpackBoolean());
            return paramVariable;
         case 3:
            switch (navenlib.a.a.UnpackerSwitchTable.b[localMessageFormat.ordinal()]) {
               case 16:
                  paramVariable.b(this.unpackBigInteger());
                  return paramVariable;
               default:
                  paramVariable.b(this.unpackLong());
                  return paramVariable;
            }
         case 4:
            paramVariable.b(this.unpackDouble());
            return paramVariable;
         case 5:
            int localInt = this.unpackRawStringHeader();
            if (localInt > this.g) {
               throw new MessageSizeException(String.format("cannot unpack a String of size larger than %,d: %,d", this.g, localInt), (long)localInt);
            }

            paramVariable.c(this.readPayload(localInt));
            return paramVariable;
         case 6:
            int localInt2 = this.unpackBinaryHeader();
            paramVariable.b(this.readPayload(localInt2));
            return paramVariable;
         case 7:
            int localInt3 = this.unpackArrayHeader();
            Value[] localValueArray = new Value[localInt3];

            for (int index = 0; index < localInt3; index++) {
               localValueArray[index] = this.unpackValue();
            }

            paramVariable.b(localValueArray);
            return paramVariable;
         case 8:
            int localInt4 = this.unpackMapHeader();
            Value[] localValueArray2 = new Value[localInt4 * 2];

            for (int index2 = 0; index2 < localInt4 * 2; index2++) {
               localValueArray2[index2] = this.unpackValue();
               localValueArray2[index2] = this.unpackValue();
               index2++;
            }

            paramVariable.c(localValueArray2);
            return paramVariable;
         case 9:
            ExtensionTypeHeader localExtensionTypeHeader = this.unpackExtensionTypeHeader();
            switch (localExtensionTypeHeader.getType()) {
               case -1:
                  paramVariable.b(this.unpackTimestamp(localExtensionTypeHeader));
                  break;
               default:
                  paramVariable.b(localExtensionTypeHeader.getType(), this.readPayload(localExtensionTypeHeader.getLength()));
            }

            return paramVariable;
         default:
            throw new MessageFormatException("Unknown value type");
      }
   }

   public void unpackNil() throws IOException {
      byte localByte = this.h();
      if (localByte != -64) {
         throw b("Nil", localByte);
      }
   }

   public boolean tryUnpackNil() throws IOException {
      if (!this.f()) {
         throw new MessageInsufficientBufferException();
      } else {
         byte localByte = this.buffer.c(this.position);
         if (localByte == -64) {
            this.h();
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean unpackBoolean() throws IOException {
      byte localByte = this.h();
      if (localByte == -62) {
         return false;
      } else if (localByte == -61) {
         return true;
      } else {
         throw b("boolean", localByte);
      }
   }

   public byte unpackByte() throws IOException {
      byte localByte = this.h();
      if (navenlib.a.a.MessagePackCode.b(localByte)) {
         return localByte;
      } else {
         switch (localByte) {
            case -52:
               byte localByte2 = this.h();
               if (localByte2 < 0) {
                  throw e(localByte2);
               }

               return localByte2;
            case -51:
               short localShort = this.i();
               if (localShort >= 0 && localShort <= 127) {
                  return (byte)localShort;
               }

               throw b(localShort);
            case -50:
               int localInt = this.j();
               if (localInt >= 0 && localInt <= 127) {
                  return (byte)localInt;
               }

               throw h(localInt);
            case -49:
               long localLong = this.k();
               if (localLong >= 0L && localLong <= 127L) {
                  return (byte)((int)localLong);
               }

               throw b(localLong);
            case -48:
               return this.h();
            case -47:
               short localShort2 = this.i();
               if (localShort2 >= -128 && localShort2 <= 127) {
                  return (byte)localShort2;
               }

               throw c(localShort2);
            case -46:
               int localInt2 = this.j();
               if (localInt2 >= -128 && localInt2 <= 127) {
                  return (byte)localInt2;
               }

               throw i(localInt2);
            case -45:
               long localLong2 = this.k();
               if (localLong2 >= -128L && localLong2 <= 127L) {
                  return (byte)((int)localLong2);
               }

               throw c(localLong2);
            default:
               throw b("Integer", localByte);
         }
      }
   }

   public short unpackShort() throws IOException {
      byte localByte = this.h();
      if (navenlib.a.a.MessagePackCode.b(localByte)) {
         return (short)localByte;
      } else {
         switch (localByte) {
            case -52:
               byte localByte2 = this.h();
               return (short)(localByte2 & 255);
            case -51:
               short localShort = this.i();
               if (localShort < 0) {
                  throw b(localShort);
               }

               return localShort;
            case -50:
               int localInt = this.j();
               if (localInt >= 0 && localInt <= 32767) {
                  return (short)localInt;
               }

               throw h(localInt);
            case -49:
               long localLong = this.k();
               if (localLong >= 0L && localLong <= 32767L) {
                  return (short)((int)localLong);
               }

               throw b(localLong);
            case -48:
               byte localByte3 = this.h();
               return (short)localByte3;
            case -47:
               return this.i();
            case -46:
               int localInt2 = this.j();
               if (localInt2 >= -32768 && localInt2 <= 32767) {
                  return (short)localInt2;
               }

               throw i(localInt2);
            case -45:
               long localLong2 = this.k();
               if (localLong2 >= -32768L && localLong2 <= 32767L) {
                  return (short)((int)localLong2);
               }

               throw c(localLong2);
            default:
               throw b("Integer", localByte);
         }
      }
   }

   public int unpackInt() throws IOException {
      byte localByte = this.h();
      if (navenlib.a.a.MessagePackCode.b(localByte)) {
         return localByte;
      } else {
         switch (localByte) {
            case -52:
               byte localByte2 = this.h();
               return localByte2 & 0xFF;
            case -51:
               short localShort = this.i();
               return localShort & 65535;
            case -50:
               int localInt = this.j();
               if (localInt < 0) {
                  throw h(localInt);
               }

               return localInt;
            case -49:
               long localLong = this.k();
               if (localLong >= 0L && localLong <= 2147483647L) {
                  return (int)localLong;
               }

               throw b(localLong);
            case -48:
               return this.h();
            case -47:
               return this.i();
            case -46:
               return this.j();
            case -45:
               long localLong2 = this.k();
               if (localLong2 >= -2147483648L && localLong2 <= 2147483647L) {
                  return (int)localLong2;
               }

               throw c(localLong2);
            default:
               throw b("Integer", localByte);
         }
      }
   }

   public long unpackLong() throws IOException {
      byte localByte = this.h();
      if (navenlib.a.a.MessagePackCode.b(localByte)) {
         return (long)localByte;
      } else {
         switch (localByte) {
            case -52:
               byte localByte2 = this.h();
               return (long)(localByte2 & 255);
            case -51:
               short localShort = this.i();
               return (long)(localShort & '\uffff');
            case -50:
               int localInt = this.j();
               if (localInt < 0) {
                  return (long)(localInt & 2147483647) + 2147483648L;
               }

               return (long)localInt;
            case -49:
               long localLong = this.k();
               if (localLong < 0L) {
                  throw b(localLong);
               }

               return localLong;
            case -48:
               byte localByte3 = this.h();
               return (long)localByte3;
            case -47:
               short localShort2 = this.i();
               return (long)localShort2;
            case -46:
               int localInt2 = this.j();
               return (long)localInt2;
            case -45:
               return this.k();
            default:
               throw b("Integer", localByte);
         }
      }
   }

   public BigInteger unpackBigInteger() throws IOException {
      byte localByte = this.h();
      if (navenlib.a.a.MessagePackCode.b(localByte)) {
         return BigInteger.valueOf((long)localByte);
      } else {
         switch (localByte) {
            case -52:
               byte localByte2 = this.h();
               return BigInteger.valueOf((long)(localByte2 & 255));
            case -51:
               short localShort = this.i();
               return BigInteger.valueOf((long)(localShort & '\uffff'));
            case -50:
               int localInt = this.j();
               if (localInt < 0) {
                  return BigInteger.valueOf((long)(localInt & 2147483647) + 2147483648L);
               }

               return BigInteger.valueOf((long)localInt);
            case -49:
               long localLong = this.k();
               if (localLong < 0L) {
                  return BigInteger.valueOf(localLong + Long.MAX_VALUE + 1L).setBit(63);
               }

               return BigInteger.valueOf(localLong);
            case -48:
               byte localByte3 = this.h();
               return BigInteger.valueOf((long)localByte3);
            case -47:
               short localShort2 = this.i();
               return BigInteger.valueOf((long)localShort2);
            case -46:
               int localInt2 = this.j();
               return BigInteger.valueOf((long)localInt2);
            case -45:
               long localLong2 = this.k();
               return BigInteger.valueOf(localLong2);
            default:
               throw b("Integer", localByte);
         }
      }
   }

   public float unpackFloat() throws IOException {
      byte localByte = this.h();
      switch (localByte) {
         case -54:
            return this.l();
         case -53:
            double localDouble = this.m();
            return (float)localDouble;
         default:
            throw b("Float", localByte);
      }
   }

   public double unpackDouble() throws IOException {
      byte localByte = this.h();
      switch (localByte) {
         case -54:
            float localFloat = this.l();
            return (double)localFloat;
         case -53:
            return this.m();
         default:
            throw b("Float", localByte);
      }
   }

   private void z() {
      if (this.p == null) {
         this.q = CharBuffer.allocate(this.h);
         this.p = navenlib.a.a.MessagePack.b.newDecoder().onMalformedInput(this.e).onUnmappableCharacter(this.f);
      } else {
         this.p.reset();
      }

      if (this.o == null) {
         this.o = new StringBuilder();
      } else {
         this.o.setLength(0);
      }
   }

   public String unpackString() throws IOException {
      int localInt = this.unpackRawStringHeader();
      if (localInt == 0) {
         return "";
      } else if (localInt > this.g) {
         throw new MessageSizeException(String.format("cannot unpack a String of size larger than %,d: %,d", this.g, localInt), (long)localInt);
      } else {
         this.z();
         if (this.buffer.c() - this.position >= localInt) {
            return this.d(localInt);
         } else {
            try {
               int localInt2 = localInt;

               label69:
               while (localInt2 > 0) {
                  int localInt3 = this.buffer.c() - this.position;
                  if (localInt3 < localInt2) {
                     if (localInt3 == 0) {
                        this.d();
                        continue;
                     }

                     ByteBuffer localByteBuffer = this.buffer.d(this.position, localInt3);
                     int localInt4 = localByteBuffer.position();
                     this.q.clear();
                     CoderResult localCoderResult = this.p.decode(localByteBuffer, this.q, false);
                     int localInt5 = localByteBuffer.position() - localInt4;
                     this.position += localInt5;
                     localInt2 -= localInt5;
                     this.o.append((CharSequence)this.q.flip());
                     if (localCoderResult.isError()) {
                        this.b(localCoderResult);
                     }

                     if (!localCoderResult.isUnderflow() || localInt5 >= localInt3) {
                        continue;
                     }

                     int localInt6 = b(this.buffer.c(this.position));
                     ByteBuffer localByteBuffer2 = ByteBuffer.allocate(localInt6);
                     this.buffer.b(this.position, this.buffer.c() - this.position, localByteBuffer2);

                     while (true) {
                        this.d();
                        int localInt7 = localByteBuffer2.remaining();
                        if (this.buffer.c() >= localInt7) {
                           this.buffer.b(0, localInt7, localByteBuffer2);
                           this.position = localInt7;
                           localByteBuffer2.position(0);
                           this.q.clear();
                           localCoderResult = this.p.decode(localByteBuffer2, this.q, false);
                           if (localCoderResult.isError()) {
                              this.b(localCoderResult);
                           }

                           if (localCoderResult.isOverflow() || localCoderResult.isUnderflow() && localByteBuffer2.position() < localByteBuffer2.limit()) {
                              try {
                                 localCoderResult.throwException();
                                 throw new MessageFormatException("Unexpected UTF-8 multibyte sequence");
                              } catch (Exception caughtException) {
                                 throw new MessageFormatException("Unexpected UTF-8 multibyte sequence", caughtException);
                              }
                           }

                           localInt2 -= localByteBuffer2.limit();
                           this.o.append((CharSequence)this.q.flip());
                           continue label69;
                        }

                        this.buffer.b(0, this.buffer.c(), localByteBuffer2);
                        this.position = this.buffer.c();
                     }
                  }

                  this.o.append(this.d(localInt2));
                  break;
               }

               return this.o.toString();
            } catch (CharacterCodingException caughtCharacterCodingException) {
               throw new MessageStringCodingException(caughtCharacterCodingException);
            }
         }
      }
   }

   private void b(CoderResult paramCoderResult) throws CharacterCodingException {
      if (paramCoderResult.isMalformed() && this.e == CodingErrorAction.REPORT || paramCoderResult.isUnmappable() && this.f == CodingErrorAction.REPORT) {
         paramCoderResult.throwException();
      }
   }

   private String d(int paramInt) {
      if (this.e == CodingErrorAction.REPLACE && this.f == CodingErrorAction.REPLACE && this.buffer.e()) {
         String localString = new String(this.buffer.g(), this.buffer.h() + this.position, paramInt, navenlib.a.a.MessagePack.b);
         this.position += paramInt;
         return localString;
      } else {
         ByteBuffer localByteBuffer = this.buffer.d(this.position, paramInt);

         CharBuffer localCharBuffer;
         try {
            localCharBuffer = this.p.decode(localByteBuffer);
         } catch (CharacterCodingException caughtCharacterCodingException) {
            throw new MessageStringCodingException(caughtCharacterCodingException);
         }

         this.position += paramInt;
         return localCharBuffer.toString();
      }
   }

   public Instant unpackTimestamp() throws IOException {
      ExtensionTypeHeader localExtensionTypeHeader = this.unpackExtensionTypeHeader();
      return this.unpackTimestamp(localExtensionTypeHeader);
   }

   public Instant unpackTimestamp(ExtensionTypeHeader paramExtensionTypeHeader) throws IOException {
      if (paramExtensionTypeHeader.getType() != -1) {
         throw b("Timestamp", -1, paramExtensionTypeHeader.getType());
      } else {
         switch (paramExtensionTypeHeader.getLength()) {
            case 4:
               long localLong = (long)this.j() & 4294967295L;
               return Instant.ofEpochSecond(localLong);
            case 8:
               long localLong2 = this.k();
               int localInt = (int)(localLong2 >>> 34);
               long localLong3 = localLong2 & 17179869183L;
               return Instant.ofEpochSecond(localLong3, (long)localInt);
            case 12:
               long localLong4 = (long)this.j() & 4294967295L;
               long localLong5 = this.k();
               return Instant.ofEpochSecond(localLong5, localLong4);
            default:
               throw new MessageFormatException(String.format("Timestamp extension type (%d) expects 4, 8, or 12 bytes of payload but got %d bytes", (byte)-1, paramExtensionTypeHeader.getLength()));
         }
      }
   }

   public int unpackArrayHeader() throws IOException {
      byte localByte = this.h();
      if (navenlib.a.a.MessagePackCode.f(localByte)) {
         return localByte & 15;
      } else {
         switch (localByte) {
            case -36:
               return this.I();
            case -35:
               return this.J();
            default:
               throw b("Array", localByte);
         }
      }
   }

   public int unpackMapHeader() throws IOException {
      byte localByte = this.h();
      if (navenlib.a.a.MessagePackCode.g(localByte)) {
         return localByte & 15;
      } else {
         switch (localByte) {
            case -34:
               return this.I();
            case -33:
               return this.J();
            default:
               throw b("Map", localByte);
         }
      }
   }

   public ExtensionTypeHeader unpackExtensionTypeHeader() throws IOException {
      byte localByte = this.h();
      switch (localByte) {
         case -57:
            navenlib.a.a.b.MessageBuffer localMessageBuffer = this.b(2);
            byte localByte2 = localMessageBuffer.c(this.n);
            int localInt = localByte2 & 255;
            byte localByte3 = localMessageBuffer.c(this.n + 1);
            return new ExtensionTypeHeader(localByte3, localInt);
         case -56:
            navenlib.a.a.b.MessageBuffer localMessageBuffer2 = this.b(3);
            short localShort = localMessageBuffer2.e(this.n);
            int localInt2 = localShort & '\uffff';
            byte localByte4 = localMessageBuffer2.c(this.n + 2);
            return new ExtensionTypeHeader(localByte4, localInt2);
         case -55:
            navenlib.a.a.b.MessageBuffer localMessageBuffer3 = this.b(5);
            int localInt3 = localMessageBuffer3.f(this.n);
            if (localInt3 < 0) {
               throw j(localInt3);
            }

            byte localByte5 = localMessageBuffer3.c(this.n + 4);
            return new ExtensionTypeHeader(localByte5, localInt3);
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
            throw b("Ext", localByte);
         case -44:
            byte localByte6 = this.h();
            return new ExtensionTypeHeader(localByte6, 1);
         case -43:
            byte localByte7 = this.h();
            return new ExtensionTypeHeader(localByte7, 2);
         case -42:
            byte localByte8 = this.h();
            return new ExtensionTypeHeader(localByte8, 4);
         case -41:
            byte localByte9 = this.h();
            return new ExtensionTypeHeader(localByte9, 8);
         case -40:
            byte localByte10 = this.h();
            return new ExtensionTypeHeader(localByte10, 16);
      }
   }

   private int c(byte paramByte) throws IOException {
      switch (paramByte) {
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

   private int d(byte paramByte) throws IOException {
      switch (paramByte) {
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

   public int unpackRawStringHeader() throws IOException {
      byte localByte = this.h();
      if (navenlib.a.a.MessagePackCode.h(localByte)) {
         return localByte & 31;
      } else {
         int localInt = this.c(localByte);
         if (localInt >= 0) {
            return localInt;
         } else {
            if (this.d) {
               localInt = this.d(localByte);
               if (localInt >= 0) {
                  return localInt;
               }
            }

            throw b("String", localByte);
         }
      }
   }

   public int unpackBinaryHeader() throws IOException {
      byte localByte = this.h();
      if (navenlib.a.a.MessagePackCode.h(localByte)) {
         return localByte & 31;
      } else {
         int localInt = this.d(localByte);
         if (localInt >= 0) {
            return localInt;
         } else {
            if (this.c) {
               localInt = this.c(localByte);
               if (localInt >= 0) {
                  return localInt;
               }
            }

            throw b("Binary", localByte);
         }
      }
   }

   private void e(int paramInt) throws IOException {
      if (paramInt < 0) {
         throw new IllegalArgumentException("payload size must be >= 0: " + paramInt);
      } else {
         while (true) {
            int localInt = this.buffer.c() - this.position;
            if (localInt >= paramInt) {
               this.position += paramInt;
               return;
            }

            this.position += localInt;
            paramInt -= localInt;
            this.d();
         }
      }
   }

   public void readPayload(ByteBuffer paramByteBuffer) throws IOException {
      while (true) {
         int localInt = paramByteBuffer.remaining();
         int localInt2 = this.buffer.c() - this.position;
         if (localInt2 >= localInt) {
            this.buffer.b(this.position, localInt, paramByteBuffer);
            this.position += localInt;
            return;
         }

         this.buffer.b(this.position, localInt2, paramByteBuffer);
         this.position += localInt2;
         this.d();
      }
   }

   public void readPayload(navenlib.a.a.b.MessageBuffer paramMessageBuffer, int paramInt, int paramInt2) throws IOException {
      while (true) {
         int localInt = this.buffer.c() - this.position;
         if (localInt >= paramInt2) {
            paramMessageBuffer.b(paramInt, this.buffer, this.position, paramInt2);
            this.position += paramInt2;
            return;
         }

         paramMessageBuffer.b(paramInt, this.buffer, this.position, localInt);
         paramInt += localInt;
         paramInt2 -= localInt;
         this.position += localInt;
         this.d();
      }
   }

   public void readPayload(byte[] paramByteArray) throws IOException {
      this.readPayload(paramByteArray, 0, paramByteArray.length);
   }

   public byte[] readPayload(int paramInt) throws IOException {
      byte[] localByteArray = new byte[paramInt];
      this.readPayload(localByteArray);
      return localByteArray;
   }

   public void readPayload(byte[] paramByteArray, int paramInt, int paramInt2) throws IOException {
      while (true) {
         int localInt = this.buffer.c() - this.position;
         if (localInt >= paramInt2) {
            this.buffer.b(this.position, paramByteArray, paramInt, paramInt2);
            this.position += paramInt2;
            return;
         }

         this.buffer.b(this.position, paramByteArray, paramInt, localInt);
         paramInt += localInt;
         paramInt2 -= localInt;
         this.position += localInt;
         this.d();
      }
   }

   public navenlib.a.a.b.MessageBuffer readPayloadAsReference(int paramInt) throws IOException {
      int localInt = this.buffer.c() - this.position;
      if (localInt >= paramInt) {
         navenlib.a.a.b.MessageBuffer localMessageBuffer = this.buffer.b(this.position, paramInt);
         this.position += paramInt;
         return localMessageBuffer;
      } else {
         navenlib.a.a.b.MessageBuffer localMessageBuffer2 = navenlib.a.a.b.MessageBuffer.b(paramInt);
         this.readPayload(localMessageBuffer2, 0, paramInt);
         return localMessageBuffer2;
      }
   }

   private int H() throws IOException {
      byte localByte = this.h();
      return localByte & 0xFF;
   }

   private int I() throws IOException {
      short localShort = this.i();
      return localShort & 65535;
   }

   private int J() throws IOException {
      int localInt = this.j();
      if (localInt < 0) {
         throw j(localInt);
      } else {
         return localInt;
      }
   }

   @Override
   public void close() throws IOException {
      this.totalReadBytes = this.totalReadBytes + (long)this.position;
      this.buffer = b;
      this.position = 0;
      this.input.close();
   }

   private static MessageIntegerOverflowException e(byte paramByte) {
      BigInteger localBigInteger = BigInteger.valueOf((long)(paramByte & 255));
      return new MessageIntegerOverflowException(localBigInteger);
   }

   private static MessageIntegerOverflowException b(short paramShort) {
      BigInteger localBigInteger = BigInteger.valueOf((long)(paramShort & '\uffff'));
      return new MessageIntegerOverflowException(localBigInteger);
   }

   private static MessageIntegerOverflowException h(int paramInt) {
      BigInteger localBigInteger = BigInteger.valueOf((long)(paramInt & 2147483647) + 2147483648L);
      return new MessageIntegerOverflowException(localBigInteger);
   }

   private static MessageIntegerOverflowException b(long paramLong) {
      BigInteger localBigInteger = BigInteger.valueOf(paramLong + Long.MAX_VALUE + 1L).setBit(63);
      return new MessageIntegerOverflowException(localBigInteger);
   }

   private static MessageIntegerOverflowException c(short paramShort) {
      BigInteger localBigInteger = BigInteger.valueOf((long)paramShort);
      return new MessageIntegerOverflowException(localBigInteger);
   }

   private static MessageIntegerOverflowException i(int paramInt) {
      BigInteger localBigInteger = BigInteger.valueOf((long)paramInt);
      return new MessageIntegerOverflowException(localBigInteger);
   }

   private static MessageIntegerOverflowException c(long paramLong) {
      BigInteger localBigInteger = BigInteger.valueOf(paramLong);
      return new MessageIntegerOverflowException(localBigInteger);
   }

   private static MessageSizeException j(int paramInt) {
      long localLong = (long)(paramInt & 2147483647) + 2147483648L;
      return new MessageSizeException(localLong);
   }
}


