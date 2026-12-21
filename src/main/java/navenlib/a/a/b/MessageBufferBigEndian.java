package navenlib.a.a.b;

import java.nio.ByteBuffer;

public class MessageBufferBigEndian extends MessageBuffer {
   MessageBufferBigEndian(byte[] paramByteArray, int paramInt, int paramInt2) {
      super(paramByteArray, paramInt, paramInt2);
   }

   MessageBufferBigEndian(ByteBuffer paramByteBuffer) {
      super(paramByteBuffer);
   }

   private MessageBufferBigEndian(Object paramObject, long paramLong, int paramInt) {
      super(paramObject, paramLong, paramInt);
   }

   public MessageBufferBigEndian a(int paramInt, int paramInt2) {
      if (paramInt == 0 && paramInt2 == this.c()) {
         return this;
      } else {
         navenlib.a.a.Preconditions.b(paramInt + paramInt2 <= this.c());
         return new MessageBufferBigEndian(this.k, this.l + (long)paramInt, paramInt2);
      }
   }

   @Override
   public short e(int paramInt) {
      return c.getShort(this.k, this.l + (long)paramInt);
   }

   @Override
   public int f(int paramInt) {
      return c.getInt(this.k, this.l + (long)paramInt);
   }

   @Override
   public long h(int paramInt) {
      return c.getLong(this.k, this.l + (long)paramInt);
   }

   @Override
   public float g(int paramInt) {
      return c.getFloat(this.k, this.l + (long)paramInt);
   }

   @Override
   public double i(int paramInt) {
      return c.getDouble(this.k, this.l + (long)paramInt);
   }

   @Override
   public void b(int paramInt, short paramShort) {
      c.putShort(this.k, this.l + (long)paramInt, paramShort);
   }

   @Override
   public void c(int paramInt, int paramInt2) {
      c.putInt(this.k, this.l + (long)paramInt, paramInt2);
   }

   @Override
   public void b(int paramInt, long paramLong) {
      c.putLong(this.k, this.l + (long)paramInt, paramLong);
   }

   @Override
   public void b(int paramInt, double paramDouble) {
      c.putDouble(this.k, this.l + (long)paramInt, paramDouble);
   }

   // $VF: synthetic method
   // $VF: bridge method
   @Override
   public MessageBuffer b(int paramInt, int paramInt2) {
      return this.a(paramInt, paramInt2);
   }
}

