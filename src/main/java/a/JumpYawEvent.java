package a;

public class JumpYawEvent implements Event {
   private float yaw;

   public void setYaw(float paramFloat) {
      this.yaw = paramFloat;
   }

   public float getYaw() {
      return this.yaw;
   }

   public JumpYawEvent(float paramFloat) {
      this.yaw = paramFloat;
   }
}
