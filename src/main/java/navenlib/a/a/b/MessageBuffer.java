package navenlib.a.a.b;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import sun.misc.Unsafe;

public class MessageBuffer {
   static final boolean b;
   static final Unsafe c;
   static final int d = b();
   private static final Constructor<?> e;
   private static final Constructor<?> f;
   static final int g;
   private static final String h = "navenlib.a.a.b.MessageBufferUniversal";
   private static final String i = "navenlib.a.a.b.MessageBufferBigEndian";
   private static final String j = "navenlib.a.a.b.MessageBuffer";
   protected final Object k;
   protected final long l;
   protected final int m;
   protected final ByteBuffer n;
   static final boolean o = !MessageBuffer.class.desiredAssertionStatus();

   private static int b() {
      String localString = System.getProperty("java.specification.version", "");
      int localInt = localString.indexOf(46);
      if (localInt != -1) {
         try {
            int localInt2 = Integer.parseInt(localString.substring(0, localInt));
            int localInt3 = Integer.parseInt(localString.substring(localInt + 1));
            return localInt2 > 1 ? localInt2 : localInt3;
         } catch (NumberFormatException caughtNumberFormatException) {
            caughtNumberFormatException.printStackTrace(System.err);
         }
      } else {
         try {
            return Integer.parseInt(localString);
         } catch (NumberFormatException caughtNumberFormatException2) {
            caughtNumberFormatException2.printStackTrace(System.err);
         }
      }

      return 6;
   }

   public static MessageBuffer b(int paramInt) {
      if (paramInt < 0) {
         throw new IllegalArgumentException("size must not be negative");
      } else {
         return b(new byte[paramInt]);
      }
   }

   public static MessageBuffer b(byte[] paramByteArray) {
      return c(paramByteArray, 0, paramByteArray.length);
   }

   public static MessageBuffer b(byte[] paramByteArray, int paramInt, int paramInt2) {
      return c(paramByteArray, paramInt, paramInt2);
   }

   public static MessageBuffer b(ByteBuffer paramByteBuffer) {
      return c(paramByteBuffer);
   }

   private static MessageBuffer c(byte[] paramByteArray, int paramInt, int paramInt2) {
      navenlib.a.a.Preconditions.b(paramByteArray);
      return e != null ? b(e, paramByteArray, paramInt, paramInt2) : new MessageBuffer(paramByteArray, paramInt, paramInt2);
   }

   private static MessageBuffer c(ByteBuffer paramByteBuffer) {
      navenlib.a.a.Preconditions.b(paramByteBuffer);
      return f != null ? b(f, paramByteBuffer) : new MessageBuffer(paramByteBuffer);
   }

   private static MessageBuffer b(Constructor<?> paramConstructor, Object... paramObjectArray) {
      try {
         return (MessageBuffer)paramConstructor.newInstance(paramObjectArray);
      } catch (InstantiationException caughtInstantiationException) {
         throw new IllegalStateException(caughtInstantiationException);
      } catch (IllegalAccessException caughtIllegalAccessException) {
         throw new IllegalStateException(caughtIllegalAccessException);
      } catch (InvocationTargetException caughtInvocationTargetException) {
         if (caughtInvocationTargetException.getCause() instanceof RuntimeException) {
            throw (RuntimeException)caughtInvocationTargetException.getCause();
         } else if (caughtInvocationTargetException.getCause() instanceof Error) {
            throw (Error)caughtInvocationTargetException.getCause();
         } else {
            throw new IllegalStateException(caughtInvocationTargetException.getCause());
         }
      }
   }

   public static void b(MessageBuffer paramMessageBuffer) {
      if (!b && !paramMessageBuffer.e()) {
         if (navenlib.a.a.b.DirectBufferAccess.c(paramMessageBuffer.n)) {
            navenlib.a.a.b.DirectBufferAccess.b(paramMessageBuffer.n);
         } else {
            c.freeMemory(paramMessageBuffer.l);
         }
      }
   }

   MessageBuffer(byte[] paramByteArray, int paramInt, int paramInt2) {
      this.k = paramByteArray;
      this.l = (long)(g + paramInt);
      this.m = paramInt2;
      this.n = null;
   }

