package a;

import net.minecraft.world.item.BlockItem;
import tech.mixin.accessors.MinecraftAccessor;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "FastPlace",
   description = "Place blocks faster",
   category = ModuleCategory.MISC
)
public class FastPlaceModule extends Module {
   private final FloatValue settingCPS = ValueBuilder.create(this, "CPS").defaultValue(10.0F).increment(1.0F).minimum(5.0F).maximum(20.0F).build().asFloat();
   private float o = 0.0F;

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         MinecraftAccessor localMinecraftAccessor = (MinecraftAccessor)minecraft;
         if (minecraft.options.keyUse.isDown() && minecraft.player.getMainHandItem().getItem() instanceof BlockItem) {
            this.o = this.o + this.settingCPS.getValue() / 20.0F;
            if (this.o >= 1.0F / this.settingCPS.getValue()) {
               localMinecraftAccessor.setRightClickDelay(0);
               this.o--;
            }
         } else {
            this.o = 0.0F;
         }
      }
   }
}
