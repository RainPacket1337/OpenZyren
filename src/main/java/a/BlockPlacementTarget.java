package a;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;

final class BlockPlacementTarget {
   final BlockPos a;
   final BlockHitResult b;
   final ClientVector2 screenPosition;

   BlockPlacementTarget(BlockPos paramBlockPos, BlockHitResult paramBlockHitResult, ClientVector2 paramClientVector2) {
      this.a = paramBlockPos;
      this.b = paramBlockHitResult;
      this.screenPosition = paramClientVector2;
   }
}
