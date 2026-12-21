package tech.mixin;

import a.NavenClient;
import a.Event;
import a.UseItemRayTraceEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({Item.class})
public class MixinItem {
   @Redirect(
      method = {"getPlayerPOVHitResult"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;getYRot()F"
      )
   )
   private static float hookRayTraceYRot(Player paramPlayer) {
      UseItemRayTraceEvent localUseItemRayTraceEvent = new UseItemRayTraceEvent(paramPlayer.getYRot(), paramPlayer.getXRot());
      NavenClient.getInstance().getEventBus().post((Event)localUseItemRayTraceEvent);
      return localUseItemRayTraceEvent.getYaw();
   }

   @Redirect(
      method = {"getPlayerPOVHitResult"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;getXRot()F"
      )
   )
   private static float hookRayTraceXRot(Player paramPlayer) {
      UseItemRayTraceEvent localUseItemRayTraceEvent = new UseItemRayTraceEvent(paramPlayer.getYRot(), paramPlayer.getXRot());
      NavenClient.getInstance().getEventBus().post((Event)localUseItemRayTraceEvent);
      return localUseItemRayTraceEvent.getPitch();
   }
}
