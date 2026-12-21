package a;

public class MoveInputEvent implements Event {
   public static Object a;
   public static Object b;
   private float forward;
   private float strafe;
   private boolean jumping;
   private boolean sneaking;
   private double sneakMultiplier;

   public float getForward() {
      return this.forward;
   }

   public float getStrafe() {
      return this.strafe;
   }

   public boolean isJumping() {
      return this.jumping;
   }

   public boolean isSneaking() {
      return this.sneaking;
   }

   public double getSneakMultiplier() {
      return this.sneakMultiplier;
   }

   public void setForward(float paramFloat) {
      this.forward = paramFloat;
   }

   public void setStrafe(float paramFloat) {
      this.strafe = paramFloat;
   }

   public void setJumping(boolean paramBoolean) {
      this.jumping = paramBoolean;
   }

   public void setSneaking(boolean paramBoolean) {
      this.sneaking = paramBoolean;
   }

   public void setSneakMultiplier(double paramDouble) {
      this.sneakMultiplier = paramDouble;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof MoveInputEvent localMoveInputEvent) {
         if (!localMoveInputEvent.a(this)) {
            return false;
         } else if (Float.compare(this.getForward(), localMoveInputEvent.getForward()) != 0) {
            return false;
         } else if (Float.compare(this.getStrafe(), localMoveInputEvent.getStrafe()) != 0) {
            return false;
         } else if (this.isJumping() != localMoveInputEvent.isJumping()) {
            return false;
         } else {
            return this.isSneaking() != localMoveInputEvent.isSneaking() ? false : Double.compare(this.getSneakMultiplier(), localMoveInputEvent.getSneakMultiplier()) == 0;
         }
      } else {
         return false;
      }
   }

   protected boolean a(Object paramObject) {
      return paramObject instanceof MoveInputEvent;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      int localInt = 1;
      localInt = localInt * 59 + Float.floatToIntBits(this.getForward());
      localInt = localInt * 59 + Float.floatToIntBits(this.getStrafe());
      localInt = localInt * 59 + (this.isJumping() ? 79 : 97);
      localInt = localInt * 59 + (this.isSneaking() ? 79 : 97);
      long localLong = Double.doubleToLongBits(this.getSneakMultiplier());
      return localInt * 59 + (int)(localLong >>> 32 ^ localLong);
   }

   @Override
   public String toString() {
      return "EventMoveInput(forward="
         + this.getForward()
         + ", strafe="
         + this.getStrafe()
         + ", jump="
         + this.isJumping()
         + ", sneak="
         + this.isSneaking()
         + ", sneakSlowDownMultiplier="
         + this.getSneakMultiplier()
         + ")";
   }

   public MoveInputEvent(float paramFloat, float paramFloat2, boolean paramBoolean, boolean paramBoolean2, double paramDouble) {
      this.forward = paramFloat;
      this.strafe = paramFloat2;
      this.jumping = paramBoolean;
      this.sneaking = paramBoolean2;
      this.sneakMultiplier = paramDouble;
   }
}
