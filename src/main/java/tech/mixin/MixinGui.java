package tech.mixin;

import a.NavenClient;
import a.NoRenderModule;
import a.TitleTextEvent;
import a.ScoreboardModule;
import a.Event;
import a.ScoreboardTextEvent;
import a.EventPhase;
import javax.annotation.Nullable;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Team;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {Gui.class},
   priority = 100
)
public class MixinGui {
   @Shadow
   @Nullable
   private Component title;
   @Shadow
   private int titleTime;
   @Shadow
   private int titleFadeInTime;
   @Shadow
   private int titleStayTime;
   @Shadow
   private int titleFadeOutTime;
   @Shadow
   @Nullable
   private Component subtitle;

   @Inject(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At("HEAD")}
   )
   public void hookScoreboardHead(GuiGraphics paramGuiGraphics, Objective paramObjective, CallbackInfo paramCallbackInfo) {
      paramGuiGraphics.pose().pushMatrix();
      ScoreboardModule localScoreboardModule = (ScoreboardModule)NavenClient.getInstance().getModuleManager().getModule(ScoreboardModule.class);
      if (localScoreboardModule.isEnabled()) {
         paramGuiGraphics.pose().translate(0.0F, localScoreboardModule.settingDown.getValue());
      }
   }

   @Inject(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At("RETURN")}
   )
   public void hookScoreboardReturn(GuiGraphics paramGuiGraphics, Objective paramObjective, CallbackInfo paramCallbackInfo) {
      paramGuiGraphics.pose().popMatrix();
   }

   @Redirect(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/scores/Objective;)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V",
         ordinal = 2
      )
   )
   public void hookRenderScore(GuiGraphics paramGuiGraphics, Font paramFont, Component paramComponent, int paramInt, int paramInt2, int paramInt3, boolean paramBoolean) {
      ScoreboardModule localScoreboardModule = (ScoreboardModule)NavenClient.getInstance().getModuleManager().getModule(ScoreboardModule.class);
      if (!localScoreboardModule.isEnabled() || !localScoreboardModule.settingHideRedScore.getValue()) {
         paramGuiGraphics.drawString(paramFont, paramComponent, paramInt, paramInt2, paramInt3, paramBoolean);
      }
   }

   @Redirect(
      method = {"lambda$displayScoreboardSidebar$17"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/scores/PlayerTeam;formatNameForTeam(Lnet/minecraft/world/scores/Team;Lnet/minecraft/network/chat/Component;)Lnet/minecraft/network/chat/MutableComponent;"
      )
   )
   public MutableComponent hookScoreboardName(Team paramTeam, Component paramComponent) {
      MutableComponent localMutableComponent = PlayerTeam.formatNameForTeam(paramTeam, paramComponent);
      ScoreboardTextEvent localScoreboardTextEvent = new ScoreboardTextEvent(localMutableComponent);
      NavenClient.getInstance().getEventBus().post((Event)localScoreboardTextEvent);
      return (MutableComponent)localScoreboardTextEvent.getText();
   }

   @Redirect(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/scores/Objective;)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/scores/Objective;getDisplayName()Lnet/minecraft/network/chat/Component;"
      )
   )
   public Component hookScoreboardTitle(Objective paramObjective) {
      Component localComponent = paramObjective.getDisplayName();
      ScoreboardTextEvent localScoreboardTextEvent = new ScoreboardTextEvent(localComponent);
      NavenClient.getInstance().getEventBus().post((Event)localScoreboardTextEvent);
      return localScoreboardTextEvent.getText();
   }

   @Inject(
      method = {"setTitle"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void hookTitle(Component paramComponent, CallbackInfo paramCallbackInfo) {
      TitleTextEvent localTitleTextEvent = new TitleTextEvent(EventPhase.TITLE, paramComponent);
      NavenClient.getInstance().getEventBus().post((Event)localTitleTextEvent);
      if (!localTitleTextEvent.isCancelled()) {
         this.title = localTitleTextEvent.getText();
         this.titleTime = this.titleFadeInTime + this.titleStayTime + this.titleFadeOutTime;
         paramCallbackInfo.cancel();
      }
   }

   @Inject(
      method = {"setSubtitle"},
      at = {@At("RETURN")},
      cancellable = true
   )
   public void hookSubtitle(Component paramComponent, CallbackInfo paramCallbackInfo) {
      TitleTextEvent localTitleTextEvent = new TitleTextEvent(EventPhase.SUBTITLE, paramComponent);
      NavenClient.getInstance().getEventBus().post((Event)localTitleTextEvent);
      if (!localTitleTextEvent.isCancelled()) {
         this.subtitle = localTitleTextEvent.getText();
         paramCallbackInfo.cancel();
      }
   }

   @Inject(
      method = {"renderEffects"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void hookRenderEffects(GuiGraphics paramGuiGraphics, DeltaTracker paramDeltaTracker, CallbackInfo paramCallbackInfo) {
      NoRenderModule localNoRenderModule = (NoRenderModule)NavenClient.getInstance().getModuleManager().getModule(NoRenderModule.class);
      if (localNoRenderModule.isEnabled() && localNoRenderModule.settingDisableEffects.getValue()) {
         paramCallbackInfo.cancel();
      }
   }
}
