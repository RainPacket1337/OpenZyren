package navenlib.a.a.b;

import java.nio.ByteBuffer;
import java.security.PrivilegedAction;

class DirectBufferAccessAction implements PrivilegedAction<Object> {
   final ByteBuffer b;

   DirectBufferAccessAction(ByteBuffer paramByteBuffer) {
      this.b = paramByteBuffer;
   }

   @Override
   public Object run() {
      return DirectBufferAccess.d(this.b);
   }
}


