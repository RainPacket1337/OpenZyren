package a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class cB__6342 {
   public double a;
   public double b;
   public double c;
   private double d;
   private double e;
   private double f;
   private final float g;
   private final float h;
   private final float i;
   private float j;
   private boolean k;
   private double l;

   private static Minecraft b() {
      return Minecraft.getInstance();
   }

   public cB__6342(double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14, float var15) {
      this.a = var1;
      this.b = var3;
      this.c = var5;
      this.d = var7;
      this.e = var9;
      this.f = var11;
      this.g = var13;
      this.h = var14;
      this.i = var15;
      this.j = 0.02F;
      this.l = 1.62;
   }

   public cB__6342(Player var1) {
      this(var1.getX(), var1.getY(), var1.getZ(), var1.getDeltaMovement().x, var1.getDeltaMovement().y, var1.getDeltaMovement().z, a(var1), b(var1), c(var1));
      this.j = var1.isSprinting() ? 0.026F : 0.02F;
      this.l = (double)var1.getEyeHeight();
      this.k = var1.onGround();
   }

   private static float a(Player var0) {
      return cP__6350.g && cP__6350.c != null ? cP__6350.c.c() : var0.getYRot();
   }

   private static float b(Player var0) {
      return var0 instanceof LocalPlayer var1 ? var1.input.getMoveVector().x : 0.0F;
   }

   private static float c(Player var0) {
      return var0 instanceof LocalPlayer var1 ? var1.input.getMoveVector().y : 0.0F;
   }

   private void c() {
      this.a(this.j, new Vec3((double)this.h, 0.0, (double)this.i));
      this.a = this.a + this.d;
      this.b = this.b + this.e;
      this.c = this.c + this.f;
      this.e();
      this.e -= 0.08;
      this.d *= 0.91;
      this.e *= 0.98;
      this.f *= 0.91;
   }

   private void d() {
      this.a(this.j, new Vec3((double)this.h, 0.0, (double)this.i));
      this.a = this.a + this.d;
      this.b = this.b + this.e;
      this.c = this.c + this.f;
      this.e -= 0.08;
      this.e *= 0.98;
   }

   private void a(float var1, Vec3 var2) {
      double var3 = var2.lengthSqr();
      if (!(var3 < 1.0E-7)) {
         Vec3 var5 = (var3 > 1.0 ? var2.normalize() : var2).scale((double)var1);
         float var6 = (float)Math.sin((double)(this.g * (float) Math.PI / 180.0F));
         float var7 = (float)Math.cos((double)(this.g * (float) Math.PI / 180.0F));
         double var8 = var5.x * (double)var7 - var5.z * (double)var6;
         double var10 = var5.z * (double)var7 + var5.x * (double)var6;
         this.d += var8;
         this.f += var10;
      }
   }

   private void e() {
      Vec3 var1 = new Vec3(this.a, this.b, this.c);
      Vec3 var2 = var1.add(0.0, -0.2, 0.0);
      BlockHitResult var3 = this.a(var1, var2);
      this.k = var3 != null && var3.getType() == Type.BLOCK && var3.getDirection() == Direction.UP;
   }

   public void a(int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         this.c();
      }
   }

   public void b(int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         this.d();
      }
   }

   public BlockPos c(int var1) {
      float var2 = b().player != null ? b().player.getBbWidth() / 2.0F : 0.3F;

      for (int var3 = 0; var3 < var1; var3++) {
         Vec3 var4 = new Vec3(this.a, this.b, this.c);
         this.c();
         Vec3 var5 = new Vec3(this.a, this.b, this.c);
         BlockPos var6;
         if ((var6 = this.b(var4, var5)) != null) {
            return var6;
         }

         if ((var6 = this.b(var4.add((double)var2, 0.0, (double)var2), var5.add((double)var2, 0.0, (double)var2))) != null) {
            return var6;
         }

         if ((var6 = this.b(var4.add((double)(-var2), 0.0, (double)var2), var5.add((double)(-var2), 0.0, (double)var2))) != null) {
            return var6;
         }

         if ((var6 = this.b(var4.add((double)var2, 0.0, (double)(-var2)), var5.add((double)var2, 0.0, (double)(-var2)))) != null) {
            return var6;
         }

         if ((var6 = this.b(var4.add((double)(-var2), 0.0, (double)(-var2)), var5.add((double)(-var2), 0.0, (double)(-var2)))) != null) {
            return var6;
         }

         if ((var6 = this.b(var4.add((double)var2, 0.0, 0.0), var5.add((double)var2, 0.0, 0.0))) != null) {
            return var6;
         }

         if ((var6 = this.b(var4.add((double)(-var2), 0.0, 0.0), var5.add((double)(-var2), 0.0, 0.0))) != null) {
            return var6;
         }

         if ((var6 = this.b(var4.add(0.0, 0.0, (double)var2), var5.add(0.0, 0.0, (double)var2))) != null) {
            return var6;
         }

         if ((var6 = this.b(var4.add(0.0, 0.0, (double)(-var2)), var5.add(0.0, 0.0, (double)(-var2)))) != null) {
            return var6;
         }
      }

      return null;
   }

   private BlockHitResult a(Vec3 var1, Vec3 var2) {
      if (var1.distanceTo(var2) < 1.0E-7) {
         return null;
      } else {
         return dA__6441.a(var1, var2, false, false, false, b().player) instanceof BlockHitResult var4 ? var4 : null;
      }
   }

   private BlockPos b(Vec3 var1, Vec3 var2) {
      BlockHitResult var3 = this.a(var1, var2);
      return var3 != null && var3.getType() == Type.BLOCK && var3.getDirection() == Direction.UP ? var3.getBlockPos() : null;
   }

   public boolean f() {
      return this.k;
   }

   public Vec3 g() {
      return new Vec3(this.a, this.b + this.l, this.c);
   }

   public Vec3 h() {
      return new Vec3(this.a, this.b, this.c);
   }
}
