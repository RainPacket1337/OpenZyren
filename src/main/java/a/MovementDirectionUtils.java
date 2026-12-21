package a;

import net.minecraft.client.Minecraft;

public class MovementDirectionUtils {
   private static final Minecraft client = Minecraft.getInstance();

   private static float a(float paramFloat, float paramFloat2) {
      float localFloat = client.player.getYRot();
      boolean localBoolean = paramFloat > 0.0F;
      boolean localBoolean2 = paramFloat < 0.0F;
      boolean localBoolean3 = paramFloat2 > 0.0F;
      boolean localBoolean4 = paramFloat2 < 0.0F;
      boolean localBoolean5 = localBoolean3 || localBoolean4;
      boolean localBoolean6 = localBoolean || localBoolean2;
      if (paramFloat != 0.0F || paramFloat2 != 0.0F) {
         if (localBoolean2 && !localBoolean5) {
            return localFloat + 180.0F;
         }

         if (localBoolean && localBoolean4) {
            return localFloat + 45.0F;
         }

         if (localBoolean && localBoolean3) {
            return localFloat - 45.0F;
         }

         if (!localBoolean6 && localBoolean4) {
            return localFloat + 90.0F;
         }

         if (!localBoolean6 && localBoolean3) {
            return localFloat - 90.0F;
         }

         if (localBoolean2 && localBoolean4) {
            return localFloat + 135.0F;
         }

         if (localBoolean2) {
            return localFloat - 135.0F;
         }
      }

      return localFloat;
   }

   public static void a(MoveInputEvent paramMoveInputEvent, float paramFloat) {
      float localFloat = paramMoveInputEvent.getForward();
      float localFloat2 = paramMoveInputEvent.getStrafe();
      byte localByte = 45;
      float localFloat3 = 22.5F;
      float localFloat4 = Math.max(Math.abs(localFloat), Math.abs(localFloat2));
      double localDouble = (double)AngleUtils.a(a(localFloat, localFloat2) - paramFloat);
      double localDouble2 = Math.abs(localDouble);
      localFloat = 0.0F;
      localFloat2 = 0.0F;
      if (localDouble2 <= (double)((float)localByte + localFloat3)) {
         localFloat++;
      } else if (localDouble2 >= (double)(180.0F - (float)localByte - localFloat3)) {
         localFloat--;
      }

      if (localDouble >= (double)((float)localByte - localFloat3) && localDouble <= (double)(180.0F - (float)localByte + localFloat3)) {
         localFloat2--;
      } else if (localDouble <= (double)((float)(-localByte) + localFloat3) && localDouble >= (double)(-180.0F + (float)localByte - localFloat3)) {
         localFloat2++;
      }

      localFloat *= localFloat4;
      localFloat2 *= localFloat4;
      paramMoveInputEvent.setForward(localFloat);
      paramMoveInputEvent.setStrafe(localFloat2);
   }

   public static boolean a() {
      return client.player.input.getMoveVector().lengthSquared() != 0.0F
         || client.options.keyJump.isDown()
         || client.options.keyLeft.isDown()
         || client.options.keyRight.isDown()
         || client.options.keyUp.isDown()
         || client.options.keyDown.isDown();
   }
}
