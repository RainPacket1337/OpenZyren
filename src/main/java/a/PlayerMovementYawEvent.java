package a;

public class PlayerMovementYawEvent implements Event {
   private float yaw;

   public float getYaw() {
      return this.yaw;
   }

   public void setYaw(float paramFloat) {
      this.yaw = paramFloat;
   }

   public PlayerMovementYawEvent(float paramFloat) {
      this.yaw = paramFloat;
   }
}
