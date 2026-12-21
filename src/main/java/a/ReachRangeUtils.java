package a;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

public final class ReachRangeUtils {
   private static final float b = 1.0F;
   private static final float c = 8.4E7F;

   private ReachRangeUtils() {
   }

   public static float b(float paramFloat) {
      if (!Float.isFinite(paramFloat)) {
         return 1.21F;
      } else {
         float localFloat = (float)((double)Math.round((double)paramFloat * 100.0) / 100.0);
         return Math.max(1.0F, Math.min(8.4E7F, localFloat));
      }
   }

   public static double b(double paramDouble, boolean paramBoolean, boolean paramBoolean2, float paramFloat) {
      if (paramBoolean && paramBoolean2 && Double.isFinite(paramDouble)) {
         double localDouble = paramDouble * (double)b(paramFloat);
         return Double.isFinite(localDouble) ? localDouble : paramDouble;
      } else {
         return paramDouble;
      }
   }

   public static float b(float paramFloat, boolean paramBoolean, boolean paramBoolean2, float paramFloat2) {
      return paramBoolean && paramBoolean2 ? Math.max(paramFloat, b(paramFloat, 180.0F, c(paramFloat2))) : paramFloat;
   }

   public static float b(float paramFloat, boolean paramBoolean, float paramFloat2) {
      if (Math.abs(paramFloat) >= 1.7014117E38F) {
         return 360.0F;
      } else {
         return !paramBoolean ? paramFloat : Math.max(paramFloat, b(paramFloat, 360.0F, c(paramFloat2)));
      }
   }

   public static Entity b(List<Entity> paramList, ClientVector2 paramClientVector2, float paramFloat) {
      float localFloat;
      float localFloat2;
      if (paramClientVector2 != null) {
         localFloat = paramClientVector2.x;
         localFloat2 = paramClientVector2.y;
      } else {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft == null || localMinecraft.player == null) {
            return paramList.isEmpty() ? null : (Entity)paramList.get(0);
         }

         localFloat = localMinecraft.player.getYRot();
         localFloat2 = localMinecraft.player.getXRot();
      }

      Entity localEntity = null;
      double localDouble = Double.POSITIVE_INFINITY;
      float localFloat3 = b(paramFloat);
      float localFloat4 = Math.max(1.0F, localFloat3 / b(1.21F));

      for (Entity localEntity2 : paramList) {
         if (localEntity2 != null) {
            ClientVector2 localClientVector2 = RotationUtils.c(localEntity2);
            if (localClientVector2 != null && Float.isFinite(localClientVector2.x) && Float.isFinite(localClientVector2.y)) {
               float localFloat5 = b(localFloat, localClientVector2.x);
               float localFloat6 = Math.abs(localClientVector2.y - localFloat2);
               double localDouble2 = Math.hypot((double)localFloat5, (double)(localFloat6 * 0.65F / localFloat4)) / (double)localFloat3;
               if (localDouble2 < localDouble) {
                  localDouble = localDouble2;
                  localEntity = localEntity2;
               }
            }
         }
      }

      return localEntity;
   }

   public static ClientVector2 b(ClientVector2 paramClientVector2, ClientVector2 paramClientVector22, float paramFloat, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, float paramFloat2) {
      return b(paramClientVector2, paramClientVector22, paramFloat, paramBoolean, paramBoolean2, paramBoolean3, paramBoolean4, paramFloat2, paramFloat2, paramFloat2, paramFloat2);
   }

   public static ClientVector2 b(
      ClientVector2 paramClientVector2, ClientVector2 paramClientVector22, float paramFloat, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5
   ) {
      if (paramClientVector2 == null) {
         return paramClientVector22;
      } else if (paramClientVector22 == null || !Float.isFinite(paramClientVector22.x) || !Float.isFinite(paramClientVector22.y)) {
         return paramClientVector2;
      } else if (!paramBoolean) {
         return paramClientVector22;
      } else {
         float localFloat = b(paramFloat2);
         float localFloat2 = b(paramClientVector2.x, paramClientVector22.x);
         float localFloat3 = Math.max(-89.5F, Math.min(89.5F, paramClientVector22.y));
         float localFloat4 = localFloat3 - paramClientVector2.y;
         float localFloat5 = (float)Math.hypot((double)localFloat2, (double)localFloat4);
         float localFloat6 = paramBoolean2 ? b(paramFloat, true, paramFloat3) : paramFloat;
         float localFloat7 = b(1.21F);
         float localFloat8 = b(paramFloat4) / localFloat7;
         float localFloat9 = b(paramFloat5) / localFloat7;
         float localFloat10 = 0.75F * localFloat8;
         if (!paramBoolean3 || !(localFloat5 <= localFloat10) && !(localFloat6 <= 0.0F)) {
            if (paramBoolean3 && localFloat5 <= localFloat10) {
               return new ClientVector2(paramClientVector22.x, localFloat3);
            } else {
               if (!paramBoolean3 && localFloat5 <= localFloat10) {
                  float localFloat11 = Math.min(0.25F * localFloat8, localFloat5 * 0.5F);
                  float localFloat12 = (localFloat5 - localFloat11) / localFloat5;
                  localFloat2 *= localFloat12;
                  localFloat4 *= localFloat12;
                  localFloat5 -= localFloat11;
               }

               if (!paramBoolean4) {
                  localFloat2 = Math.max(-localFloat6, Math.min(localFloat2, localFloat6));
                  localFloat4 = Math.max(-localFloat6, Math.min(localFloat4, localFloat6));
                  return new ClientVector2(paramClientVector2.x + localFloat2, Math.max(-89.5F, Math.min(89.5F, paramClientVector2.y + localFloat4)));
               } else {
                  float localFloat13 = Math.min(360.0F, localFloat6 * localFloat9);
                  if (localFloat5 > localFloat13) {
                     float localFloat14 = localFloat13 / localFloat5;
                     localFloat2 *= localFloat14;
                     localFloat4 *= localFloat14;
                  }

                  if (Math.abs(localFloat2) < 0.05F * localFloat && Math.abs(localFloat3 - paramClientVector2.y) <= localFloat) {
                     localFloat4 = localFloat3 - paramClientVector2.y;
                  }

                  return new ClientVector2(paramClientVector2.x + localFloat2, Math.max(-89.5F, Math.min(89.5F, paramClientVector2.y + localFloat4)));
               }
            }
         } else {
            return new ClientVector2(paramClientVector22.x, localFloat3);
         }
      }
   }

   public static float b(float paramFloat, float paramFloat2) {
      float localFloat = (paramFloat2 - paramFloat) % 360.0F;
      if (localFloat > 180.0F) {
         localFloat -= 360.0F;
      } else if (localFloat < -180.0F) {
         localFloat += 360.0F;
      }

      return localFloat;
   }

   private static float c(float paramFloat) {
      float localFloat = b(paramFloat);
      float localFloat2 = b(1.21F);
      return Math.max(0.0F, Math.min(1.0F, (localFloat - localFloat2) / (8.4E7F - localFloat2)));
   }

   private static float b(float paramFloat, float paramFloat2, float paramFloat3) {
      return paramFloat + (paramFloat2 - paramFloat) * paramFloat3;
   }

   public static float b(float paramFloat, boolean paramBoolean, boolean paramBoolean2, float paramFloat2, boolean paramBoolean3) {
      return paramBoolean3 ? 360.0F : b(paramFloat, paramBoolean, paramBoolean2, paramFloat2);
   }
}
