package a;

public enum l__6c {
   Float(1),
   Vec2(2),
   Vec3(3),
   Color(4);

   public final int size;
   private static final l__6c[] b = a();

   private l__6c(int var3) {
      this.size = var3;
   }

   private static l__6c[] a() {
      return new l__6c[]{Float, Vec2, Vec3, Color};
   }
}
