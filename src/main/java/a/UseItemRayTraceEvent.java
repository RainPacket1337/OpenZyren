package a;

public class UseItemRayTraceEvent implements Event {
   private float yaw;
   private float pitch;

   public UseItemRayTraceEvent(float paramFloat, float paramFloat2) {
      this.yaw = paramFloat;
      this.pitch = paramFloat2;
   }

   public float getYaw() {
      return this.yaw;
   }

   public float getPitch() {
      return this.pitch;
   }

   public void setYaw(float paramFloat) {
      this.yaw = paramFloat;
   }

   public void setPitch(float paramFloat) {
      this.pitch = paramFloat;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof UseItemRayTraceEvent localUseItemRayTraceEvent) {
         if (!localUseItemRayTraceEvent.a(this)) {
            return false;
         } else {
            return Float.compare(this.getYaw(), localUseItemRayTraceEvent.getYaw()) != 0 ? false : Float.compare(this.getPitch(), localUseItemRayTraceEvent.getPitch()) == 0;
         }
      } else {
         return false;
      }
   }

   protected boolean a(Object paramObject) {
      return paramObject instanceof UseItemRayTraceEvent;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      int localInt = 1;
      localInt = localInt * 59 + Float.floatToIntBits(this.getYaw());
      return localInt * 59 + Float.floatToIntBits(this.getPitch());
   }

   @Override
   public String toString() {
      return "EventUseItemRayTrace(yaw=" + this.getYaw() + ", pitch=" + this.getPitch() + ")";
   }
}
