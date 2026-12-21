package a;

enum PolygonClipMode {
   IDLE,
   MASK,
   CLIP;

   private static final PolygonClipMode[] b = a();

   private static PolygonClipMode[] a() {
      return new PolygonClipMode[]{IDLE, MASK, CLIP};
   }
}
