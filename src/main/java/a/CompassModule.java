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
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Compass",
   c = "Shows a compass",
   d = ModuleCategory.RENDER
)
public class CompassModule extends Module {
   public cl__636c m = cI__6349.a(this, "Compass Only").a(true).a().c();
   public cl__636c o = cI__6349.a(this, "No Player Only").a(true).a().c();
   private boolean p = false;
   private BlockPos q;
   private float r;
   private double s;
   private double t;
   private static final float u = 0.0F;

   private BlockPos a(ClientLevel var1) {
      return var1.dimensionType().natural() ? var1.getRespawnData().globalPos().pos() : null;
   }

   private boolean c() {
      for (Entity var2 : b.level.entitiesForRendering()) {
         if (var2 != b.player && !(var2 instanceof en) && var2 instanceof Player) {
            return true;
         }
      }

      return false;
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         this.p = b4.b(Items.COMPASS);
         this.q = this.a(b.level);
      }
   }

   @b
   public void a(bv__6276 var1) {
      this.s = Mth.lerp((double)var1.a(), b.player.xOld, b.player.getX());
      this.t = Mth.lerp((double)var1.a(), b.player.zOld, b.player.getZ());
      this.r = Mth.lerp(var1.a(), b.player.yRotO, b.player.getYRot());
   }

   @b(4)
   public void a(dz__647a var1) {
      this.a(var1.b());
   }

   private void a(GuiGraphics var1) {
      if ((this.p || !this.m.l()) && (!this.c() || !this.o.l()) && this.q != null) {
         double var2 = (double)this.q.getX() - this.s;
         double var4 = (double)this.q.getZ() - this.t;
         if (Math.abs(var2) + Math.abs(var4) < 0.01) {
            return;
         }

         float var6 = (float)Math.toDegrees(Math.atan2(-var2, var4));
         float var7 = Mth.wrapDegrees(var6 - this.r + 0.0F);
         float var8 = (float)b.getWindow().getGuiScaledWidth() / 2.0F;
         float var9 = (float)b.getWindow().getGuiScaledHeight() / 2.0F;
         Matrix3x2fStack var10 = var1.pose();
         var10.pushMatrix();
         var10.translate(var8, var9);
         var10.rotate((float)Math.toRadians((double)var7));
         var10.translate(-var8, -var9);
         this.a(var1, var8, var9 - 45.0F, 10.0F, 5.0F, -1);
         var10.popMatrix();
      }
   }

   private void a(GuiGraphics var1, float var2, float var3, float var4, float var5, int var6) {
      float[] var7 = new float[]{var2, var3, var2 - var5, var3 + var4, var2 + var5, var3 + var4};
      var1.submitGuiElementRenderState(new cd__6364(var7, new Matrix3x2f(var1.pose()), var6, var1.peekScissorStack()));
   }
}
