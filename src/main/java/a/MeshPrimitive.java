package a;

public enum MeshPrimitive {
   Lines(2),
   Triangles(3);

   public final int indicesCount;

   private MeshPrimitive(int paramInt) {
      this.indicesCount = paramInt;
   }

   public int a() {
      if (this == Lines) {
         return 1;
      } else {
         return this == Triangles ? 4 : 0;
      }
   }
}
