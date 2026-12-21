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

public final class BlockRaycastUtils {
   private static final double b = 1.0E-7;
   public static Vec3 c = null;
   private static final Minecraft client = Minecraft.getInstance();

   private BlockRaycastUtils() {
   }

   public static boolean a(Rotation paramRotation, BlockPos paramBlockPos, Direction paramDirection, boolean paramBoolean) {
      return paramRotation != null && a(client.player, paramRotation.d(), paramRotation.e(), paramBlockPos, paramDirection, paramBoolean);
   }

   public static boolean a(float paramFloat, float paramFloat2, BlockPos paramBlockPos, Direction paramDirection, boolean paramBoolean) {
      return a(client.player, paramFloat, paramFloat2, paramBlockPos, paramDirection, paramBoolean);
   }

   public static boolean a(Player paramPlayer, float paramFloat, float paramFloat2, BlockPos paramBlockPos, Direction paramDirection, boolean paramBoolean) {
      if (paramPlayer != null && paramDirection != null && paramBlockPos != null) {
         BlockHitResult localBlockHitResult = a(paramFloat, paramFloat2);
         return localBlockHitResult == null
            ? false
            : paramBlockPos.getX() == localBlockHitResult.getBlockPos().getX()
               && paramBlockPos.getY() == localBlockHitResult.getBlockPos().getY()
               && paramBlockPos.getZ() == localBlockHitResult.getBlockPos().getZ()
               && (paramDirection == localBlockHitResult.getDirection() || !paramBoolean);
      } else {
         return false;
      }
   }

   public static void a() {
      if (client.player != null) {
         c = client.player.getEyePosition();
      }
   }

   public static BlockHitResult a(float paramFloat, float paramFloat2) {
      return a(paramFloat, paramFloat2, BlockRaycastUtils::a);
   }

