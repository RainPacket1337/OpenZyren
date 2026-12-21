package a;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent.AfterLevel;

public final class WorldRenderListener {
   @SubscribeEvent
   public void a(AfterLevel paramAfterLevel) {
      WorldShapeRenderer.f();
   }
}
