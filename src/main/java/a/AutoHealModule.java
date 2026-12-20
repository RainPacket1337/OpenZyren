package a;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AutoHeal",
   c = "Automatically heals you when you're low on health.",
   d = ModuleCategory.COMBAT
)
public class AutoHealModule extends Module {
   private final c_ m = new c_();
   private final cl__636c o = cI__6349.a(this, "Speed Check").a(true).a().c();
   private final cl__636c p = cI__6349.a(this, "Regen Check").a(true).a().c();
   private final cm__636d q = cI__6349.a(this, "Delay").a(500.0F).d(1.0F).b(300.0F).c(1000.0F).a().d();
   private final cm__636d r = cI__6349.a(this, "Health Percent").a(0.5F).d(0.05F).b(0.0F).c(1.0F).a().d();
   private final ck__636b s = cI__6349.a(this, "Mode").a("Soup", "Head").a(0).a().f();
   private boolean t = false;
   private boolean u = false;
   private boolean v = false;

   @b
   public void a(Z__5a var1) {
      if (Module.b == null || Module.b.player == null || !Module.b.player.isUsingItem()) {
         if (var1.c() == n__6e.PRE) {
            if (this.u) {
               L__4c.a(AutoHealModule::c);
               this.u = false;
               return;
            }

            if (this.v) {
               b.getConnection().send(new ServerboundPlayerActionPacket(Action.DROP_ITEM, BlockPos.ZERO, Direction.DOWN));
               this.v = false;
               return;
            }

            if (this.t) {
               b.getConnection().send(new ServerboundSetCarriedItemPacket(b.player.getInventory().getSelectedSlot()));
               this.t = false;
               return;
            }

            if (!this.m.a((double)this.q.p())) {
               return;
            }

            if (b.player.hasEffect(MobEffects.SPEED) && this.o.l()) {
               return;
            }

            if (b.player.hasEffect(MobEffects.REGENERATION) && this.p.l()) {
               return;
            }

            if (b.player.getHealth() / b.player.getMaxHealth() < this.r.p()) {
               if (this.s.b("Soup")) {
                  for (int var2 = 0; var2 < 9; var2++) {
                     ItemStack var3 = b.player.getInventory().getItem(var2);
                     if (var3.getItem() == Items.MUSHROOM_STEW) {
                        this.a(var2, true);
                        this.t = true;
                        break;
                     }
                  }
               } else if (this.s.b("Head")) {
                  for (int var4 = 0; var4 < 9; var4++) {
                     ItemStack var5 = b.player.getInventory().getItem(var4);
                     if (b4.i(var5)) {
                        this.a(var4, false);
                        this.t = true;
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   private void a(int var1, boolean var2) {
      b.getConnection().send(new ServerboundSetCarriedItemPacket(var1));
      this.v = var2;
      this.u = true;
   }

   private static Packet c(int var0) {
      return new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, var0, b.player.getYRot(), b.player.getXRot());
   }
}
