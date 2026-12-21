package a;

import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "TimeChanger",
   description = "Change the time of the world",
   category = ModuleCategory.RENDER
)
public class TimeChangerModule extends Module {
   FloatValue settingWorldTime = ValueBuilder.create(this, "World Time").defaultValue(8000.0F).increment(1.0F).minimum(0.0F).maximum(24000.0F).build().asFloat();

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         minecraft.level.setTimeFromServer(minecraft.level.getGameTime(), (long)this.settingWorldTime.getValue(), false);
      }
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPacket() instanceof ClientboundSetTimePacket) {
         paramMonitoredPacketEvent.setCancelled(true);
      }
   }
}
