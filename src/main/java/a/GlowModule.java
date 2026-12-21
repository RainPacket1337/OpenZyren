package a;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Glow",
   description = "Glow effect for entities",
   category = ModuleCategory.RENDER
)
public class GlowModule extends Module {
   BooleanValue settingPlayer = ValueBuilder.create(this, "Player").defaultValue(true).build().asBoolean();
   BooleanValue settingItems = ValueBuilder.create(this, "Items").defaultValue(false).build().asBoolean();
   BooleanValue settingMobs = ValueBuilder.create(this, "Mobs").defaultValue(false).build().asBoolean();
   BooleanValue settingAnimals = ValueBuilder.create(this, "Animals").defaultValue(false).build().asBoolean();
   BooleanValue settingArrows = ValueBuilder.create(this, "Arrows").defaultValue(false).build().asBoolean();

   public static boolean a(Entity paramEntity) {
      GlowModule localGlowModule = (GlowModule)NavenClient.getInstance().getModuleManager().getModule(GlowModule.class);
      if (!localGlowModule.isEnabled()) {
         return false;
      } else if (paramEntity instanceof Player && localGlowModule.settingPlayer.getValue()) {
         return true;
      } else if (paramEntity instanceof ItemEntity && localGlowModule.settingItems.getValue()) {
         return true;
      } else if (paramEntity instanceof Mob && localGlowModule.settingMobs.getValue()) {
         return true;
      } else {
         return paramEntity instanceof Animal && localGlowModule.settingAnimals.getValue() ? true : paramEntity instanceof Arrow && localGlowModule.settingArrows.getValue();
      }
   }
}
