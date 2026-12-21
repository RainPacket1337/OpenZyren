package a;

import net.minecraft.network.chat.Component;

public class TitleTextEvent extends CancelableClientEvent {
   private EventPhase phase;
   private Component text;

   public TitleTextEvent(EventPhase paramEventPhase, Component paramComponent) {
      this.phase = paramEventPhase;
      this.text = paramComponent;
   }

   public EventPhase getPhase() {
      return this.phase;
   }

   public Component getText() {
      return this.text;
   }

   public void setPhase(EventPhase paramEventPhase) {
      this.phase = paramEventPhase;
   }

   public void setText(Component paramComponent) {
      this.text = paramComponent;
   }
}
