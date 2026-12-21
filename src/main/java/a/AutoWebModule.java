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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Auto Web",
   description = "Places cobwebs on nearby targets",
   category = ModuleCategory.COMBAT
)
public class AutoWebModule extends Module {
   private static final float m = 90.0F;
   public ModeValue settingHoldMode = ValueBuilder.create(this, "Hold Mode").modes("Silent Hold", "Hold").build().asMode();
   public BooleanValue settingSwitchDelay = ValueBuilder.create(this, "Switch Delay").defaultValue(true).build().asBoolean();
   public BooleanValue settingPredict = ValueBuilder.create(this, "Predict").defaultValue(false).build().asBoolean();
   public FloatValue settingFov = ValueBuilder.create(this, "Fov").defaultValue(180.0F).increment(5.0F).minimum(5.0F).maximum(180.0F).build().asFloat();
   public FloatValue settingRange = ValueBuilder.create(this, "Range").defaultValue(4.5F).increment(0.1F).minimum(0.1F).maximum(4.5F).build().asFloat();
   public FloatValue settingDelay = ValueBuilder.create(this, "Delay").defaultValue(200.0F).increment(5.0F).minimum(0.0F).maximum(1000.0F).build().asFloat();
   private Entity u;
   private long v;
   private int w = -1;
   private long x;

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null && minecraft.level != null) {
         if (!minecraft.player.isUsingItem()) {
            long localLong = System.currentTimeMillis();
            if (this.x <= 0L) {
               if (localLong - this.v >= (long)this.settingDelay.getValue()) {
                  this.u = this.q();
                  if (this.u != null) {
                     BlockHitCandidate localBlockHitCandidate = this.b(this.u);
                     if (localBlockHitCandidate != null) {
                        int localInt = this.c();
                        if (localInt >= 0) {
                           int localInt2 = minecraft.player.getInventory().getSelectedSlot();
                           if (localInt2 != localInt) {
                              InteractionUtils.b(minecraft.player.getInventory(), localInt);
                           }

                           minecraft.player.setYRot(localBlockHitCandidate.b);
                           minecraft.player.setXRot(localBlockHitCandidate.c);
                           InteractionUtils.b(minecraft.gameMode, minecraft.player, InteractionHand.MAIN_HAND, localBlockHitCandidate.a);
                           minecraft.player.swing(InteractionHand.MAIN_HAND);
                           this.v = localLong;
                           if (this.settingSwitchDelay.getValue() && localInt2 != localInt) {
                              this.w = localInt2;
                              this.x = localLong + 75L;
                           }
                        }
                     }
                  }
               }
            } else if (localLong >= this.x) {
               if (this.w >= 0) {
                  InteractionUtils.b(minecraft.player.getInventory(), this.w);
               }

               this.w = -1;
               this.x = 0L;
            }
         }
      }
   }

   private int c() {
      for (int index = 0; index < 9; index++) {
         ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
         if (localItemStack.is(Items.COBWEB)) {
            return index;
         }
      }

      return -1;
   }

   private Entity q() {
      double localDouble = (double)(this.settingRange.getValue() * this.settingRange.getValue());
      Player localPlayer = null;

      for (Player localPlayer2 : minecraft.level.players()) {
         double localDouble2;
         if (localPlayer2 != minecraft.player && localPlayer2.isAlive() && !localPlayer2.isSpectator() && this.a(localPlayer2) && (localDouble2 = minecraft.player.distanceToSqr(localPlayer2)) <= localDouble) {
            localPlayer = localPlayer2;
            localDouble = localDouble2;
         }
      }

      return localPlayer;
   }

   private boolean a(Entity paramEntity) {
      Vec3 localVec3 = minecraft.player.getEyePosition();
      Vec3 localVec32 = paramEntity.getBoundingBox().getCenter();
      Vec3 localVec33 = localVec32.subtract(localVec3);
      double localDouble = localVec33.length();
      if (localDouble <= 1.0E-4) {
         return true;
      } else {
         Vec3 localVec34 = minecraft.player.getViewVector(1.0F);
         double localDouble2 = Math.max(-1.0, Math.min(1.0, localVec34.dot(localVec33.scale(1.0 / localDouble))));
         double localDouble3 = Math.toDegrees(Math.acos(localDouble2));
         return localDouble3 <= (double)(this.settingFov.getValue() * 0.5F);
      }
   }

   private BlockHitCandidate b(Entity paramEntity) {
      Vec3 localVec3 = minecraft.player.getEyePosition();
      Vec3 localVec32 = paramEntity.getDeltaMovement();
      int localInt = this.settingPredict.getValue() ? 3 : 1;

      for (int index = 0; index < localInt; index++) {
         Vec3 localVec33 = paramEntity.position().add(localVec32.scale((double)index));
         BlockPos localBlockPos = BlockPos.containing(localVec33);
         BlockPos localBlockPos2 = localBlockPos.above();

         for (BlockPos localBlockPos3 : new BlockPos[]{localBlockPos2, localBlockPos}) {
            BlockState localBlockState = minecraft.level.getBlockState(localBlockPos3);
            BlockHitCandidate localBlockHitCandidate;
            if (localBlockState.canBeReplaced()
               && !localBlockState.is(Blocks.COBWEB)
               && !minecraft.player.getBoundingBox().intersects(new AABB(localBlockPos3))
               && minecraft.level.getFluidState(localBlockPos3).isEmpty()
               && (localBlockHitCandidate = this.a(localVec3, localBlockPos3)) != null) {
               return localBlockHitCandidate;
            }
         }
      }

      return null;
   }

   private BlockHitCandidate a(Vec3 paramVec3, BlockPos paramBlockPos) {
      Vec3 localVec3 = paramBlockPos.getCenter();
      double localDouble = paramVec3.x - localVec3.x;
      double localDouble2 = paramVec3.z - localVec3.z;
      Direction localDirection = Math.abs(localDouble) >= Math.abs(localDouble2) ? (localDouble >= 0.0 ? Direction.EAST : Direction.WEST) : (localDouble2 >= 0.0 ? Direction.SOUTH : Direction.NORTH);
      Direction[] localDirectionArray = new Direction[]{localDirection, localDirection.getClockWise(), localDirection.getCounterClockWise(), localDirection.getOpposite(), Direction.DOWN, Direction.UP};
      double localDouble3 = (double)(this.settingRange.getValue() * this.settingRange.getValue());

      for (Direction localDirection2 : localDirectionArray) {
         BlockPos localBlockPos = paramBlockPos.relative(localDirection2.getOpposite());
         BlockState localBlockState = minecraft.level.getBlockState(localBlockPos);
         if (!localBlockState.canBeReplaced() && !localBlockState.getShape(minecraft.level, localBlockPos).isEmpty() && !(paramVec3.distanceToSqr(localBlockPos.getCenter()) > localDouble3)) {
            Vec3 localVec32 = localBlockPos.getCenter().add((double)localDirection2.getStepX() * 0.5, (double)localDirection2.getStepY() * 0.5, (double)localDirection2.getStepZ() * 0.5);
            BlockHitResult localBlockHitResult = new BlockHitResult(localVec32, localDirection2, localBlockPos, false);
            Vec3 localVec33 = localVec32.subtract(paramVec3);
            double localDouble4 = Math.sqrt(localVec33.x * localVec33.x + localVec33.z * localVec33.z);
            float localFloat = (float)(Math.toDegrees(Math.atan2(localVec33.z, localVec33.x)) - 90.0);
            float localFloat2 = (float)(-Math.toDegrees(Math.atan2(localVec33.y, localDouble4)));
            return new BlockHitCandidate(localBlockHitResult, localFloat, localFloat2);
         }
      }

      return null;
   }

   @Override
   public void onDisable() {
      this.u = null;
      this.w = -1;
      this.x = 0L;
   }
}
