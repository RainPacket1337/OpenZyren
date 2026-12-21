package a;

final class PolygonVertexBuffer {
   private float[] coordinates;
   private int size;

   PolygonVertexBuffer(int paramInt) {
      this.coordinates = new float[Math.max(8, paramInt * 2)];
   }

   void addVertex(float paramFloat, float paramFloat2) {
      if (this.size + 2 > this.coordinates.length) {
         float[] localFloatArray = new float[this.coordinates.length * 2];
         System.arraycopy(this.coordinates, 0, localFloatArray, 0, this.size);
         this.coordinates = localFloatArray;
      }

      this.coordinates[this.size++] = paramFloat;
      this.coordinates[this.size++] = paramFloat2;
   }

   int vertexCount() {
      return this.size / 2;
   }

   float[] toArray() {
      float[] localFloatArray = new float[this.size];
      System.arraycopy(this.coordinates, 0, localFloatArray, 0, this.size);
      return localFloatArray;
   }
}
