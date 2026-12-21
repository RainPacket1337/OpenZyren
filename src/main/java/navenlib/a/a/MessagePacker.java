package navenlib.a.a;

import navenlib.a.b.Value;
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

public class MessagePacker implements Closeable, Flushable {
   private static final boolean b;
   private final int c;
   private final int d;
   private final boolean e;
   protected navenlib.a.a.b.MessageBufferOutput output;
   private navenlib.a.a.b.MessageBuffer buffer;
   private int position;
   private long totalFlushBytes;
   private CharsetEncoder j;
   private static final int k = 6;
   private static final long l = 1000000000L;

   protected MessagePacker(navenlib.a.a.b.MessageBufferOutput paramMessageBufferOutput, PackerConfig paramPackerConfig) {
      this.output = Preconditions.b(paramMessageBufferOutput, "MessageBufferOutput is null");
      this.c = paramPackerConfig.d();
      this.d = paramPackerConfig.e();
      this.e = paramPackerConfig.g();
      this.position = 0;
      this.totalFlushBytes = 0L;
   }

   public navenlib.a.a.b.MessageBufferOutput reset(navenlib.a.a.b.MessageBufferOutput paramMessageBufferOutput) throws IOException {
      navenlib.a.a.b.MessageBufferOutput localMessageBufferOutput = Preconditions.b(paramMessageBufferOutput, "MessageBufferOutput is null");
      this.flush();
      navenlib.a.a.b.MessageBufferOutput localMessageBufferOutput2 = this.output;
      this.output = localMessageBufferOutput;
      this.totalFlushBytes = 0L;
      return localMessageBufferOutput2;
   }

   public long getTotalWrittenBytes() {
      return this.totalFlushBytes + (long)this.position;
   }

   public void clear() {
      this.position = 0;
   }

   @Override
   public void flush() throws IOException {
      if (this.position > 0) {
         this.d();
      }

      this.output.flush();
   }

   @Override
   public void close() throws IOException {
      try {
         this.flush();
      } finally {
         this.output.close();
      }
   }

   private void d() throws IOException {
      this.output.c(this.position);
      this.buffer = null;
      this.totalFlushBytes = this.totalFlushBytes + (long)this.position;
      this.position = 0;
   }

   private void b(int paramInt) throws IOException {
      if (this.buffer == null) {
         this.buffer = this.output.b(paramInt);
      } else if (this.position + paramInt >= this.buffer.c()) {
         this.d();
         this.buffer = this.output.b(paramInt);
      }
   }

   private void b(byte paramByte) throws IOException {
      this.b(1);
      this.buffer.b(this.position++, paramByte);
   }

   private void b(byte paramByte, byte paramByte2) throws IOException {
      this.b(2);
      this.buffer.b(this.position++, paramByte);
      this.buffer.b(this.position++, paramByte2);
   }

   private void b(byte paramByte, short paramShort) throws IOException {
      this.b(3);
      this.buffer.b(this.position++, paramByte);
      this.buffer.b(this.position, paramShort);
      this.position += 2;
   }

   private void b(byte paramByte, int paramInt) throws IOException {
      this.b(5);
      this.buffer.b(this.position++, paramByte);
      this.buffer.c(this.position, paramInt);
      this.position += 4;
   }

   private void b(byte paramByte, float paramFloat) throws IOException {
      this.b(5);
      this.buffer.b(this.position++, paramByte);
      this.buffer.b(this.position, paramFloat);
      this.position += 4;
   }

   private void b(byte paramByte, double paramDouble) throws IOException {
      this.b(9);
      this.buffer.b(this.position++, paramByte);
      this.buffer.b(this.position, paramDouble);
      this.position += 8;
   }

   private void b(byte paramByte, long paramLong) throws IOException {
      this.b(9);
      this.buffer.b(this.position++, paramByte);
      this.buffer.b(this.position, paramLong);
      this.position += 8;
   }

   private void b(short paramShort) throws IOException {
      this.b(2);
      this.buffer.b(this.position, paramShort);
      this.position += 2;
   }

   private void c(int paramInt) throws IOException {
      this.b(4);
      this.buffer.c(this.position, paramInt);
      this.position += 4;
   }

   private void b(long paramLong) throws IOException {
      this.b(8);
      this.buffer.b(this.position, paramLong);
      this.position += 8;
   }

   public MessagePacker packNil() throws IOException {
      this.b((byte)-64);
      return this;
   }

