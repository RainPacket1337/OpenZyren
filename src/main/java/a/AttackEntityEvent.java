package a;

import net.minecraft.world.entity.Entity;

public class AttackEntityEvent extends CancelableClientEvent {
   private final Entity entity;
   private final EventPhase phase;

   public AttackEntityEvent(Entity paramEntity, EventPhase paramEventPhase) {
      this.entity = paramEntity;
      this.phase = paramEventPhase;
   }

   public Entity getEntity() {
      return this.entity;
   }

   public EventPhase getPhase() {
      return this.phase;
   }
}
