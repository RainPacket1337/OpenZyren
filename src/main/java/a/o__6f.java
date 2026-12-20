package a;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class o__6f {
   public float b;
   public float c;

   public o__6f(float var1, float var2) {
      this.b = var1;
      this.c = var2;
   }

   public static o__6f b(Vec3 var0, Vec3 var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F;
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      return new o__6f(var10, var11);
   }

   public Vec3 b() {
      float var1 = Mth.cos(-this.b * (float) (Math.PI / 180.0));
      float var2 = Mth.sin(-this.b * (float) (Math.PI / 180.0));
      float var3 = Mth.cos(this.c * (float) (Math.PI / 180.0));
      float var4 = Mth.sin(this.c * (float) (Math.PI / 180.0));
      return new Vec3((double)(var2 * var3), (double)(-var4), (double)(var1 * var3));
   }

   public float b(o__6f var1) {
      return (float)Math.hypot((double)b(this.b, var1.b), (double)(this.c - var1.c));
   }

   private static float b(float var0, float var1) {
      return ((var0 - var1) % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public o__6f c() {
      return new o__6f(this.b, this.c);
   }

   public void d() {
      if (Minecraft.getInstance().player != null) {
         Minecraft.getInstance().player.setYRot(this.b);
         Minecraft.getInstance().player.setXRot(this.c);
      }
   }

   public void e() {
      if (this.c > 90.0F) {
         this.c = 90.0F;
      }

      if (this.c < -90.0F) {
         this.c = -90.0F;
      }
   }

   public void b(float var1) {
      float var2 = var1 * 0.6F + 0.2F;
      float var3 = var2 * var2 * var2 * 1.2F;
      this.b = this.b - this.b % var3;
      this.c = this.c - this.c % var3;
   }

   public bh__6268 f() {
      return new bh__6268(this.b, this.c);
   }
}
