package a;

public class PlayerTickEvent implements Event {
   private boolean a;

   public PlayerTickEvent() {
      this(true);
   }

   public PlayerTickEvent(boolean paramBoolean) {
      this.a = paramBoolean;
   }

   public boolean a() {
      return this.a;
   }

   public void a(boolean paramBoolean) {
      this.a = paramBoolean;
   }
}
