package a;

import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Sprint",
   description = "Automatically sprints",
   category = ModuleCategory.MOVEMENT
)
public class SprintModule extends Module {
   @Subscribe
   public void onPlayerTick(PlayerTickEvent paramPlayerTickEvent) {
      if (minecraft.player != null && !InventoryItemUtils.a()) {
         if (!minecraft.player.isUsingItem()) {
            ScaffoldModule localScaffoldModule = (ScaffoldModule)NavenClient.getInstance().getModuleManager().getModule(ScaffoldModule.class);
            if (localScaffoldModule != null && localScaffoldModule.isEnabled() && localScaffoldModule.r.isMode("Telly") && !localScaffoldModule.settingTellySprint.getValue()) {
               minecraft.options.keySprint.setDown(false);
               minecraft.player.setSprinting(false);
            } else if (CriticalModule.y) {
               minecraft.options.keySprint.setDown(false);
            } else {
               InventoryManagerModule localInventoryManagerModule = (InventoryManagerModule)NavenClient.getInstance().getModuleManager().getModule(InventoryManagerModule.class);
               if (!localInventoryManagerModule.x()) {
                  if (NavenClient.getInstance().getModuleManager().getModule(StuckModule.class).isEnabled()) {
                     minecraft.options.keySprint.setDown(false);
                     minecraft.player.setSprinting(false);
                  } else {
                     minecraft.options.toggleSprint().set(false);
                     minecraft.options.keySprint.setDown(true);
                     if (minecraft.player.input.getMoveVector().y != 0.0F) {
                        minecraft.player.setSprinting(true);
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      minecraft.options.keySprint.setDown(false);
   }
}
