package a;

import java.util.Optional;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Fireball;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AntiFireball",
   c = "Prevents fireballs from damaging you",
   d = ModuleCategory.MISC
)
public class AntiFireballModule extends Module {
   @b
   public void a(Z__5a var1) {
      if (!NavenClient.b().h().a(LongJumpModule.class).m() && var1.c() == n__6e.PRE) {
         Stream<Entity> var2 = StreamSupport.stream(b.level.entitiesForRendering().spliterator(), true);
         Optional var3 = var2.filter(AntiFireballModule::b).map(AntiFireballModule::a).findFirst();
         if (!var3.isPresent()) {
            return;
         }

         Fireball var4 = (Fireball)var3.get();
         b.gameMode.attack(b.player, var4);
         b.player.swing(InteractionHand.MAIN_HAND);
      }
   }

   private static Fireball a(Entity var0) {
      return (Fireball)var0;
   }

   private static boolean b(Entity var0) {
      return var0 instanceof Fireball && b.player.distanceTo(var0) < 6.0F;
   }
}

