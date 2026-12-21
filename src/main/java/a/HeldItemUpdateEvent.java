package a;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class HeldItemUpdateEvent implements Event {
   private final InteractionHand hand;
   private ItemStack itemStack;

   public HeldItemUpdateEvent(InteractionHand paramInteractionHand, ItemStack paramItemStack) {
      this.hand = paramInteractionHand;
      this.itemStack = paramItemStack;
   }

   public InteractionHand getHand() {
      return this.hand;
   }

   public ItemStack getItemStack() {
      return this.itemStack;
   }

   public void setItemStack(ItemStack paramItemStack) {
      this.itemStack = paramItemStack;
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof HeldItemUpdateEvent localHeldItemUpdateEvent) {
         if (!localHeldItemUpdateEvent.a(this)) {
            return false;
         } else {
            InteractionHand localInteractionHand = this.getHand();
            InteractionHand localInteractionHand2 = localHeldItemUpdateEvent.getHand();
            if (localInteractionHand == null ? localInteractionHand2 == null : localInteractionHand.equals(localInteractionHand2)) {
               ItemStack localItemStack = this.getItemStack();
               ItemStack localItemStack2 = localHeldItemUpdateEvent.getItemStack();
               return localItemStack == null ? localItemStack2 == null : localItemStack.equals(localItemStack2);
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   protected boolean a(Object paramObject) {
      return paramObject instanceof HeldItemUpdateEvent;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      int localInt = 1;
      InteractionHand localInteractionHand = this.getHand();
      localInt = localInt * 59 + (localInteractionHand == null ? 43 : localInteractionHand.hashCode());
      ItemStack localItemStack = this.getItemStack();
      return localInt * 59 + (localItemStack == null ? 43 : localItemStack.hashCode());
   }

   @Override
   public String toString() {
      return "EventUpdateHeldItem(hand=" + this.getHand() + ", item=" + this.getItemStack() + ")";
   }
}
