package a;

public enum d__64 {
   A,
   RGB,
   RGBA;

   private static final d__64[] b = b();

   public int a() {
      if (this == A) {
         return 6403;
      } else if (this == RGB) {
         return 6407;
      } else {
         return this == RGBA ? 6408 : 0;
      }
   }

   private static d__64[] b() {
      return new d__64[]{A, RGB, RGBA};
   }
}
