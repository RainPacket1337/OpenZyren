package a;

import net.minecraft.client.Minecraft;

public class cO__634f {
   private static final Minecraft a = Minecraft.getInstance();

   private static float a(float var0, float var1) {
      float var2 = a.player.getYRot();
      boolean var3 = var0 > 0.0F;
      boolean var4 = var0 < 0.0F;
      boolean var5 = var1 > 0.0F;
      boolean var6 = var1 < 0.0F;
      boolean var7 = var5 || var6;
      boolean var8 = var3 || var4;
      if (var0 != 0.0F || var1 != 0.0F) {
         if (var4 && !var7) {
            return var2 + 180.0F;
         }

         if (var3 && var6) {
            return var2 + 45.0F;
         }

         if (var3 && var5) {
            return var2 - 45.0F;
         }

         if (!var8 && var6) {
            return var2 + 90.0F;
         }

         if (!var8 && var5) {
            return var2 - 90.0F;
         }

         if (var4 && var6) {
            return var2 + 135.0F;
         }

         if (var4) {
            return var2 - 135.0F;
         }
      }

      return var2;
   }

   public static void a(cz__637a var0, float var1) {
      float var2 = var0.a();
      float var3 = var0.b();
      byte var4 = 45;
      float var5 = 22.5F;
      float var6 = Math.max(Math.abs(var2), Math.abs(var3));
      double var7 = (double)dM__644d.a(a(var2, var3) - var1);
      double var9 = Math.abs(var7);
      var2 = 0.0F;
      var3 = 0.0F;
      if (var9 <= (double)((float)var4 + var5)) {
         var2++;
      } else if (var9 >= (double)(180.0F - (float)var4 - var5)) {
         var2--;
      }

      if (var7 >= (double)((float)var4 - var5) && var7 <= (double)(180.0F - (float)var4 + var5)) {
         var3--;
      } else if (var7 <= (double)((float)(-var4) + var5) && var7 >= (double)(-180.0F + (float)var4 - var5)) {
         var3++;
      }

      var2 *= var6;
      var3 *= var6;
      var0.a(var2);
      var0.b(var3);
   }

   public static boolean a() {
      return a.player.input.getMoveVector().lengthSquared() != 0.0F
         || a.options.keyJump.isDown()
         || a.options.keyLeft.isDown()
         || a.options.keyRight.isDown()
         || a.options.keyUp.isDown()
         || a.options.keyDown.isDown();
   }
}
