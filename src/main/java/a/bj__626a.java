package a;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class bj__626a {
   private static final Minecraft a = Minecraft.getInstance();

   public static AABB a(BlockPos var0) {
      return b(var0).bounds().move(var0);
   }

   private static VoxelShape b(BlockPos var0) {
      return c(var0).getShape(a.level, var0);
   }

   public static BlockState c(BlockPos var0) {
      return a.level.getBlockState(var0);
   }

   public static boolean d(BlockPos var0) {
      return b(var0) != Shapes.empty();
   }

   public static boolean e(BlockPos var0) {
      if (a.level != null && a.player != null) {
         Block var1 = a.level.getBlockState(var0).getBlock();
         return var1 instanceof AirBlock;
      } else {
         return false;
      }
   }
}
