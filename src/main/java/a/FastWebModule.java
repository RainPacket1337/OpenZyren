package a;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "FastWeb",
   category = ModuleCategory.MOVEMENT,
   description = "Allows you to walk faster on cobwebs"
)
public class FastWebModule extends Module {
   private int m = 0;
   private int o = 0;

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.POST && this.m < minecraft.player.tickCount) {
         this.o = 0;
      }
   }

   @Subscribe
   public void onMoveInput(MoveInputEvent paramMoveInputEvent) {
      if (this.o > 1) {
         paramMoveInputEvent.setJumping(false);
      }
   }

   @Subscribe
   public void onStuckInBlock(StuckInBlockEvent paramStuckInBlockEvent) {
      if (paramStuckInBlockEvent.getBlockState().getBlock() == Blocks.COBWEB) {
         this.m = minecraft.player.tickCount;
         this.o++;
         if (this.o > 5) {
            Vec3 localVec3 = new Vec3(0.88, 1.88, 0.88);
            paramStuckInBlockEvent.setMotion(localVec3);
         }
      }
   }
}