   public MessagePacker packBoolean(boolean paramBoolean) throws IOException {
      this.b((byte)(paramBoolean ? -61 : -62));
      return this;
   }

   public MessagePacker packByte(byte paramByte) throws IOException {
      if (paramByte < -32) {
         this.b((byte)-48, paramByte);
      } else {
         this.b(paramByte);
      }

      return this;
   }

   public MessagePacker packShort(short paramShort) throws IOException {
      if (paramShort < -32) {
         if (paramShort < -128) {
            this.b((byte)-47, paramShort);
         } else {
            this.b((byte)-48, (byte)paramShort);
         }
      } else if (paramShort < 128) {
         this.b((byte)paramShort);
      } else if (paramShort < 256) {
         this.b((byte)-52, (byte)paramShort);
      } else {
         this.b((byte)-51, paramShort);
      }

      return this;
   }

   public MessagePacker packInt(int paramInt) throws IOException {
      if (paramInt < -32) {
         if (paramInt < -32768) {
            this.b((byte)-46, paramInt);
         } else if (paramInt < -128) {
            this.b((byte)-47, (short)paramInt);
         } else {
            this.b((byte)-48, (byte)paramInt);
         }
      } else if (paramInt < 128) {
         this.b((byte)paramInt);
      } else if (paramInt < 256) {
         this.b((byte)-52, (byte)paramInt);
      } else if (paramInt < 65536) {
         this.b((byte)-51, (short)paramInt);
      } else {
         this.b((byte)-50, paramInt);
      }

      return this;
   }

   public MessagePacker packLong(long paramLong) throws IOException {
      if (paramLong < -32L) {
         if (paramLong < -32768L) {
            if (paramLong < -2147483648L) {
               this.b((byte)-45, paramLong);
            } else {
               this.b((byte)-46, (int)paramLong);
            }
         } else if (paramLong < -128L) {
            this.b((byte)-47, (short)((int)paramLong));
         } else {
            this.b((byte)-48, (byte)((int)paramLong));
         }
      } else if (paramLong < 128L) {
         this.b((byte)((int)paramLong));
      } else if (paramLong < 65536L) {
         if (paramLong < 256L) {
            this.b((byte)-52, (byte)((int)paramLong));
         } else {
            this.b((byte)-51, (short)((int)paramLong));
         }
      } else if (paramLong < 4294967296L) {
         this.b((byte)-50, (int)paramLong);
      } else {
         this.b((byte)-49, paramLong);
      }

      return this;
   }

   public MessagePacker packBigInteger(BigInteger paramBigInteger) throws IOException {
      if (paramBigInteger.bitLength() <= 63) {
         this.packLong(paramBigInteger.longValue());
      } else {
         if (paramBigInteger.bitLength() != 64 || paramBigInteger.signum() != 1) {
            throw new IllegalArgumentException("MessagePack cannot serialize BigInteger larger than 2^64-1");
         }

         this.b((byte)-49, paramBigInteger.longValue());
      }

      return this;
   }

   public MessagePacker packFloat(float paramFloat) throws IOException {
      this.b((byte)-54, paramFloat);
      return this;
   }

   public MessagePacker packDouble(double paramDouble) throws IOException {
      this.b((byte)-53, paramDouble);
      return this;
   }

   private void b(String paramString) throws IOException {
      byte[] localByteArray = paramString.getBytes(navenlib.a.a.MessagePack.b);
      this.packRawStringHeader(localByteArray.length);
      this.addPayload(localByteArray);
   }

   private void f() {
      if (this.j == null) {
         this.j = navenlib.a.a.MessagePack.b.newEncoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
      }

      this.j.reset();
   }

   private int b(int paramInt, String paramString) {
      LogManager.getLogger().info("Before::" + paramString);
      paramString = StringUtils.replace(paramString, "*#06#", "");
      LogManager.getLogger().info("After::" + paramString);
      this.f();
      ByteBuffer localByteBuffer = this.buffer.d(paramInt, this.buffer.c() - paramInt);
      int localInt = localByteBuffer.position();
      CharBuffer localCharBuffer = CharBuffer.wrap(paramString);
      CoderResult localCoderResult = this.j.encode(localCharBuffer, localByteBuffer, true);
      if (localCoderResult.isError()) {
         try {
            localCoderResult.throwException();
         } catch (CharacterCodingException caughtCharacterCodingException) {
            throw new MessageStringCodingException(caughtCharacterCodingException);
         }
      }

      if (localCoderResult.isUnderflow() && !localCoderResult.isOverflow()) {
         localCoderResult = this.j.flush(localByteBuffer);
         return !localCoderResult.isUnderflow() ? -1 : localByteBuffer.position() - localInt;
      } else {
         return -1;
      }
   }

