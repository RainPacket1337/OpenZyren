package navenlib.a.a.b;

import java.io.IOException;
import java.io.OutputStream;

public class OutputStreamBufferOutput implements MessageBufferOutput {
   private OutputStream b;
   private MessageBuffer c;

   public OutputStreamBufferOutput(OutputStream paramOutputStream) {
      this(paramOutputStream, 8192);
   }

   public OutputStreamBufferOutput(OutputStream paramOutputStream, int paramInt) {
      this.b = navenlib.a.a.Preconditions.b(paramOutputStream, "output is null");
      this.c = MessageBuffer.b(paramInt);
   }

   public OutputStream b(OutputStream paramOutputStream) throws IOException {
      OutputStream localOutputStream = this.b;
      this.b = paramOutputStream;
      return localOutputStream;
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
      this.b(this.c.g(), this.c.h(), paramInt);
   }

   @Override
   public void b(byte[] paramByteArray, int paramInt, int paramInt2) throws IOException {
      this.b.write(paramByteArray, paramInt, paramInt2);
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
      this.b.flush();
   }
}