   public static BlockHitResult a(float paramFloat, float paramFloat2, Predicate<BlockState> paramPredicate) {
      if (client.player != null && client.level != null) {
         if (c == null) {
            a();
         }

         double localDouble = client.player.blockInteractionRange();
         if (paramFloat == 0.0F && paramFloat2 == 0.0F) {
            return null;
         } else {
            Vec3 localVec3 = c;
            Vec3 localVec32 = Vec3.directionFromRotation(paramFloat2, paramFloat);
            Vec3 localVec33 = localVec3.add(localVec32.scale(localDouble));
            if (localVec32.x == 0.0) {
               localVec32 = new Vec3(1.0E-7, localVec32.y, localVec32.z);
            }

            if (localVec32.y == 0.0) {
               localVec32 = new Vec3(localVec32.x, 1.0E-7, localVec32.z);
            }

            if (localVec32.z == 0.0) {
               localVec32 = new Vec3(localVec32.x, localVec32.y, 1.0E-7);
            }

            BlockPos localBlockPos = BlockPos.containing(localVec3);
            int localInt = (int)Math.signum(localVec32.x);
            int localInt2 = (int)Math.signum(localVec32.y);
            int localInt3 = (int)Math.signum(localVec32.z);
            double localDouble2 = localInt > 0 ? (double)(localBlockPos.getX() + 1) : (double)localBlockPos.getX();
            double localDouble3 = localInt2 > 0 ? (double)(localBlockPos.getY() + 1) : (double)localBlockPos.getY();
            double localDouble4 = localInt3 > 0 ? (double)(localBlockPos.getZ() + 1) : (double)localBlockPos.getZ();
            double localDouble5 = (localDouble2 - localVec3.x) / localVec32.x;
            double localDouble6 = (localDouble3 - localVec3.y) / localVec32.y;
            double localDouble7 = (localDouble4 - localVec3.z) / localVec32.z;
            double localDouble8 = (double)localInt / localVec32.x;
            double localDouble9 = (double)localInt2 / localVec32.y;
            double localDouble10 = (double)localInt3 / localVec32.z;

            while (localVec3.distanceTo(Vec3.atCenterOf(localBlockPos)) <= localDouble) {
               BlockState localBlockState = client.level.getBlockState(localBlockPos);
               if (!localBlockState.isAir() && !paramPredicate.test(localBlockState)) {
                  FluidState localFluidState = client.level.getFluidState(localBlockPos);
                  VoxelShape localVoxelShape;
                  if (localFluidState.isSource() && localFluidState.getType() == Fluids.WATER) {
                     localVoxelShape = Shapes.block();
                  } else {
                     localVoxelShape = localBlockState.getCollisionShape(client.level, localBlockPos, CollisionContext.of(client.player));
                  }

                  if (!localVoxelShape.isEmpty()) {
                     for (AABB localAABB : localVoxelShape.toAabbs()) {
                        AABB localAABB2 = localAABB.move((double)localBlockPos.getX(), (double)localBlockPos.getY(), (double)localBlockPos.getZ());
                        Optional localOptional = localAABB2.clip(localVec3, localVec33);
                        if (localOptional.isPresent()) {
                           Vec3 localVec34 = (Vec3)localOptional.get();
                           Direction localDirection = a(localVec34, localAABB2);
                           boolean localBoolean = localAABB2.contains(localVec3);
                           return new BlockHitResult(localVec34, localDirection, localBlockPos, localBoolean);
                        }
                     }
                  }
               }

               if (localDouble5 < localDouble6) {
                  if (localDouble5 < localDouble7) {
                     localBlockPos = localBlockPos.offset(localInt, 0, 0);
                     localDouble5 += localDouble8;
                  } else {
                     localBlockPos = localBlockPos.offset(0, 0, localInt3);
                     localDouble7 += localDouble10;
                  }
               } else if (localDouble6 < localDouble7) {
                  localBlockPos = localBlockPos.offset(0, localInt2, 0);
                  localDouble6 += localDouble9;
               } else {
                  localBlockPos = localBlockPos.offset(0, 0, localInt3);
                  localDouble7 += localDouble10;
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean a(BlockState paramBlockState) {
      if (paramBlockState != null && !paramBlockState.isAir()) {
         Block localBlock = paramBlockState.getBlock();
         return localBlock instanceof VegetationBlock || localBlock instanceof AirBlock || localBlock instanceof LiquidBlock || localBlock instanceof SnowLayerBlock;
      } else {
         return true;
      }
   }

   private static Direction a(Vec3 paramVec3, AABB paramAABB) {
      double localDouble = 1.0E-7;
      if (Math.abs(paramVec3.x - paramAABB.minX) <= localDouble) {
         return Direction.WEST;
      } else if (Math.abs(paramVec3.x - paramAABB.maxX) <= localDouble) {
         return Direction.EAST;
      } else if (Math.abs(paramVec3.y - paramAABB.minY) <= localDouble) {
         return Direction.DOWN;
      } else if (Math.abs(paramVec3.y - paramAABB.maxY) <= localDouble) {
         return Direction.UP;
      } else if (Math.abs(paramVec3.z - paramAABB.minZ) <= localDouble) {
         return Direction.NORTH;
      } else if (Math.abs(paramVec3.z - paramAABB.maxZ) <= localDouble) {
         return Direction.SOUTH;
      } else {
         double localDouble2 = Math.abs(paramVec3.x - paramAABB.minX);
         double localDouble3 = Math.abs(paramVec3.x - paramAABB.maxX);
         double localDouble4 = Math.abs(paramVec3.y - paramAABB.minY);
         double localDouble5 = Math.abs(paramVec3.y - paramAABB.maxY);
         double localDouble6 = Math.abs(paramVec3.z - paramAABB.minZ);
         double localDouble7 = Math.abs(paramVec3.z - paramAABB.maxZ);
         double localDouble8 = localDouble2;
         Direction localDirection = Direction.WEST;
         if (localDouble3 < localDouble2) {
            localDouble8 = localDouble3;
            localDirection = Direction.EAST;
         }

         if (localDouble4 < localDouble8) {
            localDouble8 = localDouble4;
            localDirection = Direction.DOWN;
         }

         if (localDouble5 < localDouble8) {
            localDouble8 = localDouble5;
            localDirection = Direction.UP;
         }

         if (localDouble6 < localDouble8) {
            localDouble8 = localDouble6;
            localDirection = Direction.NORTH;
         }

         if (localDouble7 < localDouble8) {
            localDirection = Direction.SOUTH;
         }

         return localDirection;
      }
   }
}
