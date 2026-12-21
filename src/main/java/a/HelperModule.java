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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Helper",
   description = "Handles auxiliary water, lava, and fire actions",
   category = ModuleCategory.MISC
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
   private final BooleanValue settingAutoExtinguish = ValueBuilder.create(this, "Auto Extinguish").defaultValue(true).build().asBoolean();
   private final BooleanValue settingRetrievePlacedWater = ValueBuilder.create(this, "Retrieve Placed Water").defaultValue(true).build().asBoolean();
   private final BooleanValue settingCollectWater = ValueBuilder.create(this, "Collect Water").defaultValue(true).build().asBoolean();
   private final BooleanValue settingBlockLava = ValueBuilder.create(this, "Block Lava").defaultValue(true).build().asBoolean();
   private final BooleanValue settingAntiFire = ValueBuilder.create(this, "Anti Fire").defaultValue(true).build().asBoolean();
   public ClientVector2 screenPosition;
   private HelperAction C = HelperAction.NONE;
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
   public void onEnable() {
      this.J();
   }

   @Override
   public void onDisable() {
      this.J();
   }

   public boolean c() {
      return this.screenPosition != null || this.C != HelperAction.NONE;
   }

   public void a(BlockPos paramBlockPos) {
      if (this.isEnabled() && this.settingRetrievePlacedWater.getValue() && paramBlockPos != null) {
         this.N = paramBlockPos;
         this.H = Math.max(this.H, 1);
      }
   }

   @Subscribe(0)
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null) {
         if (this.M && !minecraft.player.isUsingItem()) {
            this.I();
         }

         if (minecraft.level != null && minecraft.screen == null && !minecraft.player.isFallFlying() && !minecraft.player.isUsingItem()) {
            this.G();
            if (!this.settingRetrievePlacedWater.getValue()) {
               this.N = null;
            }

            if (this.F()) {
               if (this.C != HelperAction.NONE) {
                  this.c(0);
               }
            } else if (this.C == HelperAction.NONE) {
               if (this.screenPosition != null) {
                  this.screenPosition = null;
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

   @Subscribe
   public void onClick(ClickEvent paramClickEvent) {
      if (minecraft.player == null || !minecraft.player.isUsingItem()) {
         if (this.c()) {
            paramClickEvent.setCancelled(true);
         }
      }
   }

   private void q() {
      BlockPos localBlockPos;
      HandSlotSelection localHandSlotSelection;
      if (!this.D() || (localHandSlotSelection = this.c(Items.WATER_BUCKET)) == null || (localBlockPos = this.w()) == null || !this.a(localBlockPos, localHandSlotSelection)) {
         if (this.settingRetrievePlacedWater.getValue() && this.N != null) {
            if (!this.c(this.N)) {
               this.N = null;
            } else {
               HandSlotSelection localHandSlotSelection2;
               if (this.E() && (localHandSlotSelection2 = this.c(Items.BUCKET)) != null && this.b(this.N, localHandSlotSelection2)) {
                  return;
               }
            }
         }

         BlockPlacementTarget localBlockPlacementTarget;
         HandSlotSelection localHandSlotSelection3;
         if (!this.settingBlockLava.getValue() || this.K != 0 || !this.E() || (localHandSlotSelection3 = this.B()) == null || (localBlockPlacementTarget = this.y()) == null || !this.a(localBlockPlacementTarget, localHandSlotSelection3)) {
            BlockRotationTarget localBlockRotationTarget;
            if (!this.settingAntiFire.getValue() || this.L != 0 || !this.E() || (localBlockRotationTarget = this.z()) == null || !this.a(localBlockRotationTarget)) {
               BlockPos localBlockPos2;
               HandSlotSelection localHandSlotSelection4;
               if (this.settingCollectWater.getValue() && this.I == 0 && this.N == null && this.E() && !this.C() && (localHandSlotSelection4 = this.c(Items.BUCKET)) != null && (localBlockPos2 = this.x()) != null) {
                  this.b(localBlockPos2, localHandSlotSelection4);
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
         boolean localBoolean = this.v();
         this.b(localBoolean);
      }
   }

   private boolean s() {
      ClientVector2 localClientVector2 = this.screenPosition;
      return localClientVector2 != null && RotationManager.g ? this.a(RotationManager.c, localClientVector2) && this.a(RotationManager.d, localClientVector2) : false;
   }

   private boolean a(ClientVector2 paramClientVector2, ClientVector2 paramClientVector22) {
      return paramClientVector2 != null && paramClientVector22 != null && Math.abs(paramClientVector2.x - paramClientVector22.x) <= 0.01F && Math.abs(paramClientVector2.y - paramClientVector22.y) <= 0.01F;
   }

   private boolean t() {
      ClientVector2 localClientVector2 = RotationManager.c;
      if (localClientVector2 != null && this.O != null) {
         return switch (this.C) {
            case PLACE_WATER -> this.a(this.O, Direction.UP) && minecraft.level.isEmptyBlock(this.O.above()) && this.a(localClientVector2, this.O, Direction.UP, Fluid.NONE);
            case PICKUP_WATER -> this.c(this.O) && this.a(localClientVector2, this.O, Fluid.SOURCE_ONLY);
            case PLACE_BLOCK -> this.Q != null
            && this.d(this.O)
            && this.a(this.Q.getBlockPos(), this.Q.getDirection())
            && this.a(localClientVector2, this.Q.getBlockPos(), this.Q.getDirection(), Fluid.NONE);
            case BREAK_FIRE -> this.e(this.O) && this.a(localClientVector2, this.O, Fluid.NONE);
            default -> false;
         };
      } else {
         return false;
      }
   }

   private boolean u() {
      ItemStack localItemStack = this.A();

      return switch (this.C) {
         case PLACE_WATER -> localItemStack.getItem() == Items.WATER_BUCKET;
         case PICKUP_WATER -> localItemStack.getItem() == Items.BUCKET;
         case PLACE_BLOCK -> this.a(localItemStack);
         case BREAK_FIRE -> true;
         default -> false;
      };
   }

   private boolean v() {
      if (minecraft.gameMode == null) {
         return false;
      } else if (minecraft.player == null) {
         return false;
      } else {
         float localFloat = RotationManager.c == null ? minecraft.player.getYRot() : RotationManager.c.x;
         float localFloat2 = RotationManager.c == null ? minecraft.player.getXRot() : RotationManager.c.y;
         float localFloat3 = minecraft.player.getYRot();
         float localFloat4 = minecraft.player.getXRot();
         boolean localBoolean = false;

         try {
            minecraft.player.setYRot(localFloat);
            minecraft.player.setXRot(localFloat2);
            switch (this.C) {
               case PLACE_WATER:
               case PICKUP_WATER:
                  InteractionResult localInteractionResult = InteractionUtils.b(minecraft.gameMode, minecraft.player, this.D);
                  localBoolean = a(localInteractionResult);
                  if (localBoolean) {
                     minecraft.player.swing(this.D);
                     return localBoolean;
                  }

                  return localBoolean;
               case PLACE_BLOCK:
                  InteractionResult localInteractionResult2 = InteractionUtils.b(minecraft.gameMode, minecraft.player, this.D, this.Q);
                  localBoolean = a(localInteractionResult2);
                  if (localBoolean) {
                     minecraft.player.swing(this.D);
                     return localBoolean;
                  }

                  return localBoolean;
               case BREAK_FIRE:
                  minecraft.gameMode.startDestroyBlock(this.O, Direction.UP);
                  minecraft.player.swing(InteractionHand.MAIN_HAND);
                  return true;
               default:
                  return localBoolean;
            }
         } finally {
            minecraft.player.setYRot(localFloat3);
            minecraft.player.setXRot(localFloat4);
         }
      }
   }

   private static boolean a(InteractionResult paramInteractionResult) {
      return paramInteractionResult != null && paramInteractionResult != InteractionResult.PASS && paramInteractionResult != InteractionResult.FAIL;
   }

   private void b(boolean paramBoolean) {
      if (!paramBoolean) {
         if (this.G <= 0) {
            this.c(this.a(this.C));
         }
      } else {
         switch (this.C) {
            case PLACE_WATER:
               if (this.A().getItem() == Items.BUCKET) {
                  this.J = 8;
                  if (this.settingRetrievePlacedWater.getValue() && this.O != null) {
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
      BlockPos localBlockPos = BlockPos.containing(minecraft.player.getX(), minecraft.player.getY(), minecraft.player.getZ());

      for (BlockPos localBlockPos2 : new BlockPos[]{localBlockPos.below(), localBlockPos.below(2), localBlockPos.below(3)}) {
         ClientVector2 localClientVector2;
         if (this.a(localBlockPos2, Direction.UP)
            && minecraft.level.isEmptyBlock(localBlockPos2.above())
            && (localClientVector2 = this.a(ScaffoldModule.b(localBlockPos2, Direction.UP))) != null
            && this.a(localClientVector2, localBlockPos2, Direction.UP, Fluid.NONE)) {
            return localBlockPos2;
         }
      }

      return null;
   }

   private BlockPos x() {
      BlockPos localBlockPos = BlockPos.containing(minecraft.player.getX(), minecraft.player.getY(), minecraft.player.getZ());
      BlockPos localBlockPos2 = null;
      double localDouble = Double.MAX_VALUE;
      Vec3 localVec3 = minecraft.player.getEyePosition(1.0F);

      for (int index = -2; index <= 2; index++) {
         for (int index2 = -p; index2 <= p; index2++) {
            for (int index3 = -p; index3 <= p; index3++) {
               BlockPos localBlockPos3 = localBlockPos.offset(index2, index, index3);
               ClientVector2 localClientVector2;
               double localDouble2;
               if (this.c(localBlockPos3)
                  && minecraft.level.isEmptyBlock(localBlockPos3.above())
                  && !((localDouble2 = localVec3.distanceToSqr(g(localBlockPos3))) > 20.25)
                  && !(localDouble2 >= localDouble)
                  && (localClientVector2 = this.a(ScaffoldModule.b(localBlockPos3, Direction.UP))) != null
                  && this.a(localClientVector2, localBlockPos3, Fluid.SOURCE_ONLY)) {
                  localDouble = localDouble2;
                  localBlockPos2 = localBlockPos3;
               }
            }
         }
      }

      return localBlockPos2;
   }

   private BlockPlacementTarget y() {
      BlockPos localBlockPos = BlockPos.containing(minecraft.player.getX(), minecraft.player.getY(), minecraft.player.getZ());
      BlockPlacementTarget localBlockPlacementTarget = null;
      double localDouble = Double.MAX_VALUE;
      Vec3 localVec3 = minecraft.player.getEyePosition(1.0F);

      for (int index = -p; index <= p; index++) {
         for (int index2 = -p; index2 <= p; index2++) {
            for (int index3 = -p; index3 <= p; index3++) {
               BlockPos localBlockPos2 = localBlockPos.offset(index2, index, index3);
               BlockPlacementTarget localBlockPlacementTarget2;
               double localDouble2;
               if (this.d(localBlockPos2) && !((localDouble2 = localVec3.distanceToSqr(g(localBlockPos2))) > 20.25) && !(localDouble2 >= localDouble) && (localBlockPlacementTarget2 = this.b(localBlockPos2)) != null) {
                  localDouble = localDouble2;
                  localBlockPlacementTarget = localBlockPlacementTarget2;
               }
            }
         }
      }

      return localBlockPlacementTarget;
   }

   private BlockPlacementTarget b(BlockPos paramBlockPos) {
      for (Direction localDirection : v) {
         BlockPos localBlockPos = paramBlockPos.relative(localDirection);
         Direction localDirection2;
         if (this.a(localBlockPos, localDirection2 = localDirection.getOpposite())) {
            Vec3 localVec3 = ScaffoldModule.b(localBlockPos, localDirection2);
            double localDouble = minecraft.player.getEyePosition(1.0F).distanceToSqr(localVec3);
            ClientVector2 localClientVector2;
            if (!(localDouble > 20.25) && (localClientVector2 = this.a(localVec3)) != null && this.a(localClientVector2, localBlockPos, localDirection2, Fluid.NONE)) {
               return new BlockPlacementTarget(paramBlockPos, new BlockHitResult(localVec3, localDirection2, localBlockPos, false), localClientVector2);
            }
         }
      }

      return null;
   }

   private BlockRotationTarget z() {
      BlockPos localBlockPos = BlockPos.containing(minecraft.player.getX(), minecraft.player.getY(), minecraft.player.getZ());
      BlockRotationTarget localBlockRotationTarget = null;
      double localDouble = Double.MAX_VALUE;
      Vec3 localVec3 = minecraft.player.getEyePosition(1.0F);

      for (int index = -p; index <= p; index++) {
         for (int index2 = -p; index2 <= p; index2++) {
            for (int index3 = -p; index3 <= p; index3++) {
               BlockPos localBlockPos2 = localBlockPos.offset(index2, index, index3);
               ClientVector2 localClientVector2;
               Vec3 localVec32;
               double localDouble2;
               if (this.e(localBlockPos2)
                  && !((localDouble2 = localVec3.distanceToSqr(localVec32 = g(localBlockPos2))) > 20.25)
                  && !(localDouble2 >= localDouble)
                  && (localClientVector2 = this.a(localVec32)) != null
                  && this.a(localClientVector2, localBlockPos2, Fluid.NONE)) {
                  localDouble = localDouble2;
                  localBlockRotationTarget = new BlockRotationTarget(localBlockPos2, localClientVector2);
               }
            }
         }
      }

      return localBlockRotationTarget;
   }

   private boolean a(BlockPos paramBlockPos, HandSlotSelection paramHandSlotSelection) {
      if (this.a(paramBlockPos, Direction.UP) && minecraft.level.isEmptyBlock(paramBlockPos.above())) {
         ClientVector2 localClientVector2 = this.a(ScaffoldModule.b(paramBlockPos, Direction.UP));
         if (localClientVector2 == null || !this.a(localClientVector2, paramBlockPos, Direction.UP, Fluid.NONE)) {
            return false;
         } else if (!this.a(paramHandSlotSelection)) {
            return false;
         } else {
            this.D = paramHandSlotSelection.a;
            this.F = paramHandSlotSelection.a == InteractionHand.MAIN_HAND ? paramHandSlotSelection.b : -1;
            this.O = paramBlockPos;
            this.P = Direction.UP;
            this.Q = null;
            this.C = HelperAction.PLACE_WATER;
            this.screenPosition = localClientVector2;
            this.G = 6;
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean b(BlockPos paramBlockPos, HandSlotSelection paramHandSlotSelection) {
      if (!this.c(paramBlockPos)) {
         return false;
      } else {
         ClientVector2 localClientVector2 = this.a(ScaffoldModule.b(paramBlockPos, Direction.UP));
         if (localClientVector2 == null || !this.a(localClientVector2, paramBlockPos, Fluid.SOURCE_ONLY)) {
            return false;
         } else if (!this.a(paramHandSlotSelection)) {
            return false;
         } else {
            this.D = paramHandSlotSelection.a;
            this.F = paramHandSlotSelection.a == InteractionHand.MAIN_HAND ? paramHandSlotSelection.b : -1;
            this.O = paramBlockPos;
            this.P = Direction.UP;
            this.Q = null;
            this.C = HelperAction.PICKUP_WATER;
            this.screenPosition = localClientVector2;
            this.G = 6;
            return true;
         }
      }
   }

   private boolean a(BlockPlacementTarget paramBlockPlacementTarget, HandSlotSelection paramHandSlotSelection) {
      if (paramBlockPlacementTarget == null || !this.d(paramBlockPlacementTarget.a)) {
         return false;
      } else if (!this.a(paramHandSlotSelection)) {
         return false;
      } else {
         this.D = paramHandSlotSelection.a;
         this.F = paramHandSlotSelection.a == InteractionHand.MAIN_HAND ? paramHandSlotSelection.b : -1;
         this.O = paramBlockPlacementTarget.a;
         this.P = paramBlockPlacementTarget.b.getDirection();
         this.Q = paramBlockPlacementTarget.b;
         this.C = HelperAction.PLACE_BLOCK;
         this.screenPosition = paramBlockPlacementTarget.screenPosition;
         this.G = 6;
         return true;
      }
   }

   private boolean a(BlockRotationTarget paramBlockRotationTarget) {
      if (paramBlockRotationTarget != null && this.e(paramBlockRotationTarget.a)) {
         this.D = InteractionHand.MAIN_HAND;
         this.F = -1;
         this.O = paramBlockRotationTarget.a;
         this.P = Direction.UP;
         this.Q = null;
         this.C = HelperAction.BREAK_FIRE;
         this.screenPosition = paramBlockRotationTarget.screenPosition;
         this.G = 6;
         return true;
      } else {
         return false;
      }
   }

   private BlockHitResult a(ClientVector2 paramClientVector2, double paramDouble, Fluid paramFluid) {
      if (minecraft.player != null && minecraft.level != null && paramClientVector2 != null) {
         Vec3 localVec3 = minecraft.player.getEyePosition(1.0F);
         Vec3 localVec32 = PlayerMovementUtils.a(paramClientVector2);
         Vec3 localVec33 = localVec3.add(localVec32.x * paramDouble, localVec32.y * paramDouble, localVec32.z * paramDouble);
         BlockHitResult localBlockHitResult = minecraft.level.clip(new ClipContext(localVec3, localVec33, Block.OUTLINE, paramFluid, minecraft.player));
         return localBlockHitResult instanceof BlockHitResult ? localBlockHitResult : null;
      } else {
         return null;
      }
   }

   private boolean a(ClientVector2 paramClientVector2, BlockPos paramBlockPos, Direction paramDirection, Fluid paramFluid) {
      BlockHitResult localBlockHitResult = this.a(paramClientVector2, 4.5, paramFluid);
      return localBlockHitResult != null && localBlockHitResult.getBlockPos().equals(paramBlockPos) && localBlockHitResult.getDirection() == paramDirection;
   }

   private boolean a(ClientVector2 paramClientVector2, BlockPos paramBlockPos, Fluid paramFluid) {
      BlockHitResult localBlockHitResult = this.a(paramClientVector2, 4.5, paramFluid);
      return localBlockHitResult != null && localBlockHitResult.getBlockPos().equals(paramBlockPos);
   }

   private ClientVector2 a(Vec3 paramVec3) {
      if (minecraft.player != null && paramVec3 != null) {
         Vec3 localVec3 = minecraft.player.getEyePosition(1.0F);
         return localVec3.distanceToSqr(paramVec3) > 20.25 ? null : RotationUtils.a(localVec3, paramVec3).a();
      } else {
         return null;
      }
   }

   private boolean a(BlockPos paramBlockPos, Direction paramDirection) {
      if (minecraft.level != null && paramBlockPos != null) {
         BlockState localBlockState = minecraft.level.getBlockState(paramBlockPos);
         if (localBlockState.isAir()) {
            return false;
         } else if (a(localBlockState.getBlock())) {
            return false;
         } else {
            return minecraft.level.getFluidState(paramBlockPos).getType() != Fluids.EMPTY ? false : localBlockState.entityCanStandOnFace(minecraft.level, paramBlockPos, minecraft.player, paramDirection);
         }
      } else {
         return false;
      }
   }

   private static boolean a(net.minecraft.world.level.block.Block paramBlock) {
      return paramBlock == Blocks.CHEST
         || paramBlock == Blocks.TRAPPED_CHEST
         || paramBlock == Blocks.ENDER_CHEST
         || paramBlock == Blocks.FURNACE
         || paramBlock == Blocks.CRAFTING_TABLE
         || paramBlock == Blocks.ANVIL
         || paramBlock == Blocks.ENCHANTING_TABLE
         || paramBlock == Blocks.BARREL
         || paramBlock == Blocks.HOPPER
         || paramBlock == Blocks.DISPENSER
         || paramBlock == Blocks.DROPPER
         || paramBlock == Blocks.CHISELED_BOOKSHELF;
   }

   private boolean c(BlockPos paramBlockPos) {
      if (minecraft.level != null && paramBlockPos != null) {
         FluidState localFluidState = minecraft.level.getFluidState(paramBlockPos);
         return localFluidState.getType() == Fluids.WATER && localFluidState.isSource();
      } else {
         return false;
      }
   }

   private boolean d(BlockPos paramBlockPos) {
      if (minecraft.level != null && paramBlockPos != null) {
         FluidState localFluidState = minecraft.level.getFluidState(paramBlockPos);
         return localFluidState.getType() == Fluids.LAVA && localFluidState.isSource();
      } else {
         return false;
      }
   }

   private boolean e(BlockPos paramBlockPos) {
      if (minecraft.level != null && paramBlockPos != null) {
         net.minecraft.world.level.block.Block localBlock = minecraft.level.getBlockState(paramBlockPos).getBlock();
         return localBlock == Blocks.FIRE || localBlock == Blocks.SOUL_FIRE;
      } else {
         return false;
      }
   }

   private boolean a(HandSlotSelection paramHandSlotSelection) {
      if (minecraft.player == null || paramHandSlotSelection == null) {
         return false;
      } else if (minecraft.player.isUsingItem()) {
         return false;
      } else if (paramHandSlotSelection.a == InteractionHand.OFF_HAND) {
         return true;
      } else if (paramHandSlotSelection.b >= 0 && paramHandSlotSelection.b <= 8) {
         if (this.E == -1) {
            this.E = minecraft.player.getInventory().getSelectedSlot();
         }

         InteractionUtils.b(minecraft.player.getInventory(), paramHandSlotSelection.b);
         return true;
      } else {
         return false;
      }
   }

   private ItemStack A() {
      if (minecraft.player == null) {
         return ItemStack.EMPTY;
      } else if (this.D == InteractionHand.OFF_HAND) {
         return minecraft.player.getOffhandItem();
      } else {
         return this.F < 0 ? ItemStack.EMPTY : minecraft.player.getInventory().getItem(this.F);
      }
   }

   private int a(Item paramItem) {
      if (minecraft.player == null) {
         return -1;
      } else {
         for (int index = 0; index < 9; index++) {
            ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
            if (!localItemStack.isEmpty() && localItemStack.getItem() == paramItem) {
               return index;
            }
         }

         return -1;
      }
   }

   private boolean b(Item paramItem) {
      if (minecraft.player == null) {
         return false;
      } else {
         ItemStack localItemStack = minecraft.player.getOffhandItem();
         return !localItemStack.isEmpty() && localItemStack.getItem() == paramItem;
      }
   }

   private HandSlotSelection c(Item paramItem) {
      if (this.b(paramItem)) {
         return new HandSlotSelection(InteractionHand.OFF_HAND, -1);
      } else {
         int localInt = this.a(paramItem);
         return localInt == -1 ? null : new HandSlotSelection(InteractionHand.MAIN_HAND, localInt);
      }
   }

   private HandSlotSelection B() {
      if (minecraft.player == null) {
         return null;
      } else if (this.a(minecraft.player.getOffhandItem())) {
         return new HandSlotSelection(InteractionHand.OFF_HAND, -1);
      } else {
         int localInt = minecraft.player.getInventory().getSelectedSlot();
         if (this.a(minecraft.player.getInventory().getItem(localInt))) {
            return new HandSlotSelection(InteractionHand.MAIN_HAND, localInt);
         } else {
            for (int index = 0; index < 9; index++) {
               if (index != localInt && this.a(minecraft.player.getInventory().getItem(index))) {
                  return new HandSlotSelection(InteractionHand.MAIN_HAND, index);
               }
            }

            return null;
         }
      }
   }

   private boolean a(ItemStack paramItemStack) {
      return paramItemStack != null && !paramItemStack.isEmpty() && paramItemStack.getItem() instanceof BlockItem && ScaffoldModule.a(paramItemStack);
   }

   private boolean C() {
      return this.b(Items.WATER_BUCKET) || this.a(Items.WATER_BUCKET) != -1;
   }

   private boolean D() {
      return this.settingAutoExtinguish.getValue() && this.J == 0 && minecraft.player.fallDistance <= 0.5 && minecraft.player.isOnFire() && !minecraft.player.isInWater();
   }

   private boolean E() {
      return this.H == 0 && minecraft.player.fallDistance <= 0.5;
   }

   private boolean F() {
      AutoMLGModule localAutoMLGModule = (AutoMLGModule)NavenClient.getInstance().getModuleManager().getModule(AutoMLGModule.class);
      return localAutoMLGModule != null && localAutoMLGModule.isEnabled() && localAutoMLGModule.o;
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

   private int a(HelperAction paramHelperAction) {
      return switch (paramHelperAction) {
         case PLACE_WATER, PICKUP_WATER -> 8;
         case PLACE_BLOCK, BREAK_FIRE -> 4;
         default -> 1;
      };
   }

   private void c(int paramInt) {
      HelperAction localHelperAction = this.C;
      this.H();
      switch (localHelperAction) {
         case PLACE_WATER:
            this.J = Math.max(this.J, paramInt);
            break;
         case PICKUP_WATER:
            this.I = Math.max(this.I, paramInt);
            break;
         case PLACE_BLOCK:
            this.K = Math.max(this.K, paramInt);
            break;
         case BREAK_FIRE:
            this.L = Math.max(this.L, paramInt);
      }
   }

   private void H() {
      this.screenPosition = null;
      this.C = HelperAction.NONE;
      this.D = InteractionHand.MAIN_HAND;
      this.F = -1;
      this.G = 0;
      this.O = null;
      this.P = Direction.UP;
      this.Q = null;
      this.I();
   }

   private void I() {
      if (minecraft.player == null || this.E == -1) {
         this.M = false;
      } else if (minecraft.player.isUsingItem()) {
         this.M = true;
      } else {
         InteractionUtils.b(minecraft.player.getInventory(), this.E);
         this.E = -1;
         this.M = false;
      }
   }

   private void f(BlockPos paramBlockPos) {
      if (paramBlockPos != null && paramBlockPos.equals(this.N)) {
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

   private static Vec3 g(BlockPos paramBlockPos) {
      return new Vec3((double)paramBlockPos.getX() + 0.5, (double)paramBlockPos.getY() + 0.5, (double)paramBlockPos.getZ() + 0.5);
   }
}
