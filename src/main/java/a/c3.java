package a;

import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class c3 {
   private static final double b = 1.0E-7;
   public static Vec3 c = null;
   private static final Minecraft e = Minecraft.getInstance();

   private c3() {
   }

   public static boolean a(cA__6341 var0, BlockPos var1, Direction var2, boolean var3) {
      return var0 != null && a(e.player, var0.d(), var0.e(), var1, var2, var3);
   }

   public static boolean a(float var0, float var1, BlockPos var2, Direction var3, boolean var4) {
      return a(e.player, var0, var1, var2, var3, var4);
   }

   public static boolean a(Player var0, float var1, float var2, BlockPos var3, Direction var4, boolean var5) {
      if (var0 != null && var4 != null && var3 != null) {
         BlockHitResult var6 = a(var1, var2);
         return var6 == null
            ? false
            : var3.getX() == var6.getBlockPos().getX()
               && var3.getY() == var6.getBlockPos().getY()
               && var3.getZ() == var6.getBlockPos().getZ()
               && (var4 == var6.getDirection() || !var5);
      } else {
         return false;
      }
   }

   public static void a() {
      if (e.player != null) {
         c = e.player.getEyePosition();
      }
   }

   public static BlockHitResult a(float var0, float var1) {
      return a(var0, var1, c3::a);
   }

   public static BlockHitResult a(float var0, float var1, Predicate<BlockState> var2) {
      if (e.player != null && e.level != null) {
         if (c == null) {
            a();
         }

         double var3 = e.player.blockInteractionRange();
         if (var0 == 0.0F && var1 == 0.0F) {
            return null;
         } else {
            Vec3 var5 = c;
            Vec3 var6 = Vec3.directionFromRotation(var1, var0);
            Vec3 var7 = var5.add(var6.scale(var3));
            if (var6.x == 0.0) {
               var6 = new Vec3(1.0E-7, var6.y, var6.z);
            }

            if (var6.y == 0.0) {
               var6 = new Vec3(var6.x, 1.0E-7, var6.z);
            }

            if (var6.z == 0.0) {
               var6 = new Vec3(var6.x, var6.y, 1.0E-7);
            }

            BlockPos var8 = BlockPos.containing(var5);
            int var9 = (int)Math.signum(var6.x);
            int var10 = (int)Math.signum(var6.y);
            int var11 = (int)Math.signum(var6.z);
            double var12 = var9 > 0 ? (double)(var8.getX() + 1) : (double)var8.getX();
            double var14 = var10 > 0 ? (double)(var8.getY() + 1) : (double)var8.getY();
            double var16 = var11 > 0 ? (double)(var8.getZ() + 1) : (double)var8.getZ();
            double var18 = (var12 - var5.x) / var6.x;
            double var20 = (var14 - var5.y) / var6.y;
            double var22 = (var16 - var5.z) / var6.z;
            double var24 = (double)var9 / var6.x;
            double var26 = (double)var10 / var6.y;
            double var28 = (double)var11 / var6.z;

            while (var5.distanceTo(Vec3.atCenterOf(var8)) <= var3) {
               BlockState var30 = e.level.getBlockState(var8);
               if (!var30.isAir() && !var2.test(var30)) {
                  FluidState var32 = e.level.getFluidState(var8);
                  VoxelShape var31;
                  if (var32.isSource() && var32.getType() == Fluids.WATER) {
                     var31 = Shapes.block();
                  } else {
                     var31 = var30.getCollisionShape(e.level, var8, CollisionContext.of(e.player));
                  }

                  if (!var31.isEmpty()) {
                     for (AABB var34 : var31.toAabbs()) {
                        AABB var35 = var34.move((double)var8.getX(), (double)var8.getY(), (double)var8.getZ());
                        Optional var36 = var35.clip(var5, var7);
                        if (var36.isPresent()) {
                           Vec3 var37 = (Vec3)var36.get();
                           Direction var38 = a(var37, var35);
                           boolean var39 = var35.contains(var5);
                           return new BlockHitResult(var37, var38, var8, var39);
                        }
                     }
                  }
               }

               if (var18 < var20) {
                  if (var18 < var22) {
                     var8 = var8.offset(var9, 0, 0);
                     var18 += var24;
                  } else {
                     var8 = var8.offset(0, 0, var11);
                     var22 += var28;
                  }
               } else if (var20 < var22) {
                  var8 = var8.offset(0, var10, 0);
                  var20 += var26;
               } else {
                  var8 = var8.offset(0, 0, var11);
                  var22 += var28;
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean a(BlockState var0) {
      if (var0 != null && !var0.isAir()) {
         Block var1 = var0.getBlock();
         return var1 instanceof VegetationBlock || var1 instanceof AirBlock || var1 instanceof LiquidBlock || var1 instanceof SnowLayerBlock;
      } else {
         return true;
      }
   }

   private static Direction a(Vec3 var0, AABB var1) {
      double var2 = 1.0E-7;
      if (Math.abs(var0.x - var1.minX) <= var2) {
         return Direction.WEST;
      } else if (Math.abs(var0.x - var1.maxX) <= var2) {
         return Direction.EAST;
      } else if (Math.abs(var0.y - var1.minY) <= var2) {
         return Direction.DOWN;
      } else if (Math.abs(var0.y - var1.maxY) <= var2) {
         return Direction.UP;
      } else if (Math.abs(var0.z - var1.minZ) <= var2) {
         return Direction.NORTH;
      } else if (Math.abs(var0.z - var1.maxZ) <= var2) {
         return Direction.SOUTH;
      } else {
         double var4 = Math.abs(var0.x - var1.minX);
         double var6 = Math.abs(var0.x - var1.maxX);
         double var8 = Math.abs(var0.y - var1.minY);
         double var10 = Math.abs(var0.y - var1.maxY);
         double var12 = Math.abs(var0.z - var1.minZ);
         double var14 = Math.abs(var0.z - var1.maxZ);
         double var16 = var4;
         Direction var18 = Direction.WEST;
         if (var6 < var4) {
            var16 = var6;
            var18 = Direction.EAST;
         }

         if (var8 < var16) {
            var16 = var8;
            var18 = Direction.DOWN;
         }

         if (var10 < var16) {
            var16 = var10;
            var18 = Direction.UP;
         }

         if (var12 < var16) {
            var16 = var12;
            var18 = Direction.NORTH;
         }

         if (var14 < var16) {
            var18 = Direction.SOUTH;
         }

         return var18;
      }
   }
}
