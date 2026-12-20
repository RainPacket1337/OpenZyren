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
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AutoTools",
   c = "Automatically switches to the best tool for the job",
   d = ModuleCategory.MISC
)
public class AutoToolsModule extends Module {
   private final cl__636c m = cI__6349.a(this, "Check Sword").a(true).a().c();
   private final cl__636c o = cI__6349.a(this, "Switch Back").a(true).a().c();
   private final cl__636c p = cI__6349.a(this, "Silent").a(this.o::l).a(true).a().c();
   private int q = -1;

   @b
   public void a(cf__6366 var1) {
      if (this.o.l() && this.p.l() && var1.a() == InteractionHand.MAIN_HAND && this.q != -1) {
         var1.a(b.player.getInventory().getItem(this.q));
      }
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         if (b.player.isUsingItem()) {
            return;
         }

         if (b.gameMode.isDestroying()) {
            if (this.m.l() && b4.a(b.player.getMainHandItem())) {
               return;
            }

            BlockHitResult var2;
            int var3;
            if (b.hitResult.getType() == Type.BLOCK
               && (var3 = this.a((var2 = (BlockHitResult)b.hitResult).getBlockPos())) != -1
               && var3 != b.player.getInventory().getSelectedSlot()) {
               this.q = b.player.getInventory().getSelectedSlot();
               dT__6454.b(b.player.getInventory(), var3);
            }
         }
      } else if (!b.gameMode.isDestroying() && this.o.l() && this.q != -1 && !b.player.isUsingItem()) {
         dT__6454.b(b.player.getInventory(), this.q);
         this.q = -1;
      }
   }

   private int a(BlockPos var1) {
      BlockState var2 = b.level.getBlockState(var1);
      Block var3 = var2.getBlock();
      int var4 = 0;
      float var5 = 1.0F;

      for (int var6 = 0; var6 < 9; var6++) {
         ItemStack var8 = b.player.getInventory().getItem(var6);
         if (!b4.C(var8) && !var8.isEmpty() && !var2.isAir() && (!b4.a(var8) || var3 instanceof WebBlock)) {
            float var9 = var8.getItem().getDestroySpeed(var8, var2);
            int var7;
            if (var9 > 1.0F
               && !(var3 instanceof DropExperienceBlock)
               && !(var3 instanceof RedStoneOreBlock)
               && (var7 = b4.a(Enchantments.EFFICIENCY, var8)) > 0) {
               var9 += (float)(var7 * var7 + 1);
            }

            if (var9 > var5) {
               var4 = var6;
               var5 = var9;
            }
         }
      }

      return var5 > 1.0F ? var4 : -1;
   }
}
