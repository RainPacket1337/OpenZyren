package navenlib.a.a.b;

import java.util.ArrayList;
import java.util.List;

public class ArrayBufferOutput implements MessageBufferOutput {
   private final List<MessageBuffer> b;
   private final int c;
   private MessageBuffer d;

   public ArrayBufferOutput() {
      this(8192);
   }

   public ArrayBufferOutput(int paramInt) {
      this.c = paramInt;
      this.b = new ArrayList<>();
   }

   public int b() {
      int localInt = 0;

      for (MessageBuffer localMessageBuffer : this.b) {
         localInt += localMessageBuffer.c();
      }

      return localInt;
   }

   public byte[] c() {
      byte[] localByteArray = new byte[this.b()];
      int localInt = 0;

      for (MessageBuffer localMessageBuffer : this.b) {
         localMessageBuffer.b(0, localByteArray, localInt, localMessageBuffer.c());
         localInt += localMessageBuffer.c();
      }

      return localByteArray;
   }

   public MessageBuffer d() {
      if (this.b.size() == 1) {
         return this.b.get(0);
      } else {
         return this.b.isEmpty() ? MessageBuffer.b(0) : MessageBuffer.b(this.c());
      }
   }

   public List<MessageBuffer> e() {
      return new ArrayList<>(this.b);
   }

   public void f() {
      this.b.clear();
   }

   @Override
   public MessageBuffer b(int paramInt) {
      if (this.d != null && this.d.c() > paramInt) {
         return this.d;
      } else {
         int localInt = Math.max(this.c, paramInt);
         MessageBuffer localMessageBuffer = MessageBuffer.b(localInt);
         this.d = localMessageBuffer;
         return localMessageBuffer;
      }
   }

   @Override
   public void c(int paramInt) {
      this.b.add(this.d.b(0, paramInt));
      if (this.d.c() - paramInt > this.c / 4) {
         this.d = this.d.b(paramInt, this.d.c() - paramInt);
      } else {
         this.d = null;
      }
   }

   @Override
   public void b(byte[] paramByteArray, int paramInt, int paramInt2) {
      MessageBuffer localMessageBuffer = MessageBuffer.b(paramInt2);
      localMessageBuffer.c(0, paramByteArray, paramInt, paramInt2);
      this.b.add(localMessageBuffer);
   }

   @Override
   public void c(byte[] paramByteArray, int paramInt, int paramInt2) {
      MessageBuffer localMessageBuffer = MessageBuffer.b(paramByteArray, paramInt, paramInt2);
      this.b.add(localMessageBuffer);
   }

   @Override
   public void close() {
   }

   @Override
   public void flush() {
   }
}


