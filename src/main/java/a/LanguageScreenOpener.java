package a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import tech.naven.c.a.Subscribe;

class LanguageScreenOpener {
   LanguageScreenOpener(LanguageCommand paramLanguageCommand) {
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         Minecraft.getInstance().setScreen(new LanguageSelectScreen(null, Minecraft.getInstance().options, Minecraft.getInstance().getLanguageManager()));
         NavenClient.getInstance().getEventBus().unregister(this);
      }
   }
}
