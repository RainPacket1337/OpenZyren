package a;

public class SlowdownEvent implements Event {
   private boolean slowdown;

   public boolean isSlowdown() {
      return this.slowdown;
   }

   public void setSlowdown(boolean paramBoolean) {
      this.slowdown = paramBoolean;
   }

   public boolean b(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof SlowdownEvent localSlowdownEvent) {
         return !localSlowdownEvent.c(this) ? false : this.isSlowdown() == localSlowdownEvent.isSlowdown();
      } else {
         return false;
      }
   }

   protected boolean c(Object paramObject) {
      return paramObject instanceof SlowdownEvent;
   }

   public int b() {
      byte localByte = 59;
      byte localByte2 = 1;
      return localByte2 * 59 + (this.isSlowdown() ? 79 : 97);
   }

   public String c() {
      return "EventSlowdown(slowdown=" + this.isSlowdown() + ")";
   }

   public SlowdownEvent(boolean paramBoolean) {
      this.slowdown = paramBoolean;
   }
}
