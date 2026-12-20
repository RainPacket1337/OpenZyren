package a;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AutoRod",
   c = "Automatically casts a fishing rod at targets",
   d = ModuleCategory.COMBAT
)
public class AutoRodModule extends Module {
   public cm__636d m = cI__6349.a(this, "Range").a(5.0F).d(0.25F).b(2.0F).c(15.0F).a().d();
   public cm__636d o = cI__6349.a(this, "FOV").a(360.0F).d(1.0F).b(0.0F).c(360.0F).a().d();
   public cm__636d p = cI__6349.a(this, "TurnSpeed").a(90.0F).d(5.0F).b(5.0F).c(180.0F).a().d();
   public cm__636d q = cI__6349.a(this, "PullbackTicks").a(12.0F).d(1.0F).b(3.0F).c(40.0F).a().d();
   public cm__636d r = cI__6349.a(this, "Cooldown").a(10.0F).d(1.0F).b(0.0F).c(40.0F).a().d();
   public cm__636d s = cI__6349.a(this, "SwitchDelay").a(1.0F).d(1.0F).b(0.0F).c(20.0F).a().d();
   public cl__636c t = cI__6349.a(this, "SilentRotation").a(true).a().c();
   private boolean u;
   private int v;
   private int w = -1;
   private long x;
   private boolean y;
   private int z = -1;

   @b
   public void a(dQ__6451 var1) {
      if (Module.b == null || Module.b.player == null || !Module.b.player.isUsingItem()) {
         if (var1.a() == n__6e.PRE && b.player != null && b.level != null) {
            long var2 = System.currentTimeMillis();
            if (this.u) {
               if (++this.v >= Math.round(this.q.p())) {
                  if (this.w >= 0 && this.w != b.player.getInventory().getSelectedSlot()) {
                     dT__6454.b(b.player.getInventory(), this.w);
                  }

                  this.w = -1;
                  this.u = false;
                  this.x = var2;
               }
            } else if (this.y) {
               if (var2 - this.x >= (long)(this.s.p() * 50.0F)) {
                  this.y = false;
                  this.c();
               }
            } else if (var2 - this.x >= (long)(this.r.p() * 50.0F)) {
               Entity var4 = this.r();
               if (var4 != null) {
                  int var5 = this.q();
                  if (var5 >= 0) {
                     int var6 = b.player.getInventory().getSelectedSlot();
                     if (var6 != var5) {
                        this.w = var6;
                        this.z = var5;
                        dT__6454.b(b.player.getInventory(), var5);
                        this.y = true;
                        this.x = var2;
                        this.b(var4);
                     } else {
                        this.w = -1;
                        this.b(var4);
                        this.c();
                     }
                  }
               }
            }
         }
      }
   }

   private void c() {
      Entity var1 = this.r();
      if (var1 != null) {
         this.b(var1);
         dT__6454.b(b.gameMode, b.player, InteractionHand.MAIN_HAND);
         b.player.swing(InteractionHand.MAIN_HAND);
         this.u = true;
         this.v = 0;
         this.x = System.currentTimeMillis();
      }
   }

   private int q() {
      for (int var1 = 0; var1 < 9; var1++) {
         ItemStack var2 = b.player.getInventory().getItem(var1);
         if (var2.is(Items.FISHING_ROD)) {
            return var1;
         }
      }

      return -1;
   }

   private Entity r() {
      double var1 = (double)(this.m.p() * this.m.p());
      Player var3 = null;

      for (Player var5 : b.level.players()) {
         if (var5 != b.player && var5.isAlive() && !var5.isSpectator() && this.a(var5)) {
            double var6 = b.player.distanceToSqr(var5);
            if (var6 <= var1) {
               var3 = var5;
               var1 = var6;
            }
         }
      }

      return var3;
   }

   private boolean a(Entity var1) {
      if (this.o.p() >= 360.0F) {
         return true;
      } else {
         Vec3 var2 = b.player.getEyePosition();
         Vec3 var3 = var1.getBoundingBox().getCenter().subtract(var2);
         double var4 = var3.length();
         if (var4 <= 1.0E-4) {
            return true;
         } else {
            double var6 = Math.max(-1.0, Math.min(1.0, b.player.getViewVector(1.0F).dot(var3.scale(1.0 / var4))));
            return Math.toDegrees(Math.acos(var6)) <= (double)(this.o.p() * 0.5F);
         }
      }
   }

   private void b(Entity var1) {
      Vec3 var2 = b.player.getEyePosition();
      Vec3 var3 = new Vec3(var1.getX(), var1.getY() + (double)var1.getBbHeight() * 0.5, var1.getZ());
      Vec3 var4 = var3.subtract(var2);
      double var5 = Math.sqrt(var4.x * var4.x + var4.z * var4.z);
      float var7 = (float)(Math.toDegrees(Math.atan2(var4.z, var4.x)) - 90.0);
      float var8 = (float)(-Math.toDegrees(Math.atan2(var4.y, var5)));
      if (this.t.l()) {
         b.player.setYRot(var7);
         b.player.setXRot(var8);
      } else {
         b.player.setYRot(var7);
         b.player.setXRot(var8);
      }
   }

   @Override
   public void f() {
      this.u = false;
      this.v = 0;
      this.y = false;
      if (this.w >= 0 && b.player != null) {
         dT__6454.b(b.player.getInventory(), this.w);
      }

      this.w = -1;
   }
}
