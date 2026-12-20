package a;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Eagle",
   c = "在方块边缘自动潜行，避免搭路时摔落",
   d = ModuleCategory.MOVEMENT
)
public class EagleModule extends Module {
   public final cm__636d m = cI__6349.a(this, "Min Sneak Hold Time").b(0.0F).c(1500.0F).a(0.0F).d(50.0F).a().d();
   public final cl__636c o = cI__6349.a(this, "Only Blocks").a(false).a().c();
   public final cl__636c p = cI__6349.a(this, "Only Looking Down").a(false).a(this::a).a().c();
   public final cl__636c q = cI__6349.a(this, "Only While Sneaking").a(false).a().c();
   private boolean r;
   private boolean s;
   private boolean t;
   private boolean u;

   @Override
   public void e() {
      this.c();
      if (this.p.l() && !this.v()) {
         this.r();
      } else {
         if (this.o.l() && !this.u()) {
            this.r();
         }
      }
   }

   @Override
   public void f() {
      this.r = false;
      this.r();
      this.s = false;
   }

   @b
   public void a(df__6466 var1) {
      this.c();
   }

   @b(0)
   public void a(O__4f var1) {
      if (b.options != null && var1.c() == b.options.keyShift.getKey().getValue()) {
         if (var1.e()) {
            this.t = true;
            if (!this.q.l() && this.o.l() && this.u()) {
               this.r = true;
               var1.a(true);
            }
         } else {
            this.t = false;
            if (!this.q()) {
               this.r();
            }
         }
      }
   }

   @b
   public void a(cz__637a var1) {
      boolean var2 = var1.d();
      if (this.r || var2) {
         if (!this.s() || b.screen != null || !b.isWindowActive() || this.q.l() && !this.t) {
            if (this.r || this.s) {
               var1.b(false);
            }
         } else {
            var1.b(true);
         }
      }

      this.u = var1.d();
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE) {
         if (this.s() && b.screen == null && b.isWindowActive()) {
            if (this.o.l() && !this.u()) {
               this.r();
            } else if (b.options.keyJump.isDown()) {
               this.r();
            } else if (this.q.l() && !this.t) {
               this.r();
            } else if (b.options.keyShift.isDown() && !this.q.l()) {
               this.r();
            } else if (b.player.isSprinting()) {
               this.r();
            } else if (b.player.onGround() && this.t()) {
               this.s = this.r;
               this.r = true;
            } else {
               this.r();
            }
         } else {
            if (this.r) {
               this.r();
            }
         }
      }
   }

   private void c() {
      this.r = false;
      this.s = false;
      this.t = false;
      this.u = false;
   }

   private boolean q() {
      return this.r || this.s;
   }

   private void r() {
      if (this.s && b.options != null && !b.options.keyShift.isDown()) {
         b.options.keyShift.setDown(false);
      }

      this.r = false;
      this.s = false;
   }

   private boolean s() {
      return b.player != null && b.level != null;
   }

   private boolean t() {
      if (!this.s()) {
         return false;
      } else {
         BlockPos var1 = BlockPos.containing(b.player.getX(), b.player.getY() - 0.5, b.player.getZ());
         return b.level.getBlockState(var1).isAir();
      }
   }

   private boolean u() {
      if (!this.s()) {
         return false;
      } else {
         int var1 = (int)Math.floor(b.player.getX());
         int var2 = (int)Math.floor(b.player.getZ());
         int var3 = ((int)Math.floor(b.player.getY()) >> 4) * 16;
         if (!b.level.hasChunkAt(new BlockPos(var1, var3, var2))) {
            return false;
         } else {
            for (int var4 = var3; var4 < var3 + 16; var4++) {
               if (!b.level.getBlockState(new BlockPos(var1, var4, var2)).isAir()) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   private boolean v() {
      if (!this.s()) {
         return false;
      } else {
         Vec3 var1 = b.player.getEyePosition();

         for (double var2 = 0.0; var2 <= 8.0; var2 += 0.01) {
            BlockPos var4 = BlockPos.containing(var1.x, var1.y - var2, var1.z);
            if (!b.level.hasChunkAt(var4)) {
               return false;
            }

            BlockState var5 = b.level.getBlockState(var4);
            if (!var5.isAir() && var5.getBlock() != Blocks.WATER && var5.getBlock() != Blocks.LAVA) {
               return true;
            }
         }

         return false;
      }
   }

   private void a(ci__6369 var1) {
      if (!var1.c().l()) {
         this.r();
      }
   }
}
