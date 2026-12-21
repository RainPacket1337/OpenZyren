package navenlib.a.a.b;

import java.io.Closeable;
import java.io.IOException;

public interface MessageBufferInput extends Closeable {
   MessageBuffer b() throws IOException;

   @Override
   void close() throws IOException;
}


