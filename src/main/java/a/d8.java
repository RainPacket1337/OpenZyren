package a;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

final class d8 {
   private final int a;
   private final InteractionHand b;
   private static final int c = 40;

   d8(int var1, InteractionHand var2) {
      this.a = var1;
      this.b = var2;
   }

   public boolean a() {
      if (ScaffoldModule.ag().player == null) {
         return false;
      } else if (this.b == InteractionHand.OFF_HAND) {
         ItemStack var2 = ScaffoldModule.ah().player.getOffhandItem();
         return var2.isEmpty() || !(var2.getItem() instanceof BlockItem);
      } else {
         ItemStack var1 = ScaffoldModule.ai().player.getInventory().getItem(this.a);
         return var1.isEmpty() || !(var1.getItem() instanceof BlockItem);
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
      return other instanceof d8 value && a == value.a && b == value.b;
   }
}
