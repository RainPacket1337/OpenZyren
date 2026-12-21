package a;

public class MovementPacketEvent extends CancelableClientEvent {
   private final EventPhase phase;
   private double x;
   private double y;
   private double z;
   private float yaw;
   private float pitch;
   private boolean onGround;

   public MovementPacketEvent(EventPhase paramEventPhase, float paramFloat, float paramFloat2) {
      this.phase = paramEventPhase;
      this.yaw = paramFloat;
      this.pitch = paramFloat2;
   }

   public EventPhase getPhase() {
      return this.phase;
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public double getZ() {
      return this.z;
   }

   public float getYaw() {
      return this.yaw;
   }

   public float getPitch() {
      return this.pitch;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public void setX(double paramDouble) {
      this.x = paramDouble;
   }

   public void setY(double paramDouble) {
      this.y = paramDouble;
   }

   public void setZ(double paramDouble) {
      this.z = paramDouble;
   }

   public void setYaw(float paramFloat) {
      this.yaw = paramFloat;
   }

   public void setPitch(float paramFloat) {
      this.pitch = paramFloat;
   }

   public void setOnGround(boolean paramBoolean) {
      this.onGround = paramBoolean;
   }

   public MovementPacketEvent(EventPhase paramEventPhase, double paramDouble, double paramDouble2, double paramDouble3, float paramFloat, float paramFloat2, boolean paramBoolean) {
      this.phase = paramEventPhase;
      this.x = paramDouble;
      this.y = paramDouble2;
      this.z = paramDouble3;
      this.yaw = paramFloat;
      this.pitch = paramFloat2;
      this.onGround = paramBoolean;
   }
}
