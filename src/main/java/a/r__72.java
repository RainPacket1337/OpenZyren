package a;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

public final class r__72 {
   private static final float b = 1.0F;
   private static final float c = 8.4E7F;

   private r__72() {
   }

   public static float b(float var0) {
      if (!Float.isFinite(var0)) {
         return 1.21F;
      } else {
         float var1 = (float)((double)Math.round((double)var0 * 100.0) / 100.0);
         return Math.max(1.0F, Math.min(8.4E7F, var1));
      }
   }

   public static double b(double var0, boolean var2, boolean var3, float var4) {
      if (var2 && var3 && Double.isFinite(var0)) {
         double var5 = var0 * (double)b(var4);
         return Double.isFinite(var5) ? var5 : var0;
      } else {
         return var0;
      }
   }

   public static float b(float var0, boolean var1, boolean var2, float var3) {
      return var1 && var2 ? Math.max(var0, b(var0, 180.0F, c(var3))) : var0;
   }

   public static float b(float var0, boolean var1, float var2) {
      if (Math.abs(var0) >= 1.7014117E38F) {
         return 360.0F;
      } else {
         return !var1 ? var0 : Math.max(var0, b(var0, 360.0F, c(var2)));
      }
   }

   public static Entity b(List<Entity> var0, bh__6268 var1, float var2) {
      float var3;
      float var4;
      if (var1 != null) {
         var3 = var1.a;
         var4 = var1.b;
      } else {
         Minecraft var5 = Minecraft.getInstance();
         if (var5 == null || var5.player == null) {
            return var0.isEmpty() ? null : (Entity)var0.get(0);
         }

         var3 = var5.player.getYRot();
         var4 = var5.player.getXRot();
      }

      Entity var17 = null;
      double var6 = Double.POSITIVE_INFINITY;
      float var8 = b(var2);
      float var9 = Math.max(1.0F, var8 / b(1.21F));

      for (Entity var11 : var0) {
         if (var11 != null) {
            bh__6268 var12 = dG__6447.c(var11);
            if (var12 != null && Float.isFinite(var12.a) && Float.isFinite(var12.b)) {
               float var13 = b(var3, var12.a);
               float var14 = Math.abs(var12.b - var4);
               double var15 = Math.hypot((double)var13, (double)(var14 * 0.65F / var9)) / (double)var8;
               if (var15 < var6) {
                  var6 = var15;
                  var17 = var11;
               }
            }
         }
      }

      return var17;
   }

   public static bh__6268 b(bh__6268 var0, bh__6268 var1, float var2, boolean var3, boolean var4, boolean var5, boolean var6, float var7) {
      return b(var0, var1, var2, var3, var4, var5, var6, var7, var7, var7, var7);
   }

   public static bh__6268 b(
      bh__6268 var0, bh__6268 var1, float var2, boolean var3, boolean var4, boolean var5, boolean var6, float var7, float var8, float var9, float var10
   ) {
      if (var0 == null) {
         return var1;
      } else if (var1 == null || !Float.isFinite(var1.a) || !Float.isFinite(var1.b)) {
         return var0;
      } else if (!var3) {
         return var1;
      } else {
         float var11 = b(var7);
         float var12 = b(var0.a, var1.a);
         float var13 = Math.max(-89.5F, Math.min(89.5F, var1.b));
         float var14 = var13 - var0.b;
         float var15 = (float)Math.hypot((double)var12, (double)var14);
         float var16 = var4 ? b(var2, true, var8) : var2;
         float var17 = b(1.21F);
         float var18 = b(var9) / var17;
         float var19 = b(var10) / var17;
         float var20 = 0.75F * var18;
         if (!var5 || !(var15 <= var20) && !(var16 <= 0.0F)) {
            if (var5 && var15 <= var20) {
               return new bh__6268(var1.a, var13);
            } else {
               if (!var5 && var15 <= var20) {
                  float var21 = Math.min(0.25F * var18, var15 * 0.5F);
                  float var22 = (var15 - var21) / var15;
                  var12 *= var22;
                  var14 *= var22;
                  var15 -= var21;
               }

               if (!var6) {
                  var12 = Math.max(-var16, Math.min(var12, var16));
                  var14 = Math.max(-var16, Math.min(var14, var16));
                  return new bh__6268(var0.a + var12, Math.max(-89.5F, Math.min(89.5F, var0.b + var14)));
               } else {
                  float var25 = Math.min(360.0F, var16 * var19);
                  if (var15 > var25) {
                     float var26 = var25 / var15;
                     var12 *= var26;
                     var14 *= var26;
                  }

                  if (Math.abs(var12) < 0.05F * var11 && Math.abs(var13 - var0.b) <= var11) {
                     var14 = var13 - var0.b;
                  }

                  return new bh__6268(var0.a + var12, Math.max(-89.5F, Math.min(89.5F, var0.b + var14)));
               }
            }
         } else {
            return new bh__6268(var1.a, var13);
         }
      }
   }

   public static float b(float var0, float var1) {
      float var2 = (var1 - var0) % 360.0F;
      if (var2 > 180.0F) {
         var2 -= 360.0F;
      } else if (var2 < -180.0F) {
         var2 += 360.0F;
      }

      return var2;
   }

   private static float c(float var0) {
      float var1 = b(var0);
      float var2 = b(1.21F);
      return Math.max(0.0F, Math.min(1.0F, (var1 - var2) / (8.4E7F - var2)));
   }

   private static float b(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public static float b(float var0, boolean var1, boolean var2, float var3, boolean var4) {
      return var4 ? 360.0F : b(var0, var1, var2, var3);
   }
}
