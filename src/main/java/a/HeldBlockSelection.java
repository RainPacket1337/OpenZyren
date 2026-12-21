package a;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

final class HeldBlockSelection {
   private final int a;
   private final InteractionHand b;
   private static final int c = 40;

   HeldBlockSelection(int paramInt, InteractionHand paramInteractionHand) {
      this.a = paramInt;
      this.b = paramInteractionHand;
   }

   public boolean a() {
      if (ScaffoldModule.ag().player == null) {
         return false;
      } else if (this.b == InteractionHand.OFF_HAND) {
         ItemStack localItemStack = ScaffoldModule.ah().player.getOffhandItem();
         return localItemStack.isEmpty() || !(localItemStack.getItem() instanceof BlockItem);
      } else {
         ItemStack localItemStack2 = ScaffoldModule.ai().player.getInventory().getItem(this.a);
         return localItemStack2.isEmpty() || !(localItemStack2.getItem() instanceof BlockItem);
      }
   }

   public int b() {
      return this.a;
   }

   public InteractionHand c() {
      return this.b;
   }

   @Override
   public String toString() {
      return "d8[a=" + a + ", b=" + b + "]";
   }

   @Override
   public int hashCode() {
      return Integer.hashCode(a) * 31 + java.util.Objects.hashCode(b);
   }

   @Override
   public boolean equals(Object other) {
      return other instanceof HeldBlockSelection value && a == value.a && b == value.b;
   }
}
