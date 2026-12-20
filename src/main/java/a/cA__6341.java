package a;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.apache.commons.lang3.RandomUtils;

public class cA__6341 {
   float a;
   float b;
   public double c;
   public Runnable d;
   public Runnable e;
   static final boolean f = !cA__6341.class.desiredAssertionStatus();

   public cA__6341() {
      this.a = 0.0F;
      this.b = 0.0F;
   }

   public cA__6341(float var1, float var2) {
      this.a = var1;
      this.b = var2;
   }

   public cA__6341(bh__6268 var1) {
      this.a = var1.c();
      this.b = var1.d();
   }

   public cA__6341(Vec3 var1, Vec3 var2) {
      Vec3 var3 = var2.subtract(var1);
      this.a = Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(var3.z, var3.x)) - 90.0F);
      this.b = Mth.wrapDegrees((float)(-Math.toDegrees(Math.atan2(var3.y, Math.sqrt(var3.x * var3.x + var3.z * var3.z)))));
   }

   public bh__6268 a() {
      return new bh__6268(this.a, this.b);
   }

   public cA__6341 a(cA__6341 var1) {
      return new cA__6341(this.a - var1.a, this.b - var1.b);
   }

   public cA__6341 b() {
      return new cA__6341(-this.a, -this.b);
   }

   public cA__6341 a(Runnable var1) {
      this.d = var1;
      return this;
   }

   public cA__6341 b(Runnable var1) {
      this.e = var1;
      return this;
   }

   public void c() {
      Minecraft.getInstance().player.setYRot(this.a);
      Minecraft.getInstance().player.setXRot(this.b);
   }

   public void a(Player var1) {
      if (!Float.isNaN(this.a) && !Float.isNaN(this.b)) {
         this.a(Float.valueOf(((Double)Minecraft.getInstance().options.sensitivity().get()).floatValue()));
         var1.setYRot(this.a);
         var1.setXRot(this.b);
      }
   }

   public void a(Float var1) {
      float var2 = var1 * 0.6F + 0.2F;
      float var3 = var2 * var2 * var2 * 1.2F;
      this.a = this.a - this.a % var3;
      this.b = this.b - this.b % var3;
   }

   public static float a(float var0, float var1, float var2) {
      float var3 = Mth.wrapDegrees(var1 - var0);
      if (var3 > var2) {
         var3 = var2;
      }

      if (var3 < -var2) {
         var3 = -var2;
      }

      return var0 + var3;
   }

   public double b(cA__6341 var1) {
      float var2 = Mth.wrapDegrees(this.a);
      float var3 = Mth.wrapDegrees(var1.a);
      float var4 = Mth.wrapDegrees(var2 - var3);
      float var5 = Mth.wrapDegrees(this.b);
      float var6 = Mth.wrapDegrees(var1.b);
      float var7 = Mth.wrapDegrees(var5 - var6);
      return Math.sqrt((double)(var4 * var4 + var7 * var7));
   }

   public float b(float var1, float var2, float var3) {
      float var4 = a(var2, var3, var1 + RandomUtils.nextFloat(0.0F, 15.0F));
      double var5 = (double)Mth.wrapDegrees(var3 - var2);
      if ((double)(-var1) > var5 || var5 > (double)var1) {
         if (!f && Minecraft.getInstance().player == null) {
            throw new AssertionError();
         }

         var4 += (float)((double)RandomUtils.nextFloat(1.0F, 2.0F) * Math.sin((double)Minecraft.getInstance().player.getXRot() * Math.PI));
      }

      if (var4 == var2) {
         return var2;
      } else {
         float var7 = ((Double)Minecraft.getInstance().options.sensitivity().get()).floatValue();
         if ((double)var7 == 0.5) {
            var7 = 0.47887325F;
         }

         float var8 = var7 * 0.6F + 0.2F;
         float var9 = var8 * var8 * var8 * 8.0F;
         int var10 = (int)((6.667 * (double)var4 - 6.666666666666667 * (double)var2) / (double)var9);
         float var11 = (float)var10 * var9;
         return (float)((double)var2 + (double)var11 * 0.15);
      }
   }

   public float a(float var1, float[] var2, float var3) {
      float var4 = a(var2[0], var3, var1 + RandomUtils.nextFloat(0.0F, 15.0F));
      if (var4 != var3) {
         var4 += (float)((double)RandomUtils.nextFloat(1.0F, 2.0F) * Math.sin((double)var2[1] * Math.PI));
      }

      if (var4 == var2[0]) {
         return var2[0];
      } else {
         float var5 = ((Double)Minecraft.getInstance().options.sensitivity().get()).floatValue();
         var4 += (float)(ThreadLocalRandom.current().nextGaussian() * 0.2);
         if ((double)var5 == 0.5) {
            var5 = 0.47887325F;
         }

         float var6 = var5 * 0.6F + 0.2F;
         float var7 = var6 * var6 * var6 * 8.0F;
         int var8 = (int)((6.667 * (double)var4 - 6.6666667 * (double)var2[0]) / (double)var7);
         float var9 = (float)var8 * var7;
         return (float)((double)var2[0] + (double)var9 * 0.15);
      }
   }

   public float c(float var1, float var2, float var3) {
      float var4 = a(var2, var3, var1 + RandomUtils.nextFloat(0.0F, 15.0F));
      if (var4 != var3) {
         var4 += (float)((double)RandomUtils.nextFloat(1.0F, 2.0F) * Math.sin((double)Minecraft.getInstance().player.getYRot() * Math.PI));
      }

      float var5 = ((Double)Minecraft.getInstance().options.sensitivity().get()).floatValue();
      if ((double)var5 == 0.5) {
         var5 = 0.47887325F;
      }

      float var6 = var5 * 0.6F + 0.2F;
      float var7 = var6 * var6 * var6 * 8.0F;
      int var8 = (int)((6.667 * (double)var4 - 6.666667 * (double)var2) / (double)var7) * -1;
      float var9 = (float)var8 * var7;
      float var10 = (float)((double)var2 - (double)var9 * 0.15);
      return Mth.clamp(var10, -90.0F, 90.0F);
   }

   public float b(float var1, float[] var2, float var3) {
      float var4 = a(var2[1], var3, var1 + RandomUtils.nextFloat(0.0F, 15.0F));
      if (var4 != var3) {
         var4 += (float)((double)RandomUtils.nextFloat(1.0F, 2.0F) * Math.sin((double)var2[0] * Math.PI));
      }

      float var5 = ((Double)Minecraft.getInstance().options.sensitivity().get()).floatValue();
      if ((double)var5 == 0.5) {
         var5 = 0.47887325F;
      }

      float var6 = var5 * 0.6F + 0.2F;
      float var7 = var6 * var6 * var6 * 8.0F;
      int var8 = (int)((6.667 * (double)var4 - 6.666667 * (double)var2[1]) / (double)var7) * -1;
      float var9 = (float)var8 * var7;
      float var10 = (float)((double)var2[1] - (double)var9 * 0.15);
      return Mth.clamp(var10, -90.0F, 90.0F);
   }

   public void a(float var1, float var2) {
      this.a = var1;
      this.b = var2;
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

   public void a(float var1) {
      this.a = var1;
   }

   public void b(float var1) {
      this.b = var1;
   }

   public void a(double var1) {
      this.c = var1;
   }

   public void c(Runnable var1) {
      this.d = var1;
   }

   public void d(Runnable var1) {
      this.e = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof cA__6341 var2)) {
         return false;
      } else if (!var2.a((Object)this)) {
         return false;
      } else if (Float.compare(this.d(), var2.d()) != 0) {
         return false;
      } else if (Float.compare(this.e(), var2.e()) != 0) {
         return false;
      } else if (Double.compare(this.f(), var2.f()) != 0) {
         return false;
      } else {
         Runnable var3 = this.g();
         Runnable var4 = var2.g();
         if (var3 == null ? var4 == null : var3.equals(var4)) {
            Runnable var5 = this.h();
            Runnable var6 = var2.h();
            return var5 == null ? var6 == null : var5.equals(var6);
         } else {
            return false;
         }
      }
   }

   protected boolean a(Object var1) {
      return var1 instanceof cA__6341;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.d());
      var2 = var2 * 59 + Float.floatToIntBits(this.e());
      long var3 = Double.doubleToLongBits(this.f());
      var2 = var2 * 59 + (int)(var3 >>> 32 ^ var3);
      Runnable var5 = this.g();
      var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
      Runnable var6 = this.h();
      return var2 * 59 + (var6 == null ? 43 : var6.hashCode());
   }

   @Override
   public String toString() {
      return "Rotation(yaw=" + this.d() + ", pitch=" + this.e() + ", distanceSq=" + this.f() + ", task=" + this.g() + ", postTask=" + this.h() + ")";
   }
}
