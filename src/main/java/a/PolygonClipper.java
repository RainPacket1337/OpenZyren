package a;

public final class PolygonClipper {
   private static final float EPSILON = 1.0E-4F;
   private static PolygonClipMode mode = PolygonClipMode.IDLE;
   private static boolean renderMask;
   private static float[] maskPolygon;
   private static float[] clipPlanes;

   private PolygonClipper() {
   }

   public static void beginMask(boolean paramBoolean) {
      mode = PolygonClipMode.MASK;
      renderMask = paramBoolean;
      maskPolygon = null;
      clipPlanes = null;
   }

   public static void beginClip(boolean paramBoolean) {
      mode = paramBoolean && clipPlanes != null ? PolygonClipMode.CLIP : PolygonClipMode.IDLE;
   }

   public static void reset() {
      mode = PolygonClipMode.IDLE;
      renderMask = false;
      maskPolygon = null;
      clipPlanes = null;
   }

   public static boolean isMask() {
      return mode == PolygonClipMode.MASK;
   }

   public static boolean shouldRenderMask() {
      return renderMask;
   }

   public static boolean isClipping() {
      return mode == PolygonClipMode.CLIP;
   }

   public static boolean e() {
      return true;
   }

   public static void f() {
   }

   public static void setMaskPolygon(float[] paramFloatArray) {
      if (paramFloatArray != null && paramFloatArray.length >= 6) {
         maskPolygon = paramFloatArray;
         clipPlanes = createClipPlanes(paramFloatArray);
      }
   }

   public static float[] clipPolygon(float[] paramFloatArray) {
      if (mode == PolygonClipMode.CLIP && clipPlanes != null && paramFloatArray != null && paramFloatArray.length >= 6) {
         float localFloat = Float.MAX_VALUE;
         float localFloat2 = Float.MAX_VALUE;
         float localFloat3 = -Float.MAX_VALUE;
         float localFloat4 = -Float.MAX_VALUE;

         for (int index = 0; index < paramFloatArray.length; index += 2) {
            float localFloat5 = paramFloatArray[index];
            float localFloat6 = paramFloatArray[index + 1];
            if (localFloat5 < localFloat) {
               localFloat = localFloat5;
            }

            if (localFloat5 > localFloat3) {
               localFloat3 = localFloat5;
            }

            if (localFloat6 < localFloat2) {
               localFloat2 = localFloat6;
            }

            if (localFloat6 > localFloat4) {
               localFloat4 = localFloat6;
            }
         }

         float[] localFloatArray = paramFloatArray;
         boolean localBoolean = false;

         for (int index2 = 0; index2 + 2 < clipPlanes.length; index2 += 3) {
            float localFloat7 = clipPlanes[index2];
            float localFloat8 = clipPlanes[index2 + 1];
            float localFloat9 = clipPlanes[index2 + 2];
            if (localFloat7 != 0.0F || localFloat8 != 0.0F) {
               float localFloat10 = (localFloat7 > 0.0F ? localFloat : localFloat3) * localFloat7 + (localFloat8 > 0.0F ? localFloat2 : localFloat4) * localFloat8;
               if (!(localFloat10 >= localFloat9 - 1.0E-4F)) {
                  localFloatArray = clipAgainstPlane(localFloatArray, localFloat7, localFloat8, localFloat9);
                  if (localFloatArray == null || localFloatArray.length < 6) {
                     return null;
                  }

                  localBoolean = true;
               }
            }
         }

         return localBoolean ? localFloatArray : paramFloatArray;
      } else {
         return null;
      }
   }

   private static float[] createClipPlanes(float[] paramFloatArray) {
      int localInt = paramFloatArray.length / 2;
      float[] localFloatArray = new float[localInt * 3];
      float localFloat = 0.0F;
      float localFloat2 = 0.0F;

      for (int index = 0; index < localInt; index++) {
         localFloat += paramFloatArray[index * 2];
         localFloat2 += paramFloatArray[index * 2 + 1];
      }

      localFloat /= (float)localInt;
      localFloat2 /= (float)localInt;

      for (int index2 = 0; index2 < localInt; index2++) {
         int localInt2 = (index2 + 1) % localInt;
         float localFloat3 = paramFloatArray[index2 * 2];
         float localFloat4 = paramFloatArray[index2 * 2 + 1];
         float localFloat5 = paramFloatArray[localInt2 * 2];
         float localFloat6 = paramFloatArray[localInt2 * 2 + 1];
         float localFloat7 = localFloat5 - localFloat3;
         float localFloat8 = localFloat6 - localFloat4;
         float localFloat9 = (float)Math.sqrt((double)(localFloat7 * localFloat7 + localFloat8 * localFloat8));
         if (localFloat9 < 1.0E-4F) {
            localFloatArray[index2 * 3] = 0.0F;
            localFloatArray[index2 * 3 + 1] = 0.0F;
            localFloatArray[index2 * 3 + 2] = -Float.MAX_VALUE;
         } else {
            float localFloat10 = localFloat8 / localFloat9;
            float localFloat11 = -localFloat7 / localFloat9;
            float localFloat12 = localFloat10 * localFloat3 + localFloat11 * localFloat4;
            if (localFloat10 * localFloat + localFloat11 * localFloat2 < localFloat12) {
               localFloat10 = -localFloat10;
               localFloat11 = -localFloat11;
               localFloat12 = -localFloat12;
            }

            localFloatArray[index2 * 3] = localFloat10;
            localFloatArray[index2 * 3 + 1] = localFloat11;
            localFloatArray[index2 * 3 + 2] = localFloat12;
         }
      }

      return localFloatArray;
   }

   private static float[] clipAgainstPlane(float[] paramFloatArray, float paramFloat, float paramFloat2, float paramFloat3) {
      int localInt = paramFloatArray.length / 2;
      PolygonVertexBuffer localPolygonVertexBuffer = new PolygonVertexBuffer(localInt + 2);
      float localFloat = paramFloatArray[(localInt - 1) * 2];
      float localFloat2 = paramFloatArray[(localInt - 1) * 2 + 1];
      float localFloat3 = paramFloat * localFloat + paramFloat2 * localFloat2 - paramFloat3;
      boolean localBoolean = localFloat3 >= -1.0E-4F;

      for (int index = 0; index < localInt; index++) {
         float localFloat4 = paramFloatArray[index * 2];
         float localFloat5 = paramFloatArray[index * 2 + 1];
         float localFloat6 = paramFloat * localFloat4 + paramFloat2 * localFloat5 - paramFloat3;
         boolean localBoolean2 = localFloat6 >= -1.0E-4F;
         if (localBoolean2 != localBoolean) {
            float localFloat7 = localFloat3 - localFloat6;
            if (Math.abs(localFloat7) > 1.0E-4F) {
               float localFloat8 = localFloat3 / localFloat7;
               localPolygonVertexBuffer.addVertex(localFloat + (localFloat4 - localFloat) * localFloat8, localFloat2 + (localFloat5 - localFloat2) * localFloat8);
            }
         }

         if (localBoolean2) {
            localPolygonVertexBuffer.addVertex(localFloat4, localFloat5);
         }

         localFloat = localFloat4;
         localFloat2 = localFloat5;
         localFloat3 = localFloat6;
         localBoolean = localBoolean2;
      }

      return localPolygonVertexBuffer.vertexCount() < 3 ? null : localPolygonVertexBuffer.toArray();
   }
}

