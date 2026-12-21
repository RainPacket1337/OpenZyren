package a;

public class EntityMovementYawEvent implements Event {
   private float yaw;

   public void setYaw(float paramFloat) {
      this.yaw = paramFloat;
   }

   public float getYaw() {
      return this.yaw;
   }

   public EntityMovementYawEvent(float paramFloat) {
      this.yaw = paramFloat;
   }
}
