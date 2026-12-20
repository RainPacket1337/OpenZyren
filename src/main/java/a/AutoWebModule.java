package a;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Auto Web",
   c = "Places cobwebs on nearby targets",
   d = ModuleCategory.COMBAT
)
public class AutoWebModule extends Module {
   private static final float m = 90.0F;
   public ck__636b o = cI__6349.a(this, "Hold Mode").a("Silent Hold", "Hold").a().f();
   public cl__636c p = cI__6349.a(this, "Switch Delay").a(true).a().c();
   public cl__636c q = cI__6349.a(this, "Predict").a(false).a().c();
   public cm__636d r = cI__6349.a(this, "Fov").a(180.0F).d(5.0F).b(5.0F).c(180.0F).a().d();
   public cm__636d s = cI__6349.a(this, "Range").a(4.5F).d(0.1F).b(0.1F).c(4.5F).a().d();
   public cm__636d t = cI__6349.a(this, "Delay").a(200.0F).d(5.0F).b(0.0F).c(1000.0F).a().d();
   private Entity u;
   private long v;
   private int w = -1;
   private long x;

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null && b.level != null) {
         if (!b.player.isUsingItem()) {
            long var2 = System.currentTimeMillis();
            if (this.x <= 0L) {
               if (var2 - this.v >= (long)this.t.p()) {
                  this.u = this.q();
                  if (this.u != null) {
                     d5 var4 = this.b(this.u);
                     if (var4 != null) {
                        int var5 = this.c();
                        if (var5 >= 0) {
                           int var6 = b.player.getInventory().getSelectedSlot();
                           if (var6 != var5) {
                              dT__6454.b(b.player.getInventory(), var5);
                           }

                           b.player.setYRot(var4.b);
                           b.player.setXRot(var4.c);
                           dT__6454.b(b.gameMode, b.player, InteractionHand.MAIN_HAND, var4.a);
                           b.player.swing(InteractionHand.MAIN_HAND);
                           this.v = var2;
                           if (this.p.l() && var6 != var5) {
                              this.w = var6;
                              this.x = var2 + 75L;
                           }
                        }
                     }
                  }
               }
            } else if (var2 >= this.x) {
               if (this.w >= 0) {
                  dT__6454.b(b.player.getInventory(), this.w);
               }

               this.w = -1;
               this.x = 0L;
            }
         }
      }
   }

   private int c() {
      for (int var1 = 0; var1 < 9; var1++) {
         ItemStack var2 = b.player.getInventory().getItem(var1);
         if (var2.is(Items.COBWEB)) {
            return var1;
         }
      }

      return -1;
   }

   private Entity q() {
      double var1 = (double)(this.s.p() * this.s.p());
      Player var3 = null;

      for (Player var5 : b.level.players()) {
         double var6;
         if (var5 != b.player && var5.isAlive() && !var5.isSpectator() && this.a(var5) && (var6 = b.player.distanceToSqr(var5)) <= var1) {
            var3 = var5;
            var1 = var6;
         }
      }

      return var3;
   }

   private boolean a(Entity var1) {
      Vec3 var2 = b.player.getEyePosition();
      Vec3 var3 = var1.getBoundingBox().getCenter();
      Vec3 var4 = var3.subtract(var2);
      double var5 = var4.length();
      if (var5 <= 1.0E-4) {
         return true;
      } else {
         Vec3 var7 = b.player.getViewVector(1.0F);
         double var8 = Math.max(-1.0, Math.min(1.0, var7.dot(var4.scale(1.0 / var5))));
         double var10 = Math.toDegrees(Math.acos(var8));
         return var10 <= (double)(this.r.p() * 0.5F);
      }
   }

   private d5 b(Entity var1) {
      Vec3 var2 = b.player.getEyePosition();
      Vec3 var3 = var1.getDeltaMovement();
      int var4 = this.q.l() ? 3 : 1;

      for (int var5 = 0; var5 < var4; var5++) {
         Vec3 var6 = var1.position().add(var3.scale((double)var5));
         BlockPos var7 = BlockPos.containing(var6);
         BlockPos var8 = var7.above();

         for (BlockPos var12 : new BlockPos[]{var8, var7}) {
            BlockState var14 = b.level.getBlockState(var12);
            d5 var13;
            if (var14.canBeReplaced()
               && !var14.is(Blocks.COBWEB)
               && !b.player.getBoundingBox().intersects(new AABB(var12))
               && b.level.getFluidState(var12).isEmpty()
               && (var13 = this.a(var2, var12)) != null) {
               return var13;
            }
         }
      }

      return null;
   }

   private d5 a(Vec3 var1, BlockPos var2) {
      Vec3 var3 = var2.getCenter();
      double var4 = var1.x - var3.x;
      double var6 = var1.z - var3.z;
      Direction var8 = Math.abs(var4) >= Math.abs(var6) ? (var4 >= 0.0 ? Direction.EAST : Direction.WEST) : (var6 >= 0.0 ? Direction.SOUTH : Direction.NORTH);
      Direction[] var9 = new Direction[]{var8, var8.getClockWise(), var8.getCounterClockWise(), var8.getOpposite(), Direction.DOWN, Direction.UP};
      double var10 = (double)(this.s.p() * this.s.p());

      for (Direction var15 : var9) {
         BlockPos var16 = var2.relative(var15.getOpposite());
         BlockState var17 = b.level.getBlockState(var16);
         if (!var17.canBeReplaced() && !var17.getShape(b.level, var16).isEmpty() && !(var1.distanceToSqr(var16.getCenter()) > var10)) {
            Vec3 var18 = var16.getCenter().add((double)var15.getStepX() * 0.5, (double)var15.getStepY() * 0.5, (double)var15.getStepZ() * 0.5);
            BlockHitResult var19 = new BlockHitResult(var18, var15, var16, false);
            Vec3 var20 = var18.subtract(var1);
            double var21 = Math.sqrt(var20.x * var20.x + var20.z * var20.z);
            float var23 = (float)(Math.toDegrees(Math.atan2(var20.z, var20.x)) - 90.0);
            float var24 = (float)(-Math.toDegrees(Math.atan2(var20.y, var21)));
            return new d5(var19, var23, var24);
         }
      }

      return null;
   }

   @Override
   public void f() {
      this.u = null;
      this.w = -1;
      this.x = 0L;
   }
}
