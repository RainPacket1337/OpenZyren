package tech.mixin;

import a.NavenClient;
import a.S__53;
import a.bB__6242;
import a.c2;
import a.cS__6353;
import a.en;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Entity.class})
public abstract class MixinEntity {
   @Shadow
   protected Vec3 stuckSpeedMultiplier;

   @Shadow
   public abstract float getViewXRot(float var1);

   @Shadow
   public abstract float getViewYRot(float var1);

   @Shadow
   protected abstract Vec3 calculateViewVector(float var1, float var2);

   @Inject(
      method = {"getViewVector"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void hookViewVector(float var1, CallbackInfoReturnable<Vec3> var2) {
      float var3 = this.getViewXRot(var1);
      float var4 = this.getViewYRot(var1);
      Entity var5 = (Entity)(Object)this;
      if (var5 == Minecraft.getInstance().player) {
         cS__6353 var6 = new cS__6353(var5, var4, var3);
         NavenClient.b().c().a((c2)var6);
         var4 = var6.b;
         var3 = var6.c;
         var2.setReturnValue(this.calculateViewVector(var3, var4));
      }
   }

   @ModifyArg(
      method = {"moveRelative"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;getInputVector(Lnet/minecraft/world/phys/Vec3;FF)Lnet/minecraft/world/phys/Vec3;",
         ordinal = 0
      ),
      index = 2
   )
   private float modifyYaw(float var1) {
      bB__6242 var2 = new bB__6242(var1);
      NavenClient.b().c().a((c2)var2);
      return var2.a();
   }

   @Inject(
      method = {"makeStuckInBlock"},
      at = {@At("RETURN")}
   )
   private void makeStuckInBlock(BlockState var1, Vec3 var2, CallbackInfo var3) {
      Entity var4 = (Entity)(Object)this;
      if (Minecraft.getInstance().player == var4) {
         S__53 var5 = new S__53(var1, var2);
         NavenClient.b().c().a((c2)var5);
         if (var5.b()) {
            this.stuckSpeedMultiplier = Vec3.ZERO;
            return;
         }

         this.stuckSpeedMultiplier = var5.e();
      }
   }

   @Inject(
      method = {"push(Lnet/minecraft/world/entity/Entity;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void push(Entity var1, CallbackInfo var2) {
      if (var1 instanceof en) {
         var2.cancel();
      }
   }
}

