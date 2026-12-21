package tech.mixin;

import a.FullBrightModule;
import a.MotionBlurModule;
import a.NavenClient;
import a.NoHurtCamModule;
import a.PostProcessModule;
import a.RenderWorldEvent;
import a.Event;
import a.PostWorldRenderEvent;
import a.RenderHudEvent;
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
   private void onRenderWorldTail(DeltaTracker paramDeltaTracker, CallbackInfo paramCallbackInfo) {
      PoseStack localPoseStack = new PoseStack();
      Quaternionf localQuaternionf = this.mainCamera.rotation().conjugate(new Quaternionf());
      localPoseStack.mulPose(new Matrix4f().rotation(localQuaternionf));
      NavenClient.getInstance().getEventBus().post((Event)(new RenderWorldEvent(paramDeltaTracker.getGameTimeDeltaPartialTick(true), localPoseStack)));
      NavenClient.getInstance().getEventBus().post((Event)(new PostWorldRenderEvent()));
   }

   @Inject(
      method = {"getNightVisionScale"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void getNightVisionScale(LivingEntity paramLivingEntity, float paramFloat, CallbackInfoReturnable<Float> paramCallbackInfoReturnable) {
      FullBrightModule localFullBrightModule = (FullBrightModule)NavenClient.getInstance().getModuleManager().getModule(FullBrightModule.class);
      if (localFullBrightModule.isEnabled()) {
         paramCallbackInfoReturnable.setReturnValue(localFullBrightModule.settingBrightness.getValue());
         paramCallbackInfoReturnable.cancel();
      }
   }

   @Inject(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V"
      )}
   )
   public void injectRender2DEvent(DeltaTracker paramDeltaTracker, boolean paramBoolean, CallbackInfo paramCallbackInfo) {
      GuiGraphics localGuiGraphics = new GuiGraphics(this.minecraft, this.guiRenderState);
      PoseStack localPoseStack = new PoseStack();
      NavenClient.getInstance().getEventBus().post((Event)(new RenderHudEvent(localPoseStack, localGuiGraphics)));
      if (paramBoolean) {
         PostProcessModule localPostProcessModule = (PostProcessModule)NavenClient.getInstance().getModuleManager().getModule(PostProcessModule.class);
         if (localPostProcessModule != null && localPostProcessModule.isEnabled()) {
            localPostProcessModule.a(localPoseStack);
         }
      }
   }

   @Inject(
      method = {"render"},
      at = {@At("TAIL")}
   )
   private void navenMotionBlurTail(DeltaTracker paramDeltaTracker, boolean paramBoolean, CallbackInfo paramCallbackInfo) {
      MotionBlurModule localMotionBlurModule = (MotionBlurModule)NavenClient.getInstance().getModuleManager().getModule(MotionBlurModule.class);
      if (localMotionBlurModule != null) {
         localMotionBlurModule.b(paramBoolean);
      }
   }

   @Inject(
      method = {"bobHurt"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bobHurt(PoseStack paramPoseStack, float paramFloat, CallbackInfo paramCallbackInfo) {
      NoHurtCamModule localNoHurtCamModule = (NoHurtCamModule)NavenClient.getInstance().getModuleManager().getModule(NoHurtCamModule.class);
      if (localNoHurtCamModule.isEnabled()) {
         paramCallbackInfo.cancel();
      }
   }
}
