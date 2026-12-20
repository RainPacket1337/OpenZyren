package a;

public enum k__6b {
   Lines(2),
   Triangles(3);

   public final int indicesCount;

   private k__6b(int var3) {
      this.indicesCount = var3;
   }

   public int a() {
      if (this == Lines) {
         return 1;
      } else {
         return this == Triangles ? 4 : 0;
      }
   }
}
