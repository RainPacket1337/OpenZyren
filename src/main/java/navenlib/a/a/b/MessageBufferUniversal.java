package navenlib.a.a.b;

import java.nio.ByteBuffer;

public class MessageBufferUniversal extends MessageBuffer {
   private final ByteBuffer a;

   MessageBufferUniversal(byte[] paramByteArray, int paramInt, int paramInt2) {
      super(paramByteArray, paramInt, paramInt2);
      this.a = ByteBuffer.wrap(paramByteArray, paramInt, paramInt2).slice();
   }

   MessageBufferUniversal(ByteBuffer paramByteBuffer) {
      super(paramByteBuffer);
      this.a = paramByteBuffer.slice();
   }

   private MessageBufferUniversal(Object paramObject, long paramLong, int paramInt, ByteBuffer paramByteBuffer) {
      super(paramObject, paramLong, paramInt);
      this.a = paramByteBuffer;
   }

   public MessageBufferUniversal a(int paramInt, int paramInt2) {
      if (paramInt == 0 && paramInt2 == this.c()) {
         return this;
      } else {
         navenlib.a.a.Preconditions.b(paramInt + paramInt2 <= this.c());

         MessageBufferUniversal localMessageBufferUniversal;
         try {
            this.a.position(paramInt);
            this.a.limit(paramInt + paramInt2);
            localMessageBufferUniversal = new MessageBufferUniversal(this.k, this.l + (long)paramInt, paramInt2, this.a.slice());
         } finally {
            this.a();
         }

         return localMessageBufferUniversal;
      }
   }

   private void a() {
      this.a.position(0);
      this.a.limit(this.m);
   }

   @Override
   public byte c(int paramInt) {
      return this.a.get(paramInt);
   }

   @Override
   public boolean d(int paramInt) {
      return this.a.get(paramInt) != 0;
   }

   @Override
   public short e(int paramInt) {
      return this.a.getShort(paramInt);
   }

   @Override
   public int f(int paramInt) {
      return this.a.getInt(paramInt);
   }

   @Override
   public float g(int paramInt) {
      return this.a.getFloat(paramInt);
   }

   @Override
   public long h(int paramInt) {
      return this.a.getLong(paramInt);
   }

   @Override
   public double i(int paramInt) {
      return this.a.getDouble(paramInt);
   }

   @Override
   public void b(int paramInt, int paramInt2, ByteBuffer paramByteBuffer) {
      try {
         this.a.position(paramInt);
         this.a.limit(paramInt + paramInt2);
         paramByteBuffer.put(this.a);
      } finally {
         this.a();
      }
   }

   @Override
   public void b(int paramInt, byte paramByte) {
      this.a.put(paramInt, paramByte);
   }

   @Override
   public void b(int paramInt, boolean paramBoolean) {
      this.a.put(paramInt, (byte)(paramBoolean ? 1 : 0));
   }

   @Override
   public void b(int paramInt, short paramShort) {
      this.a.putShort(paramInt, paramShort);
   }

   @Override
   public void c(int paramInt, int paramInt2) {
      this.a.putInt(paramInt, paramInt2);
   }

   @Override
   public void b(int paramInt, float paramFloat) {
      this.a.putFloat(paramInt, paramFloat);
   }

   @Override
   public void b(int paramInt, long paramLong) {
      this.a.putLong(paramInt, paramLong);
   }

   @Override
   public void b(int paramInt, double paramDouble) {
      this.a.putDouble(paramInt, paramDouble);
   }

   @Override
   public ByteBuffer d(int paramInt, int paramInt2) {
      ByteBuffer localByteBuffer;
      try {
         this.a.position(paramInt);
         this.a.limit(paramInt + paramInt2);
         localByteBuffer = this.a.slice();
      } finally {
         this.a();
      }

      return localByteBuffer;
   }

   @Override
   public ByteBuffer d() {
      return this.d(0, this.m);
   }

   @Override
   public void b(int paramInt, byte[] paramByteArray, int paramInt2, int paramInt3) {
      try {
         this.a.position(paramInt);
         this.a.get(paramByteArray, paramInt2, paramInt3);
      } finally {
         this.a();
      }
   }

   @Override
   public void b(int paramInt, ByteBuffer paramByteBuffer, int paramInt2) {
      assert paramInt2 <= paramByteBuffer.remaining();

      if (paramByteBuffer.hasArray()) {
         this.c(paramInt, paramByteBuffer.array(), paramByteBuffer.position() + paramByteBuffer.arrayOffset(), paramInt2);
         paramByteBuffer.position(paramByteBuffer.position() + paramInt2);
      } else {
         int localInt = paramByteBuffer.limit();

         try {
            paramByteBuffer.limit(paramByteBuffer.position() + paramInt2);
            this.a.position(paramInt);
            this.a.put(paramByteBuffer);
         } finally {
            paramByteBuffer.limit(localInt);
         }
      }
   }

   @Override
   public void c(int paramInt, byte[] paramByteArray, int paramInt2, int paramInt3) {
      try {
         this.a.position(paramInt);
         this.a.put(paramByteArray, paramInt2, paramInt3);
      } finally {
         this.a();
      }
   }

   @Override
   public void c(int paramInt, MessageBuffer paramMessageBuffer, int paramInt2, int paramInt3) {
      try {
         this.a.position(paramInt);
         paramMessageBuffer.b(paramInt2, this.a, paramInt3);
      } finally {
         this.a();
      }
   }

   @Override
   public void b(int paramInt, MessageBuffer paramMessageBuffer, int paramInt2, int paramInt3) {
      this.b(paramInt, paramMessageBuffer.d(paramInt2, paramInt3), paramInt3);
   }

   @Override
   public byte[] f() {
      byte[] localByteArray = new byte[this.c()];
      this.b(0, localByteArray, 0, localByteArray.length);
      return localByteArray;
   }

   @Override
   public boolean e() {
      return !this.a.isDirect();
   }

   @Override
   public byte[] g() {
      return this.e() ? this.a.array() : null;
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public MessageBuffer b(int paramInt, int paramInt2) {
      return this.a(paramInt, paramInt2);
   }
}

