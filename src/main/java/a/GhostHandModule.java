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
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "GhostHand",
   c = "Allows interacting with blocks through walls",
   d = ModuleCategory.MISC
)
public class GhostHandModule extends Module {
   private static final Set<Block> m = new HashSet<>();
   private boolean o;
   private long p;

   @b
   public void a(X__58 var1) {
      boolean var2 = b.options.keyUse.isDown();
      boolean var3 = var2 && !this.o;
      this.o = var2;
      if (b.player != null && b.level != null && b.screen == null && !b.player.isUsingItem()) {
         if (var2) {
            if (var3 || System.currentTimeMillis() - this.p >= 250L) {
               if (b.hitResult != null && b.hitResult.getType() == Type.BLOCK) {
                  BlockHitResult var4 = (BlockHitResult)b.hitResult;
                  Block var5 = b.level.getBlockState(var4.getBlockPos()).getBlock();
                  if (m.contains(var5) && var4.getLocation().distanceTo(b.player.getEyePosition(1.0F)) <= b.player.blockInteractionRange()) {
                     return;
                  }
               }

               if (System.currentTimeMillis() - this.p >= 250L) {
                  if (this.c()) {
                     this.p = System.currentTimeMillis();
                     var1.a(true);
                  }
               }
            }
         }
      }
   }

   public boolean c() {
      if (b.player != null && b.level != null && b.gameMode != null) {
         Vec3 var1 = b.player.getEyePosition(1.0F);
         Vec3 var2 = b.player.getViewVector(1.0F);
         double var3 = b.player.blockInteractionRange();
         Vec3 var5 = var1.add(var2.scale(var3));
         BlockEntity var6 = null;
         BlockHitResult var7 = null;
         double var8 = Double.MAX_VALUE;

         for (BlockEntity var11 : b6.a().toList()) {
            if (var11 != null && m.contains(var11.getBlockState().getBlock()) && bj__626a.d(var11.getBlockPos())) {
               AABB var12 = bj__626a.a(var11.getBlockPos());
               Optional var13 = var12.clip(var1, var5);
               if (!var13.isEmpty()) {
                  double var14 = ((Vec3)var13.get()).distanceTo(var1);
                  if (!(var14 >= var8)) {
                     var8 = var14;
                     var6 = var11;
                     var7 = new BlockHitResult((Vec3)var13.get(), Direction.UP, var11.getBlockPos(), false);
                  }
               }
            }
         }

         if (var6 != null && var7 != null) {
            dT__6454.b(b.gameMode, b.player, InteractionHand.MAIN_HAND, var7);
            b.player.swing(InteractionHand.MAIN_HAND);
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
