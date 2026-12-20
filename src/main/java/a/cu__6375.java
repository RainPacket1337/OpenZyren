package a;

public final class cu__6375 {
   private static final float a = 1.0E-4F;
   private static i__69 b = i__69.IDLE;
   private static boolean c;
   private static float[] d;
   private static float[] e;

   private cu__6375() {
   }

   public static void a(boolean var0) {
      b = i__69.MASK;
      c = var0;
      d = null;
      e = null;
   }

   public static void b(boolean var0) {
      b = var0 && e != null ? i__69.CLIP : i__69.IDLE;
   }

   public static void a() {
      b = i__69.IDLE;
      c = false;
      d = null;
      e = null;
   }

   public static boolean b() {
      return b == i__69.MASK;
   }

   public static boolean c() {
      return c;
   }

   public static boolean d() {
      return b == i__69.CLIP;
   }

   public static boolean e() {
      return true;
   }

   public static void f() {
   }

   public static void a(float[] var0) {
      if (var0 != null && var0.length >= 6) {
         d = var0;
         e = c(var0);
      }
   }

   public static float[] b(float[] var0) {
      if (b == i__69.CLIP && e != null && var0 != null && var0.length >= 6) {
         float var1 = Float.MAX_VALUE;
         float var2 = Float.MAX_VALUE;
         float var3 = -Float.MAX_VALUE;
         float var4 = -Float.MAX_VALUE;

         for (int var5 = 0; var5 < var0.length; var5 += 2) {
            float var6 = var0[var5];
            float var7 = var0[var5 + 1];
            if (var6 < var1) {
               var1 = var6;
            }

            if (var6 > var3) {
               var3 = var6;
            }

            if (var7 < var2) {
               var2 = var7;
            }

            if (var7 > var4) {
               var4 = var7;
            }
         }

         float[] var12 = var0;
         boolean var13 = false;

         for (int var14 = 0; var14 + 2 < e.length; var14 += 3) {
            float var8 = e[var14];
            float var9 = e[var14 + 1];
            float var10 = e[var14 + 2];
            if (var8 != 0.0F || var9 != 0.0F) {
               float var11 = (var8 > 0.0F ? var1 : var3) * var8 + (var9 > 0.0F ? var2 : var4) * var9;
               if (!(var11 >= var10 - 1.0E-4F)) {
                  var12 = a(var12, var8, var9, var10);
                  if (var12 == null || var12.length < 6) {
                     return null;
                  }

                  var13 = true;
               }
            }
         }

         return var13 ? var12 : var0;
      } else {
         return null;
      }
   }

   private static float[] c(float[] var0) {
      int var1 = var0.length / 2;
      float[] var2 = new float[var1 * 3];
      float var3 = 0.0F;
      float var4 = 0.0F;

      for (int var5 = 0; var5 < var1; var5++) {
         var3 += var0[var5 * 2];
         var4 += var0[var5 * 2 + 1];
      }

      var3 /= (float)var1;
      var4 /= (float)var1;

      for (int var19 = 0; var19 < var1; var19++) {
         int var6 = (var19 + 1) % var1;
         float var7 = var0[var19 * 2];
         float var8 = var0[var19 * 2 + 1];
         float var9 = var0[var6 * 2];
         float var10 = var0[var6 * 2 + 1];
         float var11 = var9 - var7;
         float var12 = var10 - var8;
         float var13 = (float)Math.sqrt((double)(var11 * var11 + var12 * var12));
         if (var13 < 1.0E-4F) {
            var2[var19 * 3] = 0.0F;
            var2[var19 * 3 + 1] = 0.0F;
            var2[var19 * 3 + 2] = -Float.MAX_VALUE;
         } else {
            float var14 = var12 / var13;
            float var15 = -var11 / var13;
            float var16 = var14 * var7 + var15 * var8;
            if (var14 * var3 + var15 * var4 < var16) {
               var14 = -var14;
               var15 = -var15;
               var16 = -var16;
            }

            var2[var19 * 3] = var14;
            var2[var19 * 3 + 1] = var15;
            var2[var19 * 3 + 2] = var16;
         }
      }

      return var2;
   }

   private static float[] a(float[] var0, float var1, float var2, float var3) {
      int var4 = var0.length / 2;
      cv__6376 var5 = new cv__6376(var4 + 2);
      float var6 = var0[(var4 - 1) * 2];
      float var7 = var0[(var4 - 1) * 2 + 1];
      float var8 = var1 * var6 + var2 * var7 - var3;
      boolean var9 = var8 >= -1.0E-4F;

      for (int var10 = 0; var10 < var4; var10++) {
         float var11 = var0[var10 * 2];
         float var12 = var0[var10 * 2 + 1];
         float var13 = var1 * var11 + var2 * var12 - var3;
         boolean var14 = var13 >= -1.0E-4F;
         if (var14 != var9) {
            float var15 = var8 - var13;
            if (Math.abs(var15) > 1.0E-4F) {
               float var16 = var8 / var15;
               var5.a(var6 + (var11 - var6) * var16, var7 + (var12 - var7) * var16);
            }
         }

         if (var14) {
            var5.a(var11, var12);
         }

         var6 = var11;
         var7 = var12;
         var8 = var13;
         var9 = var14;
      }

      return var5.a() < 3 ? null : var5.b();
   }
}

