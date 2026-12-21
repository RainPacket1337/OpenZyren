package a;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;

public final class ZyKsKeep {
   private ZyKsKeep() {
   }

   public static boolean attack(KillAuraModule paramKillAuraModule, AttackMotionEvent paramAttackMotionEvent) {
      if (!paramKillAuraModule.isEnabled()) {
         return false;
      } else {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.player == null) {
            return false;
         } else if (canKeepSprint(localMinecraft.player)) {
            paramAttackMotionEvent.setCancelled(true);
            return true;
         } else {
            return false;
         }
      }
   }

   private static boolean canKeepSprint(Player paramPlayer) {
      return !hasKnockback(paramPlayer.getMainHandItem()) && !hasKnockback(paramPlayer.getOffhandItem());
   }

   private static boolean hasKnockback(ItemStack paramItemStack) {
      for (Holder localHolder : paramItemStack.getEnchantments().keySet()) {
         if (localHolder.is(Enchantments.KNOCKBACK)) {
            return true;
         }
      }

      return false;
   }
}
