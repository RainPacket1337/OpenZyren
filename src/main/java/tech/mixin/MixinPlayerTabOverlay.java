package tech.mixin;

import a.NavenClient;
import a.c2;
import a.cL__634c;
import a.n__6e;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({PlayerTabOverlay.class})
public abstract class MixinPlayerTabOverlay {
   @Shadow
   public abstract Component getNameForDisplay(PlayerInfo var1);

   @Redirect(
      method = {"render"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;",
         ordinal = 0
      )
   )
   public List<FormattedCharSequence> hookHeader(Font var1, FormattedText var2, int var3) {
      Component var4 = (Component)var2;
      cL__634c var5 = new cL__634c(n__6e.HEADER, var4);
      NavenClient.b().c().a((c2)var5);
      return var1.split(var5.b(), var3);
   }

   @Redirect(
      method = {"render"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;",
         ordinal = 1
      )
   )
   public List<FormattedCharSequence> hookFooter(Font var1, FormattedText var2, int var3) {
      Component var4 = (Component)var2;
      cL__634c var5 = new cL__634c(n__6e.FOOTER, var4);
      NavenClient.b().c().a((c2)var5);
      return var1.split(var5.b(), var3);
   }

   @Redirect(
      method = {"render"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;getNameForDisplay(Lnet/minecraft/client/multiplayer/PlayerInfo;)Lnet/minecraft/network/chat/Component;"
      )
   )
   public Component hookName(PlayerTabOverlay var1, PlayerInfo var2) {
      Component var3 = this.getNameForDisplay(var2);
      cL__634c var4 = new cL__634c(n__6e.NAME, var3);
      NavenClient.b().c().a((c2)var4);
      return var4.b();
   }
}
