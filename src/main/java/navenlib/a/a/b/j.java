package navenlib.a.a.b;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

public class j implements n {
   private InputStream b;
   private final byte[] c;

   public static n b(InputStream var0) {
      navenlib.a.a.n.b(var0, "InputStream is null");
      if (var0 instanceof FileInputStream) {
         FileChannel var1 = ((FileInputStream)var0).getChannel();
         if (var1 != null) {
            return new f(var1);
         }
      }

      return new j(var0);
   }

   public j(InputStream var1) {
      this(var1, 8192);
   }

   public j(InputStream var1, int var2) {
      this.b = navenlib.a.a.n.b(var1, "input is null");
      this.c = new byte[var2];
   }

   public InputStream c(InputStream var1) throws IOException {
      InputStream var2 = this.b;
      this.b = var1;
      return var2;
   }

   @Override
   public k b() throws IOException {
      int var1 = this.b.read(this.c);
      return var1 == -1 ? null : k.b(this.c, 0, var1);
   }

   @Override
   public void close() throws IOException {
      this.b.close();
   }
}


