package a;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;

public class RenderHudEvent implements Event {
   private final PoseStack poseStack;
   private final GuiGraphics guiGraphics;

   public RenderHudEvent(PoseStack paramPoseStack, GuiGraphics paramGuiGraphics) {
      this.poseStack = paramPoseStack;
      this.guiGraphics = paramGuiGraphics;
   }

   public PoseStack getPoseStack() {
      return this.poseStack;
   }

   public GuiGraphics getGuiGraphics() {
      return this.guiGraphics;
   }
}
