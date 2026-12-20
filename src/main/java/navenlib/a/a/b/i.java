package navenlib.a.a.b;

import java.nio.ByteBuffer;
import java.security.PrivilegedAction;

class i implements PrivilegedAction<Object> {
   final ByteBuffer b;

   i(ByteBuffer var1) {
      this.b = var1;
   }

   @Override
   public Object run() {
      return h.d(this.b);
   }
}


