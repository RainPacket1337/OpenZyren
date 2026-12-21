package a;

import net.minecraft.world.entity.Entity;

public class EntityRotationEvent implements Event {
   public Entity entity;
   public float yaw;
   public float pitch;

   public Entity getEntity() {
      return this.entity;
   }

   public float getYaw() {
      return this.yaw;
   }

   public float getPitch() {
      return this.pitch;
   }

   public void setEntity(Entity paramEntity) {
      this.entity = paramEntity;
   }

   public void setYaw(float paramFloat) {
      this.yaw = paramFloat;
   }

   public void setPitch(float paramFloat) {
      this.pitch = paramFloat;
   }

   public EntityRotationEvent(Entity paramEntity, float paramFloat, float paramFloat2) {
      this.entity = paramEntity;
      this.yaw = paramFloat;
      this.pitch = paramFloat2;
   }
}
