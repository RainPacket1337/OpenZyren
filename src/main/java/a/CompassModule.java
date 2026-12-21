package a;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Compass",
   description = "Shows a compass",
   category = ModuleCategory.RENDER
)
public class CompassModule extends Module {
   public BooleanValue settingCompassOnly = ValueBuilder.create(this, "Compass Only").defaultValue(true).build().asBoolean();
   public BooleanValue settingNoPlayerOnly = ValueBuilder.create(this, "No Player Only").defaultValue(true).build().asBoolean();
   private boolean p = false;
   private BlockPos q;
   private float r;
   private double s;
   private double t;
   private static final float u = 0.0F;

   private BlockPos a(ClientLevel paramClientLevel) {
      return paramClientLevel.dimensionType().natural() ? paramClientLevel.getRespawnData().globalPos().pos() : null;
   }

   private boolean c() {
      for (Entity localEntity : minecraft.level.entitiesForRendering()) {
         if (localEntity != minecraft.player && !(localEntity instanceof FakeRemotePlayer) && localEntity instanceof Player) {
            return true;
         }
      }

      return false;
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         this.p = InventoryItemUtils.b(Items.COMPASS);
         this.q = this.a(minecraft.level);
      }
   }

   @Subscribe
   public void onRenderWorld(RenderWorldEvent paramRenderWorldEvent) {
      this.s = Mth.lerp((double)paramRenderWorldEvent.getPartialTick(), minecraft.player.xOld, minecraft.player.getX());
      this.t = Mth.lerp((double)paramRenderWorldEvent.getPartialTick(), minecraft.player.zOld, minecraft.player.getZ());
      this.r = Mth.lerp(paramRenderWorldEvent.getPartialTick(), minecraft.player.yRotO, minecraft.player.getYRot());
   }

   @Subscribe(4)
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      this.a(paramRenderHudEvent.getGuiGraphics());
   }

   private void a(GuiGraphics paramGuiGraphics) {
      if ((this.p || !this.settingCompassOnly.getValue()) && (!this.c() || !this.settingNoPlayerOnly.getValue()) && this.q != null) {
         double localDouble = (double)this.q.getX() - this.s;
         double localDouble2 = (double)this.q.getZ() - this.t;
         if (Math.abs(localDouble) + Math.abs(localDouble2) < 0.01) {
            return;
         }

         float localFloat = (float)Math.toDegrees(Math.atan2(-localDouble, localDouble2));
         float localFloat2 = Mth.wrapDegrees(localFloat - this.r + 0.0F);
         float localFloat3 = (float)minecraft.getWindow().getGuiScaledWidth() / 2.0F;
         float localFloat4 = (float)minecraft.getWindow().getGuiScaledHeight() / 2.0F;
         Matrix3x2fStack localMatrix3x2fStack = paramGuiGraphics.pose();
         localMatrix3x2fStack.pushMatrix();
         localMatrix3x2fStack.translate(localFloat3, localFloat4);
         localMatrix3x2fStack.rotate((float)Math.toRadians((double)localFloat2));
         localMatrix3x2fStack.translate(-localFloat3, -localFloat4);
         this.a(paramGuiGraphics, localFloat3, localFloat4 - 45.0F, 10.0F, 5.0F, -1);
         localMatrix3x2fStack.popMatrix();
      }
   }

   private void a(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      float[] localFloatArray = new float[]{paramFloat, paramFloat2, paramFloat - paramFloat4, paramFloat2 + paramFloat3, paramFloat + paramFloat4, paramFloat2 + paramFloat3};
      paramGuiGraphics.submitGuiElementRenderState(new PolygonRenderState(localFloatArray, new Matrix3x2f(paramGuiGraphics.pose()), paramInt, paramGuiGraphics.peekScissorStack()));
   }
}