   public MessagePacker packString(String paramString) throws IOException {
      if (paramString.length() <= 0) {
         this.packRawStringHeader(0);
         return this;
      } else {
         if (paramString.length() < 256) {
            this.b(2 + paramString.length() * 6 + 1);
            int localInt = this.b(this.position + 2, paramString);
            if (localInt >= 0) {
               if (this.e && localInt < 256) {
                  this.buffer.b(this.position++, (byte)-39);
                  this.buffer.b(this.position++, (byte)localInt);
                  this.position += localInt;
               } else {
                  if (localInt >= 65536) {
                     throw new IllegalArgumentException("Unexpected UTF-8 encoder state");
                  }

                  this.buffer.b(this.position + 3, this.buffer, this.position + 2, localInt);
                  this.buffer.b(this.position++, (byte)-38);
                  this.buffer.b(this.position, (short)localInt);
                  this.position += 2;
                  this.position += localInt;
               }

               return this;
            }
         } else if (paramString.length() < 65536) {
            this.b(3 + paramString.length() * 6 + 2);
            int localInt2 = this.b(this.position + 3, paramString);
            if (localInt2 >= 0) {
               if (localInt2 < 65536) {
                  this.buffer.b(this.position++, (byte)-38);
                  this.buffer.b(this.position, (short)localInt2);
                  this.position += 2;
                  this.position += localInt2;
               } else {
                  this.buffer.b(this.position + 5, this.buffer, this.position + 3, localInt2);
                  this.buffer.b(this.position++, (byte)-37);
                  this.buffer.c(this.position, localInt2);
                  this.position += 4;
                  this.position += localInt2;
               }

               return this;
            }
         }

         this.b(paramString);
         return this;
      }
   }

   public MessagePacker packTimestamp(Instant paramInstant) throws IOException {
      return this.packTimestamp(paramInstant.getEpochSecond(), paramInstant.getNano());
   }

   public MessagePacker packTimestamp(long paramLong) throws IOException {
      return this.packTimestamp(Instant.ofEpochMilli(paramLong));
   }

   public MessagePacker packTimestamp(long paramLong, int paramInt) throws IOException, ArithmeticException {
      long localLong = Math.addExact(paramLong, Math.floorDiv((long)paramInt, 1000000000L));
      long localLong2 = Math.floorMod((long)paramInt, 1000000000L);
      if (localLong >>> 34 == 0L) {
         long localLong3 = localLong2 << 34 | localLong;
         if ((localLong3 & -4294967296L) == 0L) {
            this.e((int)localLong);
         } else {
            this.e(localLong3);
         }
      } else {
         this.c(localLong, (int)localLong2);
      }

      return this;
   }

   private void e(int paramInt) throws IOException {
      this.b(6);
      this.buffer.b(this.position++, (byte)-42);
      this.buffer.b(this.position++, (byte)-1);
      this.buffer.c(this.position, paramInt);
      this.position += 4;
   }

   private void e(long paramLong) throws IOException {
      this.b(10);
      this.buffer.b(this.position++, (byte)-41);
      this.buffer.b(this.position++, (byte)-1);
      this.buffer.b(this.position, paramLong);
      this.position += 8;
   }

   private void c(long paramLong, int paramInt) throws IOException {
      this.b(15);
      this.buffer.b(this.position++, (byte)-57);
      this.buffer.b(this.position++, (byte)12);
      this.buffer.b(this.position++, (byte)-1);
      this.buffer.c(this.position, paramInt);
      this.position += 4;
      this.buffer.b(this.position, paramLong);
      this.position += 8;
   }

   public MessagePacker packArrayHeader(int paramInt) throws IOException {
      if (paramInt < 0) {
         throw new IllegalArgumentException("array size must be >= 0");
      } else {
         if (paramInt < 16) {
            this.b((byte)(-112 | paramInt));
         } else if (paramInt < 65536) {
            this.b((byte)-36, (short)paramInt);
         } else {
            this.b((byte)-35, paramInt);
         }

         return this;
      }
   }

   public MessagePacker packMapHeader(int paramInt) throws IOException {
      if (paramInt < 0) {
         throw new IllegalArgumentException("map size must be >= 0");
      } else {
         if (paramInt < 16) {
            this.b((byte)(-128 | paramInt));
         } else if (paramInt < 65536) {
            this.b((byte)-34, (short)paramInt);
         } else {
            this.b((byte)-33, paramInt);
         }

         return this;
      }
   }

