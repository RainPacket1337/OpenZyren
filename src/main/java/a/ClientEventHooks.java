package a;

import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientChatEvent;
import tech.naven.c.a.Subscribe;

public class ClientEventHooks {
   @SubscribeEvent
   public void onClientChat(ClientChatEvent paramClientChatEvent) {
      ChatSendEvent localChatSendEvent = new ChatSendEvent(paramClientChatEvent.getMessage());
      NavenClient.getInstance().getEventBus().post((Event)localChatSendEvent);
      if (localChatSendEvent.isCancelled()) {
         paramClientChatEvent.setCanceled(true);
      }
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE && Minecraft.getInstance().player.tickCount <= 1) {
         NavenClient.getInstance().getEventBus().post((Event)(new WorldChangeEvent()));
      }
   }
}
