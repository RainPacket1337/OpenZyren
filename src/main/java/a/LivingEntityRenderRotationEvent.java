package a;

import net.minecraft.world.entity.Entity;

public class LivingEntityRenderRotationEvent implements Event {
   public static Entity renderedEntity;
   private float yaw;
   private float previousYaw;
   private float pitch;
   private float previousPitch;

   public float getYaw() {
      return this.yaw;
   }

   public float getPreviousYaw() {
      return this.previousYaw;
   }

   public float getPitch() {
      return this.pitch;
   }

   public float getPreviousPitch() {
      return this.previousPitch;
   }

   public void setYaw(float paramFloat) {
      this.yaw = paramFloat;
   }

   public void setPreviousYaw(float paramFloat) {
      this.previousYaw = paramFloat;
   }

   public void setPitch(float paramFloat) {
      this.pitch = paramFloat;
   }

   public void setPreviousPitch(float paramFloat) {
      this.previousPitch = paramFloat;
   }

   public LivingEntityRenderRotationEvent(float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      this.yaw = paramFloat;
      this.previousYaw = paramFloat2;
      this.pitch = paramFloat3;
      this.previousPitch = paramFloat4;
   }
}
