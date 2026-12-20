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
   public void hookSkipTicks(Entity var1) {
      if (NavenClient.s > 0 && var1 == Minecraft.getInstance().player) {
         NavenClient.s--;
      } else {
         if (!NavenClient.t.isEmpty() && var1 == Minecraft.getInstance().player) {
            Runnable var2 = NavenClient.t.poll();
            if (var2 != null) {
               var2.run();
            }
         } else {
            var1.tick();
         }
      }
   }
}
