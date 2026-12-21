package a;

public class GroundSurfaceEvent implements Event {
   private boolean stayOnGround;

   public boolean isStayOnGround() {
      return this.stayOnGround;
   }

   public void setStayOnGround(boolean paramBoolean) {
      this.stayOnGround = paramBoolean;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof GroundSurfaceEvent localGroundSurfaceEvent) {
         return !localGroundSurfaceEvent.a(this) ? false : this.isStayOnGround() == localGroundSurfaceEvent.isStayOnGround();
      } else {
         return false;
      }
   }

   protected boolean a(Object paramObject) {
      return paramObject instanceof GroundSurfaceEvent;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      byte localByte2 = 1;
      return localByte2 * 59 + (this.isStayOnGround() ? 79 : 97);
   }

   @Override
   public String toString() {
      return "EventStayingOnGroundSurface(stay=" + this.isStayOnGround() + ")";
   }

   public GroundSurfaceEvent(boolean paramBoolean) {
      this.stayOnGround = paramBoolean;
   }
}
