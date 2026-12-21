package navenlib.a.a.b;

public class ArrayBufferInput implements MessageBufferInput {
   private MessageBuffer b;
   private boolean c;

   public ArrayBufferInput(MessageBuffer paramMessageBuffer) {
      this.b = paramMessageBuffer;
      if (paramMessageBuffer == null) {
         this.c = true;
      } else {
         this.c = false;
      }
   }

   public ArrayBufferInput(byte[] paramByteArray) {
      this(paramByteArray, 0, paramByteArray.length);
   }

   public ArrayBufferInput(byte[] paramByteArray, int paramInt, int paramInt2) {
      this(MessageBuffer.b(navenlib.a.a.Preconditions.b(paramByteArray, "input array is null"), paramInt, paramInt2));
   }

   public MessageBuffer b(MessageBuffer paramMessageBuffer) {
      MessageBuffer localMessageBuffer = this.b;
      this.b = paramMessageBuffer;
      if (paramMessageBuffer == null) {
         this.c = true;
      } else {
         this.c = false;
      }

      return localMessageBuffer;
   }

   public void b(byte[] paramByteArray) {
      this.b(MessageBuffer.b(navenlib.a.a.Preconditions.b(paramByteArray, "input array is null")));
   }

   public void b(byte[] paramByteArray, int paramInt, int paramInt2) {
      this.b(MessageBuffer.b(navenlib.a.a.Preconditions.b(paramByteArray, "input array is null"), paramInt, paramInt2));
   }

   @Override
   public MessageBuffer b() {
      if (this.c) {
         return null;
      } else {
         this.c = true;
         return this.b;
      }
   }

   @Override
   public void close() {
      this.b = null;
      this.c = true;
   }
}


