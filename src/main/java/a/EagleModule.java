package a;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Eagle",
   description = "在方块边缘自动潜行，避免搭路时摔落",
   category = ModuleCategory.MOVEMENT
)
public class EagleModule extends Module {
   public final FloatValue settingMinSneakHoldTime = ValueBuilder.create(this, "Min Sneak Hold Time").minimum(0.0F).maximum(1500.0F).defaultValue(0.0F).increment(50.0F).build().asFloat();
   public final BooleanValue settingOnlyBlocks = ValueBuilder.create(this, "Only Blocks").defaultValue(false).build().asBoolean();
   public final BooleanValue settingOnlyLookingDown = ValueBuilder.create(this, "Only Looking Down").defaultValue(false).onChange(this::a).build().asBoolean();
   public final BooleanValue settingOnlyWhileSneaking = ValueBuilder.create(this, "Only While Sneaking").defaultValue(false).build().asBoolean();
   private boolean r;
   private boolean s;
   private boolean t;
   private boolean u;

   @Override
   public void onEnable() {
      this.c();
      if (this.settingOnlyLookingDown.getValue() && !this.v()) {
         this.r();
      } else {
         if (this.settingOnlyBlocks.getValue() && !this.u()) {
            this.r();
         }
      }
   }

   @Override
   public void onDisable() {
      this.r = false;
      this.r();
      this.s = false;
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      this.c();
   }

   @Subscribe(0)
   public void onClientKey(ClientKeyEvent paramClientKeyEvent) {
      if (minecraft.options != null && paramClientKeyEvent.getKeyCode() == minecraft.options.keyShift.getKey().getValue()) {
         if (paramClientKeyEvent.isPressed()) {
            this.t = true;
            if (!this.settingOnlyWhileSneaking.getValue() && this.settingOnlyBlocks.getValue() && this.u()) {
               this.r = true;
               paramClientKeyEvent.setCancelled(true);
            }
         } else {
            this.t = false;
            if (!this.q()) {
               this.r();
            }
         }
      }
   }

   @Subscribe
   public void onMoveInput(MoveInputEvent paramMoveInputEvent) {
      boolean localBoolean = paramMoveInputEvent.isSneaking();
      if (this.r || localBoolean) {
         if (!this.s() || minecraft.screen != null || !minecraft.isWindowActive() || this.settingOnlyWhileSneaking.getValue() && !this.t) {
            if (this.r || this.s) {
               paramMoveInputEvent.setSneaking(false);
            }
         } else {
            paramMoveInputEvent.setSneaking(true);
         }
      }

      this.u = paramMoveInputEvent.isSneaking();
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE) {
         if (this.s() && minecraft.screen == null && minecraft.isWindowActive()) {
            if (this.settingOnlyBlocks.getValue() && !this.u()) {
               this.r();
            } else if (minecraft.options.keyJump.isDown()) {
               this.r();
            } else if (this.settingOnlyWhileSneaking.getValue() && !this.t) {
               this.r();
            } else if (minecraft.options.keyShift.isDown() && !this.settingOnlyWhileSneaking.getValue()) {
               this.r();
            } else if (minecraft.player.isSprinting()) {
               this.r();
            } else if (minecraft.player.onGround() && this.t()) {
               this.s = this.r;
               this.r = true;
            } else {
               this.r();
            }
         } else {
            if (this.r) {
               this.r();
            }
         }
      }
   }

   private void c() {
      this.r = false;
      this.s = false;
      this.t = false;
      this.u = false;
   }

   private boolean q() {
      return this.r || this.s;
   }

   private void r() {
      if (this.s && minecraft.options != null && !minecraft.options.keyShift.isDown()) {
         minecraft.options.keyShift.setDown(false);
      }

      this.r = false;
      this.s = false;
   }

   private boolean s() {
      return minecraft.player != null && minecraft.level != null;
   }

   private boolean t() {
      if (!this.s()) {
         return false;
      } else {
         BlockPos localBlockPos = BlockPos.containing(minecraft.player.getX(), minecraft.player.getY() - 0.5, minecraft.player.getZ());
         return minecraft.level.getBlockState(localBlockPos).isAir();
      }
   }

   private boolean u() {
      if (!this.s()) {
         return false;
      } else {
         int localInt = (int)Math.floor(minecraft.player.getX());
         int localInt2 = (int)Math.floor(minecraft.player.getZ());
         int localInt3 = ((int)Math.floor(minecraft.player.getY()) >> 4) * 16;
         if (!minecraft.level.hasChunkAt(new BlockPos(localInt, localInt3, localInt2))) {
            return false;
         } else {
            for (int index = localInt3; index < localInt3 + 16; index++) {
               if (!minecraft.level.getBlockState(new BlockPos(localInt, index, localInt2)).isAir()) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   private boolean v() {
      if (!this.s()) {
         return false;
      } else {
         Vec3 localVec3 = minecraft.player.getEyePosition();

         for (double index = 0.0; index <= 8.0; index += 0.01) {
            BlockPos localBlockPos = BlockPos.containing(localVec3.x, localVec3.y - index, localVec3.z);
            if (!minecraft.level.hasChunkAt(localBlockPos)) {
               return false;
            }

            BlockState localBlockState = minecraft.level.getBlockState(localBlockPos);
            if (!localBlockState.isAir() && localBlockState.getBlock() != Blocks.WATER && localBlockState.getBlock() != Blocks.LAVA) {
               return true;
            }
         }

         return false;
      }
   }

   private void a(Value paramValue) {
      if (!paramValue.asBoolean().getValue()) {
         this.r();
      }
   }
}
