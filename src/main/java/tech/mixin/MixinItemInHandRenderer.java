package tech.mixin;

import a.NavenClient;
import a.c2;
import a.cf__6366;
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
   public ItemStack hookMainHand(LocalPlayer var1) {
      cf__6366 var2 = new cf__6366(InteractionHand.MAIN_HAND, var1.getMainHandItem());
      if (var1 == Minecraft.getInstance().player) {
         NavenClient.b().c().a((c2)var2);
      }

      return var2.b();
   }

   @Redirect(
      method = {"tick"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getOffhandItem()Lnet/minecraft/world/item/ItemStack;"
      )
   )
   public ItemStack hookOffHand(LocalPlayer var1) {
      cf__6366 var2 = new cf__6366(InteractionHand.OFF_HAND, var1.getOffhandItem());
      if (var1 == Minecraft.getInstance().player) {
         NavenClient.b().c().a((c2)var2);
      }

      return var2.b();
   }
}
