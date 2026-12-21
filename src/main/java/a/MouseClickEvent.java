package a;

public class MouseClickEvent implements Event {
   private final int keyCode;
   private final boolean released;

   public int getKeyCode() {
      return this.keyCode;
   }

   public boolean isReleased() {
      return this.released;
   }

   public boolean a(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof MouseClickEvent localMouseClickEvent) {
         if (!localMouseClickEvent.c(this)) {
            return false;
         } else {
            return this.getKeyCode() != localMouseClickEvent.getKeyCode() ? false : this.isReleased() == localMouseClickEvent.isReleased();
         }
      } else {
         return false;
      }
   }

   protected boolean c(Object paramObject) {
      return paramObject instanceof MouseClickEvent;
   }

   public int c() {
      byte localByte = 59;
      int localInt = 1;
      localInt = localInt * 59 + this.getKeyCode();
      return localInt * 59 + (this.isReleased() ? 79 : 97);
   }

   public String d() {
      return "EventMouseClick(key=" + this.getKeyCode() + ", state=" + this.isReleased() + ")";
   }

   public MouseClickEvent(int paramInt, boolean paramBoolean) {
      this.keyCode = paramInt;
      this.released = paramBoolean;
   }
}
