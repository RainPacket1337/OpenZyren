package a;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class StuckInBlockEvent extends CancelableClientEvent {
   private BlockState blockState;
   private Vec3 motion;

   public BlockState getBlockState() {
      return this.blockState;
   }

   public Vec3 getMotion() {
      return this.motion;
   }

   public void setBlockState(BlockState paramBlockState) {
      this.blockState = paramBlockState;
   }

   public void setMotion(Vec3 paramVec3) {
      this.motion = paramVec3;
   }

   @Override
   public String toString() {
      return "EventStuckInBlock(state=" + this.getBlockState() + ", stuckSpeedMultiplier=" + this.getMotion() + ")";
   }

   @Override
   public boolean equals(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof StuckInBlockEvent localStuckInBlockEvent) {
         if (!localStuckInBlockEvent.a(this)) {
            return false;
         } else {
            BlockState localBlockState = this.getBlockState();
            BlockState localBlockState2 = localStuckInBlockEvent.getBlockState();
            if (localBlockState == null ? localBlockState2 == null : localBlockState.equals(localBlockState2)) {
               Vec3 localVec3 = this.getMotion();
               Vec3 localVec32 = localStuckInBlockEvent.getMotion();
               return localVec3 == null ? localVec32 == null : localVec3.equals(localVec32);
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   protected boolean a(Object paramObject) {
      return paramObject instanceof StuckInBlockEvent;
   }

   @Override
   public int hashCode() {
      byte localByte = 59;
      int localInt = 1;
      BlockState localBlockState = this.getBlockState();
      localInt = localInt * 59 + (localBlockState == null ? 43 : localBlockState.hashCode());
      Vec3 localVec3 = this.getMotion();
      return localInt * 59 + (localVec3 == null ? 43 : localVec3.hashCode());
   }

   public StuckInBlockEvent(BlockState paramBlockState, Vec3 paramVec3) {
      this.blockState = paramBlockState;
      this.motion = paramVec3;
   }
}
