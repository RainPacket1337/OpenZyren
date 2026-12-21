package a;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class YawPitch {
   public float b;
   public float c;

   public YawPitch(float paramFloat, float paramFloat2) {
      this.b = paramFloat;
      this.c = paramFloat2;
   }

   public static YawPitch b(Vec3 paramVec3, Vec3 paramVec32) {
      double localDouble = paramVec32.x - paramVec3.x;
      double localDouble2 = paramVec32.y - paramVec3.y;
      double localDouble3 = paramVec32.z - paramVec3.z;
      double localDouble4 = Math.sqrt(localDouble * localDouble + localDouble3 * localDouble3);
      float localFloat = (float)Math.toDegrees(Math.atan2(localDouble3, localDouble)) - 90.0F;
      float localFloat2 = (float)(-Math.toDegrees(Math.atan2(localDouble2, localDouble4)));
      return new YawPitch(localFloat, localFloat2);
   }

   public Vec3 b() {
      float localFloat = Mth.cos(-this.b * (float) (Math.PI / 180.0));
      float localFloat2 = Mth.sin(-this.b * (float) (Math.PI / 180.0));
      float localFloat3 = Mth.cos(this.c * (float) (Math.PI / 180.0));
      float localFloat4 = Mth.sin(this.c * (float) (Math.PI / 180.0));
      return new Vec3((double)(localFloat2 * localFloat3), (double)(-localFloat4), (double)(localFloat * localFloat3));
   }

   public float b(YawPitch paramYawPitch) {
      return (float)Math.hypot((double)b(this.b, paramYawPitch.b), (double)(this.c - paramYawPitch.c));
   }

   private static float b(float paramFloat, float paramFloat2) {
      return ((paramFloat - paramFloat2) % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public YawPitch c() {
      return new YawPitch(this.b, this.c);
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

   public void b(float paramFloat) {
      float localFloat = paramFloat * 0.6F + 0.2F;
      float localFloat2 = localFloat * localFloat * localFloat * 1.2F;
      this.b = this.b - this.b % localFloat2;
      this.c = this.c - this.c % localFloat2;
   }

   public ClientVector2 f() {
      return new ClientVector2(this.b, this.c);
   }
}
