package a;

public class DispatchEvent {
   private boolean consumed;

   public boolean isConsumed() {
      return this.consumed;
   }

   public void b() {
      this.consumed = true;
   }
}
