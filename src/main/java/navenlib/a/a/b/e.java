package navenlib.a.a.b;

import java.nio.ByteBuffer;

public class e implements n {
   private ByteBuffer b;
   private boolean c = false;

   public e(ByteBuffer var1) {
      this.b = navenlib.a.a.n.b(var1, "input ByteBuffer is null").slice();
   }

   public ByteBuffer b(ByteBuffer var1) {
      ByteBuffer var2 = this.b;
      this.b = navenlib.a.a.n.b(var1, "input ByteBuffer is null").slice();
      this.c = false;
      return var2;
   }

   @Override
   public k b() {
      if (this.c) {
         return null;
      } else {
         k var1 = k.b(this.b);
         this.c = true;
         return var1;
      }
   }

   @Override
   public void close() {
   }
}


