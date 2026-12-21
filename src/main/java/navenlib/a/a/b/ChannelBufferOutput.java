package navenlib.a.a.b;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class ChannelBufferOutput implements MessageBufferOutput {
   private WritableByteChannel b;
   private MessageBuffer c;

   public ChannelBufferOutput(WritableByteChannel paramWritableByteChannel) {
      this(paramWritableByteChannel, 8192);
   }

   public ChannelBufferOutput(WritableByteChannel paramWritableByteChannel, int paramInt) {
      this.b = navenlib.a.a.Preconditions.b(paramWritableByteChannel, "output channel is null");
      this.c = MessageBuffer.b(paramInt);
   }

   public WritableByteChannel b(WritableByteChannel paramWritableByteChannel) throws IOException {
      WritableByteChannel localWritableByteChannel = this.b;
      this.b = paramWritableByteChannel;
      return localWritableByteChannel;
   }

   @Override
   public MessageBuffer b(int paramInt) throws IOException {
      if (this.c.c() < paramInt) {
         this.c = MessageBuffer.b(paramInt);
      }

      return this.c;
   }

   @Override
   public void c(int paramInt) throws IOException {
      ByteBuffer localByteBuffer = this.c.d(0, paramInt);

      while (localByteBuffer.hasRemaining()) {
         this.b.write(localByteBuffer);
      }
   }

   @Override
   public void b(byte[] paramByteArray, int paramInt, int paramInt2) throws IOException {
      ByteBuffer localByteBuffer = ByteBuffer.wrap(paramByteArray, paramInt, paramInt2);

      while (localByteBuffer.hasRemaining()) {
         this.b.write(localByteBuffer);
      }
   }

   @Override
   public void c(byte[] paramByteArray, int paramInt, int paramInt2) throws IOException {
      this.b(paramByteArray, paramInt, paramInt2);
   }

   @Override
   public void close() throws IOException {
      this.b.close();
   }

   @Override
   public void flush() throws IOException {
   }
}


