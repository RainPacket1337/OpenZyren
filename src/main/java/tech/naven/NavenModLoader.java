package tech.naven;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(
   value = "naven",
   dist = {Dist.CLIENT}
)
public class NavenModLoader {
   public NavenModLoader(IEventBus var1, Dist var2) {
      NavenClientSetup.b(var1);
   }
}
