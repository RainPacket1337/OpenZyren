package tech.mixin;

import a.NavenClient;
import a.Event;
import a.HeldItemUpdateEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({ItemInHandRenderer.class})
public class MixinItemInHandRenderer {
   @Redirect(
      method = {"tick"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getMainHandItem()Lnet/minecraft/world/item/ItemStack;"
      )
   )
   public ItemStack hookMainHand(LocalPlayer paramLocalPlayer) {
      HeldItemUpdateEvent localHeldItemUpdateEvent = new HeldItemUpdateEvent(InteractionHand.MAIN_HAND, paramLocalPlayer.getMainHandItem());
      if (paramLocalPlayer == Minecraft.getInstance().player) {
         NavenClient.getInstance().getEventBus().post((Event)localHeldItemUpdateEvent);
      }

      return localHeldItemUpdateEvent.getItemStack();
   }

   @Redirect(
      method = {"tick"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getOffhandItem()Lnet/minecraft/world/item/ItemStack;"
      )
   )
   public ItemStack hookOffHand(LocalPlayer paramLocalPlayer) {
      HeldItemUpdateEvent localHeldItemUpdateEvent = new HeldItemUpdateEvent(InteractionHand.OFF_HAND, paramLocalPlayer.getOffhandItem());
      if (paramLocalPlayer == Minecraft.getInstance().player) {
         NavenClient.getInstance().getEventBus().post((Event)localHeldItemUpdateEvent);
      }

      return localHeldItemUpdateEvent.getItemStack();
   }
}