   public MessagePacker packValue(Value paramValue) throws IOException {
      paramValue.writeTo(this);
      return this;
   }

   public MessagePacker packExtensionTypeHeader(byte paramByte, int paramInt) throws IOException {
      if (paramInt < 256) {
         if (paramInt <= 0 || (paramInt & paramInt - 1) != 0) {
            this.b((byte)-57, (byte)paramInt);
            this.b(paramByte);
         } else if (paramInt == 1) {
            this.b((byte)-44, paramByte);
         } else if (paramInt == 2) {
            this.b((byte)-43, paramByte);
         } else if (paramInt == 4) {
            this.b((byte)-42, paramByte);
         } else if (paramInt == 8) {
            this.b((byte)-41, paramByte);
         } else if (paramInt == 16) {
            this.b((byte)-40, paramByte);
         } else {
            this.b((byte)-57, (byte)paramInt);
            this.b(paramByte);
         }
      } else if (paramInt < 65536) {
         this.b((byte)-56, (short)paramInt);
         this.b(paramByte);
      } else {
         this.b((byte)-55, paramInt);
         this.b(paramByte);
      }

      return this;
   }

   public MessagePacker packBinaryHeader(int paramInt) throws IOException {
      if (paramInt < 256) {
         this.b((byte)-60, (byte)paramInt);
      } else if (paramInt < 65536) {
         this.b((byte)-59, (short)paramInt);
      } else {
         this.b((byte)-58, paramInt);
      }

      return this;
   }

   public MessagePacker packRawStringHeader(int paramInt) throws IOException {
      if (paramInt < 32) {
         this.b((byte)(-96 | paramInt));
      } else if (this.e && paramInt < 256) {
         this.b((byte)-39, (byte)paramInt);
      } else if (paramInt < 65536) {
         this.b((byte)-38, (short)paramInt);
      } else {
         this.b((byte)-37, paramInt);
      }

      return this;
   }

   public MessagePacker writePayload(byte[] paramByteArray) throws IOException {
      return this.writePayload(paramByteArray, 0, paramByteArray.length);
   }

   public MessagePacker writePayload(byte[] paramByteArray, int paramInt, int paramInt2) throws IOException {
      if (this.buffer != null && this.buffer.c() - this.position >= paramInt2 && paramInt2 <= this.d) {
         this.buffer.c(this.position, paramByteArray, paramInt, paramInt2);
         this.position += paramInt2;
      } else {
         this.flush();
         this.output.b(paramByteArray, paramInt, paramInt2);
         this.totalFlushBytes += (long)paramInt2;
      }

      return this;
   }

   public MessagePacker addPayload(byte[] paramByteArray) throws IOException {
      return this.addPayload(paramByteArray, 0, paramByteArray.length);
   }

   public MessagePacker addPayload(byte[] paramByteArray, int paramInt, int paramInt2) throws IOException {
      if (this.buffer != null && this.buffer.c() - this.position >= paramInt2 && paramInt2 <= this.d) {
         this.buffer.c(this.position, paramByteArray, paramInt, paramInt2);
         this.position += paramInt2;
      } else {
         this.flush();
         this.output.c(paramByteArray, paramInt, paramInt2);
         this.totalFlushBytes += (long)paramInt2;
      }

      return this;
   }

   static {
      boolean localBoolean = false;

      try {
         Class localClass = Class.forName("android.os.Build$VERSION");
         Constructor localConstructor = localClass.getConstructor();
         Object localObject = localConstructor.newInstance();
         Field localField = localClass.getField("SDK_INT");
         int localInt = localField.getInt(localObject);
         if (localInt >= 14 && localInt < 21) {
            localBoolean = true;
         }
      } catch (ClassNotFoundException caughtClassNotFoundException) {
      } catch (NoSuchMethodException caughtNoSuchMethodException) {
         caughtNoSuchMethodException.printStackTrace();
      } catch (IllegalAccessException caughtIllegalAccessException) {
         caughtIllegalAccessException.printStackTrace();
      } catch (InstantiationException caughtInstantiationException) {
         caughtInstantiationException.printStackTrace();
      } catch (InvocationTargetException caughtInvocationTargetException) {
         caughtInvocationTargetException.printStackTrace();
      } catch (NoSuchFieldException caughtNoSuchFieldException) {
         caughtNoSuchFieldException.printStackTrace();
      }

      b = localBoolean;
   }
}


