package a;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.apache.commons.lang3.RandomUtils;

public class Rotation {
   float a;
   float b;
   public double c;
   public Runnable d;
   public Runnable e;
   static final boolean f = !Rotation.class.desiredAssertionStatus();

   public Rotation() {
      this.a = 0.0F;
      this.b = 0.0F;
   }

   public Rotation(float paramFloat, float paramFloat2) {
      this.a = paramFloat;
      this.b = paramFloat2;
   }

   public Rotation(ClientVector2 paramClientVector2) {
      this.a = paramClientVector2.getX();
      this.b = paramClientVector2.getY();
   }

   public Rotation(Vec3 paramVec3, Vec3 paramVec32) {
      Vec3 localVec3 = paramVec32.subtract(paramVec3);
      this.a = Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(localVec3.z, localVec3.x)) - 90.0F);
      this.b = Mth.wrapDegrees((float)(-Math.toDegrees(Math.atan2(localVec3.y, Math.sqrt(localVec3.x * localVec3.x + localVec3.z * localVec3.z)))));
   }

   public ClientVector2 a() {
      return new ClientVector2(this.a, this.b);
   }

   public Rotation a(Rotation paramRotation) {
      return new Rotation(this.a - paramRotation.a, this.b - paramRotation.b);
   }

   public Rotation b() {
      return new Rotation(-this.a, -this.b);
   }

   public Rotation a(Runnable paramRunnable) {
      this.d = paramRunnable;
      return this;
   }

   public Rotation b(Runnable paramRunnable) {
      this.e = paramRunnable;
      return this;
   }

   public void c() {
      Minecraft.getInstance().player.setYRot(this.a);
      Minecraft.getInstance().player.setXRot(this.b);
   }

   public void a(Player paramPlayer) {
      if (!Float.isNaN(this.a) && !Float.isNaN(this.b)) {
         this.a(Float.valueOf(((Double)Minecraft.getInstance().options.sensitivity().get()).floatValue()));
         paramPlayer.setYRot(this.a);
         paramPlayer.setXRot(this.b);
      }
   }

   public void a(Float paramFloat) {
      float localFloat = paramFloat * 0.6F + 0.2F;
      float localFloat2 = localFloat * localFloat * localFloat * 1.2F;
      this.a = this.a - this.a % localFloat2;
      this.b = this.b - this.b % localFloat2;
   }

   public static float a(float paramFloat, float paramFloat2, float paramFloat3) {
      float localFloat = Mth.wrapDegrees(paramFloat2 - paramFloat);
      if (localFloat > paramFloat3) {
         localFloat = paramFloat3;
      }

      if (localFloat < -paramFloat3) {
         localFloat = -paramFloat3;
      }

      return paramFloat + localFloat;
   }

   public double b(Rotation paramRotation) {
      float localFloat = Mth.wrapDegrees(this.a);
      float localFloat2 = Mth.wrapDegrees(paramRotation.a);
      float localFloat3 = Mth.wrapDegrees(localFloat - localFloat2);
      float localFloat4 = Mth.wrapDegrees(this.b);
      float localFloat5 = Mth.wrapDegrees(paramRotation.b);
      float localFloat6 = Mth.wrapDegrees(localFloat4 - localFloat5);
      return Math.sqrt((double)(localFloat3 * localFloat3 + localFloat6 * localFloat6));
   }

   public float b(float paramFloat, float paramFloat2, float paramFloat3) {
      float localFloat = a(paramFloat2, paramFloat3, paramFloat + RandomUtils.nextFloat(0.0F, 15.0F));
      double localDouble = (double)Mth.wrapDegrees(paramFloat3 - paramFloat2);
      if ((double)(-paramFloat) > localDouble || localDouble > (double)paramFloat) {
         if (!f && Minecraft.getInstance().player == null) {
            throw new AssertionError();
         }

         localFloat += (float)((double)RandomUtils.nextFloat(1.0F, 2.0F) * Math.sin((double)Minecraft.getInstance().player.getXRot() * Math.PI));
      }

      if (localFloat == paramFloat2) {
         return paramFloat2;
      } else {
         float localFloat2 = ((Double)Minecraft.getInstance().options.sensitivity().get()).floatValue();
         if ((double)localFloat2 == 0.5) {
            localFloat2 = 0.47887325F;
         }

         float localFloat3 = localFloat2 * 0.6F + 0.2F;
         float localFloat4 = localFloat3 * localFloat3 * localFloat3 * 8.0F;
         int localInt = (int)((6.667 * (double)localFloat - 6.666666666666667 * (double)paramFloat2) / (double)localFloat4);
         float localFloat5 = (float)localInt * localFloat4;
         return (float)((double)paramFloat2 + (double)localFloat5 * 0.15);
      }
   }

   public float a(float paramFloat, float[] paramFloatArray, float paramFloat2) {
      float localFloat = a(paramFloatArray[0], paramFloat2, paramFloat + RandomUtils.nextFloat(0.0F, 15.0F));
      if (localFloat != paramFloat2) {
         localFloat += (float)((double)RandomUtils.nextFloat(1.0F, 2.0F) * Math.sin((double)paramFloatArray[1] * Math.PI));
      }

      if (localFloat == paramFloatArray[0]) {
         return paramFloatArray[0];
      } else {
         float localFloat2 = ((Double)Minecraft.getInstance().options.sensitivity().get()).floatValue();
         localFloat += (float)(ThreadLocalRandom.current().nextGaussian() * 0.2);
         if ((double)localFloat2 == 0.5) {
            localFloat2 = 0.47887325F;
         }

         float localFloat3 = localFloat2 * 0.6F + 0.2F;
         float localFloat4 = localFloat3 * localFloat3 * localFloat3 * 8.0F;
         int localInt = (int)((6.667 * (double)localFloat - 6.6666667 * (double)paramFloatArray[0]) / (double)localFloat4);
         float localFloat5 = (float)localInt * localFloat4;
         return (float)((double)paramFloatArray[0] + (double)localFloat5 * 0.15);
      }
   }

   public float c(float paramFloat, float paramFloat2, float paramFloat3) {
      float localFloat = a(paramFloat2, paramFloat3, paramFloat + RandomUtils.nextFloat(0.0F, 15.0F));
      if (localFloat != paramFloat3) {
         localFloat += (float)((double)RandomUtils.nextFloat(1.0F, 2.0F) * Math.sin((double)Minecraft.getInstance().player.getYRot() * Math.PI));
      }

      float localFloat2 = ((Double)Minecraft.getInstance().options.sensitivity().get()).floatValue();
      if ((double)localFloat2 == 0.5) {
         localFloat2 = 0.47887325F;
      }

      float localFloat3 = localFloat2 * 0.6F + 0.2F;
      float localFloat4 = localFloat3 * localFloat3 * localFloat3 * 8.0F;
      int localInt = (int)((6.667 * (double)localFloat - 6.666667 * (double)paramFloat2) / (double)localFloat4) * -1;
      float localFloat5 = (float)localInt * localFloat4;
      float localFloat6 = (float)((double)paramFloat2 - (double)localFloat5 * 0.15);
      return Mth.clamp(localFloat6, -90.0F, 90.0F);
   }

   public float b(float paramFloat, float[] paramFloatArray, float paramFloat2) {
      float localFloat = a(paramFloatArray[1], paramFloat2, paramFloat + RandomUtils.nextFloat(0.0F, 15.0F));
      if (localFloat != paramFloat2) {
         localFloat += (float)((double)RandomUtils.nextFloat(1.0F, 2.0F) * Math.sin((double)paramFloatArray[0] * Math.PI));
      }

      float localFloat2 = ((Double)Minecraft.getInstance().options.sensitivity().get()).floatValue();
      if ((double)localFloat2 == 0.5) {
         localFloat2 = 0.47887325F;
      }

      float localFloat3 = localFloat2 * 0.6F + 0.2F;
      float localFloat4 = localFloat3 * localFloat3 * localFloat3 * 8.0F;
      int localInt = (int)((6.667 * (double)localFloat - 6.666667 * (double)paramFloatArray[1]) / (double)localFloat4) * -1;
      float localFloat5 = (float)localInt * localFloat4;
      float localFloat6 = (float)((double)paramFloatArray[1] - (double)localFloat5 * 0.15);
      return Mth.clamp(localFloat6, -90.0F, 90.0F);
   }

   public void a(float paramFloat, float paramFloat2) {
      this.a = paramFloat;
      this.b = paramFloat2;
   }

   public float d() {
      return this.a;
   }

   public float e() {
      return this.b;
   }

   public double f() {
      return this.c;
   }

   public Runnable g() {
      return this.d;
   }

   public Runnable h() {
      return this.e;
   }

   public void a(float paramFloat) {
      this.a = paramFloat;
   }

   public void b(float paramFloat) {
      this.b = paramFloat;
   }

   public void a(double paramDouble) {
      this.c = paramDouble;
   }

   public void c(Runnable paramRunnable) {
      this.d = paramRunnable;
   }

   public void d(Runnable paramRunnable) {
      this.e = paramRunnable;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (!(paramObject instanceof Rotation localRotation)) {
         return false;
      } else if (!localRotation.a((Object)this)) {
         return false;
      } else if (Float.compare(this.d(), localRotation.d()) != 0) {
         return false;
      } else if (Float.compare(this.e(), localRotation.e()) != 0) {
         return false;
      } else if (Double.compare(this.f(), localRotation.f()) != 0) {
         return false;
      } else {
         Runnable localRunnable = this.g();
         Runnable localRunnable2 = localRotation.g();
         if (localRunnable == null ? localRunnable2 == null : localRunnable.equals(localRunnable2)) {
            Runnable localRunnable3 = this.h();
            Runnable localRunnable4 = localRotation.h();
            return localRunnable3 == null ? localRunnable4 == null : localRunnable3.equals(localRunnable4);
         } else {
            return false;
         }
      }
   }

   protected boolean a(Object paramObject) {
      return paramObject instanceof Rotation;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      int localInt = 1;
      localInt = localInt * 59 + Float.floatToIntBits(this.d());
      localInt = localInt * 59 + Float.floatToIntBits(this.e());
      long localLong = Double.doubleToLongBits(this.f());
      localInt = localInt * 59 + (int)(localLong >>> 32 ^ localLong);
      Runnable localRunnable = this.g();
      localInt = localInt * 59 + (localRunnable == null ? 43 : localRunnable.hashCode());
      Runnable localRunnable2 = this.h();
      return localInt * 59 + (localRunnable2 == null ? 43 : localRunnable2.hashCode());
   }

   @Override
   public String toString() {
      return "Rotation(yaw=" + this.d() + ", pitch=" + this.e() + ", distanceSq=" + this.f() + ", task=" + this.g() + ", postTask=" + this.h() + ")";
   }
}
