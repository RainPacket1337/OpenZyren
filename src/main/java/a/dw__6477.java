package a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarState;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import tech.mixin.accessors.GameRendererAccessor;

public class dw__6477 {
   private static final Minecraft a = Minecraft.getInstance();

   public static bh__6268 a(double var0, double var2, double var4, float var6) {
      Vec3 var7 = a.getEntityRenderDispatcher().camera.getPosition();
      Quaternionf var8 = new Quaternionf(a.getEntityRenderDispatcher().camera.rotation());
      var8.conjugate();
      Vector3f var9 = new Vector3f((float)(var0 - var7.x), (float)(var2 - var7.y), (float)(var4 - var7.z));
      var9.rotate(var8);
      if ((Boolean)a.options.bobView().get() && a.getCameraEntity() instanceof AbstractClientPlayer var10) {
         a(var10, var9, var6);
      }

      double var12 = (double)((GameRendererAccessor)a.gameRenderer).invokeGetFov(a.getEntityRenderDispatcher().camera, var6, true);
      return a(var9, var12);
   }

   private static void a(AbstractClientPlayer var0, Vector3f var1, float var2) {
      ClientAvatarState var3 = var0.avatarState();
      float var4 = var3.getBackwardsInterpolatedWalkDistance(var2);
      float var5 = var3.getInterpolatedBob(var2);
      var1.rotate(new Quaternionf().rotationX(Math.abs(Mth.cos(var4 * (float) Math.PI - 0.2F) * var5) * 5.0F * (float) (Math.PI / 180.0)));
      var1.rotate(new Quaternionf().rotationZ(Mth.sin(var4 * (float) Math.PI) * var5 * 3.0F * (float) (Math.PI / 180.0)));
      var1.add(new Vector3f(Mth.sin(var4 * (float) Math.PI) * var5 * 0.5F, -Math.abs(Mth.cos(var4 * (float) Math.PI) * var5), 0.0F));
   }

   private static bh__6268 a(Vector3f var0, double var1) {
      if (var0.z() >= 0.0F) {
         return new bh__6268(Float.MAX_VALUE, Float.MAX_VALUE);
      } else {
         float var3 = (float)a.getWindow().getGuiScaledWidth() / 2.0F;
         float var4 = (float)a.getWindow().getGuiScaledHeight() / 2.0F;
         float var5 = var4 / (-var0.z() * (float)Math.tan(Math.toRadians(var1 / 2.0)));
         return new bh__6268(var3 + var0.x() * var5, var4 - var0.y() * var5);
      }
   }
}
