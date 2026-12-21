package a;

import com.mojang.blaze3d.vertex.PoseStack;

public final class PoseStackFactory {
   private PoseStackFactory() {
   }

   public static PoseStack a() {
      return new PoseStack();
   }
}
