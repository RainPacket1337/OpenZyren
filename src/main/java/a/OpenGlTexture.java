package a;

import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;

public class OpenGlTexture {
   private int a = -1;

   public OpenGlTexture(int paramInt, int paramInt2, byte[] paramByteArray, TexturePixelFormat paramTexturePixelFormat, TextureFilter paramTextureFilter, TextureFilter paramTextureFilter2) {
      ByteBuffer localByteBuffer = BufferUtils.createByteBuffer(paramByteArray.length);
      localByteBuffer.put(paramByteArray);
      localByteBuffer.flip();
      this.a(paramInt, paramInt2, localByteBuffer, paramTexturePixelFormat, paramTextureFilter, paramTextureFilter2);
   }

   public OpenGlTexture(int paramInt, int paramInt2, ByteBuffer paramByteBuffer, TexturePixelFormat paramTexturePixelFormat, TextureFilter paramTextureFilter, TextureFilter paramTextureFilter2) {
      this.a(paramInt, paramInt2, paramByteBuffer, paramTexturePixelFormat, paramTextureFilter, paramTextureFilter2);
   }

   private void a(int paramInt, int paramInt2, ByteBuffer paramByteBuffer, TexturePixelFormat paramTexturePixelFormat, TextureFilter paramTextureFilter, TextureFilter paramTextureFilter2) {
      this.a = OpenGlState.c();
      OpenGlState.s(this.a);
      OpenGlState.l();
      OpenGlState.c(3553, 10242, 10497);
      OpenGlState.c(3553, 10243, 10497);
      OpenGlState.c(3553, 10241, paramTextureFilter.a());
      OpenGlState.c(3553, 10240, paramTextureFilter2.a());
      paramByteBuffer.rewind();
      OpenGlState.a(3553, 0, paramTexturePixelFormat.a(), paramInt, paramInt2, 0, paramTexturePixelFormat.a(), 5121, paramByteBuffer);
      OpenGlState.s(0);
   }

   public int a() {
      return this.a;
   }

   public void b() {
      if (this.a != -1) {
         OpenGlState.f(this.a);
         this.a = -1;
      }
   }
}
