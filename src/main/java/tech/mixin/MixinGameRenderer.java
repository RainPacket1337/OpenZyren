package tech.mixin;

import a.FullBrightModule;
import a.MotionBlurModule;
import a.NavenClient;
import a.NoHurtCamModule;
import a.PostProcessModule;
import a.bv__6276;
import a.c2;
import a.dP__6450;
import a.dz__647a;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.renderer.CachedOrthoProjectionMatrixBuffer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GameRenderer.class})
public class MixinGameRenderer {
   private CachedOrthoProjectionMatrixBuffer navenGuiProjection;
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   @Final
   private GuiRenderState guiRenderState;
   @Shadow
   @Final
   private Camera mainCamera;

   @Inject(
      method = {"renderLevel"},
      at = {@At("TAIL")}
   )
   private void onRenderWorldTail(DeltaTracker var1, CallbackInfo var2) {
      PoseStack var3 = new PoseStack();
      Quaternionf var4 = this.mainCamera.rotation().conjugate(new Quaternionf());
      var3.mulPose(new Matrix4f().rotation(var4));
      NavenClient.b().c().a((c2)(new bv__6276(var1.getGameTimeDeltaPartialTick(true), var3)));
      NavenClient.b().c().a((c2)(new dP__6450()));
   }

   @Inject(
      method = {"getNightVisionScale"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void getNightVisionScale(LivingEntity var0, float var1, CallbackInfoReturnable<Float> var2) {
      FullBrightModule var3 = (FullBrightModule)NavenClient.b().h().a(FullBrightModule.class);
      if (var3.m()) {
         var2.setReturnValue(var3.m.p());
         var2.cancel();
      }
   }

   @Inject(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V"
      )}
   )
   public void injectRender2DEvent(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      GuiGraphics var4 = new GuiGraphics(this.minecraft, this.guiRenderState);
      PoseStack var5 = new PoseStack();
      NavenClient.b().c().a((c2)(new dz__647a(var5, var4)));
      if (var2) {
         PostProcessModule var6 = (PostProcessModule)NavenClient.b().h().a(PostProcessModule.class);
         if (var6 != null && var6.m()) {
            var6.a(var5);
         }
      }
   }

   @Inject(
      method = {"render"},
      at = {@At("TAIL")}
   )
   private void navenMotionBlurTail(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      MotionBlurModule var4 = (MotionBlurModule)NavenClient.b().h().a(MotionBlurModule.class);
      if (var4 != null) {
         var4.b(var2);
      }
   }

   @Inject(
      method = {"bobHurt"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bobHurt(PoseStack var1, float var2, CallbackInfo var3) {
      NoHurtCamModule var4 = (NoHurtCamModule)NavenClient.b().h().a(NoHurtCamModule.class);
      if (var4.m()) {
         var3.cancel();
      }
   }
}
