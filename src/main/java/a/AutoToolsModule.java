package a;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.RedStoneOreBlock;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AutoTools",
   description = "Automatically switches to the best tool for the job",
   category = ModuleCategory.MISC
)
public class AutoToolsModule extends Module {
   private final BooleanValue settingCheckSword = ValueBuilder.create(this, "Check Sword").defaultValue(true).build().asBoolean();
   private final BooleanValue settingSwitchBack = ValueBuilder.create(this, "Switch Back").defaultValue(true).build().asBoolean();
   private final BooleanValue settingSilent = ValueBuilder.create(this, "Silent").visibleWhen(this.settingSwitchBack::getValue).defaultValue(true).build().asBoolean();
   private int q = -1;

   @Subscribe
   public void onHeldItemUpdate(HeldItemUpdateEvent paramHeldItemUpdateEvent) {
      if (this.settingSwitchBack.getValue() && this.settingSilent.getValue() && paramHeldItemUpdateEvent.getHand() == InteractionHand.MAIN_HAND && this.q != -1) {
         paramHeldItemUpdateEvent.setItemStack(minecraft.player.getInventory().getItem(this.q));
      }
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         if (minecraft.player.isUsingItem()) {
            return;
         }

         if (minecraft.gameMode.isDestroying()) {
            if (this.settingCheckSword.getValue() && InventoryItemUtils.a(minecraft.player.getMainHandItem())) {
               return;
            }

            BlockHitResult localBlockHitResult;
            int localInt;
            if (minecraft.hitResult.getType() == Type.BLOCK
               && (localInt = this.a((localBlockHitResult = (BlockHitResult)minecraft.hitResult).getBlockPos())) != -1
               && localInt != minecraft.player.getInventory().getSelectedSlot()) {
               this.q = minecraft.player.getInventory().getSelectedSlot();
               InteractionUtils.b(minecraft.player.getInventory(), localInt);
            }
         }
      } else if (!minecraft.gameMode.isDestroying() && this.settingSwitchBack.getValue() && this.q != -1 && !minecraft.player.isUsingItem()) {
         InteractionUtils.b(minecraft.player.getInventory(), this.q);
         this.q = -1;
      }
   }

   private int a(BlockPos paramBlockPos) {
      BlockState localBlockState = minecraft.level.getBlockState(paramBlockPos);
      Block localBlock = localBlockState.getBlock();
      int localInt = 0;
      float localFloat = 1.0F;

      for (int index = 0; index < 9; index++) {
         ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
         if (!InventoryItemUtils.C(localItemStack) && !localItemStack.isEmpty() && !localBlockState.isAir() && (!InventoryItemUtils.a(localItemStack) || localBlock instanceof WebBlock)) {
            float localFloat2 = localItemStack.getItem().getDestroySpeed(localItemStack, localBlockState);
            int localInt2;
            if (localFloat2 > 1.0F
               && !(localBlock instanceof DropExperienceBlock)
               && !(localBlock instanceof RedStoneOreBlock)
               && (localInt2 = InventoryItemUtils.a(Enchantments.EFFICIENCY, localItemStack)) > 0) {
               localFloat2 += (float)(localInt2 * localInt2 + 1);
            }

            if (localFloat2 > localFloat) {
               localInt = index;
               localFloat = localFloat2;
            }
         }
      }

      return localFloat > 1.0F ? localInt : -1;
   }
}
