package a;

public class ClientTickEvent implements Event {
   private final EventPhase phase;

   public EventPhase getPhase() {
      return this.phase;
   }

   public ClientTickEvent(EventPhase paramEventPhase) {
      this.phase = paramEventPhase;
   }
}
