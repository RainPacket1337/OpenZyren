package a;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import tech.mixin.accessors.MultiPlayerGameModeAccessor;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "MidPearl",
   c = "Middle-click to throw an ender pearl",
   d = ModuleCategory.COMBAT
)
public class MidPearlModule extends Module {
   private final cm__636d m = cI__6349.a(this, "Min Switch Delay").a(0.0F).b(0.0F).c(1000.0F).d(50.0F).a().d();
   private final cm__636d o = cI__6349.a(this, "Max Switch Delay").a(5.0F).b(0.0F).c(1000.0F).d(50.0F).a().d();
   private final c_ p = new c_();
   private boolean q;
   private boolean r;
   private int s = -1;

   @Override
   public void e() {
      this.s = -1;
      this.q = false;
      this.r = false;
      this.p.a();
   }

   @Override
   public void f() {
      if (this.r && b.player != null && this.s >= 0) {
         dT__6454.b(b.player.getInventory(), this.s);
      }

      this.r = false;
      this.q = false;
      this.s = -1;
   }

   @b
   public void a(dQ__6451 var1) {
      if (Module.b == null || Module.b.player == null || !Module.b.player.isUsingItem()) {
         if (var1.a() == n__6e.PRE) {
            if (b.player != null && b.level != null && b.gameMode != null && b.player.isAlive()) {
               if (b.options.keyPickItem.isDown()) {
                  this.p.a();
                  this.q = true;
                  this.r = false;
               }

               if (this.q && this.p.a(this.c())) {
                  int var2 = this.q();
                  if (var2 != -1) {
                     this.s = b.player.getInventory().getSelectedSlot();
                     dT__6454.b(b.player.getInventory(), var2);
                     ((MultiPlayerGameModeAccessor)b.gameMode).invokeEnsureHasSentCarriedItem();
                     dT__6454.b(b.gameMode, b.player, InteractionHand.MAIN_HAND);
                     this.p.a();
                     this.q = false;
                     this.r = true;
                  }
               }

               if (this.r && this.p.a(this.c())) {
                  if (this.s >= 0) {
                     dT__6454.b(b.player.getInventory(), this.s);
                  }

                  this.r = false;
               }
            }
         }
      }
   }

   private double c() {
      float var1 = this.m.p();
      float var2 = this.o.p();
      if (var2 < var1) {
         var2 = var1;
      }

      return cc__6363.a((double)var1, (double)var2);
   }

   private int q() {
      if (b.player == null) {
         return -1;
      } else {
         for (int var1 = 0; var1 <= 8; var1++) {
            ItemStack var2 = b.player.getInventory().getItem(var1);
            if (!var2.isEmpty() && var2.getItem() == Items.ENDER_PEARL) {
               return var1;
            }
         }

         return -1;
      }
   }
}
