package navenlib.a.a;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

public class MessagePack {
   public static final Charset b = Charset.forName("UTF-8");
   public static final PackerConfig c = new PackerConfig();
   public static final UnpackerConfig d = new UnpackerConfig();

   private MessagePack() {
   }

   public static MessagePacker newDefaultPacker(navenlib.a.a.b.MessageBufferOutput paramMessageBufferOutput) {
      return c.newPacker(paramMessageBufferOutput);
   }

   public static MessagePacker newDefaultPacker(OutputStream paramOutputStream) {
      return c.newPacker(paramOutputStream);
   }

   public static MessagePacker newDefaultPacker(WritableByteChannel paramWritableByteChannel) {
      return c.newPacker(paramWritableByteChannel);
   }

   public static MessageBufferPacker newDefaultBufferPacker() {
      return c.newBufferPacker();
   }

   public static MessageUnpacker newDefaultUnpacker(navenlib.a.a.b.MessageBufferInput paramMessageBufferInput) {
      return d.newUnpacker(paramMessageBufferInput);
   }

   public static MessageUnpacker newDefaultUnpacker(InputStream paramInputStream) {
      return d.newUnpacker(paramInputStream);
   }

   public static MessageUnpacker newDefaultUnpacker(ReadableByteChannel paramReadableByteChannel) {
      return d.newUnpacker(paramReadableByteChannel);
   }

   public static MessageUnpacker newDefaultUnpacker(byte[] paramByteArray) {
      return d.newUnpacker(paramByteArray);
   }

   public static MessageUnpacker newDefaultUnpacker(byte[] paramByteArray, int paramInt, int paramInt2) {
      return d.newUnpacker(paramByteArray, paramInt, paramInt2);
   }

   public static MessageUnpacker newDefaultUnpacker(ByteBuffer paramByteBuffer) {
      return d.newUnpacker(paramByteBuffer);
   }
}


