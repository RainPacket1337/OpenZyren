package navenlib.a.a.b;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class g implements o {
   private WritableByteChannel b;
   private k c;

   public g(WritableByteChannel var1) {
      this(var1, 8192);
   }

   public g(WritableByteChannel var1, int var2) {
      this.b = navenlib.a.a.n.b(var1, "output channel is null");
      this.c = k.b(var2);
   }

   public WritableByteChannel b(WritableByteChannel var1) throws IOException {
      WritableByteChannel var2 = this.b;
      this.b = var1;
      return var2;
   }

   @Override
   public k b(int var1) throws IOException {
      if (this.c.c() < var1) {
         this.c = k.b(var1);
      }

      return this.c;
   }

   @Override
   public void c(int var1) throws IOException {
      ByteBuffer var2 = this.c.d(0, var1);

      while (var2.hasRemaining()) {
         this.b.write(var2);
      }
   }

   @Override
   public void b(byte[] var1, int var2, int var3) throws IOException {
      ByteBuffer var4 = ByteBuffer.wrap(var1, var2, var3);

      while (var4.hasRemaining()) {
         this.b.write(var4);
      }
   }

   @Override
   public void c(byte[] var1, int var2, int var3) throws IOException {
      this.b(var1, var2, var3);
   }

   @Override
   public void close() throws IOException {
      this.b.close();
   }

   @Override
   public void flush() throws IOException {
   }
}


