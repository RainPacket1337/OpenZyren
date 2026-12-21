package a;

public class ClientKeyEvent extends CancelableClientEvent {
   private final int keyCode;
   private final boolean pressed;

   public int getKeyCode() {
      return this.keyCode;
   }

   public boolean isPressed() {
      return this.pressed;
   }

   public ClientKeyEvent(int paramInt, boolean paramBoolean) {
      this.keyCode = paramInt;
      this.pressed = paramBoolean;
   }
}
