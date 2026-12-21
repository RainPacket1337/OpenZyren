package a;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class BlockInteractionEvent implements Event {
   private final BlockPos blockPosition;
   private final Direction direction;

   public BlockInteractionEvent(BlockPos paramBlockPos, Direction paramDirection) {
      this.blockPosition = paramBlockPos;
      this.direction = paramDirection;
   }

   public BlockPos getBlockPosition() {
      return this.blockPosition;
   }

   public Direction getDirection() {
      return this.direction;
   }
}
