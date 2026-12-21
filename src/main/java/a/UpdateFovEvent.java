package a;

public class UpdateFovEvent implements Event {
   private float fov;

   public UpdateFovEvent(float paramFloat) {
      this.fov = paramFloat;
   }

   public float getFov() {
      return this.fov;
   }

   public void setFov(float paramFloat) {
      this.fov = paramFloat;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof UpdateFovEvent localUpdateFovEvent) {
         return !localUpdateFovEvent.a(this) ? false : Float.compare(this.getFov(), localUpdateFovEvent.getFov()) == 0;
      } else {
         return false;
      }
   }

   protected boolean a(Object paramObject) {
      return paramObject instanceof UpdateFovEvent;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      byte localByte2 = 1;
      return localByte2 * 59 + Float.floatToIntBits(this.getFov());
   }

   @Override
   public String toString() {
      return "EventUpdateFoV(fov=" + this.getFov() + ")";
   }
}
