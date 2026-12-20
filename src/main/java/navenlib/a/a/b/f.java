package navenlib.a.a.b;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

public class f implements n {
   private ReadableByteChannel b;
   private final k c;

   public f(ReadableByteChannel var1) {
      this(var1, 8192);
   }

   public f(ReadableByteChannel var1, int var2) {
      this.b = navenlib.a.a.n.b(var1, "input channel is null");
      navenlib.a.a.n.b(var2 > 0, "buffer size must be > 0: " + var2);
      this.c = k.b(var2);
   }

   public ReadableByteChannel b(ReadableByteChannel var1) throws IOException {
      ReadableByteChannel var2 = this.b;
      this.b = var1;
      return var2;
   }

   @Override
   public k b() throws IOException {
      ByteBuffer var1 = this.c.d();
      int var2 = this.b.read(var1);
      if (var2 == -1) {
         return null;
      } else {
         var1.flip();
         return this.c.b(0, var1.limit());
      }
   }

   @Override
   public void close() throws IOException {
      this.b.close();
   }
}


