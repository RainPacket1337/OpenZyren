package a;

public enum TextureFilter {
   Nearest,
   Linear;

   private static final TextureFilter[] b = b();

   public int a() {
      return this == Nearest ? 9728 : 9729;
   }

   private static TextureFilter[] b() {
      return new TextureFilter[]{Nearest, Linear};
   }
}
