package a;

public enum e__65 {
   Nearest,
   Linear;

   private static final e__65[] b = b();

   public int a() {
      return this == Nearest ? 9728 : 9729;
   }

   private static e__65[] b() {
      return new e__65[]{Nearest, Linear};
   }
}
