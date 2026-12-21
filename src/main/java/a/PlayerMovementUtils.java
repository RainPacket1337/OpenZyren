package a;

import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class PlayerMovementUtils {
   private static final Minecraft client = Minecraft.getInstance();

   public static boolean a() {
      return client.options.keyUp.isDown() || client.options.keyDown.isDown() || client.options.keyLeft.isDown() || client.options.keyRight.isDown();
   }

   public static int b() {
      return client.player.hasEffect(MobEffects.SPEED) ? client.player.getEffect(MobEffects.SPEED).getAmplifier() + 1 : 0;
   }

   public static Vec3 a(ClientVector2 paramClientVector2) {
      float localFloat = (float)Math.cos((double)(-paramClientVector2.getX() * (float) (Math.PI / 180.0) - (float) Math.PI));
      float localFloat2 = (float)Math.sin((double)(-paramClientVector2.getX() * (float) (Math.PI / 180.0) - (float) Math.PI));
      float localFloat3 = (float)(-Math.cos((double)(-paramClientVector2.getY() * (float) (Math.PI / 180.0))));
      float localFloat4 = (float)Math.sin((double)(-paramClientVector2.getY() * (float) (Math.PI / 180.0)));
      return new Vec3((double)(localFloat2 * localFloat3), (double)localFloat4, (double)(localFloat * localFloat3));
   }

   public static HitResult a(double paramDouble, float paramFloat, float paramFloat2) {
      if (client.player != null && client.level != null) {
         Vec3 localVec3 = client.player.getEyePosition(1.0F);
         Vec3 localVec32 = a(new ClientVector2(paramFloat, paramFloat2));
         Vec3 localVec33 = localVec3.add(localVec32.x * paramDouble, localVec32.y * paramDouble, localVec32.z * paramDouble);
         return client.level.clip(new ClipContext(localVec3, localVec33, Block.OUTLINE, Fluid.NONE, client.player));
      } else {
         return null;
      }
   }
}