   MessageBuffer(ByteBuffer paramByteBuffer) {
      if (paramByteBuffer.hasArray()) {
         this.k = paramByteBuffer.array();
         this.l = (long)(g + paramByteBuffer.arrayOffset() + paramByteBuffer.position());
         this.m = paramByteBuffer.remaining();
         this.n = null;
      } else {
         throw new IllegalArgumentException("Only the array-backed ByteBuffer or DirectBuffer is supported");
      }
   }

   protected MessageBuffer(Object paramObject, long paramLong, int paramInt) {
      this.k = paramObject;
      this.l = paramLong;
      this.m = paramInt;
      this.n = null;
   }

   public int c() {
      return this.m;
   }

   public MessageBuffer b(int paramInt, int paramInt2) {
      if (paramInt == 0 && paramInt2 == this.c()) {
         return this;
      } else {
         navenlib.a.a.Preconditions.b(paramInt + paramInt2 <= this.c());
         return new MessageBuffer(this.k, this.l + (long)paramInt, paramInt2);
      }
   }

   public byte c(int paramInt) {
      return c.getByte(this.k, this.l + (long)paramInt);
   }

   public boolean d(int paramInt) {
      return c.getBoolean(this.k, this.l + (long)paramInt);
   }

   public short e(int paramInt) {
      short localShort = c.getShort(this.k, this.l + (long)paramInt);
      return Short.reverseBytes(localShort);
   }

   public int f(int paramInt) {
      int localInt = c.getInt(this.k, this.l + (long)paramInt);
      return Integer.reverseBytes(localInt);
   }

   public float g(int paramInt) {
      return Float.intBitsToFloat(this.f(paramInt));
   }

   public long h(int paramInt) {
      long localLong = c.getLong(this.k, this.l + (long)paramInt);
      return Long.reverseBytes(localLong);
   }

   public double i(int paramInt) {
      return Double.longBitsToDouble(this.h(paramInt));
   }

   public void b(int paramInt, byte[] paramByteArray, int paramInt2, int paramInt3) {
      c.copyMemory(this.k, this.l + (long)paramInt, paramByteArray, (long)(g + paramInt2), (long)paramInt3);
   }

   public void b(int paramInt, int paramInt2, ByteBuffer paramByteBuffer) {
      if (paramByteBuffer.remaining() < paramInt2) {
         throw new BufferOverflowException();
      } else {
         ByteBuffer localByteBuffer = this.d(paramInt, paramInt2);
         paramByteBuffer.put(localByteBuffer);
      }
   }

   public void b(int paramInt, byte paramByte) {
      c.putByte(this.k, this.l + (long)paramInt, paramByte);
   }

   public void b(int paramInt, boolean paramBoolean) {
      c.putBoolean(this.k, this.l + (long)paramInt, paramBoolean);
   }

   public void b(int paramInt, short paramShort) {
      paramShort = Short.reverseBytes(paramShort);
      c.putShort(this.k, this.l + (long)paramInt, paramShort);
   }

   public void c(int paramInt, int paramInt2) {
      paramInt2 = Integer.reverseBytes(paramInt2);
      c.putInt(this.k, this.l + (long)paramInt, paramInt2);
   }

   public void b(int paramInt, float paramFloat) {
      this.c(paramInt, Float.floatToRawIntBits(paramFloat));
   }

   public void b(int paramInt, long paramLong) {
      paramLong = Long.reverseBytes(paramLong);
      c.putLong(this.k, this.l + (long)paramInt, paramLong);
   }

   public void b(int paramInt, double paramDouble) {
      this.b(paramInt, Double.doubleToRawLongBits(paramDouble));
   }

   public void c(int paramInt, byte[] paramByteArray, int paramInt2, int paramInt3) {
      c.copyMemory(paramByteArray, (long)(g + paramInt2), this.k, this.l + (long)paramInt, (long)paramInt3);
   }

   public void b(int paramInt, ByteBuffer paramByteBuffer, int paramInt2) {
      if (!o && paramInt2 > paramByteBuffer.remaining()) {
         throw new AssertionError();
      } else if (!o && b) {
         throw new AssertionError();
      } else {
         if (paramByteBuffer.hasArray()) {
            byte[] localByteArray = paramByteBuffer.array();
            c.copyMemory(localByteArray, (long)(g + paramByteBuffer.position()), this.k, this.l + (long)paramInt, (long)paramInt2);
            paramByteBuffer.position(paramByteBuffer.position() + paramInt2);
         } else if (this.e()) {
            paramByteBuffer.get((byte[])this.k, paramInt, paramInt2);
         } else {
            for (int index = 0; index < paramInt2; index++) {
               c.putByte(this.k, this.l + (long)paramInt, paramByteBuffer.get());
            }
         }
      }
   }

