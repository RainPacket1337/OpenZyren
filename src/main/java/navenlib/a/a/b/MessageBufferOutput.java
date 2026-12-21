package navenlib.a.a.b;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

public interface MessageBufferOutput extends Closeable, Flushable {
   MessageBuffer b(int paramInt) throws IOException;

   void c(int paramInt) throws IOException;

   void b(byte[] paramByteArray, int paramInt, int paramInt2) throws IOException;

   void c(byte[] paramByteArray, int paramInt, int paramInt2) throws IOException;
}


