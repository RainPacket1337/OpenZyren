package a;

import java.util.Optional;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Fireball;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AntiFireball",
   description = "Prevents fireballs from damaging you",
   category = ModuleCategory.MISC
)
public class AntiFireballModule extends Module {
   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (!NavenClient.getInstance().getModuleManager().getModule(LongJumpModule.class).isEnabled() && paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         Stream<Entity> localStream = StreamSupport.stream(minecraft.level.entitiesForRendering().spliterator(), true);
         Optional localOptional = localStream.filter(AntiFireballModule::b).map(AntiFireballModule::a).findFirst();
         if (!localOptional.isPresent()) {
            return;
         }

         Fireball localFireball = (Fireball)localOptional.get();
         minecraft.gameMode.attack(minecraft.player, localFireball);
         minecraft.player.swing(InteractionHand.MAIN_HAND);
      }
   }

   private static Fireball a(Entity paramEntity) {
      return (Fireball)paramEntity;
   }

   private static boolean b(Entity paramEntity) {
      return paramEntity instanceof Fireball && minecraft.player.distanceTo(paramEntity) < 6.0F;
   }
}

