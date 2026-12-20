package tech.mixin;

import a.NavenClient;
import a.NoRenderModule;
import a.P__50;
import a.ScoreboardModule;
import a.c2;
import a.dk__646b;
import a.n__6e;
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
   public void hookScoreboardHead(GuiGraphics var1, Objective var2, CallbackInfo var3) {
      var1.pose().pushMatrix();
      ScoreboardModule var4 = (ScoreboardModule)NavenClient.b().h().a(ScoreboardModule.class);
      if (var4.m()) {
         var1.pose().translate(0.0F, var4.o.p());
      }
   }

   @Inject(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At("RETURN")}
   )
   public void hookScoreboardReturn(GuiGraphics var1, Objective var2, CallbackInfo var3) {
      var1.pose().popMatrix();
   }

   @Redirect(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/scores/Objective;)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V",
         ordinal = 2
      )
   )
   public void hookRenderScore(GuiGraphics var1, Font var2, Component var3, int var4, int var5, int var6, boolean var7) {
      ScoreboardModule var8 = (ScoreboardModule)NavenClient.b().h().a(ScoreboardModule.class);
      if (!var8.m() || !var8.m.l()) {
         var1.drawString(var2, var3, var4, var5, var6, var7);
      }
   }

   @Redirect(
      method = {"lambda$displayScoreboardSidebar$17"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/scores/PlayerTeam;formatNameForTeam(Lnet/minecraft/world/scores/Team;Lnet/minecraft/network/chat/Component;)Lnet/minecraft/network/chat/MutableComponent;"
      )
   )
   public MutableComponent hookScoreboardName(Team var1, Component var2) {
      MutableComponent var3 = PlayerTeam.formatNameForTeam(var1, var2);
      dk__646b var4 = new dk__646b(var3);
      NavenClient.b().c().a((c2)var4);
      return (MutableComponent)var4.a();
   }

   @Redirect(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/scores/Objective;)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/scores/Objective;getDisplayName()Lnet/minecraft/network/chat/Component;"
      )
   )
   public Component hookScoreboardTitle(Objective var1) {
      Component var2 = var1.getDisplayName();
      dk__646b var3 = new dk__646b(var2);
      NavenClient.b().c().a((c2)var3);
      return var3.a();
   }

   @Inject(
      method = {"setTitle"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void hookTitle(Component var1, CallbackInfo var2) {
      P__50 var3 = new P__50(n__6e.TITLE, var1);
      NavenClient.b().c().a((c2)var3);
      if (!var3.b()) {
         this.title = var3.e();
         this.titleTime = this.titleFadeInTime + this.titleStayTime + this.titleFadeOutTime;
         var2.cancel();
      }
   }

   @Inject(
      method = {"setSubtitle"},
      at = {@At("RETURN")},
      cancellable = true
   )
   public void hookSubtitle(Component var1, CallbackInfo var2) {
      P__50 var3 = new P__50(n__6e.SUBTITLE, var1);
      NavenClient.b().c().a((c2)var3);
      if (!var3.b()) {
         this.subtitle = var3.e();
         var2.cancel();
      }
   }

   @Inject(
      method = {"renderEffects"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void hookRenderEffects(GuiGraphics var1, DeltaTracker var2, CallbackInfo var3) {
      NoRenderModule var4 = (NoRenderModule)NavenClient.b().h().a(NoRenderModule.class);
      if (var4.m() && var4.m.l()) {
         var3.cancel();
      }
   }
}
