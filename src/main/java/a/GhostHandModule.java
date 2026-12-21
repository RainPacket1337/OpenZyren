package a;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "GhostHand",
   description = "Allows interacting with blocks through walls",
   category = ModuleCategory.MISC
)
public class GhostHandModule extends Module {
   private static final Set<Block> m = new HashSet<>();
   private boolean o;
   private long p;

   @Subscribe
   public void onClick(ClickEvent paramClickEvent) {
      boolean localBoolean = minecraft.options.keyUse.isDown();
      boolean localBoolean2 = localBoolean && !this.o;
      this.o = localBoolean;
      if (minecraft.player != null && minecraft.level != null && minecraft.screen == null && !minecraft.player.isUsingItem()) {
         if (localBoolean) {
            if (localBoolean2 || System.currentTimeMillis() - this.p >= 250L) {
               if (minecraft.hitResult != null && minecraft.hitResult.getType() == Type.BLOCK) {
                  BlockHitResult localBlockHitResult = (BlockHitResult)minecraft.hitResult;
                  Block localBlock = minecraft.level.getBlockState(localBlockHitResult.getBlockPos()).getBlock();
                  if (m.contains(localBlock) && localBlockHitResult.getLocation().distanceTo(minecraft.player.getEyePosition(1.0F)) <= minecraft.player.blockInteractionRange()) {
                     return;
                  }
               }

               if (System.currentTimeMillis() - this.p >= 250L) {
                  if (this.c()) {
                     this.p = System.currentTimeMillis();
                     paramClickEvent.setCancelled(true);
                  }
               }
            }
         }
      }
   }

   public boolean c() {
      if (minecraft.player != null && minecraft.level != null && minecraft.gameMode != null) {
         Vec3 localVec3 = minecraft.player.getEyePosition(1.0F);
         Vec3 localVec32 = minecraft.player.getViewVector(1.0F);
         double localDouble = minecraft.player.blockInteractionRange();
         Vec3 localVec33 = localVec3.add(localVec32.scale(localDouble));
         BlockEntity localBlockEntity = null;
         BlockHitResult localBlockHitResult = null;
         double localDouble2 = Double.MAX_VALUE;

         for (BlockEntity localBlockEntity2 : LoadedChunkStream.a().toList()) {
            if (localBlockEntity2 != null && m.contains(localBlockEntity2.getBlockState().getBlock()) && BlockStateUtils.d(localBlockEntity2.getBlockPos())) {
               AABB localAABB = BlockStateUtils.a(localBlockEntity2.getBlockPos());
               Optional localOptional = localAABB.clip(localVec3, localVec33);
               if (!localOptional.isEmpty()) {
                  double localDouble3 = ((Vec3)localOptional.get()).distanceTo(localVec3);
                  if (!(localDouble3 >= localDouble2)) {
                     localDouble2 = localDouble3;
                     localBlockEntity = localBlockEntity2;
                     localBlockHitResult = new BlockHitResult((Vec3)localOptional.get(), Direction.UP, localBlockEntity2.getBlockPos(), false);
                  }
               }
            }
         }

         if (localBlockEntity != null && localBlockHitResult != null) {
            InteractionUtils.b(minecraft.gameMode, minecraft.player, InteractionHand.MAIN_HAND, localBlockHitResult);
            minecraft.player.swing(InteractionHand.MAIN_HAND);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static {
      m.add(Blocks.CHEST);
      m.add(Blocks.ENDER_CHEST);
      m.add(Blocks.TRAPPED_CHEST);
      m.add(Blocks.SHULKER_BOX);
   }
}
