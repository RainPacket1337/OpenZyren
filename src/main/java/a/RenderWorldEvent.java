package a;

import com.mojang.blaze3d.vertex.PoseStack;

public class RenderWorldEvent implements Event {
   private final float partialTick;
   private final PoseStack poseStack;

   public float getPartialTick() {
      return this.partialTick;
   }

   public PoseStack getPoseStack() {
      return this.poseStack;
   }

   public RenderWorldEvent(float paramFloat, PoseStack paramPoseStack) {
      this.partialTick = paramFloat;
      this.poseStack = paramPoseStack;
   }
}