   public void b(int paramInt, MessageBuffer paramMessageBuffer, int paramInt2, int paramInt3) {
      c.copyMemory(paramMessageBuffer.k, paramMessageBuffer.l + (long)paramInt2, this.k, this.l + (long)paramInt, (long)paramInt3);
   }

   public ByteBuffer d(int paramInt, int paramInt2) {
      if (this.e()) {
         return ByteBuffer.wrap((byte[])this.k, (int)(this.l - (long)g + (long)paramInt), paramInt2);
      } else if (!o && b) {
         throw new AssertionError();
      } else {
         return navenlib.a.a.b.DirectBufferAccess.b(this.l, paramInt, paramInt2, this.n);
      }
   }

   public ByteBuffer d() {
      return this.d(0, this.c());
   }

   public boolean e() {
      return this.k != null;
   }

   public byte[] f() {
      byte[] localByteArray = new byte[this.c()];
      c.copyMemory(this.k, this.l, localByteArray, (long)g, (long)this.c());
      return localByteArray;
   }

   public byte[] g() {
      return (byte[])this.k;
   }

   public int h() {
      return (int)this.l - g;
   }

   public void c(int paramInt, MessageBuffer paramMessageBuffer, int paramInt2, int paramInt3) {
      c.copyMemory(this.k, this.l + (long)paramInt, paramMessageBuffer.k, paramMessageBuffer.l + (long)paramInt2, (long)paramInt3);
   }

   public String e(int paramInt, int paramInt2) {
      StringBuilder localStringBuilder = new StringBuilder();

      for (int index = paramInt; index < paramInt2; index++) {
         if (index != paramInt) {
            localStringBuilder.append(" ");
         }

         localStringBuilder.append(String.format("%02x", this.c(index)));
      }

      return localStringBuilder.toString();
   }

   static {
      boolean localBoolean = false;
      Unsafe localUnsafe = null;
      int localInt = 16;

      try {
         boolean localBoolean2 = false;

         try {
            localBoolean2 = Class.forName("sun.misc.Unsafe") != null;
         } catch (Exception caughtException) {
         }

         boolean localBoolean3 = System.getProperty("java.runtime.name", "").toLowerCase().contains("android");
         boolean localBoolean4 = System.getProperty("com.google.appengine.runtime.version") != null;
         localBoolean = Boolean.parseBoolean(System.getProperty("msgpack.universal-buffer", "false")) || localBoolean3 || localBoolean4 || d < 7 || !localBoolean2;
         if (!localBoolean) {
            Field localField = Unsafe.class.getDeclaredField("theUnsafe");
            localField.setAccessible(true);
            localUnsafe = (Unsafe)localField.get(null);
            if (localUnsafe == null) {
               throw new RuntimeException("Unsafe is unavailable");
            }

            localInt = localUnsafe.arrayBaseOffset(byte[].class);
            int localInt2 = localUnsafe.arrayIndexScale(byte[].class);
            if (localInt2 != 1) {
               throw new IllegalStateException("Byte array index scale must be 1, but is " + localInt2);
            }
         }
      } catch (Exception caughtException2) {
         caughtException2.printStackTrace(System.err);
         localBoolean = true;
      } finally {
         c = localUnsafe;
         g = localInt;
         b = localBoolean;
         String localString;
         if (b) {
            localString = "navenlib.a.a.b.MessageBufferUniversal";
         } else {
            boolean localBoolean5 = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
            localString = localBoolean5 ? "navenlib.a.a.b.MessageBuffer" : "navenlib.a.a.b.MessageBufferBigEndian";
         }

         if ("navenlib.a.a.b.MessageBuffer".equals(localString)) {
            e = null;
            f = null;
         } else {
            try {
               Class localClass = Class.forName(localString);
               Constructor localConstructor = localClass.getDeclaredConstructor(byte[].class, int.class, int.class);
               localConstructor.setAccessible(true);
               e = localConstructor;
               Constructor localConstructor2 = localClass.getDeclaredConstructor(ByteBuffer.class);
               localConstructor2.setAccessible(true);
               f = localConstructor2;
            } catch (Exception caughtException3) {
               caughtException3.printStackTrace(System.err);
               throw new RuntimeException(caughtException3);
            }
         }
      }
   }
}


