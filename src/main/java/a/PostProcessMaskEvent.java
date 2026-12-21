package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.math.BigInteger;

public class PostProcessMaskEvent implements Event {
   public static Object a = new BigInteger("fffffffffffffffffffffffffffffffaaffffffffffffffafffaffff09ffcfff", 16);
   private final PoseStack poseStack;
   private final EventPhase phase;

   public PoseStack getPoseStack() {
      return this.poseStack;
   }

   public EventPhase getPhase() {
      return this.phase;
   }

   public PostProcessMaskEvent(PoseStack paramPoseStack, EventPhase paramEventPhase) {
      this.poseStack = paramPoseStack;
      this.phase = paramEventPhase;
   }
}
