package a;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;

public final class ZyKsKeep {
   private ZyKsKeep() {
   }

   public static boolean attack(KillAuraModule var0, U__55 var1) {
      if (!var0.m()) {
         return false;
      } else {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player == null) {
            return false;
         } else if (canKeepSprint(var2.player)) {
            var1.a(true);
            return true;
         } else {
            return false;
         }
      }
   }

   private static boolean canKeepSprint(Player var0) {
      return !hasKnockback(var0.getMainHandItem()) && !hasKnockback(var0.getOffhandItem());
   }

   private static boolean hasKnockback(ItemStack var0) {
      for (Holder var2 : var0.getEnchantments().keySet()) {
         if (var2.is(Enchantments.KNOCKBACK)) {
            return true;
         }
      }

      return false;
   }
}
