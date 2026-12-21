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

public final class InteractionUtils {
   private static long b;
   private static long c;

   private InteractionUtils() {
   }

   public static boolean b() {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (localMinecraft != null && localMinecraft.player != null) {
         long localLong = System.currentTimeMillis();
         boolean localBoolean = localMinecraft.player.isUsingItem();
         ItemStack localItemStack = localMinecraft.player.getUseItem();
         boolean localBoolean2 = localBoolean && b(localItemStack);
         boolean localBoolean3 = localMinecraft.options.keyUse.isDown() && (b(localMinecraft.player.getMainHandItem()) || b(localMinecraft.player.getOffhandItem()));
         if (localBoolean) {
            c = localLong;
         }

         if (localBoolean2 || localBoolean3) {
            b = localLong;
         }

         return localBoolean || localBoolean3 || localLong - b < 1500L || localLong - c < 250L;
      } else {
         return false;
      }
   }

   public static void b(Inventory paramInventory, int paramInt) {
      if (paramInventory != null && !b()) {
         paramInventory.setSelectedSlot(paramInt);
      }
   }

   public static InteractionResult b(MultiPlayerGameMode paramMultiPlayerGameMode, Player paramPlayer, InteractionHand paramInteractionHand) {
      return (InteractionResult)(paramMultiPlayerGameMode != null && !b() ? paramMultiPlayerGameMode.useItem(paramPlayer, paramInteractionHand) : InteractionResult.PASS);
   }

   public static InteractionResult b(MultiPlayerGameMode paramMultiPlayerGameMode, LocalPlayer paramLocalPlayer, InteractionHand paramInteractionHand, BlockHitResult paramBlockHitResult) {
      return (InteractionResult)(paramMultiPlayerGameMode != null && !b() ? paramMultiPlayerGameMode.useItemOn(paramLocalPlayer, paramInteractionHand, paramBlockHitResult) : InteractionResult.PASS);
   }

   private static boolean b(ItemStack paramItemStack) {
      return paramItemStack != null && !paramItemStack.isEmpty() && (paramItemStack.is(Items.GOLDEN_APPLE) || paramItemStack.is(Items.ENCHANTED_GOLDEN_APPLE));
   }
}
