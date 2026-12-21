package a;

public enum TexturePixelFormat {
   A,
   RGB,
   RGBA;

   private static final TexturePixelFormat[] b = b();

   public int a() {
      if (this == A) {
         return 6403;
      } else if (this == RGB) {
         return 6407;
      } else {
         return this == RGBA ? 6408 : 0;
      }
   }

   private static TexturePixelFormat[] b() {
      return new TexturePixelFormat[]{A, RGB, RGBA};
   }
}
