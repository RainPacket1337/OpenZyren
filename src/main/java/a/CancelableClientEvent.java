package a;

public abstract class CancelableClientEvent implements Cancellable, Event {
   public boolean cancelled;

   protected CancelableClientEvent() {
   }

   @Override
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Override
   public void setCancelled(boolean paramBoolean) {
      this.cancelled = paramBoolean;
   }
}
