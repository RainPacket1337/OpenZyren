package a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class PlayerMotionSimulation {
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

   public PlayerMotionSimulation(double paramDouble, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, float paramFloat, float paramFloat2, float paramFloat3) {
      this.a = paramDouble;
      this.b = paramDouble2;
      this.c = paramDouble3;
      this.d = paramDouble4;
      this.e = paramDouble5;
      this.f = paramDouble6;
      this.g = paramFloat;
      this.h = paramFloat2;
      this.i = paramFloat3;
      this.j = 0.02F;
      this.l = 1.62;
   }

   public PlayerMotionSimulation(Player paramPlayer) {
      this(paramPlayer.getX(), paramPlayer.getY(), paramPlayer.getZ(), paramPlayer.getDeltaMovement().x, paramPlayer.getDeltaMovement().y, paramPlayer.getDeltaMovement().z, a(paramPlayer), b(paramPlayer), c(paramPlayer));
      this.j = paramPlayer.isSprinting() ? 0.026F : 0.02F;
      this.l = (double)paramPlayer.getEyeHeight();
      this.k = paramPlayer.onGround();
   }

   private static float a(Player paramPlayer) {
      return RotationManager.g && RotationManager.c != null ? RotationManager.c.getX() : paramPlayer.getYRot();
   }

   private static float b(Player paramPlayer) {
      return paramPlayer instanceof LocalPlayer localLocalPlayer ? localLocalPlayer.input.getMoveVector().x : 0.0F;
   }

   private static float c(Player paramPlayer) {
      return paramPlayer instanceof LocalPlayer localLocalPlayer ? localLocalPlayer.input.getMoveVector().y : 0.0F;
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

   private void a(float paramFloat, Vec3 paramVec3) {
      double localDouble = paramVec3.lengthSqr();
      if (!(localDouble < 1.0E-7)) {
         Vec3 localVec3 = (localDouble > 1.0 ? paramVec3.normalize() : paramVec3).scale((double)paramFloat);
         float localFloat = (float)Math.sin((double)(this.g * (float) Math.PI / 180.0F));
         float localFloat2 = (float)Math.cos((double)(this.g * (float) Math.PI / 180.0F));
         double localDouble2 = localVec3.x * (double)localFloat2 - localVec3.z * (double)localFloat;
         double localDouble3 = localVec3.z * (double)localFloat2 + localVec3.x * (double)localFloat;
         this.d += localDouble2;
         this.f += localDouble3;
      }
   }

   private void e() {
      Vec3 localVec3 = new Vec3(this.a, this.b, this.c);
      Vec3 localVec32 = localVec3.add(0.0, -0.2, 0.0);
      BlockHitResult localBlockHitResult = this.a(localVec3, localVec32);
      this.k = localBlockHitResult != null && localBlockHitResult.getType() == Type.BLOCK && localBlockHitResult.getDirection() == Direction.UP;
   }

   public void a(int paramInt) {
      for (int index = 0; index < paramInt; index++) {
         this.c();
      }
   }

   public void b(int paramInt) {
      for (int index = 0; index < paramInt; index++) {
         this.d();
      }
   }

   public BlockPos c(int paramInt) {
      float localFloat = b().player != null ? b().player.getBbWidth() / 2.0F : 0.3F;

      for (int index = 0; index < paramInt; index++) {
         Vec3 localVec3 = new Vec3(this.a, this.b, this.c);
         this.c();
         Vec3 localVec32 = new Vec3(this.a, this.b, this.c);
         BlockPos localBlockPos;
         if ((localBlockPos = this.b(localVec3, localVec32)) != null) {
            return localBlockPos;
         }

         if ((localBlockPos = this.b(localVec3.add((double)localFloat, 0.0, (double)localFloat), localVec32.add((double)localFloat, 0.0, (double)localFloat))) != null) {
            return localBlockPos;
         }

         if ((localBlockPos = this.b(localVec3.add((double)(-localFloat), 0.0, (double)localFloat), localVec32.add((double)(-localFloat), 0.0, (double)localFloat))) != null) {
            return localBlockPos;
         }

         if ((localBlockPos = this.b(localVec3.add((double)localFloat, 0.0, (double)(-localFloat)), localVec32.add((double)localFloat, 0.0, (double)(-localFloat)))) != null) {
            return localBlockPos;
         }

         if ((localBlockPos = this.b(localVec3.add((double)(-localFloat), 0.0, (double)(-localFloat)), localVec32.add((double)(-localFloat), 0.0, (double)(-localFloat)))) != null) {
            return localBlockPos;
         }

         if ((localBlockPos = this.b(localVec3.add((double)localFloat, 0.0, 0.0), localVec32.add((double)localFloat, 0.0, 0.0))) != null) {
            return localBlockPos;
         }

         if ((localBlockPos = this.b(localVec3.add((double)(-localFloat), 0.0, 0.0), localVec32.add((double)(-localFloat), 0.0, 0.0))) != null) {
            return localBlockPos;
         }

         if ((localBlockPos = this.b(localVec3.add(0.0, 0.0, (double)localFloat), localVec32.add(0.0, 0.0, (double)localFloat))) != null) {
            return localBlockPos;
         }

         if ((localBlockPos = this.b(localVec3.add(0.0, 0.0, (double)(-localFloat)), localVec32.add(0.0, 0.0, (double)(-localFloat)))) != null) {
            return localBlockPos;
         }
      }

      return null;
   }

   private BlockHitResult a(Vec3 paramVec3, Vec3 paramVec32) {
      if (paramVec3.distanceTo(paramVec32) < 1.0E-7) {
         return null;
      } else {
         return ProjectileRaycastUtils.a(paramVec3, paramVec32, false, false, false, b().player) instanceof BlockHitResult localBlockHitResult ? localBlockHitResult : null;
      }
   }

   private BlockPos b(Vec3 paramVec3, Vec3 paramVec32) {
      BlockHitResult localBlockHitResult = this.a(paramVec3, paramVec32);
      return localBlockHitResult != null && localBlockHitResult.getType() == Type.BLOCK && localBlockHitResult.getDirection() == Direction.UP ? localBlockHitResult.getBlockPos() : null;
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
