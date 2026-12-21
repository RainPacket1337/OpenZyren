package a;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BlockStateUtils {
   private static final Minecraft client = Minecraft.getInstance();

   public static AABB a(BlockPos paramBlockPos) {
      return b(paramBlockPos).bounds().move(paramBlockPos);
   }

   private static VoxelShape b(BlockPos paramBlockPos) {
      return c(paramBlockPos).getShape(client.level, paramBlockPos);
   }

   public static BlockState c(BlockPos paramBlockPos) {
      return client.level.getBlockState(paramBlockPos);
   }

   public static boolean d(BlockPos paramBlockPos) {
      return b(paramBlockPos) != Shapes.empty();
   }

   public static boolean e(BlockPos paramBlockPos) {
      if (client.level != null && client.player != null) {
         Block localBlock = client.level.getBlockState(paramBlockPos).getBlock();
         return localBlock instanceof AirBlock;
      } else {
         return false;
      }
   }
}
