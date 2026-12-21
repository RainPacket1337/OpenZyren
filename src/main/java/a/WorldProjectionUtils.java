package a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarState;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import tech.mixin.accessors.GameRendererAccessor;

public class WorldProjectionUtils {
   private static final Minecraft client = Minecraft.getInstance();

   public static ClientVector2 a(double paramDouble, double paramDouble2, double paramDouble3, float paramFloat) {
      Vec3 localVec3 = client.getEntityRenderDispatcher().camera.getPosition();
      Quaternionf localQuaternionf = new Quaternionf(client.getEntityRenderDispatcher().camera.rotation());
      localQuaternionf.conjugate();
      Vector3f localVector3f = new Vector3f((float)(paramDouble - localVec3.x), (float)(paramDouble2 - localVec3.y), (float)(paramDouble3 - localVec3.z));
      localVector3f.rotate(localQuaternionf);
      if ((Boolean)client.options.bobView().get() && client.getCameraEntity() instanceof AbstractClientPlayer localAbstractClientPlayer) {
         a(localAbstractClientPlayer, localVector3f, paramFloat);
      }

      double localDouble = (double)((GameRendererAccessor)client.gameRenderer).invokeGetFov(client.getEntityRenderDispatcher().camera, paramFloat, true);
      return a(localVector3f, localDouble);
   }

   private static void a(AbstractClientPlayer paramAbstractClientPlayer, Vector3f paramVector3f, float paramFloat) {
      ClientAvatarState localClientAvatarState = paramAbstractClientPlayer.avatarState();
      float localFloat = localClientAvatarState.getBackwardsInterpolatedWalkDistance(paramFloat);
      float localFloat2 = localClientAvatarState.getInterpolatedBob(paramFloat);
      paramVector3f.rotate(new Quaternionf().rotationX(Math.abs(Mth.cos(localFloat * (float) Math.PI - 0.2F) * localFloat2) * 5.0F * (float) (Math.PI / 180.0)));
      paramVector3f.rotate(new Quaternionf().rotationZ(Mth.sin(localFloat * (float) Math.PI) * localFloat2 * 3.0F * (float) (Math.PI / 180.0)));
      paramVector3f.add(new Vector3f(Mth.sin(localFloat * (float) Math.PI) * localFloat2 * 0.5F, -Math.abs(Mth.cos(localFloat * (float) Math.PI) * localFloat2), 0.0F));
   }

   private static ClientVector2 a(Vector3f paramVector3f, double paramDouble) {
      if (paramVector3f.z() >= 0.0F) {
         return new ClientVector2(Float.MAX_VALUE, Float.MAX_VALUE);
      } else {
         float localFloat = (float)client.getWindow().getGuiScaledWidth() / 2.0F;
         float localFloat2 = (float)client.getWindow().getGuiScaledHeight() / 2.0F;
         float localFloat3 = localFloat2 / (-paramVector3f.z() * (float)Math.tan(Math.toRadians(paramDouble / 2.0)));
         return new ClientVector2(localFloat + paramVector3f.x() * localFloat3, localFloat2 - paramVector3f.y() * localFloat3);
      }
   }
}
