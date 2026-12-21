package navenlib.a.a.b;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

public class InputStreamBufferInput implements MessageBufferInput {
   private InputStream b;
   private final byte[] c;

   public static MessageBufferInput b(InputStream paramInputStream) {
      navenlib.a.a.Preconditions.b(paramInputStream, "InputStream is null");
      if (paramInputStream instanceof FileInputStream) {
         FileChannel localFileChannel = ((FileInputStream)paramInputStream).getChannel();
         if (localFileChannel != null) {
            return new ChannelBufferInput(localFileChannel);
         }
      }

      return new InputStreamBufferInput(paramInputStream);
   }

   public InputStreamBufferInput(InputStream paramInputStream) {
      this(paramInputStream, 8192);
   }

   public InputStreamBufferInput(InputStream paramInputStream, int paramInt) {
      this.b = navenlib.a.a.Preconditions.b(paramInputStream, "input is null");
      this.c = new byte[paramInt];
   }

   public InputStream c(InputStream paramInputStream) throws IOException {
      InputStream localInputStream = this.b;
      this.b = paramInputStream;
      return localInputStream;
   }

   @Override
   public MessageBuffer b() throws IOException {
      int localInt = this.b.read(this.c);
      return localInt == -1 ? null : MessageBuffer.b(this.c, 0, localInt);
   }

   @Override
   public void close() throws IOException {
      this.b.close();
   }
}


