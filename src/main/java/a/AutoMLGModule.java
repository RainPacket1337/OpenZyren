package a;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AutoMLG",
   c = "Automatically places water when falling",
   d = ModuleCategory.MOVEMENT
)
public class AutoMLGModule extends Module {
   cm__636d m = cI__6349.a(this, "Fall Distance").a(3.0F).d(0.1F).b(3.0F).c(15.0F).a().d();
   public boolean o = false;
   private BlockPos p;
   private boolean q = false;
   private int r;
   private int s;

   public static boolean a(double var0) {
      Iterable var2 = b.level.getBlockCollisions(b.player, b.player.getBoundingBox().move(0.0, var0, 0.0));
      return var2.iterator().hasNext();
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null) {
         if (b.player.isUsingItem()) {
            this.q = false;
            return;
         }

         if (b.player.fallDistance > (double)this.m.p()) {
            if (this.o && a(b.player.getDeltaMovement().y)) {
               this.q = true;
            } else if (a(b.player.getDeltaMovement().y * 2.0)) {
               for (int var2 = 0; var2 < 9; var2++) {
                  ItemStack var3 = b.player.getInventory().getItem(var2);
                  if (!var3.isEmpty() && var3.getItem() == Items.WATER_BUCKET) {
                     this.r = b.player.getInventory().getSelectedSlot();
                     dT__6454.b(b.player.getInventory(), var2);
                     this.o = true;
                     this.s = 5;
                  }
               }
            }
         }

         if (--this.s == 0 && this.o) {
            this.o = false;
            dE__6445 var4 = new dE__6445(f__66.WARNING, "Failed to place water!", 3000L);
            NavenClient.b().k().a(var4);
         }
      }
   }

   @b
   public void a(X__58 var1) {
      if (b.player != null && b.player.isUsingItem()) {
         this.q = false;
      } else {
         if (this.q) {
            this.q = false;
            if (b.hitResult.getType() == Type.BLOCK && ((BlockHitResult)b.hitResult).getDirection() == Direction.UP) {
               this.p = ((BlockHitResult)b.hitResult).getBlockPos().above();
               this.a(b.player, b.level, InteractionHand.MAIN_HAND);
            } else {
               dE__6445 var2 = new dE__6445(f__66.WARNING, "Failed to place water!", 3000L);
               NavenClient.b().k().a(var2);
               this.o = false;
            }
         } else if (this.p != null) {
            this.o = false;
            BlockPos var4 = ((BlockHitResult)b.hitResult).getBlockPos().above();
            if (var4.equals(this.p)) {
               this.a(b.player, b.level, InteractionHand.MAIN_HAND);
            } else {
               dE__6445 var3 = new dE__6445(f__66.WARNING, "Failed to recycle the water dues to moving!", 3000L);
               NavenClient.b().k().a(var3);
            }

            dT__6454.b(b.player.getInventory(), this.r);
            this.p = null;
         }
      }
   }

   public InteractionResult a(Player var1, Level var2, InteractionHand var3) {
      return dT__6454.b(b.gameMode, var1, var3);
   }
}
