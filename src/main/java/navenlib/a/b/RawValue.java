package navenlib.a.b;

import java.nio.ByteBuffer;

public interface RawValue extends Value {
   byte[] asByteArray();

   ByteBuffer asByteBuffer();

   String asString();

   @Override
   String toString();
}


