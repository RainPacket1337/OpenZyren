package a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;

public final class dT__6454 {
   private static long b;
   private static long c;

   private dT__6454() {
   }

   public static boolean b() {
      Minecraft var0 = Minecraft.getInstance();
      if (var0 != null && var0.player != null) {
         long var1 = System.currentTimeMillis();
         boolean var3 = var0.player.isUsingItem();
         ItemStack var4 = var0.player.getUseItem();
         boolean var5 = var3 && b(var4);
         boolean var6 = var0.options.keyUse.isDown() && (b(var0.player.getMainHandItem()) || b(var0.player.getOffhandItem()));
         if (var3) {
            c = var1;
         }

         if (var5 || var6) {
            b = var1;
         }

         return var3 || var6 || var1 - b < 1500L || var1 - c < 250L;
      } else {
         return false;
      }
   }

   public static void b(Inventory var0, int var1) {
      if (var0 != null && !b()) {
         var0.setSelectedSlot(var1);
      }
   }

   public static InteractionResult b(MultiPlayerGameMode var0, Player var1, InteractionHand var2) {
      return (InteractionResult)(var0 != null && !b() ? var0.useItem(var1, var2) : InteractionResult.PASS);
   }

   public static InteractionResult b(MultiPlayerGameMode var0, LocalPlayer var1, InteractionHand var2, BlockHitResult var3) {
      return (InteractionResult)(var0 != null && !b() ? var0.useItemOn(var1, var2, var3) : InteractionResult.PASS);
   }

   private static boolean b(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && (var0.is(Items.GOLDEN_APPLE) || var0.is(Items.ENCHANTED_GOLDEN_APPLE));
   }
}
