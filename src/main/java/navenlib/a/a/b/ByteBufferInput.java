package navenlib.a.a.b;

import java.nio.ByteBuffer;

public class ByteBufferInput implements MessageBufferInput {
   private ByteBuffer b;
   private boolean c = false;

   public ByteBufferInput(ByteBuffer paramByteBuffer) {
      this.b = navenlib.a.a.Preconditions.b(paramByteBuffer, "input ByteBuffer is null").slice();
   }

   public ByteBuffer b(ByteBuffer paramByteBuffer) {
      ByteBuffer localByteBuffer = this.b;
      this.b = navenlib.a.a.Preconditions.b(paramByteBuffer, "input ByteBuffer is null").slice();
      this.c = false;
      return localByteBuffer;
   }

   @Override
   public MessageBuffer b() {
      if (this.c) {
         return null;
      } else {
         MessageBuffer localMessageBuffer = MessageBuffer.b(this.b);
         this.c = true;
         return localMessageBuffer;
      }
   }

   @Override
   public void close() {
   }
}


