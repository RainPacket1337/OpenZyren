package a;

import net.minecraft.core.BlockPos;

final class BlockRotationTarget {
   final BlockPos a;
   final ClientVector2 screenPosition;

   BlockRotationTarget(BlockPos paramBlockPos, ClientVector2 paramClientVector2) {
      this.a = paramBlockPos;
      this.screenPosition = paramClientVector2;
   }
}
