package a;

public abstract class CancellableEvent implements Event {
   private boolean cancelled;

   protected CancellableEvent() {
   }

   public void a() {
      this.cancelled = true;
   }

   public boolean isCancelled() {
      return this.cancelled;
   }
}
