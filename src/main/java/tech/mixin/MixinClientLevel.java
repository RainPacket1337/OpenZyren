package tech.mixin;

import a.NavenClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({ClientLevel.class})
public class MixinClientLevel {
   @Redirect(
      method = {"tickNonPassenger"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;tick()V"
      )
   )
   public void hookSkipTicks(Entity paramEntity) {
      if (NavenClient.s > 0 && paramEntity == Minecraft.getInstance().player) {
         NavenClient.s--;
      } else {
         if (!NavenClient.scheduledTasks.isEmpty() && paramEntity == Minecraft.getInstance().player) {
            Runnable localRunnable = NavenClient.scheduledTasks.poll();
            if (localRunnable != null) {
               localRunnable.run();
            }
         } else {
            paramEntity.tick();
         }
      }
   }
}
