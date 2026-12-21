package navenlib.a.a;

import java.io.IOException;
import java.util.List;

public class MessageBufferPacker extends MessagePacker {
   protected MessageBufferPacker(PackerConfig paramPackerConfig) {
      this(new navenlib.a.a.b.ArrayBufferOutput(paramPackerConfig.f()), paramPackerConfig);
   }

   protected MessageBufferPacker(navenlib.a.a.b.ArrayBufferOutput paramArrayBufferOutput, PackerConfig paramPackerConfig) {
      super(paramArrayBufferOutput, paramPackerConfig);
   }

   @Override
   public navenlib.a.a.b.MessageBufferOutput reset(navenlib.a.a.b.MessageBufferOutput paramMessageBufferOutput) throws IOException {
      if (!(paramMessageBufferOutput instanceof navenlib.a.a.b.ArrayBufferOutput)) {
         throw new IllegalArgumentException("MessageBufferPacker accepts only ArrayBufferOutput");
      } else {
         return super.reset(paramMessageBufferOutput);
      }
   }

   private navenlib.a.a.b.ArrayBufferOutput a() {
      return (navenlib.a.a.b.ArrayBufferOutput)this.output;
   }

   @Override
   public void clear() {
      super.clear();
      this.a().f();
   }

   public byte[] toByteArray() {
      try {
         this.flush();
      } catch (IOException caughtIOException) {
         throw new RuntimeException(caughtIOException);
      }

      return this.a().c();
   }

   public navenlib.a.a.b.MessageBuffer toMessageBuffer() {
      try {
         this.flush();
      } catch (IOException caughtIOException) {
         throw new RuntimeException(caughtIOException);
      }

      return this.a().d();
   }

   public List<navenlib.a.a.b.MessageBuffer> toBufferList() {
      try {
         this.flush();
      } catch (IOException caughtIOException) {
         throw new RuntimeException(caughtIOException);
      }

      return this.a().e();
   }

   public int getBufferSize() {
      return this.a().b();
   }
}


