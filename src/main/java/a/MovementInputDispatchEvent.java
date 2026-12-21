package a;

public final class MovementInputDispatchEvent extends DispatchEvent {
   private float forward;
   private float strafe;
   private boolean jumping;
   private boolean sneaking;

   public MovementInputDispatchEvent(float paramFloat, float paramFloat2, boolean paramBoolean, boolean paramBoolean2) {
      this.forward = paramFloat;
      this.strafe = paramFloat2;
      this.jumping = paramBoolean;
      this.sneaking = paramBoolean2;
   }

   public float getForward() {
      return this.forward;
   }

   public void setForward(float paramFloat) {
      this.forward = paramFloat;
   }

   public float getStrafe() {
      return this.strafe;
   }

   public void setStrafe(float paramFloat) {
      this.strafe = paramFloat;
   }

   public boolean isJumping() {
      return this.jumping;
   }

   public void setJumping(boolean paramBoolean) {
      this.jumping = paramBoolean;
   }

   public boolean isSneaking() {
      return this.sneaking;
   }

   public void setSneaking(boolean paramBoolean) {
      this.sneaking = paramBoolean;
   }
}
