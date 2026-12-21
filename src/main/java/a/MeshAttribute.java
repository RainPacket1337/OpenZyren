package a;

public enum MeshAttribute {
   Float(1),
   Vec2(2),
   Vec3(3),
   Color(4);

   public final int size;
   private static final MeshAttribute[] b = a();

   private MeshAttribute(int paramInt) {
      this.size = paramInt;
   }

   private static MeshAttribute[] a() {
      return new MeshAttribute[]{Float, Vec2, Vec3, Color};
   }
}
