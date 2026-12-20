package a;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Helper",
   c = "Handles auxiliary water, lava, and fire actions",
   d = ModuleCategory.MISC
)
public class HelperModule extends Module {
   private static final float m = 4.5F;
   private static final double o = 20.25;
   private static final int p = (int)Math.ceil(4.5);
   private static final int q = 6;
   private static final int r = 8;
   private static final int s = 1;
   private static final int t = 4;
   private static final float u = 0.01F;
   private static final Direction[] v = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.UP, Direction.DOWN};
   private final cl__636c w = cI__6349.a(this, "Auto Extinguish").a(true).a().c();
   private final cl__636c x = cI__6349.a(this, "Retrieve Placed Water").a(true).a().c();
   private final cl__636c y = cI__6349.a(this, "Collect Water").a(true).a().c();
   private final cl__636c z = cI__6349.a(this, "Block Lava").a(true).a().c();
   private final cl__636c A = cI__6349.a(this, "Anti Fire").a(true).a().c();
   public bh__6268 B;
   private h__68 C = h__68.NONE;
   private InteractionHand D = InteractionHand.MAIN_HAND;
   private int E = -1;
   private int F = -1;
   private int G;
   private int H;
   private int I;
   private int J;
   private int K;
   private int L;
   private boolean M;
   private BlockPos N;
   private BlockPos O;
   private Direction P = Direction.UP;
   private BlockHitResult Q;

   @Override
   public void e() {
      this.J();
   }

   @Override
   public void f() {
      this.J();
   }

   public boolean c() {
      return this.B != null || this.C != h__68.NONE;
   }

   public void a(BlockPos var1) {
      if (this.m() && this.x.l() && var1 != null) {
         this.N = var1;
         this.H = Math.max(this.H, 1);
      }
   }

   @b(0)
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null) {
         if (this.M && !b.player.isUsingItem()) {
            this.I();
         }

         if (b.level != null && b.screen == null && !b.player.isFallFlying() && !b.player.isUsingItem()) {
            this.G();
            if (!this.x.l()) {
               this.N = null;
            }

            if (this.F()) {
               if (this.C != h__68.NONE) {
                  this.c(0);
               }
            } else if (this.C == h__68.NONE) {
               if (this.B != null) {
                  this.B = null;
               }

               if (this.H == 0) {
                  this.q();
               }
            } else {
               this.r();
            }
         } else {
            this.c(0);
         }
      }
   }

   @b
   public void a(X__58 var1) {
      if (b.player == null || !b.player.isUsingItem()) {
         if (this.c()) {
            var1.a(true);
         }
      }
   }

   private void q() {
      BlockPos var6;
      cZ__635a var7;
      if (!this.D() || (var7 = this.c(Items.WATER_BUCKET)) == null || (var6 = this.w()) == null || !this.a(var6, var7)) {
         if (this.x.l() && this.N != null) {
            if (!this.c(this.N)) {
               this.N = null;
            } else {
               cZ__635a var5;
               if (this.E() && (var5 = this.c(Items.BUCKET)) != null && this.b(this.N, var5)) {
                  return;
               }
            }
         }

         ca__6361 var3;
         cZ__635a var4;
         if (!this.z.l() || this.K != 0 || !this.E() || (var4 = this.B()) == null || (var3 = this.y()) == null || !this.a(var3, var4)) {
            b_ var2;
            if (!this.A.l() || this.L != 0 || !this.E() || (var2 = this.z()) == null || !this.a(var2)) {
               BlockPos var1;
               cZ__635a var8;
               if (this.y.l() && this.I == 0 && this.N == null && this.E() && !this.C() && (var8 = this.c(Items.BUCKET)) != null && (var1 = this.x()) != null) {
                  this.b(var1, var8);
               }
            }
         }
      }
   }

   private void r() {
      if (this.G > 0) {
         this.G--;
      }

      if (!this.s()) {
         if (this.G <= 0) {
            this.c(this.a(this.C));
         }
      } else if (!this.u()) {
         this.c(1);
      } else if (!this.t()) {
         this.c(this.a(this.C));
      } else {
         boolean var1 = this.v();
         this.b(var1);
      }
   }

   private boolean s() {
      bh__6268 var1 = this.B;
      return var1 != null && cP__6350.g ? this.a(cP__6350.c, var1) && this.a(cP__6350.d, var1) : false;
   }

   private boolean a(bh__6268 var1, bh__6268 var2) {
      return var1 != null && var2 != null && Math.abs(var1.a - var2.a) <= 0.01F && Math.abs(var1.b - var2.b) <= 0.01F;
   }

   private boolean t() {
      bh__6268 var1 = cP__6350.c;
      if (var1 != null && this.O != null) {
         return switch (this.C) {
            case PLACE_WATER -> this.a(this.O, Direction.UP) && b.level.isEmptyBlock(this.O.above()) && this.a(var1, this.O, Direction.UP, Fluid.NONE);
            case PICKUP_WATER -> this.c(this.O) && this.a(var1, this.O, Fluid.SOURCE_ONLY);
            case PLACE_BLOCK -> this.Q != null
            && this.d(this.O)
            && this.a(this.Q.getBlockPos(), this.Q.getDirection())
            && this.a(var1, this.Q.getBlockPos(), this.Q.getDirection(), Fluid.NONE);
            case BREAK_FIRE -> this.e(this.O) && this.a(var1, this.O, Fluid.NONE);
            default -> false;
         };
      } else {
         return false;
      }
   }

   private boolean u() {
      ItemStack var1 = this.A();

      return switch (this.C) {
         case PLACE_WATER -> var1.getItem() == Items.WATER_BUCKET;
         case PICKUP_WATER -> var1.getItem() == Items.BUCKET;
         case PLACE_BLOCK -> this.a(var1);
         case BREAK_FIRE -> true;
         default -> false;
      };
   }

   private boolean v() {
      if (b.gameMode == null) {
         return false;
      } else if (b.player == null) {
         return false;
      } else {
         float var1 = cP__6350.c == null ? b.player.getYRot() : cP__6350.c.a;
         float var2 = cP__6350.c == null ? b.player.getXRot() : cP__6350.c.b;
         float var3 = b.player.getYRot();
         float var4 = b.player.getXRot();
         boolean var5 = false;

         try {
            b.player.setYRot(var1);
            b.player.setXRot(var2);
            switch (this.C) {
               case PLACE_WATER:
               case PICKUP_WATER:
                  InteractionResult var16 = dT__6454.b(b.gameMode, b.player, this.D);
                  var5 = a(var16);
                  if (var5) {
                     b.player.swing(this.D);
                     return var5;
                  }

                  return var5;
               case PLACE_BLOCK:
                  InteractionResult var15 = dT__6454.b(b.gameMode, b.player, this.D, this.Q);
                  var5 = a(var15);
                  if (var5) {
                     b.player.swing(this.D);
                     return var5;
                  }

                  return var5;
               case BREAK_FIRE:
                  b.gameMode.startDestroyBlock(this.O, Direction.UP);
                  b.player.swing(InteractionHand.MAIN_HAND);
                  return true;
               default:
                  return var5;
            }
         } finally {
            b.player.setYRot(var3);
            b.player.setXRot(var4);
         }
      }
   }

   private static boolean a(InteractionResult var0) {
      return var0 != null && var0 != InteractionResult.PASS && var0 != InteractionResult.FAIL;
   }

   private void b(boolean var1) {
      if (!var1) {
         if (this.G <= 0) {
            this.c(this.a(this.C));
         }
      } else {
         switch (this.C) {
            case PLACE_WATER:
               if (this.A().getItem() == Items.BUCKET) {
                  this.J = 8;
                  if (this.x.l() && this.O != null) {
                     this.N = this.O.above();
                  }
               } else {
                  this.J = 1;
               }

               this.H();
               break;
            case PICKUP_WATER:
               if (this.A().getItem() == Items.WATER_BUCKET) {
                  this.f(this.O);
                  this.I = 8;
               } else {
                  this.I = 1;
               }

               this.H();
               break;
            case PLACE_BLOCK:
               this.K = 1;
               this.H();
               break;
            case BREAK_FIRE:
               this.L = 1;
               this.H();
               break;
            default:
               this.H();
         }

         this.H = Math.max(this.H, 1);
      }
   }

   private BlockPos w() {
      BlockPos var2 = BlockPos.containing(b.player.getX(), b.player.getY(), b.player.getZ());

      for (BlockPos var6 : new BlockPos[]{var2.below(), var2.below(2), var2.below(3)}) {
         bh__6268 var7;
         if (this.a(var6, Direction.UP)
            && b.level.isEmptyBlock(var6.above())
            && (var7 = this.a(ScaffoldModule.b(var6, Direction.UP))) != null
            && this.a(var7, var6, Direction.UP, Fluid.NONE)) {
            return var6;
         }
      }

      return null;
   }

   private BlockPos x() {
      BlockPos var1 = BlockPos.containing(b.player.getX(), b.player.getY(), b.player.getZ());
      BlockPos var2 = null;
      double var3 = Double.MAX_VALUE;
      Vec3 var5 = b.player.getEyePosition(1.0F);

      for (int var6 = -2; var6 <= 2; var6++) {
         for (int var7 = -p; var7 <= p; var7++) {
            for (int var8 = -p; var8 <= p; var8++) {
               BlockPos var12 = var1.offset(var7, var6, var8);
               bh__6268 var9;
               double var10;
               if (this.c(var12)
                  && b.level.isEmptyBlock(var12.above())
                  && !((var10 = var5.distanceToSqr(g(var12))) > 20.25)
                  && !(var10 >= var3)
                  && (var9 = this.a(ScaffoldModule.b(var12, Direction.UP))) != null
                  && this.a(var9, var12, Fluid.SOURCE_ONLY)) {
                  var3 = var10;
                  var2 = var12;
               }
            }
         }
      }

      return var2;
   }

   private ca__6361 y() {
      BlockPos var1 = BlockPos.containing(b.player.getX(), b.player.getY(), b.player.getZ());
      ca__6361 var2 = null;
      double var3 = Double.MAX_VALUE;
      Vec3 var5 = b.player.getEyePosition(1.0F);

      for (int var6 = -p; var6 <= p; var6++) {
         for (int var7 = -p; var7 <= p; var7++) {
            for (int var8 = -p; var8 <= p; var8++) {
               BlockPos var12 = var1.offset(var7, var6, var8);
               ca__6361 var9;
               double var10;
               if (this.d(var12) && !((var10 = var5.distanceToSqr(g(var12))) > 20.25) && !(var10 >= var3) && (var9 = this.b(var12)) != null) {
                  var3 = var10;
                  var2 = var9;
               }
            }
         }
      }

      return var2;
   }

   private ca__6361 b(BlockPos var1) {
      for (Direction var5 : v) {
         BlockPos var8 = var1.relative(var5);
         Direction var7;
         if (this.a(var8, var7 = var5.getOpposite())) {
            Vec3 var9 = ScaffoldModule.b(var8, var7);
            double var10 = b.player.getEyePosition(1.0F).distanceToSqr(var9);
            bh__6268 var6;
            if (!(var10 > 20.25) && (var6 = this.a(var9)) != null && this.a(var6, var8, var7, Fluid.NONE)) {
               return new ca__6361(var1, new BlockHitResult(var9, var7, var8, false), var6);
            }
         }
      }

      return null;
   }

   private b_ z() {
      BlockPos var1 = BlockPos.containing(b.player.getX(), b.player.getY(), b.player.getZ());
      b_ var2 = null;
      double var3 = Double.MAX_VALUE;
      Vec3 var5 = b.player.getEyePosition(1.0F);

      for (int var6 = -p; var6 <= p; var6++) {
         for (int var7 = -p; var7 <= p; var7++) {
            for (int var8 = -p; var8 <= p; var8++) {
               BlockPos var13 = var1.offset(var7, var6, var8);
               bh__6268 var9;
               Vec3 var10;
               double var11;
               if (this.e(var13)
                  && !((var11 = var5.distanceToSqr(var10 = g(var13))) > 20.25)
                  && !(var11 >= var3)
                  && (var9 = this.a(var10)) != null
                  && this.a(var9, var13, Fluid.NONE)) {
                  var3 = var11;
                  var2 = new b_(var13, var9);
               }
            }
         }
      }

      return var2;
   }

   private boolean a(BlockPos var1, cZ__635a var2) {
      if (this.a(var1, Direction.UP) && b.level.isEmptyBlock(var1.above())) {
         bh__6268 var3 = this.a(ScaffoldModule.b(var1, Direction.UP));
         if (var3 == null || !this.a(var3, var1, Direction.UP, Fluid.NONE)) {
            return false;
         } else if (!this.a(var2)) {
            return false;
         } else {
            this.D = var2.a;
            this.F = var2.a == InteractionHand.MAIN_HAND ? var2.b : -1;
            this.O = var1;
            this.P = Direction.UP;
            this.Q = null;
            this.C = h__68.PLACE_WATER;
            this.B = var3;
            this.G = 6;
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean b(BlockPos var1, cZ__635a var2) {
      if (!this.c(var1)) {
         return false;
      } else {
         bh__6268 var3 = this.a(ScaffoldModule.b(var1, Direction.UP));
         if (var3 == null || !this.a(var3, var1, Fluid.SOURCE_ONLY)) {
            return false;
         } else if (!this.a(var2)) {
            return false;
         } else {
            this.D = var2.a;
            this.F = var2.a == InteractionHand.MAIN_HAND ? var2.b : -1;
            this.O = var1;
            this.P = Direction.UP;
            this.Q = null;
            this.C = h__68.PICKUP_WATER;
            this.B = var3;
            this.G = 6;
            return true;
         }
      }
   }

   private boolean a(ca__6361 var1, cZ__635a var2) {
      if (var1 == null || !this.d(var1.a)) {
         return false;
      } else if (!this.a(var2)) {
         return false;
      } else {
         this.D = var2.a;
         this.F = var2.a == InteractionHand.MAIN_HAND ? var2.b : -1;
         this.O = var1.a;
         this.P = var1.b.getDirection();
         this.Q = var1.b;
         this.C = h__68.PLACE_BLOCK;
         this.B = var1.c;
         this.G = 6;
         return true;
      }
   }

   private boolean a(b_ var1) {
      if (var1 != null && this.e(var1.a)) {
         this.D = InteractionHand.MAIN_HAND;
         this.F = -1;
         this.O = var1.a;
         this.P = Direction.UP;
         this.Q = null;
         this.C = h__68.BREAK_FIRE;
         this.B = var1.b;
         this.G = 6;
         return true;
      } else {
         return false;
      }
   }

   private BlockHitResult a(bh__6268 var1, double var2, Fluid var4) {
      if (b.player != null && b.level != null && var1 != null) {
         Vec3 var6 = b.player.getEyePosition(1.0F);
         Vec3 var7 = c1.a(var1);
         Vec3 var8 = var6.add(var7.x * var2, var7.y * var2, var7.z * var2);
         BlockHitResult var9 = b.level.clip(new ClipContext(var6, var8, Block.OUTLINE, var4, b.player));
         return var9 instanceof BlockHitResult ? var9 : null;
      } else {
         return null;
      }
   }

   private boolean a(bh__6268 var1, BlockPos var2, Direction var3, Fluid var4) {
      BlockHitResult var5 = this.a(var1, 4.5, var4);
      return var5 != null && var5.getBlockPos().equals(var2) && var5.getDirection() == var3;
   }

   private boolean a(bh__6268 var1, BlockPos var2, Fluid var3) {
      BlockHitResult var4 = this.a(var1, 4.5, var3);
      return var4 != null && var4.getBlockPos().equals(var2);
   }

   private bh__6268 a(Vec3 var1) {
      if (b.player != null && var1 != null) {
         Vec3 var2 = b.player.getEyePosition(1.0F);
         return var2.distanceToSqr(var1) > 20.25 ? null : dG__6447.a(var2, var1).a();
      } else {
         return null;
      }
   }

   private boolean a(BlockPos var1, Direction var2) {
      if (b.level != null && var1 != null) {
         BlockState var3 = b.level.getBlockState(var1);
         if (var3.isAir()) {
            return false;
         } else if (a(var3.getBlock())) {
            return false;
         } else {
            return b.level.getFluidState(var1).getType() != Fluids.EMPTY ? false : var3.entityCanStandOnFace(b.level, var1, b.player, var2);
         }
      } else {
         return false;
      }
   }

   private static boolean a(net.minecraft.world.level.block.Block var0) {
      return var0 == Blocks.CHEST
         || var0 == Blocks.TRAPPED_CHEST
         || var0 == Blocks.ENDER_CHEST
         || var0 == Blocks.FURNACE
         || var0 == Blocks.CRAFTING_TABLE
         || var0 == Blocks.ANVIL
         || var0 == Blocks.ENCHANTING_TABLE
         || var0 == Blocks.BARREL
         || var0 == Blocks.HOPPER
         || var0 == Blocks.DISPENSER
         || var0 == Blocks.DROPPER
         || var0 == Blocks.CHISELED_BOOKSHELF;
   }

   private boolean c(BlockPos var1) {
      if (b.level != null && var1 != null) {
         FluidState var2 = b.level.getFluidState(var1);
         return var2.getType() == Fluids.WATER && var2.isSource();
      } else {
         return false;
      }
   }

   private boolean d(BlockPos var1) {
      if (b.level != null && var1 != null) {
         FluidState var2 = b.level.getFluidState(var1);
         return var2.getType() == Fluids.LAVA && var2.isSource();
      } else {
         return false;
      }
   }

   private boolean e(BlockPos var1) {
      if (b.level != null && var1 != null) {
         net.minecraft.world.level.block.Block var2 = b.level.getBlockState(var1).getBlock();
         return var2 == Blocks.FIRE || var2 == Blocks.SOUL_FIRE;
      } else {
         return false;
      }
   }

   private boolean a(cZ__635a var1) {
      if (b.player == null || var1 == null) {
         return false;
      } else if (b.player.isUsingItem()) {
         return false;
      } else if (var1.a == InteractionHand.OFF_HAND) {
         return true;
      } else if (var1.b >= 0 && var1.b <= 8) {
         if (this.E == -1) {
            this.E = b.player.getInventory().getSelectedSlot();
         }

         dT__6454.b(b.player.getInventory(), var1.b);
         return true;
      } else {
         return false;
      }
   }

   private ItemStack A() {
      if (b.player == null) {
         return ItemStack.EMPTY;
      } else if (this.D == InteractionHand.OFF_HAND) {
         return b.player.getOffhandItem();
      } else {
         return this.F < 0 ? ItemStack.EMPTY : b.player.getInventory().getItem(this.F);
      }
   }

   private int a(Item var1) {
      if (b.player == null) {
         return -1;
      } else {
         for (int var2 = 0; var2 < 9; var2++) {
            ItemStack var3 = b.player.getInventory().getItem(var2);
            if (!var3.isEmpty() && var3.getItem() == var1) {
               return var2;
            }
         }

         return -1;
      }
   }

   private boolean b(Item var1) {
      if (b.player == null) {
         return false;
      } else {
         ItemStack var2 = b.player.getOffhandItem();
         return !var2.isEmpty() && var2.getItem() == var1;
      }
   }

   private cZ__635a c(Item var1) {
      if (this.b(var1)) {
         return new cZ__635a(InteractionHand.OFF_HAND, -1);
      } else {
         int var2 = this.a(var1);
         return var2 == -1 ? null : new cZ__635a(InteractionHand.MAIN_HAND, var2);
      }
   }

   private cZ__635a B() {
      if (b.player == null) {
         return null;
      } else if (this.a(b.player.getOffhandItem())) {
         return new cZ__635a(InteractionHand.OFF_HAND, -1);
      } else {
         int var1 = b.player.getInventory().getSelectedSlot();
         if (this.a(b.player.getInventory().getItem(var1))) {
            return new cZ__635a(InteractionHand.MAIN_HAND, var1);
         } else {
            for (int var2 = 0; var2 < 9; var2++) {
               if (var2 != var1 && this.a(b.player.getInventory().getItem(var2))) {
                  return new cZ__635a(InteractionHand.MAIN_HAND, var2);
               }
            }

            return null;
         }
      }
   }

   private boolean a(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && var1.getItem() instanceof BlockItem && ScaffoldModule.a(var1);
   }

   private boolean C() {
      return this.b(Items.WATER_BUCKET) || this.a(Items.WATER_BUCKET) != -1;
   }

   private boolean D() {
      return this.w.l() && this.J == 0 && b.player.fallDistance <= 0.5 && b.player.isOnFire() && !b.player.isInWater();
   }

   private boolean E() {
      return this.H == 0 && b.player.fallDistance <= 0.5;
   }

   private boolean F() {
      AutoMLGModule var1 = (AutoMLGModule)NavenClient.b().h().a(AutoMLGModule.class);
      return var1 != null && var1.m() && var1.o;
   }

   private void G() {
      if (this.H > 0) {
         this.H--;
      }

      if (this.I > 0) {
         this.I--;
      }

      if (this.J > 0) {
         this.J--;
      }

      if (this.K > 0) {
         this.K--;
      }

      if (this.L > 0) {
         this.L--;
      }
   }

   private int a(h__68 var1) {
      return switch (var1) {
         case PLACE_WATER, PICKUP_WATER -> 8;
         case PLACE_BLOCK, BREAK_FIRE -> 4;
         default -> 1;
      };
   }

   private void c(int var1) {
      h__68 var2 = this.C;
      this.H();
      switch (var2) {
         case PLACE_WATER:
            this.J = Math.max(this.J, var1);
            break;
         case PICKUP_WATER:
            this.I = Math.max(this.I, var1);
            break;
         case PLACE_BLOCK:
            this.K = Math.max(this.K, var1);
            break;
         case BREAK_FIRE:
            this.L = Math.max(this.L, var1);
      }
   }

   private void H() {
      this.B = null;
      this.C = h__68.NONE;
      this.D = InteractionHand.MAIN_HAND;
      this.F = -1;
      this.G = 0;
      this.O = null;
      this.P = Direction.UP;
      this.Q = null;
      this.I();
   }

   private void I() {
      if (b.player == null || this.E == -1) {
         this.M = false;
      } else if (b.player.isUsingItem()) {
         this.M = true;
      } else {
         dT__6454.b(b.player.getInventory(), this.E);
         this.E = -1;
         this.M = false;
      }
   }

   private void f(BlockPos var1) {
      if (var1 != null && var1.equals(this.N)) {
         this.N = null;
      }
   }

   private void J() {
      this.N = null;
      this.H = 0;
      this.I = 0;
      this.J = 0;
      this.K = 0;
      this.L = 0;
      this.H();
   }

   private static Vec3 g(BlockPos var0) {
      return new Vec3((double)var0.getX() + 0.5, (double)var0.getY() + 0.5, (double)var0.getZ() + 0.5);
   }
}
