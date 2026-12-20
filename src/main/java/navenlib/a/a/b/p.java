package navenlib.a.a.b;

import java.io.IOException;
import java.io.OutputStream;

public class p implements o {
   private OutputStream b;
   private k c;

   public p(OutputStream var1) {
      this(var1, 8192);
   }

   public p(OutputStream var1, int var2) {
      this.b = navenlib.a.a.n.b(var1, "output is null");
      this.c = k.b(var2);
   }

   public OutputStream b(OutputStream var1) throws IOException {
      OutputStream var2 = this.b;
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
      this.b(this.c.g(), this.c.h(), var1);
   }

   @Override
   public void b(byte[] var1, int var2, int var3) throws IOException {
      this.b.write(var1, var2, var3);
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
      this.b.flush();
   }
}


