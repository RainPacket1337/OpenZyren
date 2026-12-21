package navenlib.a.a.b;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

public class ChannelBufferInput implements MessageBufferInput {
   private ReadableByteChannel b;
   private final MessageBuffer c;

   public ChannelBufferInput(ReadableByteChannel paramReadableByteChannel) {
      this(paramReadableByteChannel, 8192);
   }

   public ChannelBufferInput(ReadableByteChannel paramReadableByteChannel, int paramInt) {
      this.b = navenlib.a.a.Preconditions.b(paramReadableByteChannel, "input channel is null");
      navenlib.a.a.Preconditions.b(paramInt > 0, "buffer size must be > 0: " + paramInt);
      this.c = MessageBuffer.b(paramInt);
   }

   public ReadableByteChannel b(ReadableByteChannel paramReadableByteChannel) throws IOException {
      ReadableByteChannel localReadableByteChannel = this.b;
      this.b = paramReadableByteChannel;
      return localReadableByteChannel;
   }

   @Override
   public MessageBuffer b() throws IOException {
      ByteBuffer localByteBuffer = this.c.d();
      int localInt = this.b.read(localByteBuffer);
      if (localInt == -1) {
         return null;
      } else {
         localByteBuffer.flip();
         return this.c.b(0, localByteBuffer.limit());
      }
   }

   @Override
   public void close() throws IOException {
      this.b.close();
   }
}


