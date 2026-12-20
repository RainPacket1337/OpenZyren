package a;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Glow",
   c = "Glow effect for entities",
   d = ModuleCategory.RENDER
)
public class GlowModule extends Module {
   cl__636c m = cI__6349.a(this, "Player").a(true).a().c();
   cl__636c o = cI__6349.a(this, "Items").a(false).a().c();
   cl__636c p = cI__6349.a(this, "Mobs").a(false).a().c();
   cl__636c q = cI__6349.a(this, "Animals").a(false).a().c();
   cl__636c r = cI__6349.a(this, "Arrows").a(false).a().c();

   public static boolean a(Entity var0) {
      GlowModule var1 = (GlowModule)NavenClient.b().h().a(GlowModule.class);
      if (!var1.m()) {
         return false;
      } else if (var0 instanceof Player && var1.m.l()) {
         return true;
      } else if (var0 instanceof ItemEntity && var1.o.l()) {
         return true;
      } else if (var0 instanceof Mob && var1.p.l()) {
         return true;
      } else {
         return var0 instanceof Animal && var1.q.l() ? true : var0 instanceof Arrow && var1.r.l();
      }
   }
}
