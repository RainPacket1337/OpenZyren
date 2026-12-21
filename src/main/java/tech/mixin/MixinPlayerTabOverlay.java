package tech.mixin;

import a.NavenClient;
import a.Event;
import a.TabListTextEvent;
import a.EventPhase;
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
   public abstract Component getNameForDisplay(PlayerInfo paramPlayerInfo);

   @Redirect(
      method = {"render"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;",
         ordinal = 0
      )
   )
   public List<FormattedCharSequence> hookHeader(Font paramFont, FormattedText paramFormattedText, int paramInt) {
      Component localComponent = (Component)paramFormattedText;
      TabListTextEvent localTabListTextEvent = new TabListTextEvent(EventPhase.HEADER, localComponent);
      NavenClient.getInstance().getEventBus().post((Event)localTabListTextEvent);
      return paramFont.split(localTabListTextEvent.getText(), paramInt);
   }

   @Redirect(
      method = {"render"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;",
         ordinal = 1
      )
   )
   public List<FormattedCharSequence> hookFooter(Font paramFont, FormattedText paramFormattedText, int paramInt) {
      Component localComponent = (Component)paramFormattedText;
      TabListTextEvent localTabListTextEvent = new TabListTextEvent(EventPhase.FOOTER, localComponent);
      NavenClient.getInstance().getEventBus().post((Event)localTabListTextEvent);
      return paramFont.split(localTabListTextEvent.getText(), paramInt);
   }

   @Redirect(
      method = {"render"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;getNameForDisplay(Lnet/minecraft/client/multiplayer/PlayerInfo;)Lnet/minecraft/network/chat/Component;"
      )
   )
   public Component hookName(PlayerTabOverlay paramPlayerTabOverlay, PlayerInfo paramPlayerInfo) {
      Component localComponent = this.getNameForDisplay(paramPlayerInfo);
      TabListTextEvent localTabListTextEvent = new TabListTextEvent(EventPhase.NAME, localComponent);
      NavenClient.getInstance().getEventBus().post((Event)localTabListTextEvent);
      return localTabListTextEvent.getText();
   }
}
